package com.example.employeesearch;

import java.util.List;

/**
 * A single employee record.
 */
public record Employee(
        String id,
        String name,
        String department,
        String designation,
        List<String> skills) {

    /**
     * Renders the employee as a natural-language sentence. Embedding models
     * produce better semantic vectors for sentences than for raw field dumps.
     */
    public String toSearchableText() {
        return name + " is a " + designation + " in the " + department
                + " department. Skills: " + String.join(", ", skills) + ".";
    }

    public String skillsAsString() {
        return String.join(", ", skills);
    }
}
