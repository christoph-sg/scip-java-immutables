SCIP_JAVA_VERSION := 0.12.3
SCIP_VERSION := v0.10.0
TOOLS := .tools/bin
SCIP_JAVA := $(TOOLS)/scip-java
SCIP := $(TOOLS)/scip
REWRITER := tools/semanticdb-rewriter
REWRITER_JAR := $(REWRITER)/target/semanticdb-rewriter.jar
TARGETROOT := target/semanticdb-targetroot

.PHONY: tools rewriter index snapshot check-snapshot clean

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

# Build and index, link generated members in the SemanticDB files, then convert them again.
index: tools rewriter
	$(SCIP_JAVA) index --output index.scip
	java -jar $(REWRITER_JAR) $(TARGETROOT)
	$(SCIP_JAVA) index-semanticdb --output index.scip $(TARGETROOT)

# --strict=false: scip's strict symbol formatter rejects scip-java's documents with an empty error.
snapshot: index
	$(SCIP) snapshot --strict=false --from index.scip --to snapshots

check-snapshot: snapshot
	git add --intent-to-add snapshots
	git diff --exit-code -- snapshots

clean:
	rm -rf target $(REWRITER)/target index.scip
