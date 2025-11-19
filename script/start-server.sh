#!/bin/bash

set -e

echo "🚀 Starting Certificate Server..."
echo "=================================="

# Check if certificates exist
if [ ! -f "src/main/resources/certificates/server.p12" ]; then
    echo "❌ Server certificates not found. Generating certificates..."
    chmod +x scripts/generate-server-certs.sh
    ./scripts/generate-server-certs.sh
fi

echo "✅ Certificates verified"
echo "🔐 Starting server on https://localhost:8443/api"
echo "📊 Management: https://localhost:8443/api/management/health"
echo "🌐 Public API: https://localhost:8443/api/v1/public/health"
echo ""
echo "Press Ctrl+C to stop the server"

mvn spring-boot:run