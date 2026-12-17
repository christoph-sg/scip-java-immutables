  package com.example.style;
//        ^^^ reference semanticdb maven . . com/
//            ^^^^^^^ reference semanticdb maven . . com/example/
//                    ^^^^^ reference semanticdb maven . . com/example/style/
  
  import org.immutables.annotate.InjectAnnotation;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^^^^ reference semanticdb maven . . org/immutables/annotate/
//                               ^^^^^^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#
  import org.immutables.annotate.InjectAnnotation.Where;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^^^^ reference semanticdb maven . . org/immutables/annotate/
//                               ^^^^^^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#
//                                                ^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#
  
  /**
   * Makes Immutables put {@link GeneratedFrom} on the generated fields, builder initializers, and
   * {@code with*} methods of every value type in the annotated package or type. It has no effect as
   * a meta-annotation on {@link HubSpotStyle}.
   */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/InjectGeneratedFrom#
  @InjectAnnotation(
// ^^^^^^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#
    code = "@com.example.style.GeneratedFrom(attribute = \"[[!name]]\")",
//  ^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#code().
    target = { Where.FIELD, Where.INITIALIZER, Where.ELEMENT_INITIALIZER, Where.WITH_COPY }
//  ^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#target().
//             ^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#
//                   ^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#FIELD.
//                          ^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#
//                                ^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#INITIALIZER.
//                                             ^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#
//                                                   ^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#ELEMENT_INITIALIZER.
//                                                                        ^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#
//                                                                              ^^^^^^^^^ reference semanticdb maven maven/org.immutables/annotate 2.12.3 org/immutables/annotate/InjectAnnotation#Where#WITH_COPY.
  )
  public @interface InjectGeneratedFrom {}
//                  ^^^^^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/InjectGeneratedFrom#
//                                      kind Interface
//                                      display_name InjectGeneratedFrom
//                                      signature_documentation
//                                      > @InjectAnnotation(code = "@com.example.style.GeneratedFrom(attribute = "[[!name]]")", target = {Where.FIELD, Where.INITIALIZER, Where.ELEMENT_INITIALIZER, Where.WITH_COPY})
//                                      > public @interface InjectGeneratedFrom
//                                      documentation
//                                      > Makes Immutables put {@link GeneratedFrom} on the generated fields, builder initializers, and
//                                      >  {@code with*} methods of every value type in the annotated package or type. It has no effect as
//                                      >  a meta-annotation on {@link HubSpotStyle}.
//                                      relationship semanticdb maven jdk 21 java/lang/annotation/Annotation# implementation
//                                       ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/InjectGeneratedFrom#
  
