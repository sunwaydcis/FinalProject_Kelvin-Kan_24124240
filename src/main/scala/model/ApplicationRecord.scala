package model

/**
 * ============================================================================
 * CASE CLASS: ApplicationRecord
 * ============================================================================
 * VIVA EXPLANATION / OOP CONCEPTS:
 * 1. Case Class in Scala:
 *    - Automatically generates accessor methods for constructor parameters.
 *    - Provides built-in immutability (val by default).
 *    - Auto-generates toString(), equals(), hashCode(), and copy() methods.
 *    - Can be instantiated without the 'new' keyword (e.g. ApplicationRecord(...)).
 * 2. Purpose:
 *    - Bundles an Applicant instance, their qualified List[Subsidy], and total benefit.
 * ============================================================================
 */
case class ApplicationRecord(
                               applicant: Applicant,
                               eligibleSubsidies: List[Subsidy],
                               totalBenefit: Double
                             )