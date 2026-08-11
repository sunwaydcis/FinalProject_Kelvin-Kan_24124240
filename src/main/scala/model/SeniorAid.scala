package model

/**
 * Concrete Subsidy: Senior Citizen Assistance
 * Rule: Applicant age must be 60 or above.
 * Amount: RM 350.00
 */
class SeniorAid extends Subsidy {

  override val name: String = "Senior Citizen Assistance"

  override val amount: Double = 350.00

  // Eligibility check logic
  override def isEligible(applicant: Applicant): Boolean = {
    applicant.age >= 60
  }

}