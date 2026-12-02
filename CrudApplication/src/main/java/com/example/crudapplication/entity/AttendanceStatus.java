package com.example.crudapplication.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Allowed attendance statuses for an employee attendance record.
 */
public enum AttendanceStatus {
    PRESENT("Present"),
    ABSENT("Absent"),
    HALF_DAY("Half-Day"),
    LEAVE("Leave");

    private final String label;

    AttendanceStatus(String label) {
        this.label = label;
    }

    @JsonValue
    public String getLabel() {
        return label;
    }

    /**
     * Parses either the display label (e.g. "Half-Day") or enum name (e.g. "HALF_DAY"), case-insensitively.
     */
    @JsonCreator
    public static AttendanceStatus fromValue(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        String normalized = value.trim();
        for (AttendanceStatus status : values()) {
            if (status.label.equalsIgnoreCase(normalized) || status.name().equalsIgnoreCase(normalized)) {
                return status;
            }
        }
        throw new IllegalArgumentException(
                "Invalid attendance status '" + value + "'. Allowed values: Present, Absent, Half-Day, Leave");
    }
}
