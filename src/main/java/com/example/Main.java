package com.example;


import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        CustomHashMap<String, Integer> customHashMap = new CustomHashMap<>();

        customHashMap.put(null, 10);
        customHashMap.put(null, 20);

        customHashMap.put("user", 10);

        customHashMap.get(null);
    }

}