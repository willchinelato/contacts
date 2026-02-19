package com.github.willchinelato.contacts.layered.model

import java.time.LocalDate
import java.time.Period

data class Contact(
  val name: String,
  val email: Email,
  val birthDate: LocalDate
) {

  fun age(now: LocalDate): Int =
    Period.between(birthDate, now).years

}
