package io.spring.application;

import static org.junit.jupiter.api.Assertions.*;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.junit.jupiter.api.Test;

public class DateTimeCursorTest {

  @Test
  public void should_serialize_to_millis_string() {
    DateTime dateTime = new DateTime(2020, 6, 15, 10, 30, 0, DateTimeZone.UTC);
    DateTimeCursor cursor = new DateTimeCursor(dateTime);
    assertEquals(String.valueOf(dateTime.getMillis()), cursor.toString());
  }

  @Test
  public void should_parse_millis_string_to_datetime() {
    DateTime original = new DateTime(2020, 6, 15, 10, 30, 0, DateTimeZone.UTC);
    String millis = String.valueOf(original.getMillis());
    DateTime parsed = DateTimeCursor.parse(millis);
    assertNotNull(parsed);
    assertEquals(original.getMillis(), parsed.getMillis());
  }

  @Test
  public void should_return_null_for_null_cursor() {
    assertNull(DateTimeCursor.parse(null));
  }

  @Test
  public void should_roundtrip_through_toString_and_parse() {
    DateTime dateTime = new DateTime(2021, 3, 20, 14, 0, 0, DateTimeZone.UTC);
    DateTimeCursor cursor = new DateTimeCursor(dateTime);
    String serialized = cursor.toString();
    DateTime parsed = DateTimeCursor.parse(serialized);
    assertEquals(dateTime.getMillis(), parsed.getMillis());
  }
}
