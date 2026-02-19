package com.github.willchinelato.contacts.monolith.data

import com.github.willchinelato.contacts.monolith.model.ContactMono
import org.springframework.data.repository.CrudRepository

interface ContactMonoRepository : CrudRepository<ContactMono, Long> {}
