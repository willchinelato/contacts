package com.github.willchinelato.contacts.monolith.model

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class EmailMonoTest {

  @Test
  fun `should fail to create an email`() {
    assertThrows<IllegalArgumentException> { EmailMono.Companion.of("invalid-at-gmail.com") }
  }

  @Test
  fun `should successfully create an email`() {
    val rawEmail = "heather.mason@hotmail.com"
    assertEquals(rawEmail, EmailMono.Companion.of(rawEmail).toString())
  }

  @ParameterizedTest(name = "email {0} is trusted? {1}")
  @CsvSource(value = ["heather.mason@hotmail.com, true", "heather.mason@temp-mail.org, false", "heather.mason@disposable-mail.net, false"])
  fun `should check if emails domains names are trusted`(email: String, expectedValid: Boolean) {
    assertEquals(expectedValid, EmailMono.Companion.of(email).isTrusted())
  }

}
