package com.github.willchinelato.contacts.layered.api

import com.github.willchinelato.contacts.layered.model.Contact

data class ContactNameResponse(
  val name: String
) {

  constructor(contact: Contact) : this(
    contact.name
  )

}
