# Variables
APP_NAME=fefundinfo
PORT=8080
JSON_FILE=products.json
ENDPOINT=http://localhost:$(PORT)/api/v1/products/process

.PHONY: all help build test run lint format clean send-data

help: ## Show this help message
	@grep -E '^[a-zA-Z_-]+:.*?## .*$$' $(MAKEFILE_LIST) | sort | awk 'BEGIN {FS = ":.*?## "}; {printf "\033[36m%-20s\033[0m %s\n", $$1, $$2}'

all: lint test build ## Run lint, tests, and build the jar

clean: ## Clean the build directory
	./gradlew clean

lint: ## Check Kotlin code style with ktlint
	./gradlew ktlintCheck

format: ## Automatically fix Kotlin code style with ktlint
	./gradlew ktlintFormat

test: ## Run all unit tests
	./gradlew test

build: ## Build the executable jar file
	./gradlew bootJar

run: ## Run the application on port 8080
	SERVER_PORT=$(PORT) ./gradlew bootRun

send-data: ## Send products.json to the running application using curl
	@if [ -f $(JSON_FILE) ]; then \
		curl -X POST $(ENDPOINT) \
		-H "Content-Type: application/json" \
		-d @$(JSON_FILE) | jq .; \
	else \
		echo "Error: $(JSON_FILE) not found."; \
	fi