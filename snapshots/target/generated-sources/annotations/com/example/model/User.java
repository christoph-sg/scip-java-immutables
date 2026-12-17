  package com.example.model;
//        ^^^ reference semanticdb maven . . com/
//            ^^^^^^^ reference semanticdb maven . . com/example/
//                    ^^^^^ reference semanticdb maven . . com/example/model/
  
  import com.example.style.GeneratedFrom;
//       ^^^ reference semanticdb maven . . com/
//           ^^^^^^^ reference semanticdb maven . . com/example/
//                   ^^^^^ reference semanticdb maven . . com/example/style/
//                         ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
  import java.util.ArrayList;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
  import java.util.Arrays;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^ reference semanticdb maven jdk 21 java/util/Arrays#
  import java.util.Collection;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collection#
  import java.util.Collections;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
  import java.util.List;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^ reference semanticdb maven jdk 21 java/util/List#
  import java.util.Objects;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
  import java.util.Optional;
//       ^^^^ reference semanticdb maven . . java/
//            ^^^^ reference semanticdb maven . . java/util/
//                 ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
  import org.immutables.value.Generated;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^ reference semanticdb maven . . org/immutables/value/
//                            ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#
  
  /**
   *Generates {@code User}: the {@code IF} suffix is trimmed. 
   */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
  @Generated(from = "UserIF", generator = "Immutables")
// ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#
//           ^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#from().
//                            ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#generator().
  @SuppressWarnings({"all"})
// ^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/SuppressWarnings#
  @javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
// ^^^^^ reference semanticdb maven . . javax/
//       ^^^^^^^^^^ reference semanticdb maven . . javax/annotation/
//                  ^^^^^^^^^^ reference semanticdb maven . . javax/annotation/processing/
//                             ^^^^^^^^^ reference semanticdb maven jdk 21 javax/annotation/processing/Generated#
  public final class User implements UserIF {
//                   ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                        kind Class
//                        display_name User
//                        signature_documentation
//                        > @Generated(from = "UserIF", generator = "Immutables")
//                        > @SuppressWarnings({"all"})
//                        > @Generated("org.immutables.processor.ProxyProcessor")
//                        > public final class User
//                        documentation
//                        > Generates {@code User}: the {@code IF} suffix is trimmed.
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF# implementation
//                                   ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
    @GeneratedFrom(attribute = "getId")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final long id;
//                     ^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                        kind Field
//                        display_name id
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getId")
//                        > private final long id
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). definition
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). implementation reference
//                       ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
    @GeneratedFrom(attribute = "getEmail")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final String email;
//                ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                       ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                             kind Field
//                             display_name email
//                             signature_documentation
//                             > @GeneratedFrom(attribute = "getEmail")
//                             > private final String email
//                             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). definition
//                             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). implementation reference
//                            ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
    @GeneratedFrom(attribute = "isActive")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final boolean active;
//                        ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                               kind Field
//                               display_name active
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "isActive")
//                               > private final boolean active
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). definition
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). implementation reference
//                              ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
    @GeneratedFrom(attribute = "getNickname")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final String nickname;
//                ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                       ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                kind Field
//                                display_name nickname
//                                signature_documentation
//                                > @GeneratedFrom(attribute = "getNickname")
//                                > private final String nickname
//                                relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). definition
//                                relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). implementation reference
//                               ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
    @GeneratedFrom(attribute = "getRoles")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final List<String> roles;
//                ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                     ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                             ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                   kind Field
//                                   display_name roles
//                                   signature_documentation
//                                   > @GeneratedFrom(attribute = "getRoles")
//                                   > private final List<String> roles
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                                  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    @GeneratedFrom(attribute = "getLoginCount")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final int loginCount;
//                    ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
//                               kind Field
//                               display_name loginCount
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getLoginCount")
//                               > private final int loginCount
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). definition
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). implementation reference
//                              ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`().
//               ⌄ enclosing_range_start local 0
    private User(User.Builder builder) {
//          ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`().
//               kind Constructor
//               display_name <init>
//               signature_documentation
//               > private User(Builder builder)
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                            ^^^^^^^ definition local 0
//                                    display_name builder
//                                    signature_documentation
//                                    > Builder builder
//                                    enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`().
//                                  ⌃ enclosing_range_end local 0
      this.id = builder.id;
//         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//              ^^^^^^^ reference local 0
//                      ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#id.
      this.email = builder.email;
//         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                 ^^^^^^^ reference local 0
//                         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#email.
      this.active = builder.active;
//         ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                  ^^^^^^^ reference local 0
//                          ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#active.
      this.nickname = builder.nickname;
//         ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                    ^^^^^^^ reference local 0
//                            ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#nickname.
      this.roles = createUnmodifiableList(true, builder.roles);
//         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                 ^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().
//                                              ^^^^^^^ reference local 0
//                                                      ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
      this.loginCount = builder.loginCountIsSet()
//         ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
//                      ^^^^^^^ reference local 0
//                              ^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCountIsSet().
          ? builder.loginCount
//          ^^^^^^^ reference local 0
//                  ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCount.
          : UserIF.super.getLoginCount();
//          ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
//                 ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#super.
//                       ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
    private User(
//          ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//               kind Constructor
//               display_name <init>
//               signature_documentation
//               > private User(long id, String email, boolean active, String nickname, List<String> roles, int loginCount)
//      ⌄ enclosing_range_start local 1
        long id,
//           ^^ definition local 1
//              display_name id
//              signature_documentation
//              > long id
//              enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`(+1).
//            ⌃ enclosing_range_end local 1
//      ⌄ enclosing_range_start local 2
        String email,
//      ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//             ^^^^^ definition local 2
//                   display_name email
//                   signature_documentation
//                   > String email
//                   enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`(+1).
//                 ⌃ enclosing_range_end local 2
//      ⌄ enclosing_range_start local 3
        boolean active,
//              ^^^^^^ definition local 3
//                     display_name active
//                     signature_documentation
//                     > boolean active
//                     enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`(+1).
//                   ⌃ enclosing_range_end local 3
//      ⌄ enclosing_range_start local 4
        String nickname,
//      ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//             ^^^^^^^^ definition local 4
//                      display_name nickname
//                      signature_documentation
//                      > String nickname
//                      enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`(+1).
//                    ⌃ enclosing_range_end local 4
//      ⌄ enclosing_range_start local 5
        List<String> roles,
//      ^^^^ reference semanticdb maven jdk 21 java/util/List#
//           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^ definition local 5
//                         display_name roles
//                         signature_documentation
//                         > List<String> roles
//                         enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`(+1).
//                       ⌃ enclosing_range_end local 5
//      ⌄ enclosing_range_start local 6
        int loginCount) {
//          ^^^^^^^^^^ definition local 6
//                     display_name loginCount
//                     signature_documentation
//                     > int loginCount
//                     enclosing_symbol semanticdb maven . . com/example/model/User#`<init>`(+1).
//                   ⌃ enclosing_range_end local 6
      this.id = id;
//         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//              ^^ reference local 1
      this.email = email;
//         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                 ^^^^^ reference local 2
      this.active = active;
//         ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                  ^^^^^^ reference local 3
      this.nickname = nickname;
//         ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                    ^^^^^^^^ reference local 4
      this.roles = roles;
//         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                 ^^^^^ reference local 5
      this.loginCount = loginCount;
//         ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
//                      ^^^^^^^^^^ reference local 6
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
  
    /**
     * @return The value of the {@code id} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getId().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public long getId() {
//              ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getId().
//                    kind Method
//                    display_name getId
//                    signature_documentation
//                    > @Override
//                    > public long getId()
//                    documentation
//                    > @return The value of the {@code id} attribute
//                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). implementation reference
      return id;
//           ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getId().
  
    /**
     * @return The value of the {@code email} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getEmail().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public String getEmail() {
//         ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getEmail().
//                         kind Method
//                         display_name getEmail
//                         signature_documentation
//                         > @Override
//                         > public String getEmail()
//                         documentation
//                         > @return The value of the {@code email} attribute
//                         relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). implementation reference
      return email;
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getEmail().
  
    /**
     * @return The value of the {@code active} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#isActive().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public boolean isActive() {
//                 ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#isActive().
//                          kind Method
//                          display_name isActive
//                          signature_documentation
//                          > @Override
//                          > public boolean isActive()
//                          documentation
//                          > @return The value of the {@code active} attribute
//                          relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). implementation reference
      return active;
//           ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#isActive().
  
    /**
     * @return The value of the {@code nickname} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getNickname().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public Optional<String> getNickname() {
//         ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
//                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                          ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getNickname().
//                                      kind Method
//                                      display_name getNickname
//                                      signature_documentation
//                                      > @Override
//                                      > public Optional<String> getNickname()
//                                      documentation
//                                      > @return The value of the {@code nickname} attribute
//                                      relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). implementation reference
      return Optional.ofNullable(nickname);
//           ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
//                    ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#ofNullable().
//                               ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getNickname().
  
    /**
     * @return The value of the {@code roles} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getRoles().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public List<String> getRoles() {
//         ^^^^ reference semanticdb maven jdk 21 java/util/List#
//              ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                      ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getRoles().
//                               kind Method
//                               display_name getRoles
//                               signature_documentation
//                               > @Override
//                               > public List<String> getRoles()
//                               documentation
//                               > @return The value of the {@code roles} attribute
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
      return roles;
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getRoles().
  
    /**
     * @return The value of the {@code loginCount} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getLoginCount().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public int getLoginCount() {
//             ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getLoginCount().
//                           kind Method
//                           display_name getLoginCount
//                           signature_documentation
//                           > @Override
//                           > public int getLoginCount()
//                           documentation
//                           > @return The value of the {@code loginCount} attribute
//                           relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). implementation reference
      return loginCount;
//           ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getLoginCount().
  
    /**
     * Copy the current immutable object by setting a value for the {@link UserIF#getId() id} attribute.
     * A value equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for id
     * @return A modified copy or the {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withId().
    @GeneratedFrom(attribute = "getId")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                           ⌄ enclosing_range_start local 7
    public final User withId(long value) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withId().
//                           kind Method
//                           display_name withId
//                           signature_documentation
//                           > @GeneratedFrom(attribute = "getId")
//                           > public final User withId(long value)
//                           documentation
//                           > Copy the current immutable object by setting a value for the {@link UserIF#getId() id} attribute.
//                           >  A value equality check is used to prevent copying of the same value by returning {@code this}.
//                           >  @param value A new value for id
//                           >  @return A modified copy or the {@code this} object
//                           relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). definition
//                           relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). implementation reference
//                                ^^^^^ definition local 7
//                                      display_name value
//                                      signature_documentation
//                                      > long value
//                                      enclosing_symbol semanticdb maven . . com/example/model/User#withId().
//                                    ⌃ enclosing_range_end local 7
      if (this.id == value) return this;
//             ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                   ^^^^^ reference local 7
      return new User(value, this.email, this.active, this.nickname, this.roles, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                    ^^^^^ reference local 7
//                                ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                            ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                         ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                                                        ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                                                                    ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withId().
  
    /**
     * Copy the current immutable object by setting a value for the {@link UserIF#getEmail() email} attribute.
     * An equals check used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for email
     * @return A modified copy or the {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withEmail().
    @GeneratedFrom(attribute = "getEmail")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                              ⌄ enclosing_range_start local 8
    public final User withEmail(String value) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withEmail().
//                              kind Method
//                              display_name withEmail
//                              signature_documentation
//                              > @GeneratedFrom(attribute = "getEmail")
//                              > public final User withEmail(String value)
//                              documentation
//                              > Copy the current immutable object by setting a value for the {@link UserIF#getEmail() email} attribute.
//                              >  An equals check used to prevent copying of the same value by returning {@code this}.
//                              >  @param value A new value for email
//                              >  @return A modified copy or the {@code this} object
//                              relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). definition
//                              relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). implementation reference
//                              ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                     ^^^^^ definition local 8
//                                           display_name value
//                                           signature_documentation
//                                           > String value
//                                           enclosing_symbol semanticdb maven . . com/example/model/User#withEmail().
//                                         ⌃ enclosing_range_end local 8
//    ⌄ enclosing_range_start local 9
      String newValue = Objects.requireNonNull(value, "email");
//    ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//           ^^^^^^^^ definition local 9
//                    kind Variable
//                    display_name newValue
//                    signature_documentation
//                    > String newValue
//                    enclosing_symbol semanticdb maven . . com/example/model/User#withEmail().
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                             ^^^^^ reference local 8
//                                                            ⌃ enclosing_range_end local 9
      if (this.email.equals(newValue)) return this;
//             ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                   ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#equals().
//                          ^^^^^^^^ reference local 9
      return new User(this.id, newValue, this.active, this.nickname, this.roles, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                             ^^^^^^^^ reference local 9
//                                            ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                         ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                                                        ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                                                                    ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withEmail().
  
    /**
     * Copy the current immutable object by setting a value for the {@link UserIF#isActive() active} attribute.
     * A value equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for active
     * @return A modified copy or the {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withActive().
    @GeneratedFrom(attribute = "isActive")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                               ⌄ enclosing_range_start local 10
    public final User withActive(boolean value) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withActive().
//                               kind Method
//                               display_name withActive
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "isActive")
//                               > public final User withActive(boolean value)
//                               documentation
//                               > Copy the current immutable object by setting a value for the {@link UserIF#isActive() active} attribute.
//                               >  A value equality check is used to prevent copying of the same value by returning {@code this}.
//                               >  @param value A new value for active
//                               >  @return A modified copy or the {@code this} object
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). definition
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). implementation reference
//                                       ^^^^^ definition local 10
//                                             display_name value
//                                             signature_documentation
//                                             > boolean value
//                                             enclosing_symbol semanticdb maven . . com/example/model/User#withActive().
//                                           ⌃ enclosing_range_end local 10
      if (this.active == value) return this;
//             ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                       ^^^^^ reference local 10
      return new User(this.id, this.email, value, this.nickname, this.roles, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                         ^^^^^ reference local 10
//                                                     ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                                                    ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                                                                ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withActive().
  
    /**
     * Copy the current immutable object by setting a <em>present</em> value for the optional {@link UserIF#getNickname() nickname} attribute.
     * @param value The value for nickname
     * @return A modified copy or {@code this} if not changed
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname().
    @GeneratedFrom(attribute = "getNickname")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                 ⌄ enclosing_range_start local 11
    public final User withNickname(String value) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname().
//                                 kind Method
//                                 display_name withNickname
//                                 signature_documentation
//                                 > @GeneratedFrom(attribute = "getNickname")
//                                 > public final User withNickname(String value)
//                                 documentation
//                                 > Copy the current immutable object by setting a <em>present</em> value for the optional {@link UserIF#getNickname() nickname} attribute.
//                                 >  @param value The value for nickname
//                                 >  @return A modified copy or {@code this} if not changed
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). definition
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). implementation reference
//                                 ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                        ^^^^^ definition local 11
//                                              display_name value
//                                              signature_documentation
//                                              > String value
//                                              enclosing_symbol semanticdb maven . . com/example/model/User#withNickname().
//                                            ⌃ enclosing_range_end local 11
//    ⌄ enclosing_range_start local 12
      String newValue = Objects.requireNonNull(value, "nickname");
//    ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//           ^^^^^^^^ definition local 12
//                    kind Variable
//                    display_name newValue
//                    signature_documentation
//                    > String newValue
//                    enclosing_symbol semanticdb maven . . com/example/model/User#withNickname().
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                             ^^^^^ reference local 11
//                                                               ⌃ enclosing_range_end local 12
      if (Objects.equals(this.nickname, newValue)) return this;
//        ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                ^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#equals().
//                            ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                      ^^^^^^^^ reference local 12
      return new User(this.id, this.email, this.active, newValue, this.roles, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                              ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                      ^^^^^^^^ reference local 12
//                                                                     ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                                                                 ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname().
  
    /**
     * Copy the current immutable object by setting an optional value for the {@link UserIF#getNickname() nickname} attribute.
     * An equality check is used on inner value to prevent copying of the same value by returning {@code this}.
     * @param optional An optional value for nickname
     * @return A modified copy or {@code this} if not changed
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname(+1).
    @GeneratedFrom(attribute = "getNickname")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                 ⌄ enclosing_range_start local 13
    public final User withNickname(Optional<String> optional) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname(+1).
//                                 kind Method
//                                 display_name withNickname
//                                 signature_documentation
//                                 > @GeneratedFrom(attribute = "getNickname")
//                                 > public final User withNickname(Optional<String> optional)
//                                 documentation
//                                 > Copy the current immutable object by setting an optional value for the {@link UserIF#getNickname() nickname} attribute.
//                                 >  An equality check is used on inner value to prevent copying of the same value by returning {@code this}.
//                                 >  @param optional An optional value for nickname
//                                 >  @return A modified copy or {@code this} if not changed
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). definition
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). implementation reference
//                                 ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
//                                          ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                                  ^^^^^^^^ definition local 13
//                                                           display_name optional
//                                                           signature_documentation
//                                                           > Optional<String> optional
//                                                           enclosing_symbol semanticdb maven . . com/example/model/User#withNickname(+1).
//                                                         ⌃ enclosing_range_end local 13
//    ⌄ enclosing_range_start local 14
      String value = optional.orElse(null);
//    ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//           ^^^^^ definition local 14
//                 kind Variable
//                 display_name value
//                 signature_documentation
//                 > String value
//                 enclosing_symbol semanticdb maven . . com/example/model/User#withNickname(+1).
//                   ^^^^^^^^ reference local 13
//                            ^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#orElse().
//                                        ⌃ enclosing_range_end local 14
      if (Objects.equals(this.nickname, value)) return this;
//        ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                ^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#equals().
//                            ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                      ^^^^^ reference local 14
      return new User(this.id, this.email, this.active, value, this.roles, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                              ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                      ^^^^^ reference local 14
//                                                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                                                              ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname(+1).
  
    /**
     * Copy the current immutable object with elements that replace the content of {@link UserIF#getRoles() roles}.
     * @param elements The elements to set
     * @return A modified copy of {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles().
    @GeneratedFrom(attribute = "getRoles")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                              ⌄ enclosing_range_start local 15
    public final User withRoles(String... elements) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles().
//                              kind Method
//                              display_name withRoles
//                              signature_documentation
//                              > @GeneratedFrom(attribute = "getRoles")
//                              > public final User withRoles(String[] elements)
//                              documentation
//                              > Copy the current immutable object with elements that replace the content of {@link UserIF#getRoles() roles}.
//                              >  @param elements The elements to set
//                              >  @return A modified copy of {@code this} object
//                              relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                              relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                              ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                        ^^^^^^^^ definition local 15
//                                                 display_name elements
//                                                 signature_documentation
//                                                 > String[] elements
//                                                 enclosing_symbol semanticdb maven . . com/example/model/User#withRoles().
//                                               ⌃ enclosing_range_end local 15
//    ⌄ enclosing_range_start local 16
      List<String> newValue = createUnmodifiableList(false, createSafeList(Arrays.asList(elements), true, false));
//    ^^^^ reference semanticdb maven jdk 21 java/util/List#
//         ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                 ^^^^^^^^ definition local 16
//                          kind Variable
//                          display_name newValue
//                          signature_documentation
//                          > List<String> newValue
//                          enclosing_symbol semanticdb maven . . com/example/model/User#withRoles().
//                            ^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().
//                                                          ^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().
//                                                                         ^^^^^^ reference semanticdb maven jdk 21 java/util/Arrays#
//                                                                                ^^^^^^ reference semanticdb maven jdk 21 java/util/Arrays#asList().
//                                                                                       ^^^^^^^^ reference local 15
//                                                                                                               ⌃ enclosing_range_end local 16
      return new User(this.id, this.email, this.active, this.nickname, newValue, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                              ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                                                     ^^^^^^^^ reference local 16
//                                                                                    ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles().
  
    /**
     * Copy the current immutable object with elements that replace the content of {@link UserIF#getRoles() roles}.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param elements An iterable of roles elements to set
     * @return A modified copy or {@code this} if not changed
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles(+1).
    @GeneratedFrom(attribute = "getRoles")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                              ⌄ enclosing_range_start local 17
    public final User withRoles(Iterable<String> elements) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles(+1).
//                              kind Method
//                              display_name withRoles
//                              signature_documentation
//                              > @GeneratedFrom(attribute = "getRoles")
//                              > public final User withRoles(Iterable<String> elements)
//                              documentation
//                              > Copy the current immutable object with elements that replace the content of {@link UserIF#getRoles() roles}.
//                              >  A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
//                              >  @param elements An iterable of roles elements to set
//                              >  @return A modified copy or {@code this} if not changed
//                              relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                              relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                              ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                       ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                               ^^^^^^^^ definition local 17
//                                                        display_name elements
//                                                        signature_documentation
//                                                        > Iterable<String> elements
//                                                        enclosing_symbol semanticdb maven . . com/example/model/User#withRoles(+1).
//                                                      ⌃ enclosing_range_end local 17
      if (this.roles == elements) return this;
//             ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                      ^^^^^^^^ reference local 17
//    ⌄ enclosing_range_start local 18
      List<String> newValue = createUnmodifiableList(false, createSafeList(elements, true, false));
//    ^^^^ reference semanticdb maven jdk 21 java/util/List#
//         ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                 ^^^^^^^^ definition local 18
//                          kind Variable
//                          display_name newValue
//                          signature_documentation
//                          > List<String> newValue
//                          enclosing_symbol semanticdb maven . . com/example/model/User#withRoles(+1).
//                            ^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().
//                                                          ^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().
//                                                                         ^^^^^^^^ reference local 17
//                                                                                                ⌃ enclosing_range_end local 18
      return new User(this.id, this.email, this.active, this.nickname, newValue, this.loginCount);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                              ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                                                     ^^^^^^^^ reference local 18
//                                                                                    ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles(+1).
  
    /**
     * Copy the current immutable object by setting a value for the {@link UserIF#getLoginCount() loginCount} attribute.
     * A value equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for loginCount
     * @return A modified copy or the {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withLoginCount().
    @GeneratedFrom(attribute = "getLoginCount")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                   ⌄ enclosing_range_start local 19
    public final User withLoginCount(int value) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withLoginCount().
//                                   kind Method
//                                   display_name withLoginCount
//                                   signature_documentation
//                                   > @GeneratedFrom(attribute = "getLoginCount")
//                                   > public final User withLoginCount(int value)
//                                   documentation
//                                   > Copy the current immutable object by setting a value for the {@link UserIF#getLoginCount() loginCount} attribute.
//                                   >  A value equality check is used to prevent copying of the same value by returning {@code this}.
//                                   >  @param value A new value for loginCount
//                                   >  @return A modified copy or the {@code this} object
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). definition
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). implementation reference
//                                       ^^^^^ definition local 19
//                                             display_name value
//                                             signature_documentation
//                                             > int value
//                                             enclosing_symbol semanticdb maven . . com/example/model/User#withLoginCount().
//                                           ⌃ enclosing_range_end local 19
      if (this.loginCount == value) return this;
//             ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
//                           ^^^^^ reference local 19
      return new User(this.id, this.email, this.active, this.nickname, this.roles, value);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`(+1).
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                                  ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                                              ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                                                           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                                                          ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                                                                                 ^^^^^ reference local 19
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withLoginCount().
  
    /**
     * This instance is equal to all instances of {@code User} that have equal attribute values.
     * @return {@code true} if {@code this} is equal to {@code another} instance
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equals().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
//                        ⌄ enclosing_range_start local 20
    public boolean equals(Object another) {
//                 ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equals().
//                        kind Method
//                        display_name equals
//                        signature_documentation
//                        > @Override
//                        > public boolean equals(Object another)
//                        documentation
//                        > This instance is equal to all instances of {@code User} that have equal attribute values.
//                        >  @return {@code true} if {@code this} is equal to {@code another} instance
//                        relationship semanticdb maven jdk 21 java/lang/Object#equals(). implementation reference
//                        ^^^^^^ reference semanticdb maven jdk 21 java/lang/Object#
//                               ^^^^^^^ definition local 20
//                                       display_name another
//                                       signature_documentation
//                                       > Object another
//                                       enclosing_symbol semanticdb maven . . com/example/model/User#equals().
//                                     ⌃ enclosing_range_end local 20
      if (this == another) return true;
//                ^^^^^^^ reference local 20
      return another instanceof User
//           ^^^^^^^ reference local 20
//                              ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
          && equalsByValue((User) another);
//           ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equalsByValue().
//                          ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                ^^^^^^^ reference local 20
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equals().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equalsByValue().
//                                ⌄ enclosing_range_start local 21
    private boolean equalsByValue(User another) {
//                  ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equalsByValue().
//                                kind Method
//                                display_name equalsByValue
//                                signature_documentation
//                                > private boolean equalsByValue(User another)
//                                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                     ^^^^^^^ definition local 21
//                                             display_name another
//                                             signature_documentation
//                                             > User another
//                                             enclosing_symbol semanticdb maven . . com/example/model/User#equalsByValue().
//                                           ⌃ enclosing_range_end local 21
      return id == another.id
//           ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//                 ^^^^^^^ reference local 21
//                         ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
          && email.equals(another.email)
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                 ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#equals().
//                        ^^^^^^^ reference local 21
//                                ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
          && active == another.active
//           ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                     ^^^^^^^ reference local 21
//                             ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
          && Objects.equals(nickname, another.nickname)
//           ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                   ^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#equals().
//                          ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                                    ^^^^^^^ reference local 21
//                                            ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
          && roles.equals(another.roles)
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                 ^^^^^^ reference semanticdb maven jdk 21 java/util/List#equals().
//                        ^^^^^^^ reference local 21
//                                ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
          && loginCount == another.loginCount;
//           ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
//                         ^^^^^^^ reference local 21
//                                 ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#equalsByValue().
  
    /**
     * Computes a hash code from attributes: {@code id}, {@code email}, {@code active}, {@code nickname}, {@code roles}, {@code loginCount}.
     * @return hashCode value
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#hashCode().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public int hashCode() {
//             ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#hashCode().
//                      kind Method
//                      display_name hashCode
//                      signature_documentation
//                      > @Override
//                      > public int hashCode()
//                      documentation
//                      > Computes a hash code from attributes: {@code id}, {@code email}, {@code active}, {@code nickname}, {@code roles}, {@code loginCount}.
//                      >  @return hashCode value
//                      relationship semanticdb maven jdk 21 java/lang/Object#hashCode(). implementation reference
//    ⌄ enclosing_range_start local 22
      int h = 5381;
//        ^ definition local 22
//          kind Variable
//          display_name h
//          signature_documentation
//          > int h
//          enclosing_symbol semanticdb maven . . com/example/model/User#hashCode().
//                ⌃ enclosing_range_end local 22
      h += (h << 5) + Long.hashCode(id);
//    ^ reference local 22
//          ^ reference local 22
//                    ^^^^ reference semanticdb maven jdk 21 java/lang/Long#
//                         ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Long#hashCode(+1).
//                                  ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
      h += (h << 5) + email.hashCode();
//    ^ reference local 22
//          ^ reference local 22
//                    ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                          ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/String#hashCode().
      h += (h << 5) + Boolean.hashCode(active);
//    ^ reference local 22
//          ^ reference local 22
//                    ^^^^^^^ reference semanticdb maven jdk 21 java/lang/Boolean#
//                            ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Boolean#hashCode(+1).
//                                     ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
      h += (h << 5) + Objects.hashCode(nickname);
//    ^ reference local 22
//          ^ reference local 22
//                    ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                            ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#hashCode().
//                                     ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
      h += (h << 5) + roles.hashCode();
//    ^ reference local 22
//          ^ reference local 22
//                    ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                          ^^^^^^^^ reference semanticdb maven jdk 21 java/util/List#hashCode().
      h += (h << 5) + loginCount;
//    ^ reference local 22
//          ^ reference local 22
//                    ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
      return h;
//           ^ reference local 22
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#hashCode().
  
    /**
     * Prints the immutable value {@code User} with attribute values.
     * @return A string representation of the value
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#toString().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public String toString() {
//         ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#toString().
//                         kind Method
//                         display_name toString
//                         signature_documentation
//                         > @Override
//                         > public String toString()
//                         documentation
//                         > Prints the immutable value {@code User} with attribute values.
//                         >  @return A string representation of the value
//                         relationship semanticdb maven jdk 21 java/lang/Object#toString(). implementation reference
//    ⌄ enclosing_range_start local 23
      StringBuilder builder = new StringBuilder("User{");
//    ^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#
//                  ^^^^^^^ definition local 23
//                          kind Variable
//                          display_name builder
//                          signature_documentation
//                          > StringBuilder builder
//                          enclosing_symbol semanticdb maven . . com/example/model/User#toString().
//                                ^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#`<init>`(+3).
//                                                      ⌃ enclosing_range_end local 23
      builder.append("id=").append(id);
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                          ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+7).
//                                 ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
      builder.append(", ");
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
      builder.append("email=").append(email);
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                             ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                                    ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
      builder.append(", ");
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
      builder.append("active=").append(active);
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                              ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+6).
//                                     ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
      if (nickname != null) {
//        ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
        builder.append(", ");
//      ^^^^^^^ reference local 23
//              ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
        builder.append("nickname=").append(nickname);
//      ^^^^^^^ reference local 23
//              ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                                         ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
      }
      builder.append(", ");
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
      builder.append("roles=").append(roles);
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                             ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append().
//                                    ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
      builder.append(", ");
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
      builder.append("loginCount=").append(loginCount);
//    ^^^^^^^ reference local 23
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+12).
//                                         ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
      return builder.append("}").toString();
//           ^^^^^^^ reference local 23
//                   ^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#append(+10).
//                               ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/StringBuilder#toString().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#toString().
  
    /**
     * Creates an immutable copy of a {@link UserIF} value.
     * Uses accessors to get values to initialize the new immutable instance.
     * If an instance is already immutable, it is returned as is.
     * @param instance The instance to copy
     * @return A copied immutable User instance
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#copyOf().
//                            ⌄ enclosing_range_start local 24
    public static User copyOf(UserIF instance) {
//                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                     ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#copyOf().
//                            kind StaticMethod
//                            display_name copyOf
//                            signature_documentation
//                            > public static User copyOf(UserIF instance)
//                            documentation
//                            > Creates an immutable copy of a {@link UserIF} value.
//                            >  Uses accessors to get values to initialize the new immutable instance.
//                            >  If an instance is already immutable, it is returned as is.
//                            >  @param instance The instance to copy
//                            >  @return A copied immutable User instance
//                            ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
//                                   ^^^^^^^^ definition local 24
//                                            display_name instance
//                                            signature_documentation
//                                            > UserIF instance
//                                            enclosing_symbol semanticdb maven . . com/example/model/User#copyOf().
//                                          ⌃ enclosing_range_end local 24
      if (instance instanceof User) {
//        ^^^^^^^^ reference local 24
//                            ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
        return (User) instance;
//              ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^ reference local 24
      }
      return User.builder()
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#builder().
          .from(instance)
//         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#from().
//              ^^^^^^^^ reference local 24
          .build();
//         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#build().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#copyOf().
  
    /**
     * Creates a builder for {@link User User}.
     * <pre>
     * User.builder()
     *    .setId(long) // required {@link UserIF#getId() id}
     *    .setEmail(String) // required {@link UserIF#getEmail() email}
     *    .setActive(boolean) // required {@link UserIF#isActive() active}
     *    .setNickname(Optional&lt;String&gt;) // optional {@link UserIF#getNickname() nickname}
     *    .addRoles|addAllRoles(String) // {@link UserIF#getRoles() roles} elements
     *    .setLoginCount(int) // optional {@link UserIF#getLoginCount() loginCount}
     *    .build();
     * </pre>
     * @return A new User builder
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#builder().
    public static User.Builder builder() {
//                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                     ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                             ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#builder().
//                                     kind StaticMethod
//                                     display_name builder
//                                     signature_documentation
//                                     > public static Builder builder()
//                                     documentation
//                                     > Creates a builder for {@link User User}.
//                                     >  <pre>
//                                     >  User.builder()
//                                     >     .setId(long) // required {@link UserIF#getId() id}
//                                     >     .setEmail(String) // required {@link UserIF#getEmail() email}
//                                     >     .setActive(boolean) // required {@link UserIF#isActive() active}
//                                     >     .setNickname(Optional&lt;String&gt;) // optional {@link UserIF#getNickname() nickname}
//                                     >     .addRoles|addAllRoles(String) // {@link UserIF#getRoles() roles} elements
//                                     >     .setLoginCount(int) // optional {@link UserIF#getLoginCount() loginCount}
//                                     >     .build();
//                                     >  </pre>
//                                     >  @return A new User builder
      return new User.Builder();
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#`<init>`().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#builder().
  
    /**
     * Builds instances of type {@link User User}.
     * Initialize attributes and then invoke the {@link #build()} method to create an
     * immutable instance.
     * <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
     * but instead used immediately to create instances.</em>
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
    @Generated(from = "UserIF", generator = "Immutables")
//   ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#
//             ^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#from().
//                              ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#generator().
    public static final class Builder {
//                            ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                                    kind Class
//                                    display_name Builder
//                                    signature_documentation
//                                    > @Generated(from = "UserIF", generator = "Immutables")
//                                    > public static final class Builder
//                                    documentation
//                                    > Builds instances of type {@link User User}.
//                                    >  Initialize attributes and then invoke the {@link #build()} method to create an
//                                    >  immutable instance.
//                                    >  <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
//                                    >  but instead used immediately to create instances.</em>
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ID.
      private static final long INIT_BIT_ID = 0x1L;
//                              ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ID.
//                                          kind StaticField
//                                          display_name INIT_BIT_ID
//                                          signature_documentation
//                                          > private static final long INIT_BIT_ID
//                                                ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ID.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_EMAIL.
      private static final long INIT_BIT_EMAIL = 0x2L;
//                              ^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_EMAIL.
//                                             kind StaticField
//                                             display_name INIT_BIT_EMAIL
//                                             signature_documentation
//                                             > private static final long INIT_BIT_EMAIL
//                                                   ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_EMAIL.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ACTIVE.
      private static final long INIT_BIT_ACTIVE = 0x4L;
//                              ^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ACTIVE.
//                                              kind StaticField
//                                              display_name INIT_BIT_ACTIVE
//                                              signature_documentation
//                                              > private static final long INIT_BIT_ACTIVE
//                                                    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ACTIVE.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#OPT_BIT_LOGIN_COUNT.
      private static final long OPT_BIT_LOGIN_COUNT = 0x1L;
//                              ^^^^^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#OPT_BIT_LOGIN_COUNT.
//                                                  kind StaticField
//                                                  display_name OPT_BIT_LOGIN_COUNT
//                                                  signature_documentation
//                                                  > private static final long OPT_BIT_LOGIN_COUNT
//                                                        ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#OPT_BIT_LOGIN_COUNT.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
      private long initBits = 0x7L;
//                 ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                          kind Field
//                          display_name initBits
//                          signature_documentation
//                          > private long initBits
//                                ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#optBits.
      private long optBits;
//                 ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#optBits.
//                         kind Field
//                         display_name optBits
//                         signature_documentation
//                         > private long optBits
//                        ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#optBits.
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#id.
      private long id;
//                 ^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#id.
//                    kind Field
//                    display_name id
//                    signature_documentation
//                    > private long id
//                   ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#id.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#email.
      private String email;
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#email.
//                         kind Field
//                         display_name email
//                         signature_documentation
//                         > private String email
//                        ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#email.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#active.
      private boolean active;
//                    ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#active.
//                           kind Field
//                           display_name active
//                           signature_documentation
//                           > private boolean active
//                          ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#active.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#nickname.
      private String nickname;
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#nickname.
//                            kind Field
//                            display_name nickname
//                            signature_documentation
//                            > private String nickname
//                           ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#nickname.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
      private List<String> roles = new ArrayList<String>();
//            ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                 ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                         ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
//                               kind Field
//                               display_name roles
//                               signature_documentation
//                               > private List<String> roles
//                                     ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+1).
//                                               ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                                        ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCount.
      private int loginCount;
//                ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCount.
//                           kind Field
//                           display_name loginCount
//                           signature_documentation
//                           > private int loginCount
//                          ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCount.
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#`<init>`().
      private Builder() {
//            ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#`<init>`().
//                    kind Constructor
//                    display_name <init>
//                    signature_documentation
//                    > private Builder()
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#`<init>`().
  
      /**
       * Fill a builder with attribute values from the provided {@code UserIF} instance.
       * Regular attribute values will be replaced with those from the given instance.
       * Absent optional values will not replace present values.
       * Collection elements and entries will be added, not replaced.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#from().
//                              ⌄ enclosing_range_start local 25
      public final Builder from(UserIF instance) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#from().
//                              kind Method
//                              display_name from
//                              signature_documentation
//                              > public final Builder from(UserIF instance)
//                              documentation
//                              > Fill a builder with attribute values from the provided {@code UserIF} instance.
//                              >  Regular attribute values will be replaced with those from the given instance.
//                              >  Absent optional values will not replace present values.
//                              >  Collection elements and entries will be added, not replaced.
//                              >  @param instance The instance from which to copy values
//                              >  @return {@code this} builder for use in a chained invocation
//                              ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
//                                     ^^^^^^^^ definition local 25
//                                              display_name instance
//                                              signature_documentation
//                                              > UserIF instance
//                                              enclosing_symbol semanticdb maven . . com/example/model/User#Builder#from().
//                                            ⌃ enclosing_range_end local 25
        Objects.requireNonNull(instance, "instance");
//      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                             ^^^^^^^^ reference local 25
        this.setId(instance.getId());
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId().
//                 ^^^^^^^^ reference local 25
//                          ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
        this.setEmail(instance.getEmail());
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail().
//                    ^^^^^^^^ reference local 25
//                             ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
        this.setActive(instance.isActive());
//           ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive().
//                     ^^^^^^^^ reference local 25
//                              ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive().
//      ⌄ enclosing_range_start local 26
        Optional<String> nicknameOptional = instance.getNickname();
//      ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
//               ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                       ^^^^^^^^^^^^^^^^ definition local 26
//                                        kind Variable
//                                        display_name nicknameOptional
//                                        signature_documentation
//                                        > Optional<String> nicknameOptional
//                                        enclosing_symbol semanticdb maven . . com/example/model/User#Builder#from().
//                                          ^^^^^^^^ reference local 25
//                                                   ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname().
//                                                                ⌃ enclosing_range_end local 26
        if (nicknameOptional.isPresent()) {
//          ^^^^^^^^^^^^^^^^ reference local 26
//                           ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#isPresent().
          setNickname(nicknameOptional);
//        ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(+1).
//                    ^^^^^^^^^^^^^^^^ reference local 26
        }
        addAllRoles(instance.getRoles());
//      ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles().
//                  ^^^^^^^^ reference local 25
//                           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles().
        this.setLoginCount(instance.getLoginCount());
//           ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setLoginCount().
//                         ^^^^^^^^ reference local 25
//                                  ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount().
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#from().
  
      /**
       * Initializes the value for the {@link UserIF#getId() id} attribute.
       * @param id The value for id 
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId().
      @GeneratedFrom(attribute = "getId")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                               ⌄ enclosing_range_start local 27
      public final Builder setId(long id) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId().
//                               kind Method
//                               display_name setId
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getId")
//                               > public final Builder setId(long id)
//                               documentation
//                               > Initializes the value for the {@link UserIF#getId() id} attribute.
//                               >  @param id The value for id 
//                               >  @return {@code this} builder for use in a chained invocation
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). definition
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId(). implementation reference
//                                    ^^ definition local 27
//                                       display_name id
//                                       signature_documentation
//                                       > long id
//                                       enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setId().
//                                     ⌃ enclosing_range_end local 27
        this.id = id;
//           ^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#id.
//                ^^ reference local 27
        initBits &= ~INIT_BIT_ID;
//      ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                   ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ID.
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId().
  
      /**
       * Initializes the value for the {@link UserIF#getEmail() email} attribute.
       * @param email The value for email 
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail().
      @GeneratedFrom(attribute = "getEmail")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                  ⌄ enclosing_range_start local 28
      public final Builder setEmail(String email) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail().
//                                  kind Method
//                                  display_name setEmail
//                                  signature_documentation
//                                  > @GeneratedFrom(attribute = "getEmail")
//                                  > public final Builder setEmail(String email)
//                                  documentation
//                                  > Initializes the value for the {@link UserIF#getEmail() email} attribute.
//                                  >  @param email The value for email 
//                                  >  @return {@code this} builder for use in a chained invocation
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). definition
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail(). implementation reference
//                                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                         ^^^^^ definition local 28
//                                               display_name email
//                                               signature_documentation
//                                               > String email
//                                               enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setEmail().
//                                             ⌃ enclosing_range_end local 28
        this.email = Objects.requireNonNull(email, "email");
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#email.
//                   ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                           ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                          ^^^^^ reference local 28
        initBits &= ~INIT_BIT_EMAIL;
//      ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                   ^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_EMAIL.
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail().
  
      /**
       * Initializes the value for the {@link UserIF#isActive() active} attribute.
       * @param active The value for active 
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive().
      @GeneratedFrom(attribute = "isActive")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                   ⌄ enclosing_range_start local 29
      public final Builder setActive(boolean active) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive().
//                                   kind Method
//                                   display_name setActive
//                                   signature_documentation
//                                   > @GeneratedFrom(attribute = "isActive")
//                                   > public final Builder setActive(boolean active)
//                                   documentation
//                                   > Initializes the value for the {@link UserIF#isActive() active} attribute.
//                                   >  @param active The value for active 
//                                   >  @return {@code this} builder for use in a chained invocation
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). definition
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive(). implementation reference
//                                           ^^^^^^ definition local 29
//                                                  display_name active
//                                                  signature_documentation
//                                                  > boolean active
//                                                  enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setActive().
//                                                ⌃ enclosing_range_end local 29
        this.active = active;
//           ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#active.
//                    ^^^^^^ reference local 29
        initBits &= ~INIT_BIT_ACTIVE;
//      ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                   ^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ACTIVE.
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive().
  
      /**
       * Initializes the optional value {@link UserIF#getNickname() nickname} to nickname.
       * @param nickname The value for nickname
       * @return {@code this} builder for chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname().
      @GeneratedFrom(attribute = "getNickname")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                     ⌄ enclosing_range_start local 30
      public final Builder setNickname(String nickname) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname().
//                                     kind Method
//                                     display_name setNickname
//                                     signature_documentation
//                                     > @GeneratedFrom(attribute = "getNickname")
//                                     > public final Builder setNickname(String nickname)
//                                     documentation
//                                     > Initializes the optional value {@link UserIF#getNickname() nickname} to nickname.
//                                     >  @param nickname The value for nickname
//                                     >  @return {@code this} builder for chained invocation
//                                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). definition
//                                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). implementation reference
//                                     ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                            ^^^^^^^^ definition local 30
//                                                     display_name nickname
//                                                     signature_documentation
//                                                     > String nickname
//                                                     enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setNickname().
//                                                   ⌃ enclosing_range_end local 30
        this.nickname = Objects.requireNonNull(nickname, "nickname");
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#nickname.
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                             ^^^^^^^^ reference local 30
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname().
  
      /**
       * Initializes the optional value {@link UserIF#getNickname() nickname} to nickname.
       * @param nickname The value for nickname
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(+1).
      @GeneratedFrom(attribute = "getNickname")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                     ⌄ enclosing_range_start local 31
      public final Builder setNickname(Optional<String> nickname) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(+1).
//                                     kind Method
//                                     display_name setNickname
//                                     signature_documentation
//                                     > @GeneratedFrom(attribute = "getNickname")
//                                     > public final Builder setNickname(Optional<String> nickname)
//                                     documentation
//                                     > Initializes the optional value {@link UserIF#getNickname() nickname} to nickname.
//                                     >  @param nickname The value for nickname
//                                     >  @return {@code this} builder for use in a chained invocation
//                                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). definition
//                                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getNickname(). implementation reference
//                                     ^^^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#
//                                              ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                                      ^^^^^^^^ definition local 31
//                                                               display_name nickname
//                                                               signature_documentation
//                                                               > Optional<String> nickname
//                                                               enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setNickname(+1).
//                                                             ⌃ enclosing_range_end local 31
        this.nickname = nickname.orElse(null);
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#nickname.
//                      ^^^^^^^^ reference local 31
//                               ^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#orElse().
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(+1).
  
      /**
       * Adds one element to {@link UserIF#getRoles() roles} list.
       * @param element A roles element
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles().
      @GeneratedFrom(attribute = "getRoles")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                  ⌄ enclosing_range_start local 32
      public final Builder addRoles(String element) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles().
//                                  kind Method
//                                  display_name addRoles
//                                  signature_documentation
//                                  > @GeneratedFrom(attribute = "getRoles")
//                                  > public final Builder addRoles(String element)
//                                  documentation
//                                  > Adds one element to {@link UserIF#getRoles() roles} list.
//                                  >  @param element A roles element
//                                  >  @return {@code this} builder for use in a chained invocation
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                         ^^^^^^^ definition local 32
//                                                 display_name element
//                                                 signature_documentation
//                                                 > String element
//                                                 enclosing_symbol semanticdb maven . . com/example/model/User#Builder#addRoles().
//                                               ⌃ enclosing_range_end local 32
        this.roles.add(Objects.requireNonNull(element, "roles element"));
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
//                 ^^^ reference semanticdb maven jdk 21 java/util/List#add().
//                     ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                             ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                            ^^^^^^^ reference local 32
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles().
  
      /**
       * Adds elements to {@link UserIF#getRoles() roles} list.
       * @param elements An array of roles elements
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles(+1).
      @GeneratedFrom(attribute = "getRoles")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                  ⌄ enclosing_range_start local 33
      public final Builder addRoles(String... elements) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles(+1).
//                                  kind Method
//                                  display_name addRoles
//                                  signature_documentation
//                                  > @GeneratedFrom(attribute = "getRoles")
//                                  > public final Builder addRoles(String[] elements)
//                                  documentation
//                                  > Adds elements to {@link UserIF#getRoles() roles} list.
//                                  >  @param elements An array of roles elements
//                                  >  @return {@code this} builder for use in a chained invocation
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                            ^^^^^^^^ definition local 33
//                                                     display_name elements
//                                                     signature_documentation
//                                                     > String[] elements
//                                                     enclosing_symbol semanticdb maven . . com/example/model/User#Builder#addRoles(+1).
//                                                   ⌃ enclosing_range_end local 33
//           ⌄ enclosing_range_start local 34
        for (String element : elements) {
//           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                  ^^^^^^^ definition local 34
//                          kind Variable
//                          display_name element
//                          signature_documentation
//                          > String element
//                          enclosing_symbol semanticdb maven . . com/example/model/User#Builder#addRoles(+1).
//                            ^^^^^^^^ reference local 33
//                        ⌃ enclosing_range_end local 34
          this.roles.add(Objects.requireNonNull(element, "roles element"));
//             ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
//                   ^^^ reference semanticdb maven jdk 21 java/util/List#add().
//                       ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                               ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                              ^^^^^^^ reference local 34
        }
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles(+1).
  
  
      /**
       * Sets or replaces all elements for {@link UserIF#getRoles() roles} list.
       * @param elements An iterable of roles elements
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setRoles().
      @GeneratedFrom(attribute = "getRoles")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                  ⌄ enclosing_range_start local 35
      public final Builder setRoles(Iterable<String> elements) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setRoles().
//                                  kind Method
//                                  display_name setRoles
//                                  signature_documentation
//                                  > @GeneratedFrom(attribute = "getRoles")
//                                  > public final Builder setRoles(Iterable<String> elements)
//                                  documentation
//                                  > Sets or replaces all elements for {@link UserIF#getRoles() roles} list.
//                                  >  @param elements An iterable of roles elements
//                                  >  @return {@code this} builder for use in a chained invocation
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                                  ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                                   ^^^^^^^^ definition local 35
//                                                            display_name elements
//                                                            signature_documentation
//                                                            > Iterable<String> elements
//                                                            enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setRoles().
//                                                          ⌃ enclosing_range_end local 35
        this.roles.clear();
//           ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
//                 ^^^^^ reference semanticdb maven jdk 21 java/util/List#clear().
        return addAllRoles(elements);
//             ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles().
//                         ^^^^^^^^ reference local 35
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setRoles().
  
      /**
       * Adds elements to {@link UserIF#getRoles() roles} list.
       * @param elements An iterable of roles elements
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles().
      @GeneratedFrom(attribute = "getRoles")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                     ⌄ enclosing_range_start local 36
      public final Builder addAllRoles(Iterable<String> elements) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles().
//                                     kind Method
//                                     display_name addAllRoles
//                                     signature_documentation
//                                     > @GeneratedFrom(attribute = "getRoles")
//                                     > public final Builder addAllRoles(Iterable<String> elements)
//                                     documentation
//                                     > Adds elements to {@link UserIF#getRoles() roles} list.
//                                     >  @param elements An iterable of roles elements
//                                     >  @return {@code this} builder for use in a chained invocation
//                                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). definition
//                                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getRoles(). implementation reference
//                                     ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                              ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                                      ^^^^^^^^ definition local 36
//                                                               display_name elements
//                                                               signature_documentation
//                                                               > Iterable<String> elements
//                                                               enclosing_symbol semanticdb maven . . com/example/model/User#Builder#addAllRoles().
//                                                             ⌃ enclosing_range_end local 36
//           ⌄ enclosing_range_start local 37
        for (String element : elements) {
//           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                  ^^^^^^^ definition local 37
//                          kind Variable
//                          display_name element
//                          signature_documentation
//                          > String element
//                          enclosing_symbol semanticdb maven . . com/example/model/User#Builder#addAllRoles().
//                            ^^^^^^^^ reference local 36
//                        ⌃ enclosing_range_end local 37
          this.roles.add(Objects.requireNonNull(element, "roles element"));
//             ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#roles.
//                   ^^^ reference semanticdb maven jdk 21 java/util/List#add().
//                       ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                               ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                              ^^^^^^^ reference local 37
        }
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles().
  
      /**
       * Initializes the value for the {@link UserIF#getLoginCount() loginCount} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link UserIF#getLoginCount() loginCount}.</em>
       * @param loginCount The value for loginCount 
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setLoginCount().
      @GeneratedFrom(attribute = "getLoginCount")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                       ⌄ enclosing_range_start local 38
      public final Builder setLoginCount(int loginCount) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                         ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setLoginCount().
//                                       kind Method
//                                       display_name setLoginCount
//                                       signature_documentation
//                                       > @GeneratedFrom(attribute = "getLoginCount")
//                                       > public final Builder setLoginCount(int loginCount)
//                                       documentation
//                                       > Initializes the value for the {@link UserIF#getLoginCount() loginCount} attribute.
//                                       >  <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link UserIF#getLoginCount() loginCount}.</em>
//                                       >  @param loginCount The value for loginCount 
//                                       >  @return {@code this} builder for use in a chained invocation
//                                       relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). definition
//                                       relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount(). implementation reference
//                                           ^^^^^^^^^^ definition local 38
//                                                      display_name loginCount
//                                                      signature_documentation
//                                                      > int loginCount
//                                                      enclosing_symbol semanticdb maven . . com/example/model/User#Builder#setLoginCount().
//                                                    ⌃ enclosing_range_end local 38
        this.loginCount = loginCount;
//           ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCount.
//                        ^^^^^^^^^^ reference local 38
        optBits |= OPT_BIT_LOGIN_COUNT;
//      ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#optBits.
//                 ^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#OPT_BIT_LOGIN_COUNT.
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setLoginCount().
  
      /**
       * Builds a new {@link User User}.
       * @return An immutable instance of User
       * @throws java.lang.IllegalStateException if any required attributes are missing
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#build().
      public User build() {
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#build().
//                      kind Method
//                      display_name build
//                      signature_documentation
//                      > public User build()
//                      documentation
//                      > Builds a new {@link User User}.
//                      >  @return An immutable instance of User
//                      >  @throws java.lang.IllegalStateException if any required attributes are missing
        if (initBits != 0) {
//          ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
          throw new IllegalStateException(formatRequiredAttributesMessage());
//                  ^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/IllegalStateException#`<init>`(+1).
//                                        ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#formatRequiredAttributesMessage().
        }
        return new User(this);
//                 ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#`<init>`().
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#build().
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCountIsSet().
      private boolean loginCountIsSet() {
//                    ^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCountIsSet().
//                                    kind Method
//                                    display_name loginCountIsSet
//                                    signature_documentation
//                                    > private boolean loginCountIsSet()
        return (optBits & OPT_BIT_LOGIN_COUNT) != 0;
//              ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#optBits.
//                        ^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#OPT_BIT_LOGIN_COUNT.
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#loginCountIsSet().
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#formatRequiredAttributesMessage().
      private String formatRequiredAttributesMessage() {
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#formatRequiredAttributesMessage().
//                                                   kind Method
//                                                   display_name formatRequiredAttributesMessage
//                                                   signature_documentation
//                                                   > private String formatRequiredAttributesMessage()
//      ⌄ enclosing_range_start local 39
        List<String> attributes = new ArrayList<>();
//      ^^^^ reference semanticdb maven jdk 21 java/util/List#
//           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^^^^^^ definition local 39
//                              kind Variable
//                              display_name attributes
//                              signature_documentation
//                              > List<String> attributes
//                              enclosing_symbol semanticdb maven . . com/example/model/User#Builder#formatRequiredAttributesMessage().
//                                    ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+1).
//                                                 ⌃ enclosing_range_end local 39
        if ((initBits & INIT_BIT_ID) != 0) attributes.add("id");
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                      ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ID.
//                                         ^^^^^^^^^^ reference local 39
//                                                    ^^^ reference semanticdb maven jdk 21 java/util/List#add().
        if ((initBits & INIT_BIT_EMAIL) != 0) attributes.add("email");
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                      ^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_EMAIL.
//                                            ^^^^^^^^^^ reference local 39
//                                                       ^^^ reference semanticdb maven jdk 21 java/util/List#add().
        if ((initBits & INIT_BIT_ACTIVE) != 0) attributes.add("active");
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#initBits.
//                      ^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#INIT_BIT_ACTIVE.
//                                             ^^^^^^^^^^ reference local 39
//                                                        ^^^ reference semanticdb maven jdk 21 java/util/List#add().
        return "Cannot build User, some of required attributes are not set " + attributes;
//                                                                             ^^^^^^^^^^ reference local 39
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#formatRequiredAttributesMessage().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().
//                                            ⌄ enclosing_range_start local 40
//                                                                            ⌄ enclosing_range_start local 41
//                                                                                                ⌄ enclosing_range_start local 42
    private static <T> List<T> createSafeList(Iterable<? extends T> iterable, boolean checkNulls, boolean skipNulls) {
//                  ^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//                    kind TypeParameter
//                    display_name T
//                    signature_documentation
//                    > T
//                     ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                          ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//                             ^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().
//                                            kind StaticMethod
//                                            display_name createSafeList
//                                            signature_documentation
//                                            > private static <T> List<T> createSafeList(Iterable<? extends T> iterable, boolean checkNulls, boolean skipNulls)
//                                            ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                                               ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//                                                                  ^^^^^^^^ definition local 40
//                                                                           display_name iterable
//                                                                           signature_documentation
//                                                                           > Iterable<? extends T> iterable
//                                                                           enclosing_symbol semanticdb maven . . com/example/model/User#createSafeList().
//                                                                                    ^^^^^^^^^^ definition local 41
//                                                                                               display_name checkNulls
//                                                                                               signature_documentation
//                                                                                               > boolean checkNulls
//                                                                                               enclosing_symbol semanticdb maven . . com/example/model/User#createSafeList().
//                                                                                                        ^^^^^^^^^ definition local 42
//                                                                                                                  display_name skipNulls
//                                                                                                                  signature_documentation
//                                                                                                                  > boolean skipNulls
//                                                                                                                  enclosing_symbol semanticdb maven . . com/example/model/User#createSafeList().
//                                                                         ⌃ enclosing_range_end local 40
//                                                                                             ⌃ enclosing_range_end local 41
//                                                                                                                ⌃ enclosing_range_end local 42
//    ⌄ enclosing_range_start local 43
      ArrayList<T> list;
//    ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
//              ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//                 ^^^^ definition local 43
//                      kind Variable
//                      display_name list
//                      signature_documentation
//                      > ArrayList<T> list
//                      enclosing_symbol semanticdb maven . . com/example/model/User#createSafeList().
//                     ⌃ enclosing_range_end local 43
      if (iterable instanceof Collection<?>) {
//        ^^^^^^^^ reference local 40
//                            ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collection#
//      ⌄ enclosing_range_start local 44
        int size = ((Collection<?>) iterable).size();
//          ^^^^ definition local 44
//               kind Variable
//               display_name size
//               signature_documentation
//               > int size
//               enclosing_symbol semanticdb maven . . com/example/model/User#createSafeList().
//                   ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collection#
//                                  ^^^^^^^^ reference local 40
//                                            ^^^^ reference semanticdb maven jdk 21 java/util/Collection#size().
//                                                  ⌃ enclosing_range_end local 44
        if (size == 0) return Collections.emptyList();
//          ^^^^ reference local 44
//                            ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                                        ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#emptyList().
        list = new ArrayList<>(size);
//      ^^^^ reference local 43
//                 ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`().
//                             ^^^^ reference local 44
      } else {
        list = new ArrayList<>();
//      ^^^^ reference local 43
//                 ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+1).
      }
//         ⌄ enclosing_range_start local 45
      for (T element : iterable) {
//         ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//           ^^^^^^^ definition local 45
//                   kind Variable
//                   display_name element
//                   signature_documentation
//                   > T element
//                   enclosing_symbol semanticdb maven . . com/example/model/User#createSafeList().
//                     ^^^^^^^^ reference local 40
//                 ⌃ enclosing_range_end local 45
        if (skipNulls && element == null) continue;
//          ^^^^^^^^^ reference local 42
//                       ^^^^^^^ reference local 45
        if (checkNulls) Objects.requireNonNull(element, "element");
//          ^^^^^^^^^^ reference local 41
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                             ^^^^^^^ reference local 45
        list.add(element);
//      ^^^^ reference local 43
//           ^^^ reference semanticdb maven jdk 21 java/util/ArrayList#add().
//               ^^^^^^^ reference local 45
      }
      return list;
//           ^^^^ reference local 43
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().[T]
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createSafeList().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().[T]
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().
//                                                    ⌄ enclosing_range_start local 46
//                                                                   ⌄ enclosing_range_start local 47
    private static <T> List<T> createUnmodifiableList(boolean clone, List<? extends T> list) {
//                  ^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().[T]
//                    kind TypeParameter
//                    display_name T
//                    signature_documentation
//                    > T
//                     ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                          ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().[T]
//                             ^^^^^^^^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().
//                                                    kind StaticMethod
//                                                    display_name createUnmodifiableList
//                                                    signature_documentation
//                                                    > private static <T> List<T> createUnmodifiableList(boolean clone, List<? extends T> list)
//                                                            ^^^^^ definition local 46
//                                                                  display_name clone
//                                                                  signature_documentation
//                                                                  > boolean clone
//                                                                  enclosing_symbol semanticdb maven . . com/example/model/User#createUnmodifiableList().
//                                                                   ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                                                                                  ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().[T]
//                                                                                     ^^^^ definition local 47
//                                                                                          display_name list
//                                                                                          signature_documentation
//                                                                                          > List<? extends T> list
//                                                                                          enclosing_symbol semanticdb maven . . com/example/model/User#createUnmodifiableList().
//                                                                ⌃ enclosing_range_end local 46
//                                                                                        ⌃ enclosing_range_end local 47
      switch(list.size()) {
//           ^^^^ reference local 47
//                ^^^^ reference semanticdb maven jdk 21 java/util/List#size().
      case 0: return Collections.emptyList();
//                   ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                               ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#emptyList().
      case 1: return Collections.singletonList(list.get(0));
//                   ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                               ^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#singletonList().
//                                             ^^^^ reference local 47
//                                                  ^^^ reference semanticdb maven jdk 21 java/util/List#get().
      default:
        if (clone) {
//          ^^^^^ reference local 46
          return Collections.unmodifiableList(new ArrayList<>(list));
//               ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                           ^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#unmodifiableList().
//                                                ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+2).
//                                                            ^^^^ reference local 47
        } else {
          if (list instanceof ArrayList<?>) {
//            ^^^^ reference local 47
//                            ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
            ((ArrayList<?>) list).trimToSize();
//            ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
//                          ^^^^ reference local 47
//                                ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#trimToSize().
          }
          return Collections.unmodifiableList(list);
//               ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                           ^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#unmodifiableList().
//                                            ^^^^ reference local 47
        }
      }
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().[T]
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#createUnmodifiableList().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
  
