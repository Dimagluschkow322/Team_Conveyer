package com.example.conveyer_.core;

import java.util.*;
import java.util.stream.Collectors;

public class DataProcessor
{
    public static List<Integer> processVariant5(List<Integer> p, int m) {
        List<Integer> w = new ArrayList<>();
        if (p == null || p.isEmpty()) {
            return w;
        }

        Map<Integer, Integer> e = new HashMap<>();
        for (Integer t : p) {
            if (t != null) {
                e.put(t, e.getOrDefault(t, 0) + 1);
            }
        }

        for (Map.Entry<Integer, Integer> y : e.entrySet()) {
            if (y.getValue() >= m) {
                w.add(y.getKey());
            }
        }

        return w;
    }
    public static String ProcessPipelineVariant5(String[] data, int m)
    {
        List<Integer> intData = ToIntList(data);
        List<Integer> results = processVariant5(intData, m);
        String resultString;
        if (!results.isEmpty())
            resultString = ToStr(results);
        else
            resultString = "{}";
        return resultString;
    }
    public static Integer ProcessVariant23(List<Integer> data)
    {
        if (data == null || data.size() == 0) {
            return null;
        }
        int candidate = data.get(0);
        int count = 0;
        for (int value : data)
        {
            if (count == 0) {
                candidate = value;
                count = 1;
            } else if (value == candidate) {
                count++;
            } else {
                count--;
            }
        }
        int occurrences = 0;
        for (int value : data)
        {
            if (value == candidate) occurrences++;
        }

        if (occurrences > data.size() / 2)
        {
            return candidate;
        }
        return null;
    }

    public static String ProcessPipelineVariant23(String[] data)
    {
        List<Integer> intData = ToIntList(data);
        Integer result = ProcessVariant23(intData);
        String resultString = String.valueOf(result);
        if (result == null)
        {
            return "Элемент не найден";
        }
        return resultString;
    }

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
