  package com.example.style;
//        ^^^ reference semanticdb maven . . com/
//            ^^^^^^^ reference semanticdb maven . . com/example/
//                    ^^^^^ reference semanticdb maven . . com/example/style/
  
  import java.lang.annotation.ElementType;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/lang/
//                 ^^^^^^^^^^ reference semanticdb maven . . java/lang/annotation/
//                            ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/ElementType#
  import java.lang.annotation.Retention;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/lang/
//                 ^^^^^^^^^^ reference semanticdb maven . . java/lang/annotation/
//                            ^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/Retention#
  import java.lang.annotation.RetentionPolicy;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/lang/
//                 ^^^^^^^^^^ reference semanticdb maven . . java/lang/annotation/
//                            ^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/RetentionPolicy#
  import java.lang.annotation.Target;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/lang/
//                 ^^^^^^^^^^ reference semanticdb maven . . java/lang/annotation/
//                            ^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/Target#
  import org.immutables.value.Value;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^ reference semanticdb maven . . org/immutables/value/
//                            ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
  
  /**
   * The naming settings of HubSpot's style, without its Jackson and Rosetta integration.
   *
   * @see <a href="https://github.com/HubSpot/hubspot-immutables/blob/master/hubspot-style/src/main/java/com/hubspot/immutables/style/HubSpotStyle.java#L20-L23">HubSpotStyle</a>
   */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/HubSpotStyle#
  @Target({ ElementType.PACKAGE, ElementType.TYPE })
// ^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/Target#
//          ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/ElementType#
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/ElementType#PACKAGE.
//                               ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/ElementType#
//                                           ^^^^ reference semanticdb maven jdk 21 java/lang/annotation/ElementType#TYPE.
  @Retention(RetentionPolicy.CLASS)
// ^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/Retention#
//           ^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/RetentionPolicy#
//                           ^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/RetentionPolicy#CLASS.
  @Value.Style(
// ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
//       ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Style#
    get = { "is*", "get*" }, // Detect 'get' and 'is' prefixes in accessor methods
//  ^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Style#get().
    init = "set*", // Builder initialization methods will have 'set' prefix
//  ^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Style#init().
    typeAbstract = { "Abstract*", "*IF" }, // 'Abstract' prefix, and 'IF' suffix, will be detected and trimmed
//  ^^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Style#typeAbstract().
    typeImmutable = "*" // No prefix or suffix for generated immutable type
//  ^^^^^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Style#typeImmutable().
  )
  public @interface HubSpotStyle {}
//                  ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/HubSpotStyle#
//                               kind Interface
//                               display_name HubSpotStyle
//                               signature_documentation
//                               > @Target({ElementType.PACKAGE, ElementType.TYPE})
//                               > @Retention(RetentionPolicy.CLASS)
//                               > @Style(get = {"is*", "get*"}, init = "set*", typeAbstract = {"Abstract*", "*IF"}, typeImmutable = "*")
//                               > public @interface HubSpotStyle
//                               documentation
//                               > The naming settings of HubSpot's style, without its Jackson and Rosetta integration.
//                               > 
//                               >  @see <a href="https://github.com/HubSpot/hubspot-immutables/blob/master/hubspot-style/src/main/java/com/hubspot/immutables/style/HubSpotStyle.java#L20-L23">HubSpotStyle</a>
//                               relationship semanticdb maven jdk 21 java/lang/annotation/Annotation# implementation
//                                ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/HubSpotStyle#
  
