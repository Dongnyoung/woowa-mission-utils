package io.github.dongnyoung.missionutils.test;

import io.github.dongnyoung.missionutils.DateTimes;
import io.github.dongnyoung.missionutils.Randoms;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;

import static io.github.dongnyoung.missionutils.test.Assertions.assertNowTest;
import static io.github.dongnyoung.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static io.github.dongnyoung.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static io.github.dongnyoung.missionutils.test.Assertions.assertShuffleTest;
import static org.assertj.core.api.Assertions.assertThat;

class AssertionsTest {
    @Test
    void pickNumberInRange() {
        assertRandomNumberInRangeTest(
            () -> {
                assertThat(Randoms.pickNumberInRange(0, 9)).isEqualTo(3);
                assertThat(Randoms.pickNumberInRange(0, 9)).isEqualTo(4);
                assertThat(Randoms.pickNumberInRange(0, 9)).isEqualTo(5);
                assertThat(Randoms.pickNumberInRange(0, 9)).isEqualTo(5);
                assertThat(Randoms.pickNumberInRange(0, 9)).isEqualTo(5);
            },
            3, 4, 5
        );
    }

    @Test
    void pickUniqueNumbersInRange() {
        assertRandomUniqueNumbersInRangeTest(
            () -> {
                assertThat(Randoms.pickUniqueNumbersInRange(1, 45, 6)).containsExactly(2, 4, 15, 23, 29, 38);
                assertThat(Randoms.pickUniqueNumbersInRange(1, 45, 6)).containsExactly(2, 13, 20, 30, 31, 41);
            },
            Arrays.asList(2, 4, 15, 23, 29, 38),
            Arrays.asList(2, 13, 20, 30, 31, 41)
        );
    }

    @Test
    void shuffle() {
        assertShuffleTest(
            () -> assertThat(Randoms.shuffle(Arrays.asList("a", "b", "c"))).containsExactly("b", "a", "c"),
            Arrays.asList("b", "a", "c")
        );
    }

    @Test
    void now() {
        assertNowTest(
            () -> assertThat(DateTimes.now()).isEqualTo(LocalDateTime.of(2024, 10, 14, 0, 0)),
            LocalDateTime.of(2024, 10, 14, 0, 0)
        );
    }
}
