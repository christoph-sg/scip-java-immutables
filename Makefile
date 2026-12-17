SCIP_JAVA_VERSION := 0.12.3
SCIP_VERSION := v0.10.0
TOOLS := .tools/bin
SCIP_JAVA := $(TOOLS)/scip-java
SCIP := $(TOOLS)/scip
REWRITER := tools/semanticdb-rewriter
REWRITER_JAR := $(REWRITER)/target/semanticdb-rewriter.jar
TARGETROOT := target/semanticdb-targetroot
PLAIN_INDEX := target/index-plain.scip

.PHONY: tools rewriter index snapshot check-snapshot rewrite-diff clean

tools: $(SCIP_JAVA) $(SCIP)

rewriter: $(REWRITER_JAR)

$(REWRITER_JAR): $(REWRITER)/pom.xml $(shell find $(REWRITER)/src -name '*.java')
	mvn -B -q -f $(REWRITER)/pom.xml package

$(TOOLS)/coursier:
	mkdir -p $(TOOLS)
	curl -fsSL --compressed https://github.com/coursier/coursier/releases/latest/download/coursier -o $@
	chmod +x $@

$(SCIP_JAVA): $(TOOLS)/coursier
	$< bootstrap --standalone -f -o $@ com.sourcegraph:scip-java_2.13:$(SCIP_JAVA_VERSION) --main com.sourcegraph.scip_java.ScipJava

$(SCIP):
	mkdir -p $(TOOLS)
	curl -fsSL --compressed https://github.com/scip-code/scip/releases/download/$(SCIP_VERSION)/scip-linux-amd64.tar.gz | tar xz -C $(TOOLS) scip

# Build and index, link generated members in the SemanticDB files, convert them again, and copy
# the linked entries into external_symbols, which Sourcegraph injects into referencing documents.
# $(PLAIN_INDEX) keeps the index without the rewrite.
index: tools rewriter
	$(SCIP_JAVA) index --output $(PLAIN_INDEX)
	java -jar $(REWRITER_JAR) $(TARGETROOT)
	$(SCIP_JAVA) index-semanticdb --output index.scip $(TARGETROOT)
	java -cp $(REWRITER_JAR) com.example.rewriter.ExternalSymbols index.scip

# --strict=false: scip's strict symbol formatter rejects scip-java's documents with an empty error.
snapshot: index
	$(SCIP) snapshot --strict=false --from index.scip --to snapshots

# Write target/rewrite.diff: what the rewrite step changes in the snapshots.
rewrite-diff: index
	$(SCIP) snapshot --strict=false --from $(PLAIN_INDEX) --to target/snapshots-plain
	$(SCIP) snapshot --strict=false --from index.scip --to target/snapshots-rewritten
	cd target && git diff --no-index --no-color snapshots-plain snapshots-rewritten > rewrite.diff || [ $$? -eq 1 ]
	@echo "target/rewrite.diff: $$(grep -c '^+[^+]' target/rewrite.diff) added lines, $$(grep -c '^-[^-]' target/rewrite.diff) removed lines"

check-snapshot: snapshot
	git add --intent-to-add snapshots
	git diff --exit-code -- snapshots

clean:
	rm -rf target $(REWRITER)/target index.scip
