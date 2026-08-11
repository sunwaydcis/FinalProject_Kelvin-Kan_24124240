package service

import model._

/**
 * ============================================================================
 * SERVICE CLASS: EligibilityCalculator
 * ============================================================================
 * VIVA EXPLANATION / FUNCTIONAL PROGRAMMING CONCEPTS:
 * 1. Decoupling Business Logic:
 *    - Keeps calculation rules separate from the UI views (MVC design pattern).
 * 2. Higher-Order Functions & Collection API:
 *    - 'subsidies.filter(_.isEligible(applicant))': Passes a predicate function to filter items.
 *    - '.map(_.amount)': Transforms a List[Subsidy] into a List[Double] containing amounts.
 *    - '.sum': Sums up all numbers in the List[Double].
 * ============================================================================
 */
class EligibilityCalculator {

  // Registered list of all available subsidy programs
  private val subsidies: List[Subsidy] = List(
    new FinancialAid(),
    new EducationAid(),
    new DisabilityAid(),
    new SeniorAid()
  )

  /**
   * Filters and returns all subsidies for which the given applicant qualifies.
   */
  def getEligibleSubsidies(applicant: Applicant): List[Subsidy] = {
    subsidies.filter(_.isEligible(applicant))
  }

  /**
   * Calculates the total financial benefit amount (RM) across all qualified subsidies.
   */
  def calculateTotalBenefit(applicant: Applicant): Double = {
    getEligibleSubsidies(applicant)
      .map(_.amount)
      .sum
  }

}