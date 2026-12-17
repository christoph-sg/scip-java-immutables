package com.example.style;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.immutables.value.Value;

/**
 * The naming settings of HubSpot's style, without its Jackson and Rosetta integration.
 *
 * @see <a href="https://github.com/HubSpot/hubspot-immutables/blob/master/hubspot-style/src/main/java/com/hubspot/immutables/style/HubSpotStyle.java#L20-L23">HubSpotStyle</a>
 */
@Target({ ElementType.PACKAGE, ElementType.TYPE })
@Retention(RetentionPolicy.CLASS)
@Value.Style(
  get = { "is*", "get*" }, // Detect 'get' and 'is' prefixes in accessor methods
  init = "set*", // Builder initialization methods will have 'set' prefix
  typeAbstract = { "Abstract*", "*IF" }, // 'Abstract' prefix, and 'IF' suffix, will be detected and trimmed
  typeImmutable = "*" // No prefix or suffix for generated immutable type
)
public @interface HubSpotStyle {}
