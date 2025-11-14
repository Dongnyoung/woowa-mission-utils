package io.github.dongnyoung.missionutils;

import java.util.ArrayList;
import java.util.List;

public final class Strings {
    private Strings() {
        // 인스턴스 생성 방지
    }
    public static String valueOf(char c) {
        return String.valueOf(c);
    }

    public static String valueOf(int n) {
        return String.valueOf(n);
    }

    public static String valueOf(Object o) {
        return String.valueOf(o);
    }

    public static String trim(String s) {
        return s.trim();
    }

    public static int stringToInt(String input) { return Integer.parseInt(input); }

    public static String[] split(String s, String delimiter) {
        return s.split(delimiter);
    }

    public static String[] splitTrim(String s, String delimiter) {
        String[] parts = s.split(delimiter);
        for(int i=0; i<parts.length; i++) {
            parts[i] = parts[i].trim();
        }
        return parts;
    }

    public static List<Integer> splitToInts(String s, String delimiter) {
        if (s == null || s.isBlank()) {
            return List.of();
        }

        String[] parts = s.split(delimiter);

        List<Integer> result = new ArrayList<>(parts.length);
        for (String part : parts) {
            String trimmed = part.trim();
            if (!isNumeric(trimmed)) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + trimmed);
            }
            result.add(Integer.parseInt(trimmed));
        }

        return result;
    }


    public static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean hasText(String s) {
        return !isBlank(s);
    }

    public static boolean isNumeric(String s) {
        return s != null && s.matches("\\d+");
    }

}
