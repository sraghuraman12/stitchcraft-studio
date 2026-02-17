#!/bin/bash
# StitchCraft Studio - Build Verification Script

echo "=================================="
echo "StitchCraft Studio - Build Verification"
echo "=================================="
echo ""

# Check Java version
echo "1. Checking Java version..."
java -version 2>&1 | head -1
echo ""

# Check Maven version
echo "2. Checking Maven version..."
mvn -version | head -1
echo ""

# Check database
echo "3. Checking database..."
if [ -f "database/stitchcraft.db" ]; then
    echo "✓ Database file exists"
    DB_SIZE=$(ls -lh database/stitchcraft.db | awk '{print $5}')
    echo "  Size: $DB_SIZE"

    # Check table count
    TABLE_COUNT=$(sqlite3 database/stitchcraft.db "SELECT COUNT(*) FROM sqlite_master WHERE type='table';")
    echo "  Tables: $TABLE_COUNT"

    # Check record counts
    FABRIC_COUNT=$(sqlite3 database/stitchcraft.db "SELECT COUNT(*) FROM fabrics;")
    ORDER_COUNT=$(sqlite3 database/stitchcraft.db "SELECT COUNT(*) FROM orders;")
    DESIGN_COUNT=$(sqlite3 database/stitchcraft.db "SELECT COUNT(*) FROM designs;")
    echo "  Sample data: $FABRIC_COUNT fabrics, $ORDER_COUNT orders, $DESIGN_COUNT designs"
else
    echo "✗ Database file not found!"
    echo "  Run: ./database/init_database.sh"
fi
echo ""

# Check source files
echo "4. Checking source files..."
JAVA_FILES=$(find src/main/java -name "*.java" | wc -l)
echo "  Java source files: $JAVA_FILES"

HTML_FILES=$(find src/main/resources/templates -name "*.html" | wc -l)
echo "  HTML templates: $HTML_FILES"

JS_FILES=$(find src/main/resources/static/js -name "*.js" 2>/dev/null | wc -l)
echo "  JavaScript files: $JS_FILES"

CSS_FILES=$(find src/main/resources/static/css -name "*.css" 2>/dev/null | wc -l)
echo "  CSS files: $CSS_FILES"
echo ""

# Try to compile
echo "5. Compiling project..."
mvn clean compile -q > /dev/null 2>&1
if [ $? -eq 0 ]; then
    echo "✓ Project compiles successfully"
else
    echo "✗ Compilation failed"
    echo "  Run: mvn clean compile"
fi
echo ""

# Check documentation
echo "6. Checking documentation..."
DOC_FILES=$(find docs -name "*.md" 2>/dev/null | wc -l)
echo "  Documentation files: $DOC_FILES"
if [ -f "README.md" ]; then
    echo "  ✓ README.md exists"
fi
echo ""

echo "=================================="
echo "Verification complete!"
echo ""
echo "To run the application:"
echo "  mvn spring-boot:run"
echo ""
echo "Then visit: http://localhost:8080"
echo "  Username: admin"
echo "  Password: admin123"
echo "=================================="
