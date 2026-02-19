package com.github.willchinelato.contacts.monolith.api

import com.github.willchinelato.contacts.monolith.data.ContactMonoRepository
import com.github.willchinelato.contacts.monolith.model.ContactMono
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/monolith/contacts")
class ContractMERController(val repository: ContactMonoRepository) {

  @GetMapping(params = ["type=all"])
  fun all(): List<ContactMono> =
    repository.findAll().toList()

  @GetMapping(params = ["type=names"])
  fun names(): List<ContactMono> =
    repository.findAll().toList()

}
