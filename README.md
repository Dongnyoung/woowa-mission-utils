# mission-utils

# woowa-mission-utils

[![Release](https://jitpack.io/v/com.github.dongnyoung/woowa-mission-utils.svg)](https://jitpack.io/#com.github.dongnyoung/woowa-mission-utils)

우아한테크코스 미션 전반에서 반복적으로 사용되는 공통 유틸리티(Console, Randoms)에 더해,
Banners, Strings, Inputs와 같은 실전 편의 기능을 추가하여
**재사용 가능하고 확장 가능한 형태로 정리한 유틸리티 라이브러리** 입니다.

> This project extends woowacourse-projects/mission-utils (MIT).  
> See NOTICE for details on modifications.

기존 기능은 그대로 유지하며,  
입력 검증 / 문자열 처리 / 배너 출력 등 실전 미션에서 자주 필요한 로직을  
`io.github.dongnyoung.missionutils` 패키지에 **확장 기능**으로 제공합니다.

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

## Features

## 1. Console

콘솔 입출력을 단순하고 안전하게 도와주는 유틸리티입니다.

### 기존 기능
```java
String value = Console.readLine();
```

### 추가한 기능
```java
Console.print("Hello");    // 개행 없이 출력
Console.println("World");  // 개행 포함 출력
```
---

## 2. Inputs

입력과 동시에 유효성 검사까지 처리하는 입력 유틸입니다.

```java
String name = Inputs.readRequired("이름 입력: "); //"이름 입력: "  문구 출력과 동시에 입력을 받을 수 있습니다.
java

int n = Inputs.readPositiveInt("자연수 입력: "); //0 이하 입력 시 IllegalArgumentException 발생합니다.

List<Integer> nums = Inputs.readIntList("숫자 입력(,로 구분): ", ","); //정수 리스트로 변환합니다.
```

---

## 3. Randoms(그대로 유지)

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

---

## 4. Strings
문자열 변환, 분리, 검증까지 전부 지원하는 문자열 유틸입니다.

### 기본 변환
```java
Strings.valueOf('A');   // "A"
Strings.valueOf(10);    // "10"
Strings.valueOf(obj);   // obj.toString()
```

### 공백제거
```java
Strings.trim("  hi  ");   // "hi"
```

### split계열

```java
Strings.split("a,b,c", ",");  
// ["a", "b", "c"]

Strings.splitTrim("a, b ,c", ",");  
// ["a", "b", "c"]  // 공백 제거 포함

Strings.splitToInts("1, 2, 3", ",");  
// [1, 2, 3]
```

### 문자열 검증

```java
Strings.isBlank("   ");     // true
Strings.hasText("hello");   // true
Strings.isNumeric("1234");  // true
```

---

## 5. Banners
콘솔 기반 앱에서 시작/안내/결과/종료를 꾸며주는 배너 유틸입니다.

### 사용 예시

```java
Banners.opening("로또 프로그램 시작!");
Banners.info("번호를 입력해주세요.");
Banners.result("당첨 결과입니다!");
Banners.closing("프로그램을 종료합니다.");
```
--- 
## 6. DateTimes (기존기능)

---

## 사용예시

### 레이싱카

```java
String namesInput = Inputs.readRequired("경주할 자동차 이름을 입력하세요(이름은 쉼표(,) 기준으로 구분): ");
List<String> carNames = Strings.splitToList(namesInput, ",");
int attemptCount = Inputs.readPositiveInt("시도할 회수는 몇 회인가요? ");

```

### 로또

```java
int money = Inputs.readPositiveInt("구입 금액을 입력해 주세요. ");
String winningNumbersInput = Inputs.readRequired("지난 주 당첨 번호를 입력해 주세요. ");
List<Integer> winningNumbers = Strings.splitToInts(winningNumbersInput, ",");

```

### 문자열덧셈 계산기

```java
String expression = Inputs.readRequired("덧셈할 문자열을 입력해 주세요. ");
```

### Banners

```java
Banners.opening("로또 게임 시작!").print();
Banners.result("당첨 통계").print();
Banners.closing("감사합니다!").print();
```
### Inputs + Banners
```java
public class RacingCarApp {

    public static void main(String[] args) {
        Banners.opening("자동차 경주 게임을 시작합니다").print();

        String names = Inputs.readRequired("경주할 자동차 이름을 입력하세요: ");
        int attempts = Inputs.readPositiveInt("시도할 횟수는 몇 회인가요? ");

        Banners.info("자동차 이름 = " + names).print();
        Banners.info("시도 횟수 = " + attempts).print();

        // ... 게임 로직 ...

        Banners.result("최종 우승자").print();
        Banners.closing("경주 게임을 종료합니다").print();
    }
}
```
