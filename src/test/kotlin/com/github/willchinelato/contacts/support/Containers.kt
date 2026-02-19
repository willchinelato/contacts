package com.github.willchinelato.contacts.support

import org.springframework.boot.testcontainers.service.connection.ServiceConnection
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.postgresql.PostgreSQLContainer

class Containers {

  companion object {

    @Container
    @ServiceConnection
    val postgres = PostgreSQLContainer("postgres:18-alpine")

  }

}
