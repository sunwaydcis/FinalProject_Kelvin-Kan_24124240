package util

import scalafx.application.JFXApp3
import scalafx.scene.Scene
import scala.compiletime.uninitialized
import view._

/**
 * ============================================================================
 * SCENE NAVIGATION CONTROLLER: SceneManager
 * ============================================================================
 * VIVA EXPLANATION / CONCEPTS:
 * 1. Singleton Controller Pattern:
 *    - Centralizes scene switching logic so individual view components don't
 *      need to manage JavaFX Stage references directly.
 * 2. Stage & Scene Manipulation:
 *    - JavaFX updates the displayed screen by replacing the primary stage's
 *      current 'scene' property with a newly constructed Scene object.
 * ============================================================================
 */
object SceneManager {

  private var primaryStage: JFXApp3.PrimaryStage = uninitialized

  /**
   * Initializes the primary stage reference.
   */
  def setStage(stage: JFXApp3.PrimaryStage): Unit = {
    primaryStage = stage
  }

  /**
   * Switches to Home Dashboard screen.
   */
  def showHome(): Unit = {
    primaryStage.scene = HomeView.createScene()
  }

  /**
   * Switches to Applicant Form Registration screen.
   */
  def showApplicantForm(): Unit = {
    primaryStage.scene = ApplicantFormView.createScene()
  }

  /**
   * Switches to Calculation Results screen.
   */
  def showResult(): Unit = {
    primaryStage.scene = ResultView.createScene()
  }

  /**
   * Switches to Historical Records table screen.
   */
  def showRecords(): Unit = {
    primaryStage.scene = RecordsView.createScene()
  }

  /**
   * Switches to About System information screen.
   */
  def showAbout(): Unit = {
    primaryStage.scene = AboutView.createScene()
  }

}