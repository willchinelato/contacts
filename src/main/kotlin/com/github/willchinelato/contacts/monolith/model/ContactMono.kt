package com.github.willchinelato.contacts.monolith.model

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import com.github.willchinelato.contacts.configuration.ClockProvider
import com.github.willchinelato.contacts.monolith.data.EmailMonoConverter
import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate
import java.time.Period

@Entity
@Table(name = "monolith_contacts")
class ContactMono(
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  val id: Long? = null,

  @Column(nullable = false)
  val name: String,

  @Column(nullable = false)
  @Convert(converter = EmailMonoConverter::class)
  val email: EmailMono,

  @Column(nullable = false)
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
  val birthDate: LocalDate
) {

  constructor(name: String, email: EmailMono, birthDate: LocalDate) : this(null, name, email, birthDate)

  fun age(now: LocalDate): Int =
    Period.between(birthDate, now).years

  @JsonProperty("age")
  fun currentAge(): Int =
    age(LocalDate.now(ClockProvider.get()))

}
