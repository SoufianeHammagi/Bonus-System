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
