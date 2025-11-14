package io.github.dongnyoung.missionutils.test;

import io.github.dongnyoung.missionutils.Strings;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class StringsTest {

    @Test
    void valueOf_char(){
        String result = Strings.valueOf('A');
        assertThat(result).isEqualTo("A");
    }

    @Test
    void splitTrim(){
        String[] splitTrimStr = Strings.splitTrim("a,b,c",",");
        assertThat(splitTrimStr[0]).isEqualTo("a");
        assertThat(splitTrimStr[1]).isEqualTo("b");
        assertThat(splitTrimStr[2]).isEqualTo("c");
    }
}
