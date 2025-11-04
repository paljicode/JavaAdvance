package com.example.optional;

import java.util.Optional;

/*The Java Optional class, introduced in Java 8, is a container object which may or may not contain a non-null value.
 *It helps in avoiding NullPointerException and writing more expressive, safe code when dealing with potentially null values.*/

public class OptionalFullDemo {

	public static void main(String[] args) {

		// Example 1: Creating Optionals
		Optional<String> emptyOptional = Optional.empty(); // Empty Optional
		Optional<String> nonNullOptional = Optional.of("Hello"); // Non-null Optional
		Optional<String> nullableOptional = Optional.ofNullable(getNullable());// Nullable Optional

		// Example 2: Checking if value present and retrieving it

		if (nonNullOptional.isPresent()) {
			System.out.println("Value is present :" + nonNullOptional.get());
		} else {
			System.out.println("Value is not present");
		}

		// Example 3: Using ifPresent() to act only if present
		nullableOptional.ifPresent(value -> System.out.println("NullableValue :" + value));

		// Example 4: Providing default values
		String value1 = emptyOptional.orElse("Default Value");
		System.out.println("Value1 (orElse): " + value1);

		String value2 = emptyOptional.orElseGet(() -> "Generated Default");
		System.out.println("Value2 (orElseGet): " + value2);

		// Example 5: Throwing exception if no value present

		try {
			String value3 = emptyOptional.orElseThrow(() -> new IllegalArgumentException("No value found"));
			System.out.println("Value3 " + value3);
		} catch (Exception ex) {
			System.out.println("Exception thrown :" + ex.getMessage());
		}

		// Example 6: Transforming values with map()
		Optional<Integer> lengthOpt = nonNullOptional.map(String::length);
		lengthOpt.ifPresent(len -> System.out.println("Length of string :" + len));

		// Example 7: Filtering values with filter()
		Optional<String> filteredOpt = nonNullOptional.filter(s -> s.length() > 3);
		System.out.println("Filtered Present :" + filteredOpt.isPresent());

		Optional<String> filteredOpt2 = nonNullOptional.filter(s -> s.length() > 10);
		System.out.println("Filtered not present: " + filteredOpt2.isPresent());

	}

	// Helper method - may return null

	private static String getNullable() {

		return null;
	}

}
