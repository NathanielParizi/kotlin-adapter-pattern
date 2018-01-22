# Adapter in Kotlin

**Pattern type:** Structural (GoF).

Translate checkout charges in cents into the decimal dollars a legacy gateway accepts.

## Design tradeoff

One adapter owns currency conversion. Both sides must agree on units and currency.

## Big O complexity

For fixed-width amounts the conversion uses O(1) time and space.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc AdapterExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar AdapterExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
12.99
```
