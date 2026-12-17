  package com.example.model;
//        ^^^ reference semanticdb maven . . com/
//            ^^^^^^^ reference semanticdb maven . . com/example/
//                    ^^^^^ reference semanticdb maven . . com/example/model/
  
  import com.example.style.HubSpotStyle;
//       ^^^ reference semanticdb maven . . com/
//           ^^^^^^^ reference semanticdb maven . . com/example/
//                   ^^^^^ reference semanticdb maven . . com/example/style/
//                         ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/HubSpotStyle#
  import java.util.List;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^ reference semanticdb maven jdk 21 java/util/List#
  import java.util.Optional;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
  import org.immutables.value.Value;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^ reference semanticdb maven . . org/immutables/value/
//                            ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
  
  /** Generates {@code User}: the {@code IF} suffix is trimmed. */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
  @Value.Immutable
// ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
//       ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Immutable#
  @HubSpotStyle
// ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/HubSpotStyle#
  public interface UserIF {
//                 ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
//                        kind Interface
//                        display_name UserIF
//                        signature_documentation
//                        > @Immutable
//                        > @HubSpotStyle
//                        > public interface UserIF
//                        documentation
//                        > Generates {@code User}: the {@code IF} suffix is trimmed.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
    long getId();
//       ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
//             kind AbstractMethod
//             display_name getId
//             signature_documentation
//             > public abstract long getId()
//             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId(). implementation reference
//             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getId(). implementation reference
//             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id. implementation reference
//             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withId(). implementation reference
//              ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
    String getEmail();
//  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
//                  kind AbstractMethod
//                  display_name getEmail
//                  signature_documentation
//                  > public abstract String getEmail()
//                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail(). implementation reference
//                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email. implementation reference
//                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getEmail(). implementation reference
//                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withEmail(). implementation reference
//                   ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive().
    boolean isActive();
//          ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive().
//                   kind AbstractMethod
//                   display_name isActive
//                   signature_documentation
//                   > public abstract boolean isActive()
//                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive(). implementation reference
//                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active. implementation reference
//                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#isActive(). implementation reference
//                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withActive(). implementation reference
//                    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname().
    Optional<String> getNickname();
//  ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
//           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname().
//                               kind AbstractMethod
//                               display_name getNickname
//                               signature_documentation
//                               > public abstract Optional<String> getNickname()
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(). implementation reference
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(+1). implementation reference
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getNickname(). implementation reference
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname. implementation reference
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname(). implementation reference
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname(+1). implementation reference
//                                ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles().
    List<String> getRoles();
//  ^^^^ reference semanticdb maven jdk 21 java/util/List#
//       ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles().
//                        kind AbstractMethod
//                        display_name getRoles
//                        signature_documentation
//                        > public abstract List<String> getRoles()
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles(). implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles(). implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles(+1). implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setRoles(). implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getRoles(). implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles. implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles(). implementation reference
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles(+1). implementation reference
//                         ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount().
    @Value.Default
//   ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
//         ^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Default#
    default int getLoginCount() {
//              ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount().
//                            kind Method
//                            display_name getLoginCount
//                            signature_documentation
//                            > @Default
//                            > public default int getLoginCount()
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setLoginCount(). implementation reference
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getLoginCount(). implementation reference
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount. implementation reference
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withLoginCount(). implementation reference
      return 0;
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
  
