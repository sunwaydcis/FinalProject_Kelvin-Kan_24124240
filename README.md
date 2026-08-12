# PRG2104 Final Project: Subsidy Eligibility Calculator

**Student Name:** Kelvin Kan  
**Student ID:** 24124240  
**Programme:** BSc (Hons) Information Technology 
**Course:** PRG2104 Object-Oriented Programming (Apr 2026)  
**AI Tier:** Tier C — AI-Integrated  
**Theme:** UN SDG-1: No Poverty  
**GitHub Repository:** [https://github.com/sunwaydcis/FinalProject_Kelvin-Kan_24124240.git](https://github.com/sunwaydcis/FinalProject_Kelvin-Kan_24124240.git)

---

## 📌 Project Overview: Subsidy Eligibility Calculator

The **Subsidy Eligibility Calculator** is an automated desktop application built to evaluate, calculate, and manage government cash assistance entitlements for low-income households in Malaysia (aligning with UN Sustainable Development Goal 1: No Poverty).

### System Capabilities:
- **Automated Eligibility Assessment**: Evaluates household income, age, dependents, employment, and disability status against 4 government assistance schemes:
  - **B40 Financial Subsidy** (RM 500.00 / month for monthly income < RM 3,000)
  - **PTPTN Education Subsidy** (RM 600.00 / month for students or households with dependents)
  - **Disability Living Subsidy** (RM 400.00 / month for registered OKU status)
  - **Senior Citizen Subsidy** (RM 350.00 / month for applicants aged 55 and above)
- **Instant Financial Calculation**: Automatically sums total monthly payouts for qualified applicants.
- **Records Persistence & Registry**: Persists evaluation data into a local CSV database (`records.csv`) with real-time search filtering by Name or NRIC IC number.

---

## 🛠️ How to Run

1. **Open Terminal in the cloned repository root directory**.

2. **Compile and Run**:
   ```bash
   sbt compile
   sbt run
   ```

* **Prerequisites:** Java 21, Scala 3.8.4, sbt 1.9+.

---

## ✨ System Features

1. **Home Dashboard (`HomeView`)**: Hero header, system navigation, and live application summary metrics.
2. **Registration Form (`ApplicantFormView`)**: Form fields with input range validation (Age 1–120) and a "Clear Form" reset button.
3. **Calculation Results (`ResultView`)**: Summary card displaying qualified subsidy badges and total monthly benefit.
4. **Records Registry (`RecordsView`)**: `TableView` of saved applications with real-time search filtering (by Name or IC) and CSV persistence.
5. **About & Rules (`AboutView`)**: Overview of system purpose, qualification rules, and OOP architecture.

---

## 🏗️ OOP Architecture

- **Abstraction**: Abstract class `Person` with abstract method `displayInfo()`.
- **Inheritance**: `Applicant extends Person` with extra domain attributes.
- **Polymorphism**: Trait `Subsidy` implemented by `FinancialAid`, `EducationAid`, `DisabilityAid`, and `SeniorAid`.
- **Encapsulation**: Private state fields in repositories and controllers.
- **Case Class**: `ApplicationRecord` bundling evaluation results.
- **Higher-Order Functions**: `.filter`, `.map`, and `.sum` collection pipelines in `EligibilityCalculator`.

---

## 🤖 AI Usage Summary (Tier C Policy)

Developed under the PRG2104 Tier C (AI-Integrated) policy using Google Gemini 3.6 Flash / Antigravity for UI scaffolding, build configuration, and code optimization. Key AI-assisted code blocks are tagged in source code with `// ai-assisted: #N` and sibling `// why: ...` comments.
