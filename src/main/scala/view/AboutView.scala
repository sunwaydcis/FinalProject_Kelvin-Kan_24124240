package view

import scalafx.Includes.*
import scalafx.geometry.{Insets, Pos}
import scalafx.scene.Scene
import scalafx.scene.control.{Button, Label, ScrollPane}
import scalafx.scene.layout.{HBox, VBox}
import scalafx.scene.text.{Font, FontWeight}
import util.SceneManager

/**
 * ============================================================================
 * VIEW COMPONENT: AboutView
 * ============================================================================
 * VIVA EXPLANATION / CONCEPTS:
 * 1. ScrollPane UI Container:
 *    - Wraps a VBox layout node to allow scrolling when UI content exceeds screen height.
 * 2. Documentation & System Guide:
 *    - Provides a full breakdown of subsidy eligibility rules and underlying OOP architecture.
 * ============================================================================
 */
object AboutView {

  def createScene(): Scene = {

    new Scene(950, 650) {

      root = new ScrollPane {

        fitToWidth = true
        style = "-fx-background: #f8fafc; -fx-background-color: #f8fafc;"

        content = new VBox {

          spacing = 20
          padding = Insets(30)
          alignment = Pos.TopCenter

          children = Seq(

            // Header Section
            new Label("ℹ️ About Subsidy Eligibility Calculator") {
              font = Font.font("System", FontWeight.Bold, 26)
              style = "-fx-text-fill: #1e293b;"
            },

            new Label("System Overview & Subsidy Policy Rules Guide") {
              font = Font.font("System", FontWeight.Normal, 14)
              style = "-fx-text-fill: #64748b;"
            },

            // Card 1: System Purpose
            new VBox {
              spacing = 10
              padding = Insets(20)
              style =
                "-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e2e8f0; -fx-border-radius: 10px;"
              children = Seq(
                new Label("📌 System Purpose & Scope") {
                  font = Font.font("System", FontWeight.Bold, 16)
                  style = "-fx-text-fill: #2563eb;"
                },
                new Label(
                  "This application evaluates citizen applicant profiles against Malaysian government assistance schemes " +
                    "to compute entitlement benefits dynamically. It demonstrates Object-Oriented Programming (OOP) principles, " +
                    "functional programming combinators, CSV file persistence, and graphical user interface design using ScalaFX."
                ) {
                  font = Font.font("System", FontWeight.Normal, 13)
                  wrapText = true
                  style = "-fx-text-fill: #334155;"
                }
              )
            },

            // Card 2: Subsidy Schemes Summary
            new VBox {
              spacing = 12
              padding = Insets(20)
              style =
                "-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e2e8f0; -fx-border-radius: 10px;"
              children = Seq(
                new Label("💡 Available Subsidy Schemes & Qualification Rules") {
                  font = Font.font("System", FontWeight.Bold, 16)
                  style = "-fx-text-fill: #0284c7;"
                },
                new Label("1. B40 Financial Assistance (FinancialAid)") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style = "-fx-text-fill: #0f172a;"
                },
                new Label("   • Criteria: Monthly Household Income < RM 3,000.00\n   • Benefit Payout: RM 500.00 / month") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #475569;"
                },
                new Label("2. Education Support Grant (EducationAid)") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style = "-fx-text-fill: #0f172a;"
                },
                new Label("   • Criteria: Number of Dependents ≥ 3\n   • Benefit Payout: RM 300.00 / month") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #475569;"
                },
                new Label("3. Disability Living Allowance (DisabilityAid)") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style = "-fx-text-fill: #0f172a;"
                },
                new Label("   • Criteria: Registered Person with Disability (OKU Status = True)\n   • Benefit Payout: RM 400.00 / month") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #475569;"
                },
                new Label("4. Senior Citizen Assistance (SeniorAid)") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style = "-fx-text-fill: #0f172a;"
                },
                new Label("   • Criteria: Applicant Age ≥ 60 years old\n   • Benefit Payout: RM 350.00 / month") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #475569;"
                }
              )
            },

            // Card 3: Key Technical Concepts for Viva
            new VBox {
              spacing = 10
              padding = Insets(20)
              style =
                "-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-border-color: #e2e8f0; -fx-border-radius: 10px;"
              children = Seq(
                new Label("🎓 Key Object-Oriented Principles Used") {
                  font = Font.font("System", FontWeight.Bold, 16)
                  style = "-fx-text-fill: #16a34a;"
                },
                new Label("• Abstraction: Abstract base class 'Person' defining core attributes and displayInfo() contract.") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #334155;"
                },
                new Label("• Inheritance: Subclass 'Applicant extends Person' inheriting base parameters and overriding methods.") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #334155;"
                },
                new Label("• Polymorphism: Trait 'Subsidy' implemented by 4 distinct classes each defining custom isEligible() rules.") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #334155;"
                },
                new Label("• Case Class & Encapsulation: ApplicationRecord case class grouping immutable evaluation state.") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #334155;"
                },
                new Label("• Singleton Pattern: 'ApplicantRepository' and 'SceneManager' as single instance objects.") {
                  font = Font.font("System", FontWeight.Normal, 13)
                  style = "-fx-text-fill: #334155;"
                }
              )
            },

            // Navigation Action
            new HBox {
              alignment = Pos.Center
              padding = Insets(10)
              children = Seq(
                new Button("⬅️ Back to Home") {
                  font = Font.font("System", FontWeight.Bold, 14)
                  style =
                    "-fx-background-color: #2563eb; -fx-text-fill: white; -fx-background-radius: 6px; -fx-padding: 10px 24px; -fx-cursor: hand;"
                  onAction = handle { SceneManager.showHome() }
                }
              )
            }

          )

        }

      }

    }

  }

}