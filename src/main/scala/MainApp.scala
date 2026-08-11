import scalafx.application.JFXApp3
import util.SceneManager

/**
 * ============================================================================
 * MAIN APPLICATION ENTRY POINT (MainApp)
 * ============================================================================
 * VIVA EXPLANATION / OOP CONCEPTS:
 * 1. Singleton Object (object MainApp):
 *    - In Scala, 'object' defines a singleton instance (a class that has exactly
 *      one instance). It replaces Java's static 'main' method.
 * 2. Inheritance (extends JFXApp3):
 *    - JFXApp3 is the base class provided by ScalaFX for JavaFX application lifecycle management.
 *    - By extending JFXApp3, MainApp gains access to the 'stage' property and 'start()' lifecycle method.
 * 3. PrimaryStage & Scene Graph:
 *    - JavaFX/ScalaFX UI uses a Stage (the outer window) and Scenes (the content inside the stage).
 * ============================================================================
 */
object MainApp extends JFXApp3 {

  // The start() method is called automatically when the ScalaFX application launches.
  override def start(): Unit = {

    // Configure the main window (Primary Stage)
    stage = new JFXApp3.PrimaryStage {
      title = "Subsidy Eligibility Calculator - Government Assistance Portal"
      width = 950
      height = 650
      resizable = true
    }

    // Register the primary stage with our SceneManager controller
    SceneManager.setStage(stage)

    // Display the initial Home View screen
    SceneManager.showHome()

  }

}