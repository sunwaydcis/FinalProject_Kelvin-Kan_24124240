package view

import model.ApplicationRecord
import scalafx.Includes.*
import scalafx.beans.property.StringProperty
import scalafx.collections.ObservableBuffer
import scalafx.geometry.{Insets, Pos}
import scalafx.scene.Scene
import scalafx.scene.control._
import scalafx.scene.layout.{BorderPane, HBox, VBox}
import scalafx.scene.text.{Font, FontWeight}
import storage.ApplicantRepository
import util.SceneManager

/**
 * ============================================================================
 * VIEW COMPONENT: RecordsView
 * ============================================================================
 * VIVA EXPLANATION / SCALAFX CONCEPTS:
 * 1. ObservableBuffer:
 *    - A reactive ScalaFX collection that automatically notifies UI controls (like TableView)
 *      when data items are added, removed, or modified.
 * 2. TableView & TableColumn:
 *    - TableView[ApplicationRecord]: Displays tabular rows of application records.
 *    - TableColumn[ApplicationRecord, String]: Binds table columns to record properties.
 * 3. Cell Value Factories:
 *    - 'cellData => StringProperty(...)': Extracts object attributes and converts them into
 *      observable StringProperty values for table rendering.
 * 4. Real-time Search Filtering:
 *    - Textfield listener filters rows dynamically by checking applicant name or IC number.
 * ============================================================================
 */
object RecordsView {

  def createScene(): Scene = {

    // Master dataset loaded from CSV repository
    val allRecordsList = ApplicantRepository.getAllRecords

    // Observable buffer bound to TableView UI
    val observableRecords = ObservableBuffer[ApplicationRecord]()
    observableRecords ++= allRecordsList

    // Search Filter TextField
    val searchField = new TextField() {
      promptText = "🔍 Search by Name or IC Number..."
      prefWidth = 300
    }

    // Filter logic update function
    searchField.text.onChange { (_, _, newValue) =>
      val query = newValue.trim.toLowerCase
      observableRecords.clear()
      if (query.isEmpty) {
        observableRecords ++= allRecordsList
      } else {
        val filtered = allRecordsList.filter { r =>
          r.applicant.name.toLowerCase.contains(query) ||
            r.applicant.icNumber.toLowerCase.contains(query)
        }
        observableRecords ++= filtered
      }
    }

    // TableView Control Construction
    val table = new TableView[ApplicationRecord](observableRecords) {

      columns ++= List(

        new TableColumn[ApplicationRecord, String]("Applicant Name") {
          prefWidth = 180
          cellValueFactory = cellData =>
            StringProperty(cellData.value.applicant.name)
        },

        new TableColumn[ApplicationRecord, String]("IC Number") {
          prefWidth = 140
          cellValueFactory = cellData =>
            StringProperty(cellData.value.applicant.icNumber)
        },

        new TableColumn[ApplicationRecord, String]("Age") {
          prefWidth = 70
          cellValueFactory = cellData =>
            StringProperty(cellData.value.applicant.age.toString)
        },

        new TableColumn[ApplicationRecord, String]("Income (RM)") {
          prefWidth = 120
          cellValueFactory = cellData =>
            StringProperty(f"${cellData.value.applicant.monthlyIncome}%.2f")
        },

        new TableColumn[ApplicationRecord, String]("Qualified Subsidies") {
          prefWidth = 260
          cellValueFactory = cellData =>
            StringProperty(
              if (cellData.value.eligibleSubsidies.isEmpty) "None"
              else cellData.value.eligibleSubsidies.map(_.name).mkString(", ")
            )
        },

        new TableColumn[ApplicationRecord, String]("Total Benefit (RM)") {
          prefWidth = 140
          cellValueFactory = cellData =>
            StringProperty(f"${cellData.value.totalBenefit}%.2f")
        }

      )

      columnResizePolicy = TableView.ConstrainedResizePolicy
    }

    new Scene(950, 650) {

      root = new BorderPane {

        padding = Insets(25)
        style = "-fx-background-color: #f8fafc;"

        // Top Section: Title & Search Filter Bar
        top = new VBox {

          alignment = Pos.Center
          spacing = 15
          padding = Insets(0, 0, 15, 0)

          children = Seq(

            new Label("📊 Application Records Registry") {
              font = Font.font("System", FontWeight.Bold, 26)
              style = "-fx-text-fill: #1e293b;"
            },

            new HBox {
              alignment = Pos.Center
              spacing = 15
              children = Seq(
                searchField,
                new Label(s"Total Records: ${allRecordsList.length}") {
                  font = Font.font("System", FontWeight.SemiBold, 14)
                  style = "-fx-text-fill: #475569;"
                }
              )
            }

          )

        }

        // Center Section: Table
        center = table

        // Bottom Section: Summary & Action Buttons
        bottom = new VBox {

          alignment = Pos.Center
          spacing = 15
          padding = Insets(15, 0, 0, 0)

          children = Seq(

            // Summary Stats Bar
            new HBox {
              alignment = Pos.Center
              spacing = 25
              padding = Insets(10)
              style =
                "-fx-background-color: #ffffff; -fx-background-radius: 8px; -fx-border-color: #e2e8f0; -fx-border-radius: 8px;"

              children = Seq(
                new Label(s"Total Applications: ${allRecordsList.length}") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style = "-fx-text-fill: #0f172a;"
                },
                new Label(f"Cumulative Benefits Disbursed: RM ${ApplicantRepository.getTotalDisbursedBenefits}%.2f") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style = "-fx-text-fill: #16a34a;"
                }
              )
            },

            // Action Buttons
            new HBox {

              alignment = Pos.Center
              spacing = 20

              children = Seq(

                // Back Button
                new Button("⬅️ Back to Home") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style =
                    "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 8px 18px; -fx-cursor: hand;"
                  onAction = handle { SceneManager.showHome() }
                },

                // Clear Records Button with confirmation alert
                new Button("🗑️ Clear All Records") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style =
                    "-fx-background-color: #dc2626; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 8px 18px; -fx-cursor: hand;"
                  onAction = handle {
                    val alert = new Alert(Alert.AlertType.Confirmation) {
                      title = "Confirm Deletion"
                      headerText = "Clear History Records"
                      contentText = "Are you sure you want to delete all stored application records? This action cannot be undone."
                    }
                    val response = alert.showAndWait()
                    if (response.contains(ButtonType.OK)) {
                      ApplicantRepository.clearRecords()
                      SceneManager.showRecords() // Refresh view
                    }
                  }
                }

              )

            }

          )

        }

      }

    }

  }

}