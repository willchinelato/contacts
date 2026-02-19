package com.github.willchinelato.contacts.layered.api

import com.github.willchinelato.contacts.layered.model.Contact
import com.github.willchinelato.contacts.layered.model.Email
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.Month
import kotlin.test.assertEquals

class ContactNameResponseTest {

  @Test
  fun `should create a response`() {
    val contact = Contact("Lisa Garland", Email.of("lisa.garland@ymail.net"), LocalDate.of(1990, Month.SEPTEMBER, 18))
    assertEquals(contact.name, ContactNameResponse(contact).name)
  }

}
