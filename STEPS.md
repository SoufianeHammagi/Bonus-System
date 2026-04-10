# Bonus System – Implementation Steps for Claude (VS Code)

## Project Overview

Build a **Java bonus calculation system** using the **Decorator Pattern**, test-driven with **AssertJ** and **Mockito**. Each Red-Green-Refactor cycle must be a separate Git commit.

---

## Bonus System Rules (Design Decisions)

### Base Bonus
- Every employee starts with a **base bonus of €500**.

### Seniority Bonus (Decorator)
| Years of Service | Extra Bonus |
|-----------------|-------------|
| 5–9 years       | +€150       |
| 10–14 years     | +€300       |
| 15–19 years     | +€450       |
| 20+ years       | +€600       |

### Project Completion Bonus (Decorator)
| Projects Completed | Extra Bonus |
|-------------------|-------------|
| 1–4 projects      | +€100       |
| 5–9 projects      | +€250       |
| 10+ projects      | +€500       |

### Team Leader Bonus (Decorator)
- If employee is a team leader: **+€300**

### Low Absence Bonus (Decorator) — 2 tiers
| Absence Days | Extra Bonus |
|-------------|-------------|
| 0 days      | +€200       |
| 1–3 days    | +€100       |

### Performance Multiplier (Decorator) — 3 tiers
| Performance Score | Multiplier |
|------------------|------------|
| 0–49 points      | ×0.8       |
| 50–79 points     | ×1.0       |
| 80–100 points    | ×1.5       |

### High Absence Penalty (Decorator) — 2 tiers
| Absence Days | Penalty     |
|-------------|-------------|
| 10–19 days  | −€150       |
| 20+ days    | −€300       |

### Company Restrictions (via BonusService)
- **Maximum bonus:** €3000
- **Minimum bonus:** €100

---

## Project Setup

1. Create a new **Maven** (or Gradle) Java project named `bonus-system`.
2. Java version: **17+**
3. Add dependencies to `pom.xml`:

```xml
<!-- JUnit 5 -->
<dependency>
  <groupId>org.junit.jupiter</groupId>
  <artifactId>junit-jupiter</artifactId>
  <version>5.10.2</version>
  <scope>test</scope>
</dependency>

<!-- AssertJ -->
<dependency>
  <groupId>org.assertj</groupId>
  <artifactId>assertj-core</artifactId>
  <version>3.25.3</version>
  <scope>test</scope>
</dependency>

<!-- Mockito -->
<dependency>
  <groupId>org.mockito</groupId>
  <artifactId>mockito-core</artifactId>
  <version>5.11.0</version>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.mockito</groupId>
  <artifactId>mockito-junit-jupiter</artifactId>
  <version>5.11.0</version>
  <scope>test</scope>
</dependency>
```

4. Initialize a Git repository: `git init`

---

## Package Structure

```
src/
├── main/java/com/bonussystem/
│   ├── model/
│   │   └── Employee.java
│   ├── bonus/
│   │   ├── BonusComponent.java          ← interface
│   │   ├── BaseBonus.java               ← concrete component
│   │   ├── BonusDecorator.java          ← abstract decorator
│   │   ├── SeniorityBonusDecorator.java
│   │   ├── ProjectCompletionBonusDecorator.java
│   │   ├── TeamLeaderBonusDecorator.java
│   │   ├── LowAbsenceBonusDecorator.java
│   │   ├── PerformanceMultiplierDecorator.java
│   │   └── HighAbsencePenaltyDecorator.java
│   ├── service/
│   │   └── BonusService.java            ← interface
│   └── calculator/
│       └── BonusCalculator.java
└── test/java/com/bonussystem/
    ├── model/
    │   └── EmployeeTest.java
    ├── bonus/
    │   ├── BaseBonusTest.java
    │   ├── SeniorityBonusDecoratorTest.java
    │   ├── ProjectCompletionBonusDecoratorTest.java
    │   ├── TeamLeaderBonusDecoratorTest.java
    │   ├── LowAbsenceBonusDecoratorTest.java
    │   ├── PerformanceMultiplierDecoratorTest.java
    │   └── HighAbsencePenaltyDecoratorTest.java
    └── calculator/
        └── BonusCalculatorTest.java
```

---

## Step-by-Step TDD Implementation

> **Rule:** After each step — write test (RED) → implement (GREEN) → refactor if needed → **commit**.

---

### STEP 1 — Employee Model

**File:** `model/Employee.java`

Create a class `Employee` with:
- `String name`
- `int yearsOfService`
- `int performanceScore` (0–100)
- `int completedProjects`
- `int absenceDays`
- `boolean isTeamLeader`
- Constructor + getters

**Test (`EmployeeTest.java`):**
- Assert that all fields are stored and returned correctly via getters.

**Commit message:** `test+impl: Employee model with all fields`

---

### STEP 2 — BonusComponent Interface + BaseBonus

**File:** `bonus/BonusComponent.java`

```java
public interface BonusComponent {
    double calculate(Employee employee);
}
```

**File:** `bonus/BaseBonus.java`
- Implements `BonusComponent`
- `calculate()` always returns `500.0`

**Test (`BaseBonusTest.java`):**
- Assert that `BaseBonus.calculate(anyEmployee)` returns `500.0`.

**Commit message:** `test+impl: BonusComponent interface and BaseBonus`

---

### STEP 3 — Abstract BonusDecorator

**File:** `bonus/BonusDecorator.java`
- Abstract class implementing `BonusComponent`
- Has a `protected BonusComponent wrapped` field
- Constructor takes a `BonusComponent`
- `calculate()` delegates to `wrapped.calculate()`

> No separate test needed; tested implicitly through decorators. Commit after creation.

**Commit message:** `impl: abstract BonusDecorator`

---

### STEP 4 — SeniorityBonusDecorator

**File:** `bonus/SeniorityBonusDecorator.java`
- Extends `BonusDecorator`
- `calculate()`: adds seniority bonus based on `employee.getYearsOfService()`:
  - `< 5` → +0
  - `5–9` → +150
  - `10–14` → +300
  - `15–19` → +450
  - `>= 20` → +600

**Test (`SeniorityBonusDecoratorTest.java`):**
- Test each tier (4 years → 500, 5 years → 650, 10 years → 800, 15 years → 950, 20 years → 1100).
- Wrap a `BaseBonus`.

**Commit message:** `test+impl: SeniorityBonusDecorator with 4 tiers`

---

### STEP 5 — ProjectCompletionBonusDecorator

**File:** `bonus/ProjectCompletionBonusDecorator.java`
- `calculate()`: adds project bonus:
  - `0` projects → +0
  - `1–4` → +100
  - `5–9` → +250
  - `>= 10` → +500

**Test (`ProjectCompletionBonusDecoratorTest.java`):**
- Test 0, 3, 7, 12 projects.

**Commit message:** `test+impl: ProjectCompletionBonusDecorator`

---

### STEP 6 — TeamLeaderBonusDecorator

**File:** `bonus/TeamLeaderBonusDecorator.java`
- `calculate()`: if `employee.isTeamLeader()` → add +300, else +0.

**Test (`TeamLeaderBonusDecoratorTest.java`):**
- Test team leader (→ +300) and non-team-leader (→ +0).

**Commit message:** `test+impl: TeamLeaderBonusDecorator`

---

### STEP 7 — LowAbsenceBonusDecorator

**File:** `bonus/LowAbsenceBonusDecorator.java`
- `calculate()`: adds absence bonus:
  - `0` days → +200
  - `1–3` days → +100
  - `>= 4` days → +0

**Test (`LowAbsenceBonusDecoratorTest.java`):**
- Test 0, 2, 5 absence days.

**Commit message:** `test+impl: LowAbsenceBonusDecorator with 2 tiers`

---

### STEP 8 — PerformanceMultiplierDecorator

**File:** `bonus/PerformanceMultiplierDecorator.java`
- `calculate()`: multiplies the result of `wrapped.calculate(employee)` by:
  - `0–49` → ×0.8
  - `50–79` → ×1.0
  - `80–100` → ×1.5

**Test (`PerformanceMultiplierDecoratorTest.java`):**
- Wrap a `BaseBonus` (500).
- Score 30 → 500 × 0.8 = 400.
- Score 65 → 500 × 1.0 = 500.
- Score 90 → 500 × 1.5 = 750.

**Commit message:** `test+impl: PerformanceMultiplierDecorator with 3 tiers`

---

### STEP 9 — HighAbsencePenaltyDecorator

**File:** `bonus/HighAbsencePenaltyDecorator.java`
- `calculate()`: subtracts penalty:
  - `< 10` days → −0
  - `10–19` days → −150
  - `>= 20` days → −300

**Test (`HighAbsencePenaltyDecoratorTest.java`):**
- Test 5, 12, 22 absence days.

**Commit message:** `test+impl: HighAbsencePenaltyDecorator with 2 tiers`

---

### STEP 10 — BonusService Interface

**File:** `service/BonusService.java`

```java
public interface BonusService {
    double getMaxBonus();
    double getMinBonus();
}
```

- This will be **mocked** in calculator tests.
- Default values: max = 3000.0, min = 100.0

**Commit message:** `impl: BonusService interface`

---

### STEP 11 — BonusCalculator

**File:** `calculator/BonusCalculator.java`

- Constructor takes a `BonusService` (injected).
- Method `double calculateBonus(Employee employee)`:
  1. Build the full decorator chain in this order:
     ```
     HighAbsencePenaltyDecorator(
       PerformanceMultiplierDecorator(
         LowAbsenceBonusDecorator(
           TeamLeaderBonusDecorator(
             ProjectCompletionBonusDecorator(
               SeniorityBonusDecorator(
                 new BaseBonus()
               )
             )
           )
         )
       )
     )
     ```
  2. Call `.calculate(employee)` on the outermost decorator.
  3. Pass result through `applyRestrictions(double bonus)`.

- Method `double applyRestrictions(double bonus)`:
  - If `bonus > bonusService.getMaxBonus()` → return `getMaxBonus()`
  - If `bonus < bonusService.getMinBonus()` → return `getMinBonus()`
  - Else → return `bonus`

**Test (`BonusCalculatorTest.java`) — use Mockito to mock BonusService:**

```java
@ExtendWith(MockitoExtension.class)
class BonusCalculatorTest {
    @Mock BonusService bonusService;
    BonusCalculator calculator;

    @BeforeEach
    void setUp() {
        when(bonusService.getMaxBonus()).thenReturn(3000.0);
        when(bonusService.getMinBonus()).thenReturn(100.0);
        calculator = new BonusCalculator(bonusService);
    }
}
```

Write these test cases:
1. **Standard employee** (5 years, score 75, 3 projects, 2 absence days, not team leader) → assert expected value.
2. **High performer** (score 95, 12 projects, 0 absence days, team leader, 10 years) → capped at 3000 if needed.
3. **Bonus exceeds max** → verify it is capped to 3000.
4. **Bonus below min** → verify it is raised to 100.
5. **Verify `bonusService.getMaxBonus()` is called** using `verify(bonusService, atLeastOnce()).getMaxBonus()`.

**Commit message:** `test+impl: BonusCalculator with restriction logic using Mockito`

---

## Class Diagram (describe in README and draw separately)

```
«interface»
BonusComponent
+ calculate(Employee): double
        ▲
        |
   ┌────┴────────────────┐
   │                     │
BaseBonus          BonusDecorator (abstract)
                   - wrapped: BonusComponent
                         ▲
          ┌──────────────┼──────────────────────────────┐
          │              │               │               │ ...
SeniorityBonus  ProjectCompletion  TeamLeader  LowAbsence  Performance  HighAbsence
Decorator       BonusDecorator     Decorator   Decorator   Multiplier   Penalty
                                                           Decorator    Decorator

Employee
- name: String
- yearsOfService: int
- performanceScore: int
- completedProjects: int
- absenceDays: int
- isTeamLeader: boolean

«interface»
BonusService
+ getMaxBonus(): double
+ getMinBonus(): double

BonusCalculator
- bonusService: BonusService
+ calculateBonus(Employee): double
+ applyRestrictions(double): double
```

---

## README Content (add to README.md)

```markdown
# Bonus System

## Bonus Rules

| Component                    | Condition           | Amount         |
|-----------------------------|---------------------|----------------|
| Base Bonus                  | Always              | €500           |
| Seniority Bonus             | 5–9 years           | +€150          |
|                             | 10–14 years         | +€300          |
|                             | 15–19 years         | +€450          |
|                             | 20+ years           | +€600          |
| Project Completion Bonus    | 1–4 projects        | +€100          |
|                             | 5–9 projects        | +€250          |
|                             | 10+ projects        | +€500          |
| Team Leader Bonus           | Is team leader      | +€300          |
| Low Absence Bonus           | 0 days              | +€200          |
|                             | 1–3 days            | +€100          |
| Performance Multiplier      | Score 0–49          | ×0.8           |
|                             | Score 50–79         | ×1.0           |
|                             | Score 80–100        | ×1.5           |
| High Absence Penalty        | 10–19 days          | −€150          |
|                             | 20+ days            | −€300          |
| Company Max Bonus           | —                   | €3000          |
| Company Min Bonus           | —                   | €100           |

## Design Pattern
The Decorator Pattern is used to flexibly combine bonus components.
Each decorator wraps a BonusComponent and adds its own bonus logic.

## Tech Stack
- Java 17, Maven
- JUnit 5, AssertJ, Mockito
```

---

## Git Commit Checklist

| # | Commit Message |
|---|----------------|
| 1 | `test+impl: Employee model with all fields` |
| 2 | `test+impl: BonusComponent interface and BaseBonus` |
| 3 | `impl: abstract BonusDecorator` |
| 4 | `test+impl: SeniorityBonusDecorator with 4 tiers` |
| 5 | `test+impl: ProjectCompletionBonusDecorator` |
| 6 | `test+impl: TeamLeaderBonusDecorator` |
| 7 | `test+impl: LowAbsenceBonusDecorator with 2 tiers` |
| 8 | `test+impl: PerformanceMultiplierDecorator with 3 tiers` |
| 9 | `test+impl: HighAbsencePenaltyDecorator with 2 tiers` |
| 10 | `impl: BonusService interface` |
| 11 | `test+impl: BonusCalculator with restriction logic using Mockito` |
