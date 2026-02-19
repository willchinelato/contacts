package com.github.willchinelato.contacts.monolith.model

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.time.LocalDate
import java.time.Month
import kotlin.test.assertEquals

class ContactMonoTest {

  companion object {
    val NOW: LocalDate = LocalDate.of(2025, Month.NOVEMBER, 19)
  }

  @ParameterizedTest(name = "{index}: birth date is {0}, therefore age is {1}")
  @CsvSource(value = ["1996-04-12, 29", "1972-07-27, 53", "2008-11-20, 16"])
  fun `should calculate the correct age`(birthDate: String, expectedAge: Int) {
    val contact =
      ContactMono("James Sunderland", EmailMono.Companion.of("james.sunderland@gmail.com"), LocalDate.parse(birthDate))
    assertEquals(expectedAge, contact.age(NOW))
  }

}
