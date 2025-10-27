package se.belinda.lunch.visalunch.lunch;

import io.soabase.recordbuilder.core.RecordBuilder;

@RecordBuilder
public record LunchRecord(String datum,
                          String beskrivning) {
}
