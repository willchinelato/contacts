package com.github.willchinelato.contacts.monolith.data

import com.github.willchinelato.contacts.monolith.model.EmailMono
import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter

@Converter
class EmailMonoConverter : AttributeConverter<EmailMono, String> {

  override fun convertToDatabaseColumn(attribute: EmailMono): String =
    attribute.toString()

  override fun convertToEntityAttribute(dbData: String): EmailMono =
    EmailMono.of(dbData)

}
