#!/bin/bash
# Build script for Render deployment

echo "Building JobHunter API..."
cd jobhunter-api
mvn clean package -DskipTests
echo "Build complete!"
