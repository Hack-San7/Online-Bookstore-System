# CSCI 4050E Group Project

This is the group project repository for Team 1 in CSCI 4050e.

## Environment

We assume you have the following installed:

- Git
- Java v17 or later
- Node v18.17 or later
- PNPM v10 or later
- MySQL

This monorepo includes two apps, the frontend and backend, and one package, a client for connecting the two.

In your school email, you will find a unique link to download your environment variables. Save this file as `.env` in the root directory of your project. This file is included by default in `.gitignore`; please do not commit your environment variables.

To install necessary dependencies:

```sh
pnpm i
```

## Backend/Database Development

The backend is implemented using Spring Boot framework to handle network requests, with Spring Data and JPA handling the connection with the MySQL database.

The credentials and connection configuration are in your `.env` file. Each collaborator has connects to the same MySQL instance, but has their own database and user. Each user only has access to make changes to one database.

Below are a list of commands executable from `csci-4050e/apps/backend` for use during backend/database development.

### `pnpm bootRun`

This command starts the Spring Boot development server. It first loads the environment variables stored in `.env` then runs the `bootRun` gradle task.

For convenience, the Spring Boot devtools plugin is included in the Gradle configuration. This allows for hot reloading in the Spring Boot server. However, for hot reloading to occur, you must rebuild your classpath.

### `pnpm build`

This command creates a development build of the backend and generates the OpenAPI JSON document for the current.

Under the hood, it first loads the environment variables stored in `.env` then runs the `generateOpenApiDocs` gradle task; this task starts the SpringBoot server, makes a request to the OpenAPI endpoint on the backend, and saves the response in the build output directory.

### `pnpm dev`

This command runs `pnpm bootRun` while also watching the `src/` directory, running `pnpm build` when changes are detected. This effectively removes the need to manually rebuild the classpath to trigger hot reloading.

### `pnpm load-dummy-data`

This command dumps the current state (both schema and data) of your MySQL database into `database.sql`.

>[!WARN]
> This command only works if you have cURL installed.

### `pnpm mysql`

This command is a shortcut for opening the mysql shell in the current shell; it connects to the MySQL database using the configuration in `.env`.

>[!WARN]
> This command only works on POSIX systems.

## Fullstack/Frontend Development

The frontend is implemented using Next.js. Since the frontend content is dynamically generated using data provided by the backend, you must run both the frontend and backend at the same time.

To install dependencies:

```sh
pnpm i
```

> [!NOTE]
> Next.js allows for us to make network requests from both the server and the client (browser). We should be making requests to the backend from the Next.js server (i.e., a closed layered architecture), not from the browser, as this will provide additional security to the backend and allow us to take greater advantage of Next.js's server-side rendering features.

Below is a list of commands executable from the root of the project (`csci-4050e/`) for use during frontend development.

### `pnpm build`

This command builds a copy of the Next.js project for use in production. It will also trigger `pnpm build` in `csci-4050e/apps/backend`, as it depends on the OpenAPI JSON created from building the backend.

### `pnpm dev`

This command starts the Next.js development server, Spring Book development server, and backend source file watcher in parallel.

### `pnpm lint`

This command lints all frontend code using ESLint.

### `pnpm format`

This command formats all frontend code Prettier.
