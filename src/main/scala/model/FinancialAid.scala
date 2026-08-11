package model

/**
 * Concrete Subsidy: B40 Financial Assistance
 * Rule: Monthly income must be strictly less than RM 3,000.
 * Amount: RM 500.00
 */
class FinancialAid extends Subsidy {

  override val name: String = "B40 Financial Assistance"

  override val amount: Double = 500.00

  // Eligibility check logic
  override def isEligible(applicant: Applicant): Boolean = {
    applicant.monthlyIncome < 3000.0
  }

}