# ToonParser Library (for Token-Oriented Object Notation (TOON))

[![Maven Central](https://img.shields.io/maven-central/v/io.github.kparth01/toonparser.svg?label=Maven%20Central)](https://central.sonatype.com/artifact/io.github.kparth01/toonparser)

![JsonToToon.png](JsonToToon.png)

# Token-Oriented Object Notation (TOON)

TOON (often described as Token-Optimized Object Notation) is a lightweight, compact data-serialization format designed
as a more token-efficient alternative to JSON—especially useful for LLM prompts, configs, or low-bandwidth storage.

# ToonParser

This is a new Java-based library identified as `ToonParser` to convert the JSON into TOON by following the specifications:
https://toonformat.dev/guide/getting-started.html

# Why this library?

- It uses Java's built-in data-structures (`Map` & `Collections`) to convert a JSON to TOON.
- No external component dependencies needed to load this library into your code.
- Advantages:
    - Performance efficient.
    - Light-weight.
    - Uses Collection framework.
    - No transitive dependencies on JSON based libraries like (like Jackson & GSON).

# Installation

## Maven Central (recommended)

The library is published on [Maven Central](https://central.sonatype.com/artifact/io.github.kparth01/toonparser), so no extra repository is needed.

Maven: add the dependency to your `pom.xml`.

```xml
<dependency>
    <groupId>io.github.kparth01</groupId>
    <artifactId>toonparser</artifactId>
    <version>1.0</version>
</dependency>
```

Gradle:

```groovy
implementation 'io.github.kparth01:toonparser:1.0'
```

## JitPack (alternative)

The library is also available through [JitPack](https://jitpack.io/#kparth01/ToonParser).

Maven: add the JitPack repository and the dependency to your `pom.xml`.

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependency>
    <groupId>com.github.kparth01</groupId>
    <artifactId>ToonParser</artifactId>
    <version>release-1.0</version>
</dependency>
```

Gradle:

```groovy
repositories {
    mavenCentral()
    maven { url 'https://jitpack.io' }
}

dependencies {
    implementation 'com.github.kparth01:ToonParser:release-1.0'
}
```

Requires Java 17 or later.

# How to use the API:

- Below is the code sample code to invoke `ToonParser` library by passing a jsonObject to `toon.parse` method which 
return a list of toon String.

```java
import com.toonparser.api.Toon;

public class Main {
    public static void main(String[] args) {
        //jsonObject can be obtained from sources like file, POJO, Rest API, etc
        Toon toon = new Toon();
        List<?> toonObject = toon.parse(jsonObject);
    }
}
```

> [!TIP]
> The TOON format is stable, but also an idea in progress. Thus, this library will also evolve further &
> we invite open-source community to shape where it goes further by contributing to this repo or sharing feedback.

# Code Sample

- Converting a `single-line.json`
```json
[
  "EN",
  "TH",
  "HIN",
  "JPY"
]
```
to `single-line.toon`

```
[4]: EN,TH,HIN,JPY
```

- Converting a `flat.json`
```json
[
  {
    "id": 1,
    "name": "Alice",
    "age": 25,
    "city": "New York"
  },
  {
    "id": 2,
    "name": "Bob",
    "age": 30,
    "city": "Los Angeles"
  }
]
```
to `flat.toon`

```TOON
[2]{id,name,age,city}:
  1,Alice,25,New York
  2,Bob,30,Los Angeles
```

- Converting a `nested.json`

```json
[
  {
    "company": "TechCorp d1",
    "location": "San Francisco",
    "departments": [
      {
        "name": "Engineering d2",
        "employees": [
          { "name": "John d3", "role": "Developer" },
          { "name": "Jane", "role": "Tester" }
        ]
      }
    ]
  },
  {
    "company": "BizSolutions",
    "location": "Chicago",
    "departments": [
      {
        "name": "Marketing",
        "employees": [
          { "name": "Tom", "role": "Manager" },
          { "name": "Lucy", "role": "Executive" }
        ]
      }
    ]
  }
]
```
to `nested.toon`

```TOON
[2]:
  - company: TechCorp d1
    location: San Francisco
    departments[1]:
      - name: Engineering d2
        employees[2]{name,role}:
          John d3,Developer
          Jane,Tester
  - company: BizSolutions
    location: Chicago
    departments[1]:
      - name: Marketing
        employees[2]{name,role}:
          Tom,Manager
          Lucy,Executive
```

## License

[MIT](./LICENSE) License © 2025-PRESENT [Parth Kansara](https://github.com/kparth01)
