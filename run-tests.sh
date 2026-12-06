
#!/bin/bash

set -e

cd "$(dirname "$0")"

JUNIT="lib/junit-platform-console-standalone-1.12.2.jar"

if [ ! -f "$JUNIT" ]; then
    echo "Downloading JUnit..."

    mkdir -p lib

    curl -fL -o "$JUNIT" \
    "https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.12.2/junit-platform-console-standalone-1.12.2.jar"
fi

echo "Cleaning previous build..."

rm -rf build/classes build/test-classes

mkdir -p build/classes build/test-classes

echo "Compiling Java source files..."

javac -d build/classes \
    $(find src/main/java -name "*.java")

echo "Compiling test files..."

javac -cp "build/classes:$JUNIT" \
    -d build/test-classes \
    $(find src/test/java -name "*.java")

echo "Running JUnit tests..."

java -jar "$JUNIT" execute \
    --class-path build/classes:build/test-classes \
    --scan-class-path \
    --fail-if-no-tests
