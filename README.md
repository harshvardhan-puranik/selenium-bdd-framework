# Selenium BDD Framework

## Run Commands
- Default (Chrome): `mvn test`
- Chrome: `mvn test -Dbrowser=chrome`
- Firefox: `mvn test -Dbrowser=firefox`
- Headless Chrome: `mvn test -Dbrowser=chrome-headless`
- API-only tag: `mvn test -Dcucumber.filter.tags="@api"`
- UI-only tag: `mvn test -Dcucumber.filter.tags="not @api"`

## Exercise 15 Timings
| Browser | Pass Rate | Wall-Clock Time | Notes |
| --- | --- | --- | --- |
| chrome | 7/7 (100%) | 20.90 s | Ran via IntelliJ bundled Maven + JDK 21; all UI and `@api` scenarios passed |
| firefox | Not run | Not run | Firefox run pending |
| chrome-headless | Not run | Not run | Run `mvn test -Dbrowser=chrome-headless` to record |