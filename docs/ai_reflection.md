# AI Integration Reflection

**Student Name:** Kelvin Kan  
**Student ID:** 24124240  
**Project:** PRG2104 Final Project (SDG-1 Subsidy Eligibility Calculator)

---

### 1. What was AI most useful for?
AI was most useful for rapid scaffolding of the initial ScalaFX 21 UI layout structures and solving OS-specific native build configuration errors. Specifically, in **Template-2 Entry #2**, AI generated the foundational `VBox` and `HBox` layout skeleton for `HomeView.scala`, which allowed me to quickly build the desktop dashboard view. Furthermore, in **Template-2 Entry #9**, when `sbt` crashed on my Apple Silicon M1 Mac due to an `UnsatisfiedLinkError` loading Intel `x86_64` native graphic libraries (`libprism_es2.dylib`), AI correctly diagnosed the platform classifier mismatch and provided the exact `javaFXModules` resolution block with `mac-aarch64` detection for `build.sbt`. This saved hours of low-level build configuration debugging.

### 2. Where did AI mislead you, hallucinate, or produce wrong Scala / ScalaFX code?
AI misled me during the implementation of the real-time search filter in `RecordsView.scala`, as logged in **Template-2 Entry #8**. When asked to create a real-time search field for filtering table records, AI hallucinated by suggesting `javafx.collections.transformation.FilteredList` directly wrapped around a Scala collection. This produced severe compiler type mismatch errors because ScalaFX 21 controls interact natively with `scalafx.collections.ObservableBuffer` rather than raw JavaFX collection wrappers. Upon spotting this error, I rejected the AI's hallucinated suggestion, reverted the `FilteredList` import, and manually implemented a clean Scala `text.onChange` listener that clears and repopulates the `ObservableBuffer` based on a `.filter` predicate.

### 3. What did YOU do that AI could NOT have done for you?
While AI generated code snippets and layout skeletons, it could not reason about the real-world domain rules, design decisions, or defend the software architecture. I personally selected UN SDG-1 (No Poverty) and designed the domain eligibility rules in **Template-2 Entries #4, #5, and #6** (`FinancialAid`, `EducationAid`, `DisabilityAid`, `SeniorAid`) to ensure they accurately reflect Malaysian B40 income thresholds and family dependent structures. I also designed the OOP class hierarchy (`Person` abstract class, `Applicant` subclass, `Subsidy` trait, `ApplicationRecord` case class), implemented input validation constraints (Age 1–120 years, non-negative income), and prepared the code annotations to defend every line during the live viva voce examination.