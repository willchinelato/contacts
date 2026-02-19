package com.github.willchinelato.contacts.layered.api

import com.github.willchinelato.contacts.configuration.ClockProvider
import com.github.willchinelato.contacts.layered.data.ContactEntity
import com.github.willchinelato.contacts.layered.data.ContactRepository
import com.github.willchinelato.contacts.layered.model.Contact
import com.github.willchinelato.contacts.layered.model.Email
import com.github.willchinelato.contacts.support.Containers
import org.assertj.core.api.Assertions
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.testcontainers.context.ImportTestcontainers
import org.springframework.core.ParameterizedTypeReference
import org.springframework.http.MediaType
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.test.web.servlet.client.RestTestClient
import org.springframework.web.util.UriBuilder
import java.net.URI
import java.time.LocalDate
import java.time.Month
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ImportTestcontainers(Containers::class)
class ContactControllerTests {

  @Autowired
  private lateinit var repository: ContactRepository

  @Autowired
  private lateinit var jdbcTemplate: JdbcTemplate

  lateinit var client: RestTestClient

  private val controllerUrl = "/layered/contacts"
  private val tableName = "layered_contacts"

  @BeforeEach
  fun setUp() {
    client = RestTestClient.bindToController(ContractController(repository)).build()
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
      .expectBody(bodyType<ContactResponse>())
      .consumeWith { result ->
        assertNotNull(result.responseBody)
        assertTrue(result.responseBody!!.isEmpty())
      }
  }

  @Test
  fun `should return no contacts names`() {
    client
      .get()
      .uri { builder -> buildUri(builder, "names") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody(bodyType<ContactNameResponse>())
      .consumeWith { result ->
        assertNotNull(result.responseBody)
        assertTrue(result.responseBody!!.isEmpty())
      }
  }

  @Test
  fun `should return a single contact`() {
    val contact = Contact(
      "Claudia Wolf",
      Email.of("claudia.wolf@hotmail.com"),
      LocalDate.of(1974, Month.APRIL, 2)
    )

    val entity = ContactEntity(contact)
    repository.save(entity)

    client
      .get()
      .uri { builder -> buildUri(builder, "all") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody(bodyType<ContactResponse>())
      .consumeWith { result ->
        assertNotNull(result.responseBody)
        assertTrue(result.responseBody!!.isNotEmpty())

        val firstItem = result.responseBody!!.first()
        assertEquals(entity.id, firstItem.id)
        assertEquals(contact.name, firstItem.name)
        assertEquals(contact.email, Email.of(firstItem.email))
        assertEquals(contact.birthDate, LocalDate.parse(firstItem.birthDate))
        assertEquals(contact.age(LocalDate.now(ClockProvider.get())), firstItem.age)
      }
  }

  @Test
  fun `should return all contacts`() {
    val entities = setOf(
      ContactEntity(
        Contact(
          "Douglas Cartland",
          Email.of("douglas.cartland@outlook.com"),
          LocalDate.of(1971, Month.JUNE, 19)
        )
      ),
      ContactEntity(
        Contact(
          "Vincent Smith",
          Email.of("vincent.smith@gmail.com"),
          LocalDate.of(1983, Month.AUGUST, 22)
        )
      ),
      ContactEntity(
        Contact(
          "Robbie the Rabbit",
          Email.of("robbierabit@icloud.com"),
          LocalDate.of(2003, Month.MAY, 23)
        )
      )
    )

    repository.saveAll(entities)

    client
      .get()
      .uri { builder -> buildUri(builder, "all") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody(bodyType<ContactResponse>())
      .consumeWith { result ->
        assertNotNull(result.responseBody)
        assertEquals(entities.size, result.responseBody!!.size)
        Assertions.assertThat(result.responseBody!!.map { it.name }).containsAll(entities.map { it.name })
      }
  }

  @Test
  fun `should return all contacts names`() {
    val entities = setOf(
      ContactEntity(
        Contact(
          "Eddie Dombrowski",
          Email.of("eddie.dombrowski@gmail.com"),
          LocalDate.of(1994, Month.FEBRUARY, 8)
        )
      ),
      ContactEntity(
        Contact(
          "Angela Orosco",
          Email.of("angela.orosco@hotmail.com"),
          LocalDate.of(1991, Month.MARCH, 13)
        )
      )
    )

    repository.saveAll(entities)

    client
      .get()
      .uri { builder -> buildUri(builder, "names") }
      .accept(MediaType.APPLICATION_JSON)
      .exchange()
      .expectStatus().isOk
      .expectBody(bodyType<ContactNameResponse>())
      .consumeWith { result ->
        assertNotNull(result.responseBody)
        assertEquals(entities.size, result.responseBody!!.size)
        Assertions.assertThat(result.responseBody!!.map { it.name }).containsAll(entities.map { it.name })
      }
  }

  private fun buildUri(builder: UriBuilder?, type: String): URI {
    return builder!!.path(controllerUrl).queryParam("type", type).build()
  }

  private inline fun <reified T> bodyType(): ParameterizedTypeReference<List<T>> =
    object : ParameterizedTypeReference<List<T>>() {}

}
