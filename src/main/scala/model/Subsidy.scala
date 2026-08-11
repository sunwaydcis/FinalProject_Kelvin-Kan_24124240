package model

/**
 * ============================================================================
 * TRAIT: Subsidy
 * ============================================================================
 * VIVA EXPLANATION / OOP CONCEPTS:
 * 1. Trait:
 *    - In Scala, a 'trait' is similar to an Interface in Java. It defines a set
 *      of abstract members that implementing classes must define.
 * 2. Polymorphism:
 *    - The method 'isEligible(applicant: Applicant): Boolean' allows different
 *      subsidies (FinancialAid, EducationAid, etc.) to define their own custom logic.
 * ============================================================================
 */
trait Subsidy {

  // Name of the government subsidy program
  def name: String

  // Financial payout amount in Ringgit Malaysia (RM)
  def amount: Double

  // Abstract rule evaluation method returning true if applicant qualifies
  def isEligible(applicant: Applicant): Boolean

}