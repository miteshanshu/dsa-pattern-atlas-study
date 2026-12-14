# DSA Pattern Atlas

Study material for data structures and algorithms, organised as 35 chapters that follow the order of a standard DSA syllabus. Each chapter has its own notes, worked examples, practice problems and Java code.

## What is here

- `01-...` through `35-...`: one directory per chapter. Inside a chapter, `notes/` holds the main teaching page for each source row, `explanations/` takes one idea at a time, `comparisons/` puts two forms side by side, `worked-examples/` traces an example to its end, `problem-sets/` sets up the practice pair, and `solutions/` walks through each practice problem. `diagrams/` holds the diagram sources (`.mmd`) and their renders (`.png`, `.svg`). `src/main/java` holds the implementations, `src/test/java` the JUnit tests, and `native/` standalone copies of the classes that need no test framework.
- `patterns/`: one page per technique, with a template implementation and its diagram.
- `comparisons/`, `explanations/`, `problem-sets/`, `solutions/`, `worked-examples/`, `diagrams/`: pages that apply across chapters.
- `templates/`: the template sources the pattern pages quote.
- `PATTERN-RECOGNITION.md`: how to tell which technique a problem wants.

## Reading it

Start with a chapter README, which lists the rows in order with the techniques each one maps to. A row's note page is the main page; the pages beside it go deeper on one point. Pattern pages are the reference for a technique and are linked from the rows that use them.

Every page is plain Markdown. Diagrams are Mermaid sources next to their rendered images, so a diagram can be read as text or as a picture.

## Running the code

Java 17 and Maven:

```
mvn -q test
```

Or one chapter at a time:

```
mvn -q -pl 24-graphs test
```

Without Maven, compile a chapter and run the tests with the JUnit console:

```
javac -d out $(find 24-graphs/src/main/java -name '*.java')
javac -d out-test -cp "junit-platform-console-standalone.jar:out" $(find 24-graphs/src/test/java -name '*.java')
java -jar junit-platform-console-standalone.jar execute --class-path "out:out-test" --scan-class-path out-test
```

The `native/` directories hold the same classes as `src/main/java` without the test dependency, so a single class can be compiled and run on its own.

## What this is not

It is not an official resource for any judge, and it claims no online verdict for any problem. Practice problems are named and linked where they exist on LeetCode; the code here is written for study, not submitted as an accepted solution. Statements, examples and constraints of those problems belong to their owners.
