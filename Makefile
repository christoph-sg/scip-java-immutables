SCIP_JAVA_VERSION := 0.12.3
SCIP_VERSION := v0.10.0
TOOLS := .tools/bin
SCIP_JAVA := $(TOOLS)/scip-java
SCIP := $(TOOLS)/scip

.PHONY: tools index snapshot check-snapshot clean

tools: $(SCIP_JAVA) $(SCIP)

$(TOOLS)/coursier:
	mkdir -p $(TOOLS)
	curl -fsSL --compressed https://github.com/coursier/coursier/releases/latest/download/coursier -o $@
	chmod +x $@

$(SCIP_JAVA): $(TOOLS)/coursier
	$< bootstrap --standalone -f -o $@ com.sourcegraph:scip-java_2.13:$(SCIP_JAVA_VERSION) --main com.sourcegraph.scip_java.ScipJava

$(SCIP):
	mkdir -p $(TOOLS)
	curl -fsSL --compressed https://github.com/scip-code/scip/releases/download/$(SCIP_VERSION)/scip-linux-amd64.tar.gz | tar xz -C $(TOOLS) scip

index: tools
	$(SCIP_JAVA) index --output index.scip

# --strict=false: scip's strict symbol formatter rejects scip-java's documents with an empty error.
snapshot: index
	$(SCIP) snapshot --strict=false --from index.scip --to snapshots

check-snapshot: snapshot
	git add --intent-to-add snapshots
	git diff --exit-code -- snapshots

clean:
	rm -rf target index.scip
