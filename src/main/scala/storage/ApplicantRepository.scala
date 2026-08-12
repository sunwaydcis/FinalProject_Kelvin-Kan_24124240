package storage

import model._
import scala.collection.mutable.ListBuffer
import java.io.{File, PrintWriter}
import scala.io.Source

/**
 * ============================================================================
 * SINGLETON STORAGE REPOSITORY: ApplicantRepository
 * ============================================================================
 * OOP CONCEPTS:
 * 1. Singleton Object (object ApplicantRepository):
 *    - Serves as a single, shared data access layer across the entire app.
 * 2. Mutable Collection (ListBuffer):
 *    - Used internally to allow adding/clearing records efficiently before exposing as List.
 * 3. File I/O & CSV Persistence:
 *    - Writes records to 'records.csv' using java.io.PrintWriter.
 *    - Reads records using scala.io.Source.fromFile with line splitting and pattern matching.
 * 4. Summary Statistics:
 *    - Helper methods for total records and total financial benefits.
 * ============================================================================
 */
object ApplicantRepository {

  private val fileName = "records.csv"

  // Internal mutable buffer to store application records in memory
  private val records = ListBuffer[ApplicationRecord]()

  // Automatically load existing records from CSV when the singleton object is accessed
  loadFromFile()

  /**
   * Adds a new record to the list buffer and persists to CSV file.
   */
  def addRecord(record: ApplicationRecord): Unit = {
    records += record
    saveToFile()
  }

  /**
   * Returns an immutable List of all stored records.
   */
  def getAllRecords: List[ApplicationRecord] = {
    records.toList
  }

  /**
   * Clears all memory records and updates the CSV file.
   */
  def clearRecords(): Unit = {
    records.clear()
    saveToFile()
  }

  /**
   * Returns total count of applicants stored.
   */
  def getTotalRecordCount: Int = records.length

  /**
   * Returns cumulative monetary benefit disbursed across all records.
   */
  def getTotalDisbursedBenefits: Double = records.map(_.totalBenefit).sum

  /**
   * Writes all current records to CSV file.
   */
  private def saveToFile(): Unit = {
    try {
      val writer = new PrintWriter(new File(fileName))

      // CSV Header
      writer.println(
        "Name,IC Number,Age,Income,Dependents,Employment,Disability,Subsidies,Total Benefit"
      )

      records.foreach { record =>
        val subsidyStr = record.eligibleSubsidies.map(_.name).mkString("|")
        writer.println(
          s"${record.applicant.name}," +
            s"${record.applicant.icNumber}," +
            s"${record.applicant.age}," +
            s"${record.applicant.monthlyIncome}," +
            s"${record.applicant.dependents}," +
            s"${record.applicant.employmentStatus}," +
            s"${record.applicant.disabilityStatus}," +
            s"$subsidyStr," +
            s"${record.totalBenefit}"
        )
      }

      writer.close()
    } catch {
      case e: Exception =>
        println(s"Error saving to CSV file: ${e.getMessage}")
    }
  }

  /**
   * Loads historical records from CSV file.
   */
  private def loadFromFile(): Unit = {
    val file = new File(fileName)

    if (!file.exists()) return

    records.clear()

    try {
      val source = Source.fromFile(file)
      val lines = source.getLines().drop(1) // Skip CSV header row

      lines.foreach { line =>
        if (line.trim.nonEmpty) {
          try {
            val data = line.split(",")

            if (data.length >= 9) {
              val applicant = new Applicant(
                name = data(0).trim,
                icNumber = data(1).trim,
                age = data(2).trim.toInt,
                monthlyIncome = data(3).trim.toDouble,
                dependents = data(4).trim.toInt,
                employmentStatus = data(5).trim,
                disabilityStatus = data(6).trim.toBoolean
              )

              // Split subsidy names by '|' and map to concrete objects
              val subsidyNames = data(7).trim.split("\\|").toList

              val subsidies = subsidyNames.flatMap { name =>
                name.trim match {
                  case "Financial Aid" | "B40 Financial Assistance" | "B40 Subsidy" | "B40 Financial Subsidy" =>
                    Some(new FinancialAid())
                  case "Education Aid" | "Education Support Grant" | "PTPTN Education Support Grant" | "PTPTN Education Subsidy" | "Education Subsidy" =>
                    Some(new EducationAid())
                  case "Disability Aid" | "Disability Living Allowance" | "Disability Living Subsidy" | "Disability Subsidy" =>
                    Some(new DisabilityAid())
                  case "Senior Aid" | "Senior Citizen Assistance" | "Senior Citizen Subsidy" =>
                    Some(new SeniorAid())
                  case _ =>
                    None
                }
              }

              val totalBenefit = data(8).trim.toDouble

              records += ApplicationRecord(
                applicant,
                subsidies,
                totalBenefit
              )
            }
          } catch {
            case _: Exception =>
              println(s"Skipping malformed row: $line")
          }
        }
      }

      source.close()
    } catch {
      case e: Exception =>
        println(s"Error reading CSV file: ${e.getMessage}")
    }
  }

}