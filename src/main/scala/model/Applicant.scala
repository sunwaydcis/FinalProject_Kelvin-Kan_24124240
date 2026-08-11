package model

/**
 * ============================================================================
 * CONCRETE SUBCLASS: Applicant
 * ============================================================================
 * VIVA EXPLANATION / OOP CONCEPTS:
 * 1. Inheritance (extends Person):
 *    - Applicant inherits basic personal attributes (name, icNumber, age) from Person.
 * 2. Field Extension & Encapsulation:
 *    - Adds applicant-specific attributes: monthlyIncome, dependents, employmentStatus, disabilityStatus.
 * 3. Method Overriding (override def displayInfo):
 *    - Implements the abstract method declared in Person using 'override'.
 * 4. String Interpolation (s"..."):
 *    - Uses Scala's s"..." format to embed variable values directly into multi-line strings.
 * ============================================================================
 */
class Applicant(
                 name: String,
                 icNumber: String,
                 age: Int,
                 val monthlyIncome: Double,
                 val dependents: Int,
                 val employmentStatus: String,
                 val disabilityStatus: Boolean
               ) extends Person(name, icNumber, age) {

  // Formats and returns applicant personal details as a string display
  override def displayInfo(): String = {
    s"""
       |Applicant Information
       |---------------------
       |Name: $name
       |IC Number: $icNumber
       |Age: $age years old
       |Monthly Income: RM ${f"$monthlyIncome%.2f"}
       |Dependents: $dependents
       |Employment Status: $employmentStatus
       |Disability Status: ${if (disabilityStatus) "Yes" else "No"}
       |""".stripMargin
  }

}