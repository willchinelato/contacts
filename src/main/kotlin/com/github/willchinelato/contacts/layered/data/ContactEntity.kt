package com.github.willchinelato.contacts.layered.data

import com.github.willchinelato.contacts.layered.model.Contact
import com.github.willchinelato.contacts.layered.model.Email
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "layered_contacts")
class ContactEntity(
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  var id: Long? = null,

  @Column(nullable = false)
  var name: String? = null,

  @Column(nullable = false)
  var email: String? = null,

  @Column(nullable = false)
  var birthDate: LocalDate? = null
) {

  constructor(contact: Contact) : this(
    name = contact.name,
    email = contact.email.toString(),
    birthDate = contact.birthDate
  )

  fun toDomain(): Contact =
    Contact(name!!, Email.of(email!!), birthDate!!)

}
