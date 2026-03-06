package com.benchmark.docgen;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringParsers {

    public static String eqOp(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        int[] counts = new int[256];
        for (char c : s.toCharArray()) {
            counts[c]++;
            if (counts[c] == 1) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static Map<String, String> pxConfig(String block) {
        Map<String, String> m = new HashMap<>();
        Pattern p = Pattern.compile("^\\s*([a-zA-Z0-9_.-]+)\\s*=\\s*(.*?)\\s*$", Pattern.MULTILINE);
        Matcher mt = p.matcher(block);
        while (mt.find()) {
            m.put(mt.group(1), mt.group(2));
        }
        return m;
    }
}
