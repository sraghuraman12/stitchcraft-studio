#!/bin/bash
# Initialize StitchCraft Studio Database

echo "Initializing StitchCraft Studio Database..."

# Create database directory if it doesn't exist
mkdir -p database

# Remove existing database if present
if [ -f "database/stitchcraft.db" ]; then
    echo "Removing existing database..."
    rm database/stitchcraft.db
fi

# Create new database and load schema
echo "Creating database schema..."
sqlite3 database/stitchcraft.db < database/schema.sql

# Load seed data
echo "Loading seed data..."
sqlite3 database/stitchcraft.db < database/seed_data.sql

echo "Database initialization complete!"
echo "Database location: database/stitchcraft.db"
