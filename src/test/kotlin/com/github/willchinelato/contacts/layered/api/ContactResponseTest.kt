package com.github.willchinelato.contacts.layered.api

import com.github.willchinelato.contacts.configuration.ClockProvider
import com.github.willchinelato.contacts.layered.model.Contact
import com.github.willchinelato.contacts.layered.model.Email
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.Month
import kotlin.test.assertEquals

class ContactResponseTest {

  @BeforeEach
  fun setUp() {
    ClockProvider.setFixedNow()
  }

  @AfterEach
  fun tearDown() {
    ClockProvider.reset()
  }

  @Test
  fun `should create a response`() {
    val domain = Contact(
      "Dahlia Gillespie",
      Email.of("dahlia.gillespie@aol.com"),
      LocalDate.of(1967, Month.DECEMBER, 3)
    )
    val response = ContactResponse(domain, 46L)

    assertEquals(domain.name, response.name)
    assertEquals(domain.email, Email.of(response.email))
    assertEquals(domain.age(LocalDate.now(ClockProvider.get())), response.age)
    assertEquals(domain.birthDate, LocalDate.parse(response.birthDate))
  }

}
