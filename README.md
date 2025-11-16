# mission-utils

# woowa-mission-utils

[![Release](https://jitpack.io/v/com.github.dongnyoung/woowa-mission-utils.svg)](https://jitpack.io/#com.github.dongnyoung/woowa-mission-utils)

우아한테크코스 미션 전반에서 반복되는 공통 유틸리티(Console, Randoms, DateTimes)를  
**재사용 가능하고 확장 가능한 형태로 정리한 라이브러리입니다.**

기존 기능은 그대로 유지하며,  
입력 검증 / 랜덤 제어 / 시간 제어 등을 보다 쉽게 사용할 수 있도록  
`io.github.dongnyoung.missionutils` 패키지에 **확장 기능**을 제공합니다.

---

## Install

### Gradle (Kotlin DSL)

```kotlin
repositories {
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("io.github.dongnyoung:woowa-mission-utils:0.1.0-SNAPSHOT")
}
```

## Features (아직 원본과 동일)

### Console

#### `readLine()`

줄 바꿈 문자를 제외하고 현재 줄의 나머지 부분을 반환한다.

```java
Console.readLine();
```

### Randoms

#### `pickNumberInList(List)`

목록에 있는 숫자 중 하나를 반환한다.

```java
Randoms.pickNumberInList(Arrays.asList(1, 3, 10)); // 1
Randoms.pickNumberInList(Arrays.asList(1, 3, 10)); // 10
Randoms.pickNumberInList(Arrays.asList(1, 3, 10)); // 3
```

#### `pickNumberInRange(int, int)`

숫자 범위를 지정하면 시작 또는 끝 숫자를 포함하여 범위의 숫자를 반환한다.

```java
Randoms.pickNumberInRange(1, 10); // 1
Randoms.pickNumberInRange(1, 10); // 10
Randoms.pickNumberInRange(1, 10); // 4
Randoms.pickNumberInRange(1, 10); // 5
```

#### `pickUniqueNumbersInRange(int, int, int)`

숫자 범위 내에서 지정된 개수만큼 겹치지 않는 숫자를 반환한다.

```java
Randoms.pickUniqueNumbersInRange(1, 10, 2); // [1, 2]
Randoms.pickUniqueNumbersInRange(1, 10, 5); // [1, 10, 7, 8, 5]
```

#### `shuffle(List)`

무작위로 섞인 새 목록을 반환한다.

```java
Randoms.shuffle(Arrays.asList(1, 2, 3, 4, 5)); // [2, 4, 1, 3, 5]
```

> This project extends woowacourse-projects/mission-utils (MIT).  
> See NOTICE for details on modifications.
