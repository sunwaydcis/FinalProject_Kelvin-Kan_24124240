# Development Log — Final Project (SDG-1 Subsidy Eligibility Calculator)

**Student Name:** Kelvin Kan  
**Student ID:** 24124240
**Project:** PRG2104 Final Project (SDG-1 Subsidy Eligibility Calculator)

---

## 2026-08-06 — Day 1: Initial Planning & SDG-1 Domain Selection
- Analyzed the PRG2104 Final Project specification and selected UN SDG Goal 1 ("No Poverty").
- Chose the **Subsidy Eligibility Calculator** sub-domain to evaluate low-income household eligibility for Malaysian government cash assistance.
- Sketched initial UML class hierarchy: abstract `Person` class, `Applicant` subclass, `Subsidy` trait, and concrete subsidy classes.

---

## 2026-08-07 — Day 2: Build Configuration & M1 Mac Setup
- Configured `build.sbt` for Scala 3.8.4 and ScalaFX 26.
- Fixed Apple Silicon M1 graphics initialization crash (`UnsatisfiedLinkError`) by adding `javaFXModules` native classifier resolution (`mac-aarch64`) and `fork := true`.
- Cleared stale native library cache (`~/.openjfx/cache`) and verified clean compilation (`sbt compile`).

---

## 2026-08-08 — Day 3: Domain Modeling & Business Service Layer
- Implemented core OOP models in `model/`: `Person.scala`, `Applicant.scala`, `Subsidy.scala`, `FinancialAid.scala`, `EducationAid.scala`, `DisabilityAid.scala`, `SeniorAid.scala`, and `ApplicationRecord.scala`.
- Developed `EligibilityCalculator.scala` in `service/` using functional combinators (`filter`, `map`, `sum`) and generic method `filterItems[T]`.

---

## 2026-08-09 — Day 4: ScalaFX UI Layout & Form Validation
- Built `util/SceneManager.scala` to handle JavaFX stage management and scene navigation.
- Designed ScalaFX UI screens in `view/`: `HomeView.scala`, `ApplicantFormView.scala`, `ResultView.scala`, `RecordsView.scala`, and `AboutView.scala`.
- Added numerical range validation (Age 1–120 years, non-negative income) and "Clear Form" reset handler.

---

## 2026-08-10 — Day 5: Persistence, Search Filtering & Final Polish
- Implemented `ApplicantRepository.scala` in `storage/` for CSV load/save (`records.csv`) with `PrintWriter` and `Source.fromFile`.
- Added real-time `searchField` filtering in `RecordsView` for applicant names and NRIC IC numbers.
- Added `// ai-assisted: #N` tags, `OOP CONCEPTS:` comments, verified zero warnings (`sbt compile`), and conducted end-to-end testing.