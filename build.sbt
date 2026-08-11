ThisBuild / scalaVersion := "3.8.4"
ThisBuild / version := "1.0.0"

val javaFXModules = Seq("base", "controls", "fxml", "graphics")

lazy val root = (project in file("."))
  .settings(
    name := "FinalProject_24124240",
    scalacOptions ++= Seq("-Wconf:msg=Implicit parameters should be provided with a using clause:s"),
    libraryDependencies ++= Seq(
      "org.scalafx" %% "scalafx" % "26.0.0-R38"
   )
  )  
