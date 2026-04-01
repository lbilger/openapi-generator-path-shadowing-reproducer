# openapi-generator common path prefix bug reproducer

Minimal Quarkus application demonstrating that openapi-generator 7.21.0 breaks
JAX-RS routing when routes from different API tags share a path prefix.

## Prerequisites

- Java 21
- Maven 3.9+

## How to run

Tests pass with 7.20.0:

```sh
mvn clean test -Pv7.20.0
```

Tests fail with 7.21.0:

```sh
mvn clean test -Pv7.21.0
```

## What happens

The spec defines four routes across two tags:

| Tag       | Route           |
|-----------|-----------------|
| `tag-one` | `/foo/bar/one`  |
| `tag-one` | `/foo/bar/two`  |
| `tag-two` | `/foo/bar/three`|
| `tag-two` | `/baz/bar/four` |

With **7.20.0**, both generated interfaces get `@Path("/")` and all method paths
are absolute. Routing works correctly.

With **7.21.0**, `TagOneApi` gets `@Path("/foo/bar")` at the class level.
This causes the JAX-RS runtime (Quarkus RESTEasy) to route `GET /foo/bar/three`
to `TagOneApi`, which has no matching method — resulting in a 404.
