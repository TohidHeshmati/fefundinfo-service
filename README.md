# Fefundinfo Service

This is a RESTful web service that processes product data. It's built with Kotlin and Spring Boot.

## Decisions:
- **Layered Architecture:** Used separate packages for Controllers, Services, and DTOs to ensure a clean separation of concerns and better extensibility.
- clear naming close to domain terms
- complete test to make sure everything running as expected
- I have used `camelCase` for consistency with the input data 

## Swagger doc:
`http://localhost:8080/swagger-ui`

## About the Project

The goal is to create a REST service that can receive a list of financial products, process them, and return a sorted and filtered list.

The service exposes an endpoint that accepts a JSON file containing an array of financial products. It then transforms the data into objects, sorts them by `sideYieldPa` in descending order, and returns a JSON response with the following information for each product:

*   Issuer Name
*   Product ID
*   Underlying Stock Name
*   Yield

## Getting Started

To get a local copy up and running, follow these simple steps.

### Prerequisites

You will need the following software installed on your machine:

*   Java Development Kit (JDK) 21 or later
*   (Optional)Gradle 8.x
*   (Optional) `jq` for pretty-printing JSON in the terminal

### Running the Application

You can run the application using the following command from the `Makefile`:

```sh
make run
```

This will start the application on `http://localhost:8080`.

### Running the Tests

To run the unit tests for the application, use this command:

```sh
make test
```

### API Endpoint

The main endpoint for this service is:

`POST /api/v1/products/process`

You can send the `products.json` file to this endpoint to be processed. The `Makefile` provides a convenient command for this:

```sh
make send-data
```

This command will `POST` the contents of `products.json` to the running application and print the formatted JSON response.

## Makefile Commands

The `Makefile` in this project provides several useful commands:

*   `make help`: Shows a list of all available commands and their descriptions.
*   `make all`: Runs the linter, tests, and builds the application jar.
*   `make clean`: Cleans the build directory.
*   `make lint`: Checks the Kotlin code style with `ktlint`.
*   `make format`: Automatically fixes Kotlin code style issues with `ktlint`.
*   `make test`: Runs all unit tests.
*   `make build`: Builds the executable jar file.
*   `make run`: Runs the application.
*   `make send-data`: Sends the `products.json` data to the running application.

## Built With

*   [Kotlin](https://kotlinlang.org/)
*   [Spring Boot](https://spring.io/projects/spring-boot)
*   [Gradle](https://gradle.org/)
*   [ktlint](https://ktlint.github.io/)
