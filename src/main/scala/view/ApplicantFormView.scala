package view

import scalafx.Includes.*
import scalafx.geometry.{Insets, Pos}
import scalafx.scene.Scene
import scalafx.scene.control.*
import scalafx.scene.layout.{GridPane, HBox, VBox}
import scalafx.scene.text.{Font, FontWeight}
import util.SceneManager
import model.Applicant
import service.EligibilityCalculator
import model.ApplicationRecord
import storage.ApplicantRepository

/**
 * ============================================================================
 * VIEW COMPONENT: ApplicantFormView
 * ============================================================================
 * VIVA EXPLANATION / CONCEPTS:
 * 1. Form UI Controls:
 *    - TextField: Single-line input for text and numbers.
 *    - ComboBox[String]: Dropdown selection control.
 *    - CheckBox: Boolean flag selector.
 * 2. Layout Positioning (GridPane):
 *    - Uses grid coordinates add(node, column, row) for aligned label-field pairs.
 * 3. Exception Handling & Input Validation:
 *    - NumberFormatException: Catches non-numeric entries in age, income, dependents fields.
 *    - IllegalArgumentException: Catches logical validation errors (e.g. negative income).
 * 4. Alert Dialogs:
 *    - Displays Alert(Alert.AlertType.Warning / Error) pop-ups to guide user feedback.
 * ============================================================================
 */
object ApplicantFormView {

  // Form Fields
  val nameField = new TextField() {
    promptText = "e.g., Brandon Ng"
  }

  val icField = new TextField() {
    promptText = "e.g., 040123081234"
  }

  val ageField = new TextField() {
    promptText = "e.g., 22"
  }

  val incomeField = new TextField() {
    promptText = "e.g., 2500.00"
  }

  val dependentField = new TextField() {
    promptText = "e.g., 3"
  }

  val employmentCombo = new ComboBox[String](
    Seq(
      "Employed",
      "Unemployed",
      "Self-Employed",
      "Student",
      "Retired"
    )
  ) {
    promptText = "Select Employment Status"
  }

  val disabilityCheck = new CheckBox("Applicant has a registered disability")

  // Resets all form fields to blank/default state.
  private def clearFormInputs(): Unit = {
    nameField.text = ""
    icField.text = ""
    ageField.text = ""
    incomeField.text = ""
    dependentField.text = ""
    employmentCombo.value = null
    disabilityCheck.selected = false
  }

  def createScene(): Scene = {

    new Scene(950, 650) {

      root = new VBox {

        spacing = 20
        padding = Insets(30)
        alignment = Pos.TopCenter
        style = "-fx-background-color: #f8fafc;"

        children = Seq(

          // Header Label
          new Label("📝 Applicant Eligibility Registration") {
            font = Font.font("System", FontWeight.Bold, 26)
            style = "-fx-text-fill: #1e293b;"
          },

          new Label("Fill in applicant details below to compute subsidy entitlements.") {
            font = Font.font("System", FontWeight.Normal, 14)
            style = "-fx-text-fill: #64748b;"
          },

          // Form Input Grid
          new GridPane {

            hgap = 20
            vgap = 15
            padding = Insets(20)
            alignment = Pos.Center
            style =
              "-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e2e8f0; -fx-border-radius: 10px;"

            // Row 0: Name
            add(new Label("Full Name:") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 0)
            nameField.prefWidth = 300
            add(nameField, 1, 0)

            // Row 1: IC Number
            add(new Label("IC Number:") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 1)
            icField.prefWidth = 300
            add(icField, 1, 1)

            // Row 2: Age
            add(new Label("Age (Years):") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 2)
            ageField.prefWidth = 300
            add(ageField, 1, 2)

            // Row 3: Monthly Income
            add(new Label("Monthly Income (RM):") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 3)
            incomeField.prefWidth = 300
            add(incomeField, 1, 3)

            // Row 4: Number of Dependents
            add(new Label("Number of Dependents:") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 4)
            dependentField.prefWidth = 300
            add(dependentField, 1, 4)

            // Row 5: Employment Status
            add(new Label("Employment Status:") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 5)
            employmentCombo.prefWidth = 300
            add(employmentCombo, 1, 5)

            // Row 6: Disability Checkbox
            add(new Label("Disability Status:") { font = Font.font("System", FontWeight.SemiBold, 14) }, 0, 6)
            add(disabilityCheck, 1, 6)

          },

          // Form Action Buttons
          new HBox {

            spacing = 15
            alignment = Pos.Center

            children = Seq(

              // Calculate Button (Primary)
              new Button("⚡ Calculate Eligibility") {
                font = Font.font("System", FontWeight.Bold, 14)
                style =
                  "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;"

                onAction = handle {

                  // 1. Check for empty required fields
                  if (
                    nameField.text.value.trim.isEmpty ||
                      icField.text.value.trim.isEmpty ||
                      ageField.text.value.trim.isEmpty ||
                      incomeField.text.value.trim.isEmpty ||
                      dependentField.text.value.trim.isEmpty ||
                      employmentCombo.value.value == null
                  ) {

                    new Alert(Alert.AlertType.Warning) {
                      title = "Incomplete Form"
                      headerText = "Missing Fields Detected"
                      contentText = "Please ensure all text fields and employment options are completed."
                    }.showAndWait()

                  } else {

                    try {
                      val ageVal = ageField.text.value.trim.toInt
                      val incomeVal = incomeField.text.value.trim.toDouble
                      val dependentVal = dependentField.text.value.trim.toInt

                      // Additional validation constraints
                      if (ageVal <= 0 || ageVal > 120)
                        throw new IllegalArgumentException("Age must be between 1 and 120 years.")

                      if (incomeVal < 0)
                        throw new IllegalArgumentException("Monthly income cannot be negative.")

                      if (dependentVal < 0)
                        throw new IllegalArgumentException("Number of dependents cannot be negative.")

                      // Construct Applicant domain object
                      val applicant = new Applicant(
                        name = nameField.text.value.trim,
                        icNumber = icField.text.value.trim,
                        age = ageVal,
                        monthlyIncome = incomeVal,
                        dependents = dependentVal,
                        employmentStatus = employmentCombo.value.value,
                        disabilityStatus = disabilityCheck.selected.value
                      )

                      // Process eligibility evaluation
                      val calculator = new EligibilityCalculator()
                      val eligibleSubsidies = calculator.getEligibleSubsidies(applicant)
                      val totalBenefit = calculator.calculateTotalBenefit(applicant)

                      // Create and persist record
                      val record = ApplicationRecord(applicant, eligibleSubsidies, totalBenefit)
                      ApplicantRepository.addRecord(record)

                      // Pass calculation results to ResultView
                      ResultView.setResult(applicant, eligibleSubsidies, totalBenefit)

                      // Clear inputs and navigate to Result screen
                      clearFormInputs()
                      SceneManager.showResult()

                    } catch {
                      case _: NumberFormatException =>
                        new Alert(Alert.AlertType.Error) {
                          title = "Numeric Format Error"
                          headerText = "Invalid Number Format"
                          contentText = "Age, Income, and Dependents must contain valid numerical numbers."
                        }.showAndWait()

                      case e: IllegalArgumentException =>
                        new Alert(Alert.AlertType.Warning) {
                          title = "Validation Error"
                          headerText = "Input Constraint Violation"
                          contentText = e.getMessage
                        }.showAndWait()
                    }

                  }

                }
              },

              // Clear Form Inputs Button
              new Button("🔄 Clear Form") {
                font = Font.font("System", FontWeight.SemiBold, 14)
                style =
                  "-fx-background-color: #64748b; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;"
                onAction = handle { clearFormInputs() }
              },

              // Back to Home Button
              new Button("⬅️ Back to Home") {
                font = Font.font("System", FontWeight.SemiBold, 14)
                style =
                  "-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;"
                onAction = handle { SceneManager.showHome() }
              }

            )

          }

        )

      }

    }

  }

}