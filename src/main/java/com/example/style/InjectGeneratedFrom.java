package com.example.style;

import org.immutables.annotate.InjectAnnotation;
import org.immutables.annotate.InjectAnnotation.Where;

/**
 * Makes Immutables put {@link GeneratedFrom} on the generated fields, builder initializers, and
 * {@code with*} methods of every value type in the annotated package or type. It has no effect as
 * a meta-annotation on {@link HubSpotStyle}.
 */
@InjectAnnotation(
  code = "@com.example.style.GeneratedFrom(attribute = \"[[!name]]\")",
  target = { Where.FIELD, Where.INITIALIZER, Where.ELEMENT_INITIALIZER, Where.WITH_COPY }
)
public @interface InjectGeneratedFrom {}
