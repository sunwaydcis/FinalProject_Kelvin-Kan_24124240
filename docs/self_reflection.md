# Personal Reflection — PRG2104 Final Project

**Student Name:** Kelvin Kan  
**Student ID:** 24124240  
**Course:** PRG2104 Object-Oriented Programming (Semester 2, 2026)  
**Project Title:** Subsidy Eligibility Calculator (UN SDG-1 No Poverty)

---

### Sub-Point 1: Object-Oriented Programming Principles Applied

Throughout the development of the **Subsidy Eligibility Calculator**, I applied core Object-Oriented Programming (OOP) concepts learned across the semester to create a modular desktop system for UN Sustainable Development Goal 1 (No Poverty).

I established **Abstraction** using an abstract base class `Person` to define common personal attributes (`name`, `icNumber`, `age`) and contract methods (`displayInfo()`). Through **Inheritance**, the subclass `Applicant` extended `Person` to encapsulate domain-specific financial variables such as monthly income, dependents, employment status, and disability status.

To model government assistance schemes, I created a base trait `Subsidy` and implemented **Subtype Polymorphism** across four concrete subclasses: `FinancialAid` (B40 Financial Subsidy), `EducationAid` (PTPTN Education Subsidy), `DisabilityAid` (Disability Living Subsidy), and `SeniorAid` (Senior Citizen Subsidy). Furthermore, I implemented **Parametric Polymorphism** by writing a generic method `filterItems[T]` in `EligibilityCalculator` to filter collections with compile-time type safety.

For presentation, I structured the user interface using **ScalaFX 21** layout containers (`VBox`, `HBox`, `GridPane`, `TableView`). I separated UI presentation from business logic using the Model-View-Controller (MVC) design pattern, delegating screen transitions to a singleton `SceneManager` controller and state persistence to `ApplicantRepository`.

### Sub-Point 2: Technical Challenges & Problems Faced

During development, I encountered two significant technical challenges that required systematic problem-solving.

The first challenge was an OS-specific graphics initialization crash (`UnsatisfiedLinkError`) on my Apple Silicon M1 Mac. The default JavaFX build dependencies attempted to load Intel `x86_64` native dynamic libraries (`libprism_es2.dylib`). I resolved this by updating `build.sbt` to Scala 3.8.4, adding explicit `javaFXModules` native classifier resolution for `mac-aarch64`, enabling `fork := true`, and clearing stale cached drivers in `~/.openjfx/cache`.

The second challenge occurred while building the real-time search filter in `RecordsView`. An initial AI suggestion recommended wrapping the table dataset in a JavaFX `FilteredList`, which caused type mismatch compiler errors with ScalaFX `ObservableBuffer`. I diagnosed the issue, discarded the incompatible JavaFX wrapper, and implemented a clean Scala `text.onChange` event listener that repopulates the `ObservableBuffer` dynamically based on string matching predicates.

### Sub-Point 3: Strengths & Weaknesses

The key strengths of my project lie in its clean software architecture, robust input validation, and user-centric GUI design. The application features numerical bounds checking (Age 1–120 years, non-negative income), confirmation alerts for data clearing, real-time table filtering, and reliable CSV data persistence (`records.csv`).

However, there are areas for future improvement. Currently, data persistence relies on plain CSV file I/O, which lacks relational constraints and concurrent access safety. Given another week, I would replace CSV storage with an embedded SQLite database using JDBC and write comprehensive automated unit test suites using ScalaTest.