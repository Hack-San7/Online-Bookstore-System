import createClient from "openapi-fetch";
import type { paths } from "../dist/schema";

const client = createClient<
  paths,
  `application/${string}+json` | "application/json"
>({ baseUrl: "http://localhost:8080" });
export default client;
