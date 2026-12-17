package com.team.conference.entity;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PaperStatusConverter implements AttributeConverter<PaperStatus, String> {
    @Override
    public String convertToDatabaseColumn(PaperStatus status) {
        return status == null ? null : status.getDatabaseValue();
    }

    @Override
    public PaperStatus convertToEntityAttribute(String value) {
        return value == null ? null : PaperStatus.fromDatabaseValue(value);
    }
}
