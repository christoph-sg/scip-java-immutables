package com.example.style;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Marks a generated member with the abstract accessor it was generated from, such as
 * {@code "getEmail"}. Immutables injects it through {@link InjectGeneratedFrom}.
 */
@Retention(RetentionPolicy.CLASS)
public @interface GeneratedFrom {
  String attribute();
}
