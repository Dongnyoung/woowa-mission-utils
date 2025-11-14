package io.github.dongnyoung.missionutils;

import java.util.List;

public class Inputs {

    //공백, 빈문자열 허용x
    public static String readRequired(String prompt) {
        Console.print(prompt);
        String line = Console.readLine();

        if(!Strings.hasText(line)) {
            throw new IllegalArgumentException("값을 입력해야 합니다.");
        }
        return line.trim();
    }

    //양수, 정수만 허용
    public static int readPositiveInt(String prompt) {
        Console.print(prompt);
        String line = Console.readLine();

        if (!Strings.isNumeric(line)) {
            throw new IllegalArgumentException("숫자를 입력해야 합니다: " + line);
        }
        int value = Integer.parseInt(line);
        if (value <= 0) {
            throw new IllegalArgumentException("0 이하의 숫자는 입력할 수 없습니다: " + value);
        }
        return value;
    }

    //"1,2,3"을 [1,2,3] 같이 정수리스트로 변환
    public static List<Integer> readIntList(String prompt, String delimiter) {
        Console.print(prompt);
        String line = Console.readLine();
        return Strings.splitToInts(line, delimiter);
    }

}
