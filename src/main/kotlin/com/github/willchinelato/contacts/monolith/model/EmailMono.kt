package com.github.willchinelato.contacts.monolith.model

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonValue

data class EmailMono(
  val localPart: String,
  val domainName: String
) {

  @JsonValue
  override fun toString(): String =
    "$localPart@$domainName"

  fun isTrusted(): Boolean =
    TRUSTED_DOMAINS.contains(domainName.lowercase())

  companion object {

    private val TRUSTED_DOMAINS = setOf("gmail.com", "hotmail.com", "icloud.com", "outlook.com", "yahoo.com")

    @JsonCreator
    fun of(raw: String): EmailMono {
      if (!raw.contains('@')) {
        throw IllegalArgumentException("Invalid email format: $raw")
      }

      val parts = raw.split("@")
      return EmailMono(parts[0], parts[1])
    }

  }

}
