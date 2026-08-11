package view

import model.{Applicant, Subsidy}
import scalafx.Includes.*
import scala.compiletime.uninitialized
import scalafx.geometry.{Insets, Pos}
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label}
import scalafx.scene.layout.{HBox, VBox}
import scalafx.scene.text.{Font, FontWeight}
import util.SceneManager

/**
 * ============================================================================
 * VIEW COMPONENT: ResultView
 * ============================================================================
 * VIVA EXPLANATION / CONCEPTS:
 * 1. State Holding (setResult):
 *    - Holds calculated evaluation results before constructing the scene graph.
 * 2. Functional UI Generation:
 *    - Uses Scala collection combinators (subsidies.map(...)) to generate dynamic
 *      Label components for each qualified subsidy.
 * 3. Sequence Concatenation (++):
 *    - Combines multiple UI component sequences into a single children list for VBox.
 * ============================================================================
 */
object ResultView {

  private var applicant: Applicant = uninitialized
  private var subsidies: List[Subsidy] = List()
  private var totalBenefit: Double = 0.0

  /**
   * Sets the evaluation results to display on the result page.
   */
  def setResult(
                 app: Applicant,
                 eligibleSubsidies: List[Subsidy],
                 total: Double
               ): Unit = {
    applicant = app
    subsidies = eligibleSubsidies
    totalBenefit = total
  }

  def createScene(): Scene = {

    new Scene(950, 650) {

      root = new VBox {

        spacing = 20
        padding = Insets(35)
        alignment = Pos.TopCenter
        style = "-fx-background-color: #f8fafc;"

        children = Seq(

          // Header
          new Label("🎉 Subsidy Eligibility Assessment Results") {
            font = Font.font("System", FontWeight.Bold, 26)
            style = "-fx-text-fill: #1e293b;"
          },

          // Applicant Profile Summary Box
          new VBox {
            alignment = Pos.CenterLeft
            spacing = 8
            padding = Insets(20)
            style =
              "-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #cbd5e1; -fx-border-radius: 10px;"

            children = Seq(
              new Label(s"Applicant Name: ${if (applicant != null) applicant.name else "N/A"}") {
                font = Font.font("System", FontWeight.Bold, 16)
                style = "-fx-text-fill: #0f172a;"
              },
              new Label(s"IC Number: ${if (applicant != null) applicant.icNumber else "N/A"}") {
                font = Font.font("System", FontWeight.Normal, 14)
                style = "-fx-text-fill: #475569;"
              },
              new Label(s"Monthly Income: RM ${if (applicant != null) f"${applicant.monthlyIncome}%.2f" else "0.00"}") {
                font = Font.font("System", FontWeight.Normal, 14)
                style = "-fx-text-fill: #475569;"
              },
              new Label(s"Dependents: ${if (applicant != null) applicant.dependents else 0} | Employment: ${if (applicant != null) applicant.employmentStatus else "N/A"}") {
                font = Font.font("System", FontWeight.Normal, 14)
                style = "-fx-text-fill: #475569;"
              }
            )
          },

          // Subsidies Breakdown Header
          new Label("Qualified Subsidy Programs:") {
            font = Font.font("System", FontWeight.Bold, 18)
            style = "-fx-text-fill: #0f172a;"
          }

        ) ++
          // Dynamic List of Qualified Subsidies
          (if (subsidies.isEmpty)
            Seq(
              new VBox {
                alignment = Pos.Center
                padding = Insets(15)
                style =
                  "-fx-background-color: #fef2f2; -fx-background-radius: 8px; -fx-border-color: #fca5a5; -fx-border-radius: 8px;"
                children = Seq(
                  new Label("No eligible subsidy programs identified for this applicant profile.") {
                    font = Font.font("System", FontWeight.Medium, 14)
                    style = "-fx-text-fill: #991b1b;"
                  }
                )
              }
            )
          else
            subsidies.map { subsidy =>
              new HBox {
                alignment = Pos.CenterLeft
                spacing = 15
                padding = Insets(12)
                style =
                  "-fx-background-color: #f0fdf4; -fx-background-radius: 8px; -fx-border-color: #86efac; -fx-border-radius: 8px;"
                children = Seq(
                  new Label("✅") { font = Font.font(16) },
                  new Label(subsidy.name) {
                    font = Font.font("System", FontWeight.Bold, 15)
                    style = "-fx-text-fill: #166534;"
                  },
                  new Label(f"+ RM ${subsidy.amount}%.2f") {
                    font = Font.font("System", FontWeight.Bold, 15)
                    style = "-fx-text-fill: #15803d;"
                  }
                )
              }
            }) ++
          // Total Benefit Highlight Box & Actions
          Seq(

            new VBox {
              alignment = Pos.Center
              padding = Insets(15)
              style =
                "-fx-background-color: #eff6ff; -fx-background-radius: 10px; -fx-border-color: #93c5fd; -fx-border-radius: 10px;"
              children = Seq(
                new Label(f"Total Monthly Entitlement: RM $totalBenefit%.2f") {
                  font = Font.font("System", FontWeight.Bold, 22)
                  style = "-fx-text-fill: #1e40af;"
                }
              )
            },

            // Navigation Actions
            new HBox {
              alignment = Pos.Center
              spacing = 20
              padding = Insets(10)

              children = Seq(

                new Button("📋 New Application") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style =
                    "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;"
                  onAction = handle { SceneManager.showApplicantForm() }
                },

                new Button("📊 View All Records") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style =
                    "-fx-background-color: #0284c7; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;"
                  onAction = handle { SceneManager.showRecords() }
                },

                new Button("🏠 Home") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style =
                    "-fx-background-color: #64748b; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 20px; -fx-cursor: hand;"
                  onAction = handle { SceneManager.showHome() }
                }

              )
            }

          )

      }

    }

  }

}