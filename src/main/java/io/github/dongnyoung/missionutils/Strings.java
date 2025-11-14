package io.github.dongnyoung.missionutils;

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
}
