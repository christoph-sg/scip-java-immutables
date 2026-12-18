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
  import org.immutables.value.Value;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^ reference semanticdb maven . . org/immutables/value/
//                            ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
  
  /** Generates {@code Team}: the {@code Abstract} prefix is trimmed. */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
  @Value.Immutable
// ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
//       ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Immutable#
  @HubSpotStyle
// ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/HubSpotStyle#
  public abstract class AbstractTeam {
//                      ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
//                                   kind Class
//                                   display_name AbstractTeam
//                                   signature_documentation
//                                   > @Immutable
//                                   > @HubSpotStyle
//                                   > public abstract class AbstractTeam
//                                   documentation
//                                   > Generates {@code Team}: the {@code Abstract} prefix is trimmed.
//                      ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#`<init>`().
//                                   kind Constructor
//                                   display_name <init>
//                                   signature_documentation
//                                   > public AbstractTeam()
//                      ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                                   kind Class
//                                   display_name Team
//                                   signature_documentation
//                                   > @Generated(from = "AbstractTeam", generator = "Immutables")
//                                   > @SuppressWarnings({"all"})
//                                   > @Generated("org.immutables.processor.ProxyProcessor")
//                                   > public final class Team
//                                   documentation
//                                   > Generates {@code Team}: the {@code Abstract} prefix is trimmed.
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam# implementation
//                      ^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                                   kind Class
//                                   display_name Builder
//                                   signature_documentation
//                                   > @Generated(from = "AbstractTeam", generator = "Immutables")
//                                   > public static final class Builder
//                                   documentation
//                                   > Builds instances of type {@link Team Team}.
//                                   >  Initialize attributes and then invoke the {@link #build()} method to create an
//                                   >  immutable instance.
//                                   >  <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
//                                   >  but instead used immediately to create instances.</em>
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName().
    public abstract String getName();
//                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                         ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName().
//                                 kind AbstractMethod
//                                 display_name getName
//                                 signature_documentation
//                                 > public abstract String getName()
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getName(). implementation reference
//                         ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setName().
//                                 kind Method
//                                 display_name setName
//                                 signature_documentation
//                                 > @GeneratedFrom(attribute = "getName")
//                                 > public final Builder setName(String name)
//                                 documentation
//                                 > Initializes the value for the {@link AbstractTeam#getName() name} attribute.
//                                 >  @param name The value for name 
//                                 >  @return {@code this} builder for use in a chained invocation
//                         ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                                 kind Field
//                                 display_name name
//                                 signature_documentation
//                                 > @GeneratedFrom(attribute = "getName")
//                                 > private final String name
//                         ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withName().
//                                 kind Method
//                                 display_name withName
//                                 signature_documentation
//                                 > @GeneratedFrom(attribute = "getName")
//                                 > public final Team withName(String value)
//                                 documentation
//                                 > Copy the current immutable object by setting a value for the {@link AbstractTeam#getName() name} attribute.
//                                 >  An equals check used to prevent copying of the same value by returning {@code this}.
//                                 >  @param value A new value for name
//                                 >  @return A modified copy or the {@code this} object
//                                  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers().
    public abstract List<User> getMembers();
//                  ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                       ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers().
//                                        kind AbstractMethod
//                                        display_name getMembers
//                                        signature_documentation
//                                        > public abstract List<User> getMembers()
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getMembers(). implementation reference
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers().
//                                        kind Method
//                                        display_name addAllMembers
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > public final Builder addAllMembers(Iterable<? extends User> elements)
//                                        documentation
//                                        > Adds elements to {@link AbstractTeam#getMembers() members} list.
//                                        >  @param elements An iterable of members elements
//                                        >  @return {@code this} builder for use in a chained invocation
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers().
//                                        kind Method
//                                        display_name addMembers
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > public final Builder addMembers(User element)
//                                        documentation
//                                        > Adds one element to {@link AbstractTeam#getMembers() members} list.
//                                        >  @param element A members element
//                                        >  @return {@code this} builder for use in a chained invocation
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(+1).
//                                        kind Method
//                                        display_name addMembers
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > public final Builder addMembers(User[] elements)
//                                        documentation
//                                        > Adds elements to {@link AbstractTeam#getMembers() members} list.
//                                        >  @param elements An array of members elements
//                                        >  @return {@code this} builder for use in a chained invocation
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setMembers().
//                                        kind Method
//                                        display_name setMembers
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > public final Builder setMembers(Iterable<? extends User> elements)
//                                        documentation
//                                        > Sets or replaces all elements for {@link AbstractTeam#getMembers() members} list.
//                                        >  @param elements An iterable of members elements
//                                        >  @return {@code this} builder for use in a chained invocation
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//                                        kind Field
//                                        display_name members
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > private final List<User> members
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers().
//                                        kind Method
//                                        display_name withMembers
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > public final Team withMembers(User[] elements)
//                                        documentation
//                                        > Copy the current immutable object with elements that replace the content of {@link AbstractTeam#getMembers() members}.
//                                        >  @param elements The elements to set
//                                        >  @return A modified copy of {@code this} object
//                             ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers(+1).
//                                        kind Method
//                                        display_name withMembers
//                                        signature_documentation
//                                        > @GeneratedFrom(attribute = "getMembers")
//                                        > public final Team withMembers(Iterable<? extends User> elements)
//                                        documentation
//                                        > Copy the current immutable object with elements that replace the content of {@link AbstractTeam#getMembers() members}.
//                                        >  A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
//                                        >  @param elements An iterable of members elements to set
//                                        >  @return A modified copy or {@code this} if not changed
//                                         ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize().
    @Value.Derived
//   ^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#
//         ^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Value#Derived#
    public int getSize() {
//             ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize().
//                     kind Method
//                     display_name getSize
//                     signature_documentation
//                     > @Derived
//                     > public int getSize()
//                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getSize(). implementation reference
//             ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
//                     kind Field
//                     display_name size
//                     signature_documentation
//                     > @GeneratedFrom(attribute = "getSize")
//                     > private final int size
      return getMembers().size();
//           ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers().
//                        ^^^^ reference semanticdb maven jdk 21 java/util/List#size().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
  
