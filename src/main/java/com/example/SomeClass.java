package com.example;

import io.micronaut.serde.annotation.Serdeable;
import io.micronaut.sourcegen.annotations.Builder;

@Builder
@Serdeable
public record SomeClass(String someField, Integer someInteger) {
}
