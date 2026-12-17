package com.team.conference.entity;

public enum PaperStatus {
    SUBMITTED("Submitted"),
    UNDER_REVIEW("Under Review"),
    ACCEPTED("Accepted"),
    REJECTED("Rejected");

    private final String databaseValue;

    PaperStatus(String databaseValue) { this.databaseValue = databaseValue; }

    public String getDatabaseValue() { return databaseValue; }

    public static PaperStatus fromDatabaseValue(String value) {
        for (PaperStatus status : values()) {
            if (status.databaseValue.equals(value)) return status;
        }
        throw new IllegalArgumentException("Unknown paper status: " + value);
    }
}
