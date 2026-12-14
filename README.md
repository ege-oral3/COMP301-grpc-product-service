
# COMP301 – gRPC Product Service

## Student Information

- Name: Ege Oral
- Student Number: 20232905066
- Course: COMP301 – Software Architectures
- Assignment: gRPC Product Service Laboratory

## Project Description

This project implements a gRPC-based Product Service
using Java, Maven and Protocol Buffers.

The application consists of a server and a client.
The server manages seven products in an in-memory
repository across four different categories.

## Technologies

- Java 21 (required baseline)
- Maven 3.9.x
- gRPC Java 1.86.0
- Protocol Buffers 3.25.9
- IntelliJ IDEA

## Features

- Product lookup by ID
- Listing available products
- Server-side streaming
- NOT_FOUND error handling
- Two-second client deadline
- DEADLINE_EXCEEDED error handling
- Protobuf serialization and deserialization
- Schema evolution with the rating field
- Graceful channel shutdown

## Build Instructions

Run the following command in the project root:

```bash
mvn clean compile
```

Alternatively, use IntelliJ IDEA:

Maven > Lifecycle > clean > compile

## Run the Server

```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```

## Run the Client

Open a separate terminal while the server is running:

```bash
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

Alternatively, run the main methods of ProductServer
and ProductClient directly from IntelliJ IDEA.

## Connection Information

- Host: localhost
- Port: 9090

## Test Results

| Test | Result |
|---|---|
| GetProduct | Passed |
| GetAvailableProducts | Passed |
| NOT_FOUND | Passed |
| DEADLINE_EXCEEDED | Passed |
| Server Streaming | Passed |
| Serialization | Passed |
| Deserialization | Passed |
| Rating Field | Passed |

## Deadline Test

The client uses a two-second deadline.

A controlled three-second server delay was used
to verify deadline expiration.

Observed output:

```text
Deadline status: DEADLINE_EXCEEDED
```

The artificial delay is disabled by default.

To enable it again, add the following VM option
to the ProductServer run configuration:

```text
-Ddeadline.test=true
```

## Serialization Test

ProductRequest was created with productId = 150.

Observed output:

```text
Hex: 08 96 01
Decoded ID: 150
```

## Schema Evolution

The rating field was added to the Product message
using the float type and field number 7.

Existing field numbers were preserved.

## Product Categories

- Electronics
- Books
- Home
- Accessories

The repository contains seven products:
five available and two unavailable.

## Implementation Status

All required functional tests passed.

Local runtime testing was performed using JDK 26.
Verification with the required JDK 21 is pending.

## References

- https://github.com/grpc/grpc-java
- https://grpc.io/docs/languages/java/generated-code/
- https://protobuf.dev/programming-guides/proto3/
