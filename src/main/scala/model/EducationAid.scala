package model

/**
 * Concrete Subsidy: PTPTN Education Support Grant
 * Rule: Applicant must be a registered Student OR have at least 1 dependent.
 * PTPTN Entitlement Amount: RM 600.00 / month
 * 
 * OOP CONCEPTS:
 * 1. Concrete Trait Implementation: Implements abstract members defined in Subsidy.
 * 2. Domain Rule Logic: Encapsulates PTPTN education qualification criteria.
 */
class EducationAid extends Subsidy {

  override val name: String = "PTPTN Education Subsidy"

  // Standard PTPTN education assistance benefit tier (RM 600.00 / month)
  override val amount: Double = 600.00

  /**
   * Evaluates qualification under PTPTN education support criteria:
   * Returns true if applicant is a registered student OR supports at least 1 dependent.
   */
  override def isEligible(applicant: Applicant): Boolean = {
    applicant.employmentStatus == "Student" || applicant.dependents >= 1
  }

}