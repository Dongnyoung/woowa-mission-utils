package io.github.dongnyoung.missionutils;

public final class Banners {

    private Banners() {
    }

    public static Banner opening(String text) {
        return () -> {
            Console.println();
            Console.println("=== " + text + " ===");
            Console.println();
        };
    }

    public static Banner info(String text) {
        return () -> {
            Console.println(text);
        };
    }

    public static Banner result(String text) {
        return () -> {
            Console.println();
            Console.println("--- " + text + " ---");
            Console.println();
        };
    }

    public static Banner closing(String text) {
        return () -> {
            Console.println();
            Console.println("### " + text + " ###");
            Console.println();
        };
    }
}
