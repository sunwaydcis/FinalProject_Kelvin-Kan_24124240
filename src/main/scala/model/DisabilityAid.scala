package model

/**
 * Concrete Subsidy: Disability Living Allowance
 * Rule: Applicant must have disabilityStatus set to true.
 * Amount: RM 400.00
 */
class DisabilityAid extends Subsidy {

  override val name: String = "Disability Living Allowance"

  override val amount: Double = 400.00

  // Eligibility check logic
  override def isEligible(applicant: Applicant): Boolean = {
    applicant.disabilityStatus
  }

}