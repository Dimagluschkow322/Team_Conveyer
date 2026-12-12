package com.example.conveyer_.core;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TypeParser {
    public static List<Integer> ToIntList(String[] data)
    {
        List<Integer> numbers = Arrays.stream(data)
                .flatMap(s -> Arrays.stream(s.split("\\s+")))
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.toUnmodifiableList());
        return numbers;
    }
    public static String ToStr(List<Integer> data)
    {
        String str = String.join(", ", data.stream().map(String::valueOf).collect(Collectors.toList()));
        str = "{ "+str+" }";
        return str;
    }
}
