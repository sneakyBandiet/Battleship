#!/bin/bash
# Battleship Project - Build and Test Script

echo "================================"
echo "Battleship Project Builder"
echo "================================"
echo ""

# Compile Backend
echo "[1/4] Compiling Backend classes..."
javac -d . Backend/*.java
if [ $? -ne 0 ]; then
    echo "❌ Backend compilation failed"
    exit 1
fi
echo "✅ Backend compiled"

# Compile Frontend
echo "[2/4] Compiling Frontend classes..."
javac -d . Frontend/*.java
if [ $? -ne 0 ]; then
    echo "❌ Frontend compilation failed"
    exit 1
fi
echo "✅ Frontend compiled"

# Compile Tests
echo "[3/4] Compiling test classes..."
if [ ! -f "junit-platform-console-standalone-1.10.1.jar" ]; then
    echo "Downloading JUnit..."
    wget -q https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar
fi
javac -cp .:junit-platform-console-standalone-1.10.1.jar -d . test/*.java
if [ $? -ne 0 ]; then
    echo "❌ Test compilation failed"
    exit 1
fi
echo "✅ Tests compiled"

# Run Tests
echo "[4/4] Running unit tests..."
java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --scan-class-path 2>&1 | grep -E "(tests? (found|successful|failed)|containers (found|successful|failed))"
if [ ${PIPESTATUS[0]} -ne 0 ]; then
    echo "❌ Tests failed"
    exit 1
fi
echo "✅ All tests passed"

echo ""
echo "================================"
echo "✅ Build Complete!"
echo "================================"
echo ""
echo "To run the game:"
echo "  java Frontend.UI"
echo ""
echo "To run tests:"
echo "  java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --scan-class-path"
echo ""
