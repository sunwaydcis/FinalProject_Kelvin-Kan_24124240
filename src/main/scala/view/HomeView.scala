package view

import scalafx.Includes.*
import scalafx.geometry.{Insets, Pos}
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label}
import scalafx.scene.layout.{HBox, VBox}
import scalafx.scene.text.{Font, FontWeight}
import storage.ApplicantRepository
import util.SceneManager

/**
 * ============================================================================
 * VIEW COMPONENT: HomeView
 * ============================================================================
 * VIVA EXPLANATION / SCALAFX UI CONCEPTS:
 * 1. Scene Graph Construction:
 *    - Creates a new Scene(950, 650) containing a VBox layout node as its root.
 * 2. Layout Containers:
 *    - VBox: Stacks child UI nodes vertically with specified spacing and padding.
 *    - HBox: Arranges child UI nodes horizontally.
 * 3. Event Handling (onAction):
 *    - Button action handlers execute Lambda functions (_ => SceneManager.show...())
 *      to trigger navigation upon user clicks.
 * 4. CSS Inline Styling:
 *    - Uses '-fx-background-color', '-fx-text-fill', '-fx-padding', '-fx-font-weight'
 *      to deliver a clean, professional user interface while keeping code straightforward.
 * ============================================================================
 */
object HomeView {

  def createScene(): Scene = {

    new Scene(950, 650) {

      root = new VBox {

        alignment = Pos.Center
        spacing = 25
        padding = Insets(40)
        style = "-fx-background-color: #f8fafc;" // Clean light modern background

        children = Seq(

          // Application Header Card
          new VBox {
            alignment = Pos.Center
            spacing = 8
            padding = Insets(20)
            style =
              "-fx-background-color: #1e293b; -fx-background-radius: 12px; -fx-padding: 25px;"

            children = Seq(
              new Label("🏛️ Subsidy Eligibility Calculator") {
                font = Font.font("System", FontWeight.Bold, 28)
                style = "-fx-text-fill: #ffffff;"
              },
              new Label("Malaysian Government Aid Eligibility Portal") {
                font = Font.font("System", FontWeight.Normal, 15)
                style = "-fx-text-fill: #94a3b8;"
              }
            )
          },

          // Live Metrics Badge Bar
          new HBox {
            alignment = Pos.Center
            spacing = 20
            padding = Insets(10)
            style =
              "-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px; -fx-padding: 12px;"

            children = Seq(
              new Label(s"Total Applications Processed: ${ApplicantRepository.getTotalRecordCount}") {
                font = Font.font("System", FontWeight.SemiBold, 14)
                style = "-fx-text-fill: #0f172a;"
              },
              new Label("|") {
                style = "-fx-text-fill: #cbd5e1;"
              },
              new Label(f"Total Disbursed: RM ${ApplicantRepository.getTotalDisbursedBenefits}%.2f") {
                font = Font.font("System", FontWeight.SemiBold, 14)
                style = "-fx-text-fill: #16a34a;"
              }
            )
          },

          // Main Navigation Buttons Grid / Stack
          new VBox {
            alignment = Pos.Center
            spacing = 15

            children = Seq(

              // Start New Application Button (Primary Accent)
              new Button("📋 Start New Application") {
                prefWidth = 320
                prefHeight = 45
                font = Font.font("System", FontWeight.Bold, 15)
                style =
                  "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 8px; -fx-cursor: hand;"
                onAction = handle { SceneManager.showApplicantForm() }
              },

              // View Records Button
              new Button("📊 View Application Records") {
                prefWidth = 320
                prefHeight = 45
                font = Font.font("System", FontWeight.Bold, 15)
                style =
                  "-fx-background-color: #0284c7; -fx-text-fill: white; -fx-background-radius: 8px; -fx-cursor: hand;"
                onAction = handle { SceneManager.showRecords() }
              },

              // About System Button
              new Button("ℹ️ About System & Eligibility Criteria") {
                prefWidth = 320
                prefHeight = 45
                font = Font.font("System", FontWeight.Bold, 15)
                style =
                  "-fx-background-color: #475569; -fx-text-fill: white; -fx-background-radius: 8px; -fx-cursor: hand;"
                onAction = handle { SceneManager.showAbout() }
              },

              // Exit Button
              new Button("🚪 Exit Application") {
                prefWidth = 320
                prefHeight = 45
                font = Font.font("System", FontWeight.Bold, 15)
                style =
                  "-fx-background-color: #dc2626; -fx-text-fill: white; -fx-background-radius: 8px; -fx-cursor: hand;"
                onAction = handle { sys.exit(0) }
              }

            )
          }

        )

      }

    }

  }

}