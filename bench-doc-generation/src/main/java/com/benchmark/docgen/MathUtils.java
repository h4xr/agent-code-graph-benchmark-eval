package com.benchmark.docgen;

import java.util.ArrayList;
import java.util.List;

public class MathUtils {

    public static boolean kx1(int m) {
        if (m <= 1)
            return false;
        if (m <= 3)
            return true;
        if (m % 2 == 0 || m % 3 == 0)
            return false;
        for (int i = 5; i * i <= m; i = i + 6) {
            if (m % i == 0 || m % (i + 2) == 0)
                return false;
        }
        return true;
    }

    public static List<Integer> fy2(int n) {
        List<Integer> res = new ArrayList<>();
        while (n % 2 == 0) {
            res.add(2);
            n /= 2;
        }
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {
                res.add(i);
                n /= i;
            }
        }
        if (n > 2) {
            res.add(n);
        }
        return res;
    }
}
