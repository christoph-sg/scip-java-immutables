  package com.example.style;
//        ^^^ reference semanticdb maven . . com/
//            ^^^^^^^ reference semanticdb maven . . com/example/
//                    ^^^^^ reference semanticdb maven . . com/example/style/
  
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
  
  /**
   * Marks a generated member with the abstract accessor it was generated from, such as
   * {@code "getEmail"}. Immutables injects it through {@link InjectGeneratedFrom}.
   */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
  @Retention(RetentionPolicy.CLASS)
// ^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/Retention#
//           ^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/RetentionPolicy#
//                           ^^^^^ reference semanticdb maven jdk 21 java/lang/annotation/RetentionPolicy#CLASS.
  public @interface GeneratedFrom {
//                  ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                                kind Interface
//                                display_name GeneratedFrom
//                                signature_documentation
//                                > @Retention(RetentionPolicy.CLASS)
//                                > public @interface GeneratedFrom
//                                documentation
//                                > Marks a generated member with the abstract accessor it was generated from, such as
//                                >  {@code "getEmail"}. Immutables injects it through {@link InjectGeneratedFrom}.
//                                relationship semanticdb maven jdk 21 java/lang/annotation/Annotation# implementation
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    String attribute();
//  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//         ^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                   kind AbstractMethod
//                   display_name attribute
//                   signature_documentation
//                   > public abstract String attribute()
//                    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
  
