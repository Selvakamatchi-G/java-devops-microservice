# Java DevOps Microservice (Spring Boot)

A lightweight microservice showcasing DevOps-ready engineering:
- REST API endpoints: /health, /version, /echo, /metrics
- Request logging (filter)
- Cryptography : SHA-256 hashing endpoint (/hash)
- HTTPS/TLS enabled using a local PKCS12 keystore (self-signed cert)
- Automated tests (JUnit 5) + GitHub Actions CI

## Run locally (HTTPS)
Generate keystore (one-time):
keytool -genkeypair -alias localtls -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore src/main/resources/keystore.p12 -validity 3650 -storepass changeit -dname "CN=localhost, OU=Dev, O=Local, L=London, S=London, C=GB"

Start:
set KEYSTORE_PASSWORD=changeit
mvn spring-boot:run

Test:
curl -k https://localhost:8443/health
curl -k https://localhost:8443/version
curl -k "https://localhost:8443/echo?msg=hello"
curl -k https://localhost:8443/metrics
curl -k -X POST https://localhost:8443/hash -H "Content-Type: text/plain" -d "abc"

## Tests
mvn clean test

Note: SSL is disabled in tests to avoid PKIX issues with self-signed certificates.

## CI
GitHub Actions runs mvn clean test on each push/pull request.

## Docker
docker build -t java-devops-microservice .
docker run -p 8443:8443 -e KEYSTORE_PASSWORD=changeit java-devops-microservice
