### Makefile ready for Livrable3 ###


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

DELIVRABLE_3A = towerdefense.livrables.Livrable3a
DELIVRABLE_3B = towerdefense.livrables.Livrable3b

SOURCES = $(shell find $(SRC_DIR) -name "*.java")

EXEC = classes docs jar tests

# --------- TARGETS ---------

all:$(EXEC)

.PHONY: clean

classes:
	$(JAVAC) -sourcepath $(SRC_DIR) $(SOURCES) -d $(CLASS_DIR)

docs: 
	javadoc -sourcepath $(SRC_DIR) -subpackages towerdefense -d $(DOCS_DIR)

jar:
	$(JAR) cvfe $(JAR_DIR)/Livrable3a.jar $(DELIVRABLE_3A) -C $(CLASS_DIR) .
	$(JAR) cvfe $(JAR_DIR)/Livrable3b.jar $(DELIVRABLE_3B) -C $(CLASS_DIR) .

tests:
	$(JAVAC) -classpath $(JUNIT):$(CLASS_DIR) $(shell find $(TEST_DIR) -name "*.java") -d $(CLASS_DIR)

runtests:
	$(JAVA) -jar $(JUNIT) -classpath $(CLASS_DIR) -scan-classpath


clean:
	- rm -rf $(CLASS_DIR) $(DOCS_DIR) $(JAR_DIR)