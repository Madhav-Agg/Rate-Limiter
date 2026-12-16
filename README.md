# Java Token Bucket Rate Limiter

A simple rate limiter implementation in Core Java using the **Token Bucket Algorithm**.

## Overview

The Token Bucket algorithm controls the number of requests a system can process within a given period.

It works using a bucket containing tokens:
- Each incoming request consumes one token.
- Tokens are automatically replenished over time.
- Requests are allowed when tokens are available.
- Requests are rejected when the bucket is empty.
- The bucket has a fixed maximum capacity.

## Current Features

- Token Bucket algorithm implementation.
- Configurable bucket capacity.
- Configurable token refill rate.
- Automatic token replenishment based on elapsed time.
- Request acceptance and rejection.

## Tech Stack

- Java
- Object-Oriented Programming
- Core Java

## How to Run

1. Clone the repository:

   `git clone https://github.com/Madhav-Agg/Rate-Limiter.git`

2. Open the project in IntelliJ IDEA or VS Code.

3. Run `Main.java`.

## Future Improvements

- Thread-safe implementation.
- Per-user rate limiting.
- Spring Boot REST API integration.
- Redis-based distributed rate limiting.
- Unit testing with JUnit.

## Author

Madhav Aggarwal

GitHub: https://github.com/Madhav-Agg
