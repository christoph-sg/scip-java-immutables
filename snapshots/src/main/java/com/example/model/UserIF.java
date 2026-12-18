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
//                 ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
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
//                 ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#
//                        kind Class
//                        display_name Builder
//                        signature_documentation
//                        > @Generated(from = "UserIF", generator = "Immutables")
//                        > public static final class Builder
//                        documentation
//                        > Builds instances of type {@link User User}.
//                        >  Initialize attributes and then invoke the {@link #build()} method to create an
//                        >  immutable instance.
//                        >  <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
//                        >  but instead used immediately to create instances.</em>
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
    long getId();
//       ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
//             kind AbstractMethod
//             display_name getId
//             signature_documentation
//             > public abstract long getId()
//             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getId(). implementation reference
//       ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId().
//             kind Method
//             display_name setId
//             signature_documentation
//             > @GeneratedFrom(attribute = "getId")
//             > public final Builder setId(long id)
//             documentation
//             > Initializes the value for the {@link UserIF#getId() id} attribute.
//             >  @param id The value for id 
//             >  @return {@code this} builder for use in a chained invocation
//       ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#id.
//             kind Field
//             display_name id
//             signature_documentation
//             > @GeneratedFrom(attribute = "getId")
//             > private final long id
//       ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withId().
//             kind Method
//             display_name withId
//             signature_documentation
//             > @GeneratedFrom(attribute = "getId")
//             > public final User withId(long value)
//             documentation
//             > Copy the current immutable object by setting a value for the {@link UserIF#getId() id} attribute.
//             >  A value equality check is used to prevent copying of the same value by returning {@code this}.
//             >  @param value A new value for id
//             >  @return A modified copy or the {@code this} object
//              ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getId().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
    String getEmail();
//  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
//                  kind AbstractMethod
//                  display_name getEmail
//                  signature_documentation
//                  > public abstract String getEmail()
//                  relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getEmail(). implementation reference
//         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail().
//                  kind Method
//                  display_name setEmail
//                  signature_documentation
//                  > @GeneratedFrom(attribute = "getEmail")
//                  > public final Builder setEmail(String email)
//                  documentation
//                  > Initializes the value for the {@link UserIF#getEmail() email} attribute.
//                  >  @param email The value for email 
//                  >  @return {@code this} builder for use in a chained invocation
//         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#email.
//                  kind Field
//                  display_name email
//                  signature_documentation
//                  > @GeneratedFrom(attribute = "getEmail")
//                  > private final String email
//         ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withEmail().
//                  kind Method
//                  display_name withEmail
//                  signature_documentation
//                  > @GeneratedFrom(attribute = "getEmail")
//                  > public final User withEmail(String value)
//                  documentation
//                  > Copy the current immutable object by setting a value for the {@link UserIF#getEmail() email} attribute.
//                  >  An equals check used to prevent copying of the same value by returning {@code this}.
//                  >  @param value A new value for email
//                  >  @return A modified copy or the {@code this} object
//                   ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getEmail().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive().
    boolean isActive();
//          ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#isActive().
//                   kind AbstractMethod
//                   display_name isActive
//                   signature_documentation
//                   > public abstract boolean isActive()
//                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#isActive(). implementation reference
//          ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive().
//                   kind Method
//                   display_name setActive
//                   signature_documentation
//                   > @GeneratedFrom(attribute = "isActive")
//                   > public final Builder setActive(boolean active)
//                   documentation
//                   > Initializes the value for the {@link UserIF#isActive() active} attribute.
//                   >  @param active The value for active 
//                   >  @return {@code this} builder for use in a chained invocation
//          ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#active.
//                   kind Field
//                   display_name active
//                   signature_documentation
//                   > @GeneratedFrom(attribute = "isActive")
//                   > private final boolean active
//          ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withActive().
//                   kind Method
//                   display_name withActive
//                   signature_documentation
//                   > @GeneratedFrom(attribute = "isActive")
//                   > public final User withActive(boolean value)
//                   documentation
//                   > Copy the current immutable object by setting a value for the {@link UserIF#isActive() active} attribute.
//                   >  A value equality check is used to prevent copying of the same value by returning {@code this}.
//                   >  @param value A new value for active
//                   >  @return A modified copy or the {@code this} object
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
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getNickname(). implementation reference
//                   ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname().
//                               kind Method
//                               display_name setNickname
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getNickname")
//                               > public final Builder setNickname(String nickname)
//                               documentation
//                               > Initializes the optional value {@link UserIF#getNickname() nickname} to nickname.
//                               >  @param nickname The value for nickname
//                               >  @return {@code this} builder for chained invocation
//                   ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setNickname(+1).
//                               kind Method
//                               display_name setNickname
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getNickname")
//                               > public final Builder setNickname(Optional<String> nickname)
//                               documentation
//                               > Initializes the optional value {@link UserIF#getNickname() nickname} to nickname.
//                               >  @param nickname The value for nickname
//                               >  @return {@code this} builder for use in a chained invocation
//                   ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#nickname.
//                               kind Field
//                               display_name nickname
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getNickname")
//                               > private final String nickname
//                   ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname().
//                               kind Method
//                               display_name withNickname
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getNickname")
//                               > public final User withNickname(String value)
//                               documentation
//                               > Copy the current immutable object by setting a <em>present</em> value for the optional {@link UserIF#getNickname() nickname} attribute.
//                               >  @param value The value for nickname
//                               >  @return A modified copy or {@code this} if not changed
//                   ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname(+1).
//                               kind Method
//                               display_name withNickname
//                               signature_documentation
//                               > @GeneratedFrom(attribute = "getNickname")
//                               > public final User withNickname(Optional<String> optional)
//                               documentation
//                               > Copy the current immutable object by setting an optional value for the {@link UserIF#getNickname() nickname} attribute.
//                               >  An equality check is used on inner value to prevent copying of the same value by returning {@code this}.
//                               >  @param optional An optional value for nickname
//                               >  @return A modified copy or {@code this} if not changed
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
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getRoles(). implementation reference
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addAllRoles().
//                        kind Method
//                        display_name addAllRoles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > public final Builder addAllRoles(Iterable<String> elements)
//                        documentation
//                        > Adds elements to {@link UserIF#getRoles() roles} list.
//                        >  @param elements An iterable of roles elements
//                        >  @return {@code this} builder for use in a chained invocation
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles().
//                        kind Method
//                        display_name addRoles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > public final Builder addRoles(String element)
//                        documentation
//                        > Adds one element to {@link UserIF#getRoles() roles} list.
//                        >  @param element A roles element
//                        >  @return {@code this} builder for use in a chained invocation
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles(+1).
//                        kind Method
//                        display_name addRoles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > public final Builder addRoles(String[] elements)
//                        documentation
//                        > Adds elements to {@link UserIF#getRoles() roles} list.
//                        >  @param elements An array of roles elements
//                        >  @return {@code this} builder for use in a chained invocation
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setRoles().
//                        kind Method
//                        display_name setRoles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > public final Builder setRoles(Iterable<String> elements)
//                        documentation
//                        > Sets or replaces all elements for {@link UserIF#getRoles() roles} list.
//                        >  @param elements An iterable of roles elements
//                        >  @return {@code this} builder for use in a chained invocation
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#roles.
//                        kind Field
//                        display_name roles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > private final List<String> roles
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles().
//                        kind Method
//                        display_name withRoles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > public final User withRoles(String[] elements)
//                        documentation
//                        > Copy the current immutable object with elements that replace the content of {@link UserIF#getRoles() roles}.
//                        >  @param elements The elements to set
//                        >  @return A modified copy of {@code this} object
//               ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withRoles(+1).
//                        kind Method
//                        display_name withRoles
//                        signature_documentation
//                        > @GeneratedFrom(attribute = "getRoles")
//                        > public final User withRoles(Iterable<String> elements)
//                        documentation
//                        > Copy the current immutable object with elements that replace the content of {@link UserIF#getRoles() roles}.
//                        >  A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
//                        >  @param elements An iterable of roles elements to set
//                        >  @return A modified copy or {@code this} if not changed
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
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getLoginCount(). implementation reference
//              ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setLoginCount().
//                            kind Method
//                            display_name setLoginCount
//                            signature_documentation
//                            > @GeneratedFrom(attribute = "getLoginCount")
//                            > public final Builder setLoginCount(int loginCount)
//                            documentation
//                            > Initializes the value for the {@link UserIF#getLoginCount() loginCount} attribute.
//                            >  <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link UserIF#getLoginCount() loginCount}.</em>
//                            >  @param loginCount The value for loginCount 
//                            >  @return {@code this} builder for use in a chained invocation
//              ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#loginCount.
//                            kind Field
//                            display_name loginCount
//                            signature_documentation
//                            > @GeneratedFrom(attribute = "getLoginCount")
//                            > private final int loginCount
//              ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withLoginCount().
//                            kind Method
//                            display_name withLoginCount
//                            signature_documentation
//                            > @GeneratedFrom(attribute = "getLoginCount")
//                            > public final User withLoginCount(int value)
//                            documentation
//                            > Copy the current immutable object by setting a value for the {@link UserIF#getLoginCount() loginCount} attribute.
//                            >  A value equality check is used to prevent copying of the same value by returning {@code this}.
//                            >  @param value A new value for loginCount
//                            >  @return A modified copy or the {@code this} object
      return 0;
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#getLoginCount().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/UserIF#
  
