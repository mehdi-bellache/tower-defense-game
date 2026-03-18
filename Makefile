### Makefile Optimized for Livrable4 ###

# --------- VARIABLES ---------

SRC_DIR = src
TEST_DIR = test
CLASS_DIR = classes
DOCS_DIR = docs
JAR_DIR = jar

JAVAC = javac
JAVA = java
JAR = jar
JAVADOC = javadoc

JUNIT = junit-console.jar

DELIVRABLE_4A = towerdefense.livrables.Livrable4a
DELIVRABLE_4B = towerdefense.livrables.Livrable4b
ARGS =

# Fichiers témoins pour suivre l'état de la compilation
BUILD_SENTINEL = $(CLASS_DIR)/.build_success
TEST_SENTINEL = $(CLASS_DIR)/.tests_compiled_success

SOURCES = $(shell find $(SRC_DIR) -name "*.java")
TEST_SOURCES = $(shell find $(TEST_DIR) -name "*.java")

# --------- TARGETS ---------

.PHONY: all clean runtests runA4 runB4 directories classes jar docs tests

all: jar docs

directories:
	@mkdir -p $(CLASS_DIR) $(DOCS_DIR) $(JAR_DIR)


$(BUILD_SENTINEL): $(SOURCES) | directories
	$(JAVAC) -sourcepath $(SRC_DIR) $(SOURCES) -d $(CLASS_DIR)
	@touch $(BUILD_SENTINEL)


classes: $(BUILD_SENTINEL)


$(DOCS_DIR)/index.html: $(SOURCES) | directories
	$(JAVADOC) -sourcepath $(SRC_DIR) -subpackages towerdefense -d $(DOCS_DIR)
	@touch $(DOCS_DIR)/index.html

docs: $(DOCS_DIR)/index.html


$(JAR_DIR)/Livrable4a.jar: $(BUILD_SENTINEL)
	$(JAR) cvfe $(JAR_DIR)/Livrable4a.jar $(DELIVRABLE_4A) -C $(CLASS_DIR) .

$(JAR_DIR)/Livrable4b.jar: $(BUILD_SENTINEL)
	$(JAR) cvfe $(JAR_DIR)/Livrable4b.jar $(DELIVRABLE_4B) -C $(CLASS_DIR) .

jar: $(JAR_DIR)/Livrable4a.jar $(JAR_DIR)/Livrable4b.jar


$(TEST_SENTINEL): $(BUILD_SENTINEL) $(TEST_SOURCES)
	$(JAVAC) -classpath $(JUNIT):$(CLASS_DIR) $(TEST_SOURCES) -d $(CLASS_DIR)
	@touch $(TEST_SENTINEL)

tests: $(TEST_SENTINEL)

runtests: tests
	$(JAVA) -jar $(JUNIT) -classpath $(CLASS_DIR) -scan-classpath

runA4 : $(JAR_DIR)/Livrable4a.jar
	$(JAVA) -jar $(JAR_DIR)/Livrable4a.jar $(ARGS)

runB4 : $(JAR_DIR)/Livrable4b.jar
	$(JAVA) -jar $(JAR_DIR)/Livrable4b.jar $(ARGS)

clean:
	rm -rf $(CLASS_DIR) $(DOCS_DIR) $(JAR_DIR)