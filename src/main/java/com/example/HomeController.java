package com.example;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

import java.util.List;
import java.util.stream.IntStream;

@Controller
public class HomeController {

    // Target threshold (20 MB)
    public static final int TWENTY_MB = 20 * 1024 * 1024;

    // Size of each element's main string payload (256 KB)
    private static final int PER_ELEMENT_STRING_BYTES = 256 * 1024;

    // Number of elements to exceed 20 MB (add a couple for JSON overhead)
    private static final int ELEMENTS =
            (TWENTY_MB / PER_ELEMENT_STRING_BYTES) + 2;

    @Get
    public List<SomeClass> index() {
        char[] chars = new char[PER_ELEMENT_STRING_BYTES];
        java.util.Arrays.fill(chars, 'a');
        String bigValue = new String(chars);

        return IntStream.rangeClosed(1, ELEMENTS)
                .mapToObj(i -> SomeClassBuilder.builder()
                        .someField(bigValue)
                        .someInteger(i)
                        .build())
                .toList();
    }
}
