package com.github.willchinelato.contacts.layered.api

import com.github.willchinelato.contacts.layered.data.ContactRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/layered/contacts")
class ContractController(val repository: ContactRepository) {

  @GetMapping(params = ["type=all"])
  fun all(): List<ContactResponse> =
    repository.findAll().map { contact -> ContactResponse(contact.toDomain(), contact.id!!) }

  @GetMapping(params = ["type=names"])
  fun names(): List<ContactNameResponse> =
    repository.findAll().map { contact -> ContactNameResponse(contact.toDomain()) }

}
