package com.github.willchinelato.contacts.layered.model

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class EmailTest {

  @Test
  fun `should fail to create an email`() {
    assertThrows<IllegalArgumentException> { Email.of("invalid-at-gmail.com") }
  }

  @Test
  fun `should successfully create an email`() {
    val rawEmail = "heather.mason@hotmail.com"
    assertEquals(rawEmail, Email.of(rawEmail).toString())
  }

  @ParameterizedTest(name = "email {0} is trusted? {1}")
  @CsvSource(value = ["heather.mason@hotmail.com, true", "heather.mason@temp-mail.org, false", "heather.mason@disposable-mail.net, false"])
  fun `should check if emails domains names are trusted`(email: String, expectedValid: Boolean) {
    assertEquals(expectedValid, Email.of(email).isTrusted())
  }

}
