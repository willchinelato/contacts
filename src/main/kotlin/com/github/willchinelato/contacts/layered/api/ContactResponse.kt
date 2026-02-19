package com.github.willchinelato.contacts.layered.api

import com.github.willchinelato.contacts.configuration.ClockProvider
import com.github.willchinelato.contacts.layered.model.Contact
import java.time.LocalDate

data class ContactResponse(
  val id: Long,
  val name: String,
  val email: String,
  val birthDate: String,
  val age: Int
) {

  constructor(contact: Contact, id: Long) : this(
    id = id,
    name = contact.name,
    email = contact.email.toString(),
    birthDate = contact.birthDate.toString(),
    age = contact.age(LocalDate.now(ClockProvider.get()))
  )

}
