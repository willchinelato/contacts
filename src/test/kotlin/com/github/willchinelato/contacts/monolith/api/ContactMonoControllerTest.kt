package com.github.willchinelato.contacts.monolith.api

import com.github.willchinelato.contacts.configuration.ClockProvider
import com.github.willchinelato.contacts.monolith.data.ContactMonoRepository
import com.github.willchinelato.contacts.monolith.model.ContactMono
import com.github.willchinelato.contacts.monolith.model.EmailMono
import com.github.willchinelato.contacts.support.Containers
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.testcontainers.context.ImportTestcontainers
import org.springframework.http.MediaType
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.web.servlet.client.RestTestClient
import org.springframework.web.util.UriBuilder
import java.net.URI
import java.time.LocalDate
import java.time.Month

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ImportTestcontainers(Containers::class)
class ContactMonoControllerTests {

  @Autowired
  private lateinit var repository: ContactMonoRepository

  @Autowired
  private lateinit var jdbcTemplate: JdbcTemplate

  lateinit var client: RestTestClient

  private val controllerUrl = "/monolith/contacts"
  private val tableName = "monolith_contacts"

  @BeforeEach
  fun setUp() {
    client = RestTestClient.bindToController(ContractMERController(repository)).build()
    ClockProvider.setFixedNow()
  }

  @AfterEach
  fun tearDown() {
    jdbcTemplate.update("truncate table $tableName restart identity")
    ClockProvider.reset()
  }

  @Test
  fun `should return no contacts`() {
    client
      .get()
      .uri { builder -> buildUri(builder, "all") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .json("[]")
  }

  @Test
  fun `should return no contacts names`() {
    client
      .get()
      .uri { builder -> buildUri(builder, "names") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .json("[]")
  }

  @Test
  fun `should return a single contact`() {
    val contact = ContactMono(
      "Claudia Wolf",
      EmailMono.of("claudia.wolf@hotmail.com"),
      LocalDate.of(1974, Month.APRIL, 2)
    )

    repository.save(contact)

    client
      .get()
      .uri { builder -> buildUri(builder, "all") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .jsonPath("$[0].id").isEqualTo(contact.id)
      .jsonPath("$[0].name").isEqualTo(contact.name)
      .jsonPath("$[0].email").isEqualTo(contact.email.toString())
      .jsonPath("$[0].birthDate").isEqualTo(contact.birthDate.toString())
      .jsonPath("$[0].age").isEqualTo(contact.age(LocalDate.now(ClockProvider.get())))
  }

  @Test
  fun `should return all contacts`() {
    val entities = setOf(
      ContactMono(
        "Douglas Cartland",
        EmailMono.of("douglas.cartland@outlook.com"),
        LocalDate.of(1971, Month.JUNE, 19)
      ),
      ContactMono(
        "Vincent Smith",
        EmailMono.of("vincent.smith@gmail.com"),
        LocalDate.of(1983, Month.AUGUST, 22)
      ),
      ContactMono(
        "Robbie the Rabbit",
        EmailMono.of("robbierabit@icloud.com"),
        LocalDate.of(2003, Month.MAY, 23)
      )
    )

    repository.saveAll(entities)

    client
      .get()
      .uri { builder -> buildUri(builder, "all") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .jsonPath("$[0].name").isEqualTo(entities.elementAt(0).name)
      .jsonPath("$[1].name").isEqualTo(entities.elementAt(1).name)
      .jsonPath("$[2].name").isEqualTo(entities.elementAt(2).name)
  }

  @Test
  fun `should return all contacts names`() {
    val entities = setOf(
      ContactMono(
        "Eddie Dombrowski",
        EmailMono.of("eddie.dombrowski@gmail.com"),
        LocalDate.of(1994, Month.FEBRUARY, 8)
      ),
      ContactMono(
        "Angela Orosco",
        EmailMono.of("angela.orosco@hotmail.com"),
        LocalDate.of(1991, Month.MARCH, 13)
      )
    )

    repository.saveAll(entities)

    client
      .get()
      .uri { builder -> buildUri(builder, "names") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody()
      .jsonPath("$[0].name").isEqualTo(entities.elementAt(0).name)
      .jsonPath("$[1].name").isEqualTo(entities.elementAt(1).name)
  }

  private fun buildUri(builder: UriBuilder?, type: String): URI {
    return builder!!.path(controllerUrl).queryParam("type", type).build()
  }

}
