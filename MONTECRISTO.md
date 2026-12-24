# Montecristo Capital Edition

An independent branded edition of [Portfolio Performance](https://github.com/portfolio-performance/portfolio), based on upstream release 0.91.0. All upstream licenses and notices remain in effect.

## Branding

- Carbon and gold dark theme, including chart, data-series and dashboard colors.
- Montecristo Capital product and application window name, custom splash artwork and Windows icons.
- Dedicated default workspace (Windows: `%LOCALAPPDATA%/MontecristoCapital/workspace`). The upstream installation remains separate.
- Portfolio model, transactions, performance calculations, encryption and file format are not changed.

The executable retains the original name `PortfolioPerformance.exe` for packaging compatibility. The edition uses the upstream distribution mechanism; a custom signed installer is not provided. Existing explicitly configured chart colors remain unchanged. The theme is selected by choosing Dark in Preferences. No portfolio data or credentials belong in this repository.

## Build and update

Use a Java 21 JDK (set JAVA_HOME) and Maven 3.9.16, as required by the 0.91.0 upstream release.

```sh
mvn --batch-mode --file portfolio-app/pom.xml clean verify
```

Look for the Windows x86_64 product in `portfolio-product/target/products`. Test with a disposable copy of an encrypted portfolio before migrating real data. The build is unsigned unless separately signed.

Keep the `master` branch synchronized with upstream. Keep branding on `montecristo-edition`; incorporate each new stable upstream release, resolve UI/packaging conflicts, check upstream Java/Maven requirements, then rebuild and test. Do not apply official in-app updates to the custom edition without reviewing the resulting branding and compatibility.

For issues in the original software, consult the official upstream project. This fork is not an official Portfolio Performance release.
