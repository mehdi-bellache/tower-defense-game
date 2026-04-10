### Makefile Optimized for Livrable5 ###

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

DELIVRABLE_5 = towerdefense.livrables.Livrable5
ARGS =

# Fichiers témoins pour suivre l'état de la compilation
BUILD_SENTINEL = $(CLASS_DIR)/.build_success
TEST_SENTINEL = $(CLASS_DIR)/.tests_compiled_success

SOURCES = $(shell find $(SRC_DIR) -name "*.java")
TEST_SOURCES = $(shell find $(TEST_DIR) -name "*.java")

# --------- TARGETS ---------

.PHONY: all clean runtests run5 directories classes jar docs tests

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


$(JAR_DIR)/Livrable5.jar: $(BUILD_SENTINEL)
	$(JAR) cvfe $(JAR_DIR)/Livrable5.jar $(DELIVRABLE_5) -C $(CLASS_DIR) .

jar: $(JAR_DIR)/Livrable5.jar 


$(TEST_SENTINEL): $(BUILD_SENTINEL) $(TEST_SOURCES)
	$(JAVAC) -classpath $(JUNIT):$(CLASS_DIR) $(TEST_SOURCES) -d $(CLASS_DIR)
	@touch $(TEST_SENTINEL)

tests: $(TEST_SENTINEL)

runtests: tests
	$(JAVA) -jar $(JUNIT) -classpath $(CLASS_DIR) -scan-classpath

run5 : $(JAR_DIR)/Livrable5.jar
	$(JAVA) -jar $(JAR_DIR)/Livrable5.jar $(ARGS)

clean:
	rm -rf $(CLASS_DIR) $(DOCS_DIR) $(JAR_DIR)