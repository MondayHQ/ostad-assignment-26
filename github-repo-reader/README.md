# GitHub Repo Reader API

This is a Spring Boot application that interacts with the GitHub API to read repository content, specifically indices, blog posts (README files), and contributors. It uses Spring Cloud OpenFeign for declarative REST client calls.

## Technologies Used

- **Java 21**
- **Spring Boot 3.5.13**
- **Spring Cloud OpenFeign**
- **Lombok**
- **Maven**
- **OkHttp (Feign client implementation)**

## Features

- **Read Contributors**: Fetch a list of contributors from a GitHub repository.
- **Read Indices**: Explore repository structure and identify topics and sub-topics based on predefined paths.
- **Read Blog Content**: Fetch and decode `README.md` content from specific topic/sub-topic directories in the repository.

## API Endpoints

### 1. Read Contributions
Fetches a list of contributors for the configured repository.

- **URL**: `/api/v1/read_contributions`
- **Method**: `GET`
- **Success Response**:
  - **Code**: 200 OK
  - **Content**: A JSON list of contributor objects (as returned by GitHub API).

### 2. Read Indices
Scans the repository for specific Java-related topics and their sub-topics.

- **URL**: `/api/v1/read_indices`
- **Method**: `GET`
- **Success Response**:
  - **Code**: 200 OK
  - **Content**: A JSON list of topics, each containing sub-topics and a count.
  ```json
  [
    {
      "topicName": "datatype",
      "subTopicCount": 5,
      "subTopics": [
        { "subTopicName": "primitive-types" },
        ...
      ]
    },
    ...
  ]
  ```

### 3. Read Blog
Fetches the content of a `README.md` file for a specific topic and sub-topic.

- **URL**: `/api/v1/read_blog`
- **Method**: `GET`
- **URL Parameters**:
  - `topicName=[string]` (required)
  - `subTopicName=[string]` (required)
- **Success Response**:
  - **Code**: 200 OK
  - **Content**: The decoded UTF-8 string content of the `README.md` file.

## Configuration

The application requires a GitHub Personal Access Token to interact with the GitHub API. This should be configured in `src/main/resources/application.yaml`:

```yaml
github:
  api:
    token: YOUR_GITHUB_PERSONAL_ACCESS_TOKEN
```

*Note: For security, never commit your actual token to a public repository. Use environment variables or a secrets manager in production.*

## Getting Started

### Prerequisites
- JDK 21
- Maven

### Running the Application

1. Clone the repository.
2. Update the `application.yaml` with your GitHub token.
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The API will be available at `http://localhost:8080`.

## Project Structure

- `com.zubayer.githubreporeader.controller`: REST Controllers.
- `com.zubayer.githubreporeader.service`: Business logic for parsing GitHub repository structure.
- `com.zubayer.githubreporeader.feignclient`: Feign clients for GitHub API communication.
- `com.zubayer.githubreporeader.dto`: Data Transfer Objects for API responses.
