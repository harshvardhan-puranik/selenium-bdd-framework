# AI Usage (Level 5)

## Exercise 16 — Review Generated Gherkin
- **Prompt:** Generate a Cucumber feature file covering Sauce Demo checkout.
- **Changes made after review:** Removed imperative browser and CSS selector steps, deleted the duplicate scenario, removed unverifiable backend/email assertions, and rewrote the flow in `src/test/resources/features/checkout.feature` reusing existing step definitions.

## Exercise 17 — Minimal Self-Healing Locator
- **Prompt:** Write a `SmartLocator` utility in Java that falls back to a secondary `By` strategy, logs a warning naming both locators, and tracks a degraded run flag.
- **Changes made after review:** Added `isDegraded()` and `resetDegradedFlag()` in `src/test/java/com/training/utils/SmartLocator.java` so degraded runs are explicitly flagged instead of silently passing.

## Exercise 18 — Generated Test Data with Guardrails
- **Prompt:** Generate 50 synthetic checkout records (first_name, last_name, postal_code) with no real personal data, plus a Java guardrail that rejects email, phone, and card-like values.
- **Changes made after review:** Generated deterministic synthetic values in `src/test/resources/checkout_data.csv` and implemented `CheckoutDataGuardrail.validate(...)` throwing `SecurityException` on suspicious patterns.