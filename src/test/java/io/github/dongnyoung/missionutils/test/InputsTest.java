package io.github.dongnyoung.missionutils.test;

import io.github.dongnyoung.missionutils.Console;
import io.github.dongnyoung.missionutils.Inputs;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InputsTest {

    private void setConsoleInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        Console.close(); // Scanner 재생성 유도
    }

    @AfterEach
    void tearDown() {
        Console.close();
    }

    @Test
    void readRequired_정상() {
        setConsoleInput("hello\n");

        String result = Inputs.readRequired("입력: ");

        assertEquals("hello", result);
    }

    @Test
    void readRequired_빈값_예외() {
        setConsoleInput("   \n");

        assertThrows(IllegalArgumentException.class,
                () -> Inputs.readRequired("입력: "));
    }

    @Test
    void readPositiveInt_정상() {
        setConsoleInput("5\n");

        int result = Inputs.readPositiveInt("숫자: ");

        assertEquals(5, result);
    }

    @Test
    void readPositiveInt_음수_예외() {
        setConsoleInput("-3\n");

        assertThrows(IllegalArgumentException.class,
                () -> Inputs.readPositiveInt("숫자: "));
    }

    @Test
    void readIntList_정상() {
        setConsoleInput("1, 2,3\n");

        List<Integer> result = Inputs.readIntList("리스트: ", ",");

        assertEquals(List.of(1, 2, 3), result);
    }
}