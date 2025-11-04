package com.example.dateAndTime;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateAndTimeApiFullDemo {

	public static void main(String[] args) {

		// 1. Getting current date and time

		LocalDate currentDate = LocalDate.now();
		LocalTime currentTime = LocalTime.now();
		LocalDateTime currentDateTime = LocalDateTime.now();
		ZonedDateTime currentZonedDateTime = ZonedDateTime.now();

		System.out.println("Current Date: " + currentDate);
		System.out.println("Current Time: " + currentTime);
		System.out.println("Current DateTime: " + currentDateTime);
		System.out.println("Current ZonedDateTime: " + currentZonedDateTime);
		System.out.println();

		// 2. Creating specific date/time
		LocalDate specificDate = LocalDate.of(1998, Month.FEBRUARY, 25);
		LocalTime specificTime = LocalTime.of(24, 00);
		LocalDateTime specificDateTime = LocalDateTime.of(specificDate, specificTime);

		System.out.println("Specific Date: " + specificDate);
		System.out.println("Specific Time: " + specificTime);
		System.out.println("Specific DateTime: " + specificDateTime);
		System.out.println();

		// 3. Date/time arithmetic
		LocalDate tomorrow = currentDate.plusDays(1);
		LocalDateTime nextWeek = currentDateTime.plusWeeks(1);
		LocalTime oneHourEarlier = currentTime.minusHours(1);

		System.out.println("Tomorrow: " + tomorrow);
		System.out.println("Next Week: " + nextWeek);
		System.out.println("One Hour Earlier: " + oneHourEarlier);
		System.out.println();

		// 4. Formatting and parsing

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyy HH:mm:ss");
		String formattedDateTime = specificDateTime.format(formatter);
		LocalDateTime parsedDateTime = LocalDateTime.parse(formattedDateTime, formatter);

		System.out.println("Formatted DateTime: " + formattedDateTime);
		System.out.println("Parsed DateTime: " + parsedDateTime);
		System.out.println();

		// 5. Time zones

		ZoneId zoneWarsaw = ZoneId.of("Europe/Warsaw");
		ZonedDateTime dateTimeInWarsaw = ZonedDateTime.now(zoneWarsaw);

		ZoneId zoneNewYork = ZoneId.of("America/New_York");
		ZonedDateTime dateTimeInNewYork = ZonedDateTime.now(zoneNewYork);

		System.out.println("Current time in Warsaw: " + dateTimeInWarsaw);
		System.out.println("Current time in New York: " + dateTimeInNewYork);
		System.out.println();

		// 6. Duration and Period between dates/times

		Duration durationBetween = Duration.between(oneHourEarlier, currentDateTime);
		Period periodBetween = Period.between(specificDate, currentDate);

		System.out.println("Duration between one hour earlier and now (seconds): " + durationBetween.getSeconds());
		System.out.println("Period between specific date and today (days): " + periodBetween.getDays());
		System.out.println();

		// 7. Truncating time (to precision)
		LocalDateTime truncatedToMinutes = currentDateTime.truncatedTo(ChronoUnit.MINUTES);
		System.out.println("Current DateTime truncated to minutes: " + truncatedToMinutes);

	}

}
