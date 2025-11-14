package io.github.dongnyoung.missionutils.test;

import io.github.dongnyoung.missionutils.Banners;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BannersTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private String getOutput() {
        return outContent.toString();
    }

    @Test
    void opening_배너_출력형식_확인() {
        Banners.opening("게임 시작").print();

        String nl = System.lineSeparator();
        String expected = nl +
                "=== 게임 시작 ===" + nl +
                nl;

        assertEquals(expected, getOutput());
    }

    @Test
    void info_그대로_한줄_출력() {
        Banners.info("안내 메시지입니다.").print();

        String nl = System.lineSeparator();
        String expected = "안내 메시지입니다." + nl;

        assertEquals(expected, getOutput());
    }

    @Test
    void result_배너_출력형식_확인() {
        Banners.result("결과").print();

        String nl = System.lineSeparator();
        String expected = nl +
                "--- 결과 ---" + nl +
                nl;

        assertEquals(expected, getOutput());
    }

    @Test
    void closing_배너_출력형식_확인() {
        Banners.closing("게임 종료").print();

        String nl = System.lineSeparator();
        String expected = nl +
                "### 게임 종료 ###" + nl +
                nl;

        assertEquals(expected, getOutput());
    }
}
