# Template 2 — AI Interaction Log

**Student Name:** Kelvin Kan  
**Student ID:** 24124240  
**Project:** PRG2104 Final Project (SDG-1 Subsidy Eligibility Calculator)

---

| # | Prompt you sent                                                                             | AI tool | AI response — short summary | What YOU changed | Module / file |
|---|---------------------------------------------------------------------------------------------|---|---|---|---|
| 1 | Setup ScalaFX app architecture for SDG-1.                                                   | Gemini 3.6 Flash | Suggested 3-tier models, service, views. | Accepted verbatim; created package folders. | Architecture |
| 2 | **[GUI Fix Request 1]** Help me to enhance the design `HomeView` banner and counters.       | Gemini 3.6 Flash | Provided `VBox` banner and metric labels. | Customized dark card colors (`#1e293b`). | `view/HomeView.scala` |
| 3 | **[GUI Fix Request 2]** Create and make form grid in `ApplicantFormView` to make it better. | Gemini 3.6 Flash | Provided `GridPane` form with text inputs. | Added age 1–120 check and clear button. | `view/ApplicantFormView.scala` |
| 4 | **[Calculation Fix 1]** Write B40 aid logic for income < 3000.                              | Gemini 3.6 Flash | Provided `isEligible` check and RM 500. | Renamed to `B40 Financial Subsidy`. | `model/FinancialAid.scala` |
| 5 | **[Calculation Fix 2]** Update PTPTN grant logic for RM 600.                                | Gemini 3.6 Flash | Provided student/dependent check. | Renamed to `PTPTN Education Subsidy`. | `model/EducationAid.scala` |
| 6 | **[Calculation Fix 3]** Update Senior Aid logic for age >= 55.                              | Gemini 3.6 Flash | Provided age >= 55 check and RM 350. | Renamed to `Senior Citizen Subsidy`. | `model/SeniorAid.scala` |
| 7 | Can you help to fix `ApplicantRepository` for CSV save/load.                                | Gemini 3.6 Flash | Provided `PrintWriter` and `Source` I/O. | Fixed CSV pattern matching for subsidy names. | `storage/ApplicantRepository.scala` |
| 8 | Help me to add real-time search filter in `RecordsView`.                                    | Gemini 3.6 Flash | Hallucinated JavaFX `FilteredList`. **(AI Bug)** | Fixed by using Scala `text.onChange` filter. | `view/RecordsView.scala` |
| 9 | **[build.sbt]** Fix M1 Mac crash and scalac warnings.                                       | Gemini 3.6 Flash | Provided `mac-aarch64` classifier & scalac flags. | Accepted verbatim; verified clean compile. | `build.sbt` |
| 10 | Help me to build `AboutView` page explaining OOP rules.                                     | Gemini 3.6 Flash | Provided `ScrollPane` documentation layout. | Adjusted card styles and updated guide text. | `view/AboutView.scala` |