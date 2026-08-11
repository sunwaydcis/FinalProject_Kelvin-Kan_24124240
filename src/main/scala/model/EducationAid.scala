package model

/**
 * Concrete Subsidy: Education Support Grant
 * Rule: Applicant must have 3 or more dependents.
 * Amount: RM 300.00
 */
class EducationAid extends Subsidy {

  override val name: String = "Education Support Grant"

  override val amount: Double = 300.00

  // Eligibility check logic
  override def isEligible(applicant: Applicant): Boolean = {
    applicant.dependents >= 3
  }

}