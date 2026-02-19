package com.github.willchinelato.contacts.layered.model

data class Email(
  val localPart: String,
  val domainName: String
) {

  override fun toString(): String =
    "$localPart@$domainName"

  fun isTrusted(): Boolean =
    TRUSTED_DOMAINS.contains(domainName.lowercase())

  companion object {

    private val TRUSTED_DOMAINS = setOf("gmail.com", "hotmail.com", "icloud.com", "outlook.com", "yahoo.com")

    fun of(raw: String): Email {
      if (!raw.contains('@')) {
        throw IllegalArgumentException("Invalid email format: $raw")
      }

      val parts = raw.split("@")
      return Email(parts[0], parts[1])
    }

  }

}
