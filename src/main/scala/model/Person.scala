package model

/**
 * ============================================================================
 * ABSTRACT CLASS: Person
 * ============================================================================
 * VIVA EXPLANATION / OOP CONCEPTS:
 * 1. Abstraction:
 *    - An 'abstract class' cannot be instantiated directly using 'new Person(...)'.
 *    - It acts as a base blueprint for specific sub-types (e.g., Applicant).
 * 2. Constructor Parameters & Encapsulation:
 *    - 'val name: String', 'val icNumber: String', 'val age: Int' define public read-only properties.
 * 3. Abstract Method (displayInfo):
 *    - Has no method body in Person. Any concrete subclass extending Person MUST
 *      provide an implementation for displayInfo().
 * ============================================================================
 */
abstract class Person(
                       val name: String,
                       val icNumber: String,
                       val age: Int
                     ) {

  // Abstract method to be overridden by subclasses
  def displayInfo(): String

}