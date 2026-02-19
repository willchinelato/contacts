package com.github.willchinelato.contacts.layered.data

import org.springframework.data.repository.CrudRepository

interface ContactRepository : CrudRepository<ContactEntity, Long> {}
