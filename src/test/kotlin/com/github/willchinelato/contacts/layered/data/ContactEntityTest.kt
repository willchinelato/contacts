package com.github.willchinelato.contacts.layered.data

import com.github.willchinelato.contacts.layered.model.Contact
import com.github.willchinelato.contacts.layered.model.Email
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNull
import java.time.LocalDate
import java.time.Month
import kotlin.test.assertEquals

class ContactEntityTest {

  @Test
  fun `should create a new instance from a domain instance`() {
    val domain = Contact("Eileen Galvin", Email.of("eileen.galvin@gmail.com"), LocalDate.of(1993, Month.OCTOBER, 2))
    val entity = ContactEntity(domain)

    assertNull(entity.id)
    assertEquals(domain.name, entity.name)
    assertEquals(domain.email.toString(), entity.email)
    assertEquals(domain.birthDate, entity.birthDate)
  }

  @Test
  fun `should create a domain from an instance`() {
    val entity =
      ContactEntity(99L, "Henry Townshend", "henry.townshend@outlook.com", LocalDate.of(1977, Month.FEBRUARY, 27))
    val domain = entity.toDomain()

    assertEquals(entity.name, domain.name)
    assertEquals(entity.email, domain.email.toString())
    assertEquals(entity.birthDate, domain.birthDate)
  }

}
