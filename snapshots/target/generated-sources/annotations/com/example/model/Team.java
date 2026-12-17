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
  import org.immutables.value.Generated;
//       ^^^ reference semanticdb maven . . org/
//           ^^^^^^^^^^ reference semanticdb maven . . org/immutables/
//                      ^^^^^ reference semanticdb maven . . org/immutables/value/
//                            ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#
  
  /**
   *Generates {@code Team}: the {@code Abstract} prefix is trimmed. 
   */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
  @Generated(from = "AbstractTeam", generator = "Immutables")
// ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#
//           ^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#from().
//                                  ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#generator().
  @SuppressWarnings({"all"})
// ^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/SuppressWarnings#
  @javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
// ^^^^^ reference semanticdb maven . . javax/
//       ^^^^^^^^^^ reference semanticdb maven . . javax/annotation/
//                  ^^^^^^^^^^ reference semanticdb maven . . javax/annotation/processing/
//                             ^^^^^^^^^ reference semanticdb maven jdk 21 javax/annotation/processing/Generated#
  public final class Team extends AbstractTeam {
//                   ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                        kind Class
//                        display_name Team
//                        signature_documentation
//                        > @Generated(from = "AbstractTeam", generator = "Immutables")
//                        > @SuppressWarnings({"all"})
//                        > @Generated("org.immutables.processor.ProxyProcessor")
//                        > public final class Team
//                        documentation
//                        > Generates {@code Team}: the {@code Abstract} prefix is trimmed.
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam# implementation
//                                ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
    @GeneratedFrom(attribute = "getName")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final String name;
//                ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                       ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                            kind Field
//                            display_name name
//                            signature_documentation
//                            > @GeneratedFrom(attribute = "getName")
//                            > private final String name
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). definition
//                            relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). implementation reference
//                           ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
    @GeneratedFrom(attribute = "getMembers")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private final List<User> members;
//                ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                     ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                           ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//                                   kind Field
//                                   display_name members
//                                   signature_documentation
//                                   > @GeneratedFrom(attribute = "getMembers")
//                                   > private final List<User> members
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
    @GeneratedFrom(attribute = "getSize")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
    private transient final int size;
//                              ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
//                                   kind Field
//                                   display_name size
//                                   signature_documentation
//                                   > @GeneratedFrom(attribute = "getSize")
//                                   > private final int size
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize(). definition
//                                   relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize(). implementation reference
//                                  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
//               ⌄ enclosing_range_start local 0
//                            ⌄ enclosing_range_start local 1
    private Team(String name, List<User> members) {
//          ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
//               kind Constructor
//               display_name <init>
//               signature_documentation
//               > private Team(String name, List<User> members)
//               ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                      ^^^^ definition local 0
//                           display_name name
//                           signature_documentation
//                           > String name
//                           enclosing_symbol semanticdb maven . . com/example/model/Team#`<init>`().
//                            ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                                 ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                       ^^^^^^^ definition local 1
//                                               display_name members
//                                               signature_documentation
//                                               > List<User> members
//                                               enclosing_symbol semanticdb maven . . com/example/model/Team#`<init>`().
//                         ⌃ enclosing_range_end local 0
//                                             ⌃ enclosing_range_end local 1
      this.name = name;
//         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                ^^^^ reference local 0
      this.members = members;
//         ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//                   ^^^^^^^ reference local 1
      this.size = super.getSize();
//         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
//                ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#super.
//                      ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
  
    /**
     * @return The value of the {@code name} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getName().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public String getName() {
//         ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getName().
//                        kind Method
//                        display_name getName
//                        signature_documentation
//                        > @Override
//                        > public String getName()
//                        documentation
//                        > @return The value of the {@code name} attribute
//                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). implementation reference
      return name;
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getName().
  
    /**
     * @return The value of the {@code members} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getMembers().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public List<User> getMembers() {
//         ^^^^ reference semanticdb maven jdk 21 java/util/List#
//              ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                    ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getMembers().
//                               kind Method
//                               display_name getMembers
//                               signature_documentation
//                               > @Override
//                               > public List<User> getMembers()
//                               documentation
//                               > @return The value of the {@code members} attribute
//                               relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
      return members;
//           ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getMembers().
  
    /**
     * @return The computed-at-construction value of the {@code size} attribute
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getSize().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public int getSize() {
//             ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getSize().
//                     kind Method
//                     display_name getSize
//                     signature_documentation
//                     > @Override
//                     > public int getSize()
//                     documentation
//                     > @return The computed-at-construction value of the {@code size} attribute
//                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize(). implementation reference
      return size;
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getSize().
  
    /**
     * Copy the current immutable object by setting a value for the {@link AbstractTeam#getName() name} attribute.
     * An equals check used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for name
     * @return A modified copy or the {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withName().
    @GeneratedFrom(attribute = "getName")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                             ⌄ enclosing_range_start local 2
    public final Team withName(String value) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                    ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withName().
//                             kind Method
//                             display_name withName
//                             signature_documentation
//                             > @GeneratedFrom(attribute = "getName")
//                             > public final Team withName(String value)
//                             documentation
//                             > Copy the current immutable object by setting a value for the {@link AbstractTeam#getName() name} attribute.
//                             >  An equals check used to prevent copying of the same value by returning {@code this}.
//                             >  @param value A new value for name
//                             >  @return A modified copy or the {@code this} object
//                             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). definition
//                             relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). implementation reference
//                             ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                    ^^^^^ definition local 2
//                                          display_name value
//                                          signature_documentation
//                                          > String value
//                                          enclosing_symbol semanticdb maven . . com/example/model/Team#withName().
//                                        ⌃ enclosing_range_end local 2
//    ⌄ enclosing_range_start local 3
      String newValue = Objects.requireNonNull(value, "name");
//    ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//           ^^^^^^^^ definition local 3
//                    kind Variable
//                    display_name newValue
//                    signature_documentation
//                    > String newValue
//                    enclosing_symbol semanticdb maven . . com/example/model/Team#withName().
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                             ^^^^^ reference local 2
//                                                           ⌃ enclosing_range_end local 3
      if (this.name.equals(newValue)) return this;
//             ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#equals().
//                         ^^^^^^^^ reference local 3
      return new Team(newValue, this.members);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
//                    ^^^^^^^^ reference local 3
//                                   ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withName().
  
    /**
     * Copy the current immutable object with elements that replace the content of {@link AbstractTeam#getMembers() members}.
     * @param elements The elements to set
     * @return A modified copy of {@code this} object
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers().
    @GeneratedFrom(attribute = "getMembers")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                ⌄ enclosing_range_start local 4
    public final Team withMembers(User... elements) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                    ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers().
//                                kind Method
//                                display_name withMembers
//                                signature_documentation
//                                > @GeneratedFrom(attribute = "getMembers")
//                                > public final Team withMembers(User[] elements)
//                                documentation
//                                > Copy the current immutable object with elements that replace the content of {@link AbstractTeam#getMembers() members}.
//                                >  @param elements The elements to set
//                                >  @return A modified copy of {@code this} object
//                                relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                        ^^^^^^^^ definition local 4
//                                                 display_name elements
//                                                 signature_documentation
//                                                 > User[] elements
//                                                 enclosing_symbol semanticdb maven . . com/example/model/Team#withMembers().
//                                               ⌃ enclosing_range_end local 4
//    ⌄ enclosing_range_start local 5
      List<User> newValue = createUnmodifiableList(false, createSafeList(Arrays.asList(elements), true, false));
//    ^^^^ reference semanticdb maven jdk 21 java/util/List#
//         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//               ^^^^^^^^ definition local 5
//                        kind Variable
//                        display_name newValue
//                        signature_documentation
//                        > List<User> newValue
//                        enclosing_symbol semanticdb maven . . com/example/model/Team#withMembers().
//                          ^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().
//                                                        ^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().
//                                                                       ^^^^^^ reference semanticdb maven jdk 21 java/util/Arrays#
//                                                                              ^^^^^^ reference semanticdb maven jdk 21 java/util/Arrays#asList().
//                                                                                     ^^^^^^^^ reference local 4
//                                                                                                             ⌃ enclosing_range_end local 5
      return new Team(this.name, newValue);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
//                         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                               ^^^^^^^^ reference local 5
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers().
  
    /**
     * Copy the current immutable object with elements that replace the content of {@link AbstractTeam#getMembers() members}.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param elements An iterable of members elements to set
     * @return A modified copy or {@code this} if not changed
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers(+1).
    @GeneratedFrom(attribute = "getMembers")
//   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                 ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                ⌄ enclosing_range_start local 6
    public final Team withMembers(Iterable<? extends User> elements) {
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                    ^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers(+1).
//                                kind Method
//                                display_name withMembers
//                                signature_documentation
//                                > @GeneratedFrom(attribute = "getMembers")
//                                > public final Team withMembers(Iterable<? extends User> elements)
//                                documentation
//                                > Copy the current immutable object with elements that replace the content of {@link AbstractTeam#getMembers() members}.
//                                >  A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
//                                >  @param elements An iterable of members elements to set
//                                >  @return A modified copy or {@code this} if not changed
//                                relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                                   ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                                         ^^^^^^^^ definition local 6
//                                                                  display_name elements
//                                                                  signature_documentation
//                                                                  > Iterable<? extends User> elements
//                                                                  enclosing_symbol semanticdb maven . . com/example/model/Team#withMembers(+1).
//                                                                ⌃ enclosing_range_end local 6
      if (this.members == elements) return this;
//             ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//                        ^^^^^^^^ reference local 6
//    ⌄ enclosing_range_start local 7
      List<User> newValue = createUnmodifiableList(false, createSafeList(elements, true, false));
//    ^^^^ reference semanticdb maven jdk 21 java/util/List#
//         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//               ^^^^^^^^ definition local 7
//                        kind Variable
//                        display_name newValue
//                        signature_documentation
//                        > List<User> newValue
//                        enclosing_symbol semanticdb maven . . com/example/model/Team#withMembers(+1).
//                          ^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().
//                                                        ^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().
//                                                                       ^^^^^^^^ reference local 6
//                                                                                              ⌃ enclosing_range_end local 7
      return new Team(this.name, newValue);
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
//                         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                               ^^^^^^^^ reference local 7
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers(+1).
  
    /**
     * This instance is equal to all instances of {@code Team} that have equal attribute values.
     * @return {@code true} if {@code this} is equal to {@code another} instance
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equals().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
//                        ⌄ enclosing_range_start local 8
    public boolean equals(Object another) {
//                 ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equals().
//                        kind Method
//                        display_name equals
//                        signature_documentation
//                        > @Override
//                        > public boolean equals(Object another)
//                        documentation
//                        > This instance is equal to all instances of {@code Team} that have equal attribute values.
//                        >  @return {@code true} if {@code this} is equal to {@code another} instance
//                        relationship semanticdb maven jdk 21 java/lang/Object#equals(). implementation reference
//                        ^^^^^^ reference semanticdb maven jdk 21 java/lang/Object#
//                               ^^^^^^^ definition local 8
//                                       display_name another
//                                       signature_documentation
//                                       > Object another
//                                       enclosing_symbol semanticdb maven . . com/example/model/Team#equals().
//                                     ⌃ enclosing_range_end local 8
      if (this == another) return true;
//                ^^^^^^^ reference local 8
      return another instanceof Team
//           ^^^^^^^ reference local 8
//                              ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
          && equalsByValue((Team) another);
//           ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equalsByValue().
//                          ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                                ^^^^^^^ reference local 8
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equals().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equalsByValue().
//                                ⌄ enclosing_range_start local 9
    private boolean equalsByValue(Team another) {
//                  ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equalsByValue().
//                                kind Method
//                                display_name equalsByValue
//                                signature_documentation
//                                > private boolean equalsByValue(Team another)
//                                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                                     ^^^^^^^ definition local 9
//                                             display_name another
//                                             signature_documentation
//                                             > Team another
//                                             enclosing_symbol semanticdb maven . . com/example/model/Team#equalsByValue().
//                                           ⌃ enclosing_range_end local 9
      return name.equals(another.name)
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#equals().
//                       ^^^^^^^ reference local 9
//                               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
          && members.equals(another.members)
//           ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//                   ^^^^^^ reference semanticdb maven jdk 21 java/util/List#equals().
//                          ^^^^^^^ reference local 9
//                                  ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
          && size == another.size;
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
//                   ^^^^^^^ reference local 9
//                           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#equalsByValue().
  
    /**
     * Computes a hash code from attributes: {@code name}, {@code members}, {@code size}.
     * @return hashCode value
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#hashCode().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public int hashCode() {
//             ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#hashCode().
//                      kind Method
//                      display_name hashCode
//                      signature_documentation
//                      > @Override
//                      > public int hashCode()
//                      documentation
//                      > Computes a hash code from attributes: {@code name}, {@code members}, {@code size}.
//                      >  @return hashCode value
//                      relationship semanticdb maven jdk 21 java/lang/Object#hashCode(). implementation reference
//    ⌄ enclosing_range_start local 10
      int h = 5381;
//        ^ definition local 10
//          kind Variable
//          display_name h
//          signature_documentation
//          > int h
//          enclosing_symbol semanticdb maven . . com/example/model/Team#hashCode().
//                ⌃ enclosing_range_end local 10
      h += (h << 5) + name.hashCode();
//    ^ reference local 10
//          ^ reference local 10
//                    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
//                         ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/String#hashCode().
      h += (h << 5) + members.hashCode();
//    ^ reference local 10
//          ^ reference local 10
//                    ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
//                            ^^^^^^^^ reference semanticdb maven jdk 21 java/util/List#hashCode().
      h += (h << 5) + size;
//    ^ reference local 10
//          ^ reference local 10
//                    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
      return h;
//           ^ reference local 10
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#hashCode().
  
    /**
     * Prints the immutable value {@code Team} with attribute values.
     * @return A string representation of the value
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#toString().
    @Override
//   ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Override#
    public String toString() {
//         ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#toString().
//                         kind Method
//                         display_name toString
//                         signature_documentation
//                         > @Override
//                         > public String toString()
//                         documentation
//                         > Prints the immutable value {@code Team} with attribute values.
//                         >  @return A string representation of the value
//                         relationship semanticdb maven jdk 21 java/lang/Object#toString(). implementation reference
      return "Team{"
          + "name=" + name
//                    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name.
          + ", members=" + members
//                         ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members.
          + ", size=" + size
//                      ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size.
          + "}";
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#toString().
  
    /**
     * Creates an immutable copy of a {@link AbstractTeam} value.
     * Uses accessors to get values to initialize the new immutable instance.
     * If an instance is already immutable, it is returned as is.
     * @param instance The instance to copy
     * @return A copied immutable Team instance
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#copyOf().
//                            ⌄ enclosing_range_start local 11
    public static Team copyOf(AbstractTeam instance) {
//                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                     ^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#copyOf().
//                            kind StaticMethod
//                            display_name copyOf
//                            signature_documentation
//                            > public static Team copyOf(AbstractTeam instance)
//                            documentation
//                            > Creates an immutable copy of a {@link AbstractTeam} value.
//                            >  Uses accessors to get values to initialize the new immutable instance.
//                            >  If an instance is already immutable, it is returned as is.
//                            >  @param instance The instance to copy
//                            >  @return A copied immutable Team instance
//                            ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
//                                         ^^^^^^^^ definition local 11
//                                                  display_name instance
//                                                  signature_documentation
//                                                  > AbstractTeam instance
//                                                  enclosing_symbol semanticdb maven . . com/example/model/Team#copyOf().
//                                                ⌃ enclosing_range_end local 11
      if (instance instanceof Team) {
//        ^^^^^^^^ reference local 11
//                            ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
        return (Team) instance;
//              ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                    ^^^^^^^^ reference local 11
      }
      return Team.builder()
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#builder().
          .from(instance)
//         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#from().
//              ^^^^^^^^ reference local 11
          .build();
//         ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#build().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#copyOf().
  
    /**
     * Creates a builder for {@link Team Team}.
     * <pre>
     * Team.builder()
     *    .setName(String) // required {@link AbstractTeam#getName() name}
     *    .addMembers|addAllMembers(User) // {@link AbstractTeam#getMembers() members} elements
     *    .build();
     * </pre>
     * @return A new Team builder
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#builder().
    public static Team.Builder builder() {
//                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                     ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                             ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#builder().
//                                     kind StaticMethod
//                                     display_name builder
//                                     signature_documentation
//                                     > public static Builder builder()
//                                     documentation
//                                     > Creates a builder for {@link Team Team}.
//                                     >  <pre>
//                                     >  Team.builder()
//                                     >     .setName(String) // required {@link AbstractTeam#getName() name}
//                                     >     .addMembers|addAllMembers(User) // {@link AbstractTeam#getMembers() members} elements
//                                     >     .build();
//                                     >  </pre>
//                                     >  @return A new Team builder
      return new Team.Builder();
//               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                    ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#`<init>`().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#builder().
  
    /**
     * Builds instances of type {@link Team Team}.
     * Initialize attributes and then invoke the {@link #build()} method to create an
     * immutable instance.
     * <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
     * but instead used immediately to create instances.</em>
     */
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
    @Generated(from = "AbstractTeam", generator = "Immutables")
//   ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#
//             ^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#from().
//                                    ^^^^^^^^^ reference semanticdb maven maven/org.immutables/value 2.12.3 org/immutables/value/Generated#generator().
    public static final class Builder {
//                            ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                                    kind Class
//                                    display_name Builder
//                                    signature_documentation
//                                    > @Generated(from = "AbstractTeam", generator = "Immutables")
//                                    > public static final class Builder
//                                    documentation
//                                    > Builds instances of type {@link Team Team}.
//                                    >  Initialize attributes and then invoke the {@link #build()} method to create an
//                                    >  immutable instance.
//                                    >  <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
//                                    >  but instead used immediately to create instances.</em>
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#INIT_BIT_NAME.
      private static final long INIT_BIT_NAME = 0x1L;
//                              ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#INIT_BIT_NAME.
//                                            kind StaticField
//                                            display_name INIT_BIT_NAME
//                                            signature_documentation
//                                            > private static final long INIT_BIT_NAME
//                                                  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#INIT_BIT_NAME.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#initBits.
      private long initBits = 0x1L;
//                 ^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#initBits.
//                          kind Field
//                          display_name initBits
//                          signature_documentation
//                          > private long initBits
//                                ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#initBits.
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#name.
      private String name;
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#name.
//                        kind Field
//                        display_name name
//                        signature_documentation
//                        > private String name
//                       ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#name.
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
      private List<User> members = new ArrayList<User>();
//            ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                 ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                       ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
//                               kind Field
//                               display_name members
//                               signature_documentation
//                               > private List<User> members
//                                     ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+1).
//                                               ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                                      ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#`<init>`().
      private Builder() {
//            ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#`<init>`().
//                    kind Constructor
//                    display_name <init>
//                    signature_documentation
//                    > private Builder()
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#`<init>`().
  
      /**
       * Fill a builder with attribute values from the provided {@code AbstractTeam} instance.
       * Regular attribute values will be replaced with those from the given instance.
       * Absent optional values will not replace present values.
       * Collection elements and entries will be added, not replaced.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#from().
//                              ⌄ enclosing_range_start local 12
      public final Builder from(AbstractTeam instance) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                         ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#from().
//                              kind Method
//                              display_name from
//                              signature_documentation
//                              > public final Builder from(AbstractTeam instance)
//                              documentation
//                              > Fill a builder with attribute values from the provided {@code AbstractTeam} instance.
//                              >  Regular attribute values will be replaced with those from the given instance.
//                              >  Absent optional values will not replace present values.
//                              >  Collection elements and entries will be added, not replaced.
//                              >  @param instance The instance from which to copy values
//                              >  @return {@code this} builder for use in a chained invocation
//                              ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
//                                           ^^^^^^^^ definition local 12
//                                                    display_name instance
//                                                    signature_documentation
//                                                    > AbstractTeam instance
//                                                    enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#from().
//                                                  ⌃ enclosing_range_end local 12
        Objects.requireNonNull(instance, "instance");
//      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                             ^^^^^^^^ reference local 12
        this.setName(instance.getName());
//           ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setName().
//                   ^^^^^^^^ reference local 12
//                            ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName().
        addAllMembers(instance.getMembers());
//      ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers().
//                    ^^^^^^^^ reference local 12
//                             ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers().
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#from().
  
      /**
       * Initializes the value for the {@link AbstractTeam#getName() name} attribute.
       * @param name The value for name 
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setName().
      @GeneratedFrom(attribute = "getName")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                 ⌄ enclosing_range_start local 13
      public final Builder setName(String name) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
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
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). definition
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName(). implementation reference
//                                 ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                        ^^^^ definition local 13
//                                             display_name name
//                                             signature_documentation
//                                             > String name
//                                             enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#setName().
//                                           ⌃ enclosing_range_end local 13
        this.name = Objects.requireNonNull(name, "name");
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#name.
//                  ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                          ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                         ^^^^ reference local 13
        initBits &= ~INIT_BIT_NAME;
//      ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#initBits.
//                   ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#INIT_BIT_NAME.
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setName().
  
      /**
       * Adds one element to {@link AbstractTeam#getMembers() members} list.
       * @param element A members element
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers().
      @GeneratedFrom(attribute = "getMembers")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                    ⌄ enclosing_range_start local 14
      public final Builder addMembers(User element) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                         ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers().
//                                    kind Method
//                                    display_name addMembers
//                                    signature_documentation
//                                    > @GeneratedFrom(attribute = "getMembers")
//                                    > public final Builder addMembers(User element)
//                                    documentation
//                                    > Adds one element to {@link AbstractTeam#getMembers() members} list.
//                                    >  @param element A members element
//                                    >  @return {@code this} builder for use in a chained invocation
//                                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                         ^^^^^^^ definition local 14
//                                                 display_name element
//                                                 signature_documentation
//                                                 > User element
//                                                 enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#addMembers().
//                                               ⌃ enclosing_range_end local 14
        this.members.add(Objects.requireNonNull(element, "members element"));
//           ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
//                   ^^^ reference semanticdb maven jdk 21 java/util/List#add().
//                       ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                               ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                              ^^^^^^^ reference local 14
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers().
  
      /**
       * Adds elements to {@link AbstractTeam#getMembers() members} list.
       * @param elements An array of members elements
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(+1).
      @GeneratedFrom(attribute = "getMembers")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                    ⌄ enclosing_range_start local 15
      public final Builder addMembers(User... elements) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                         ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(+1).
//                                    kind Method
//                                    display_name addMembers
//                                    signature_documentation
//                                    > @GeneratedFrom(attribute = "getMembers")
//                                    > public final Builder addMembers(User[] elements)
//                                    documentation
//                                    > Adds elements to {@link AbstractTeam#getMembers() members} list.
//                                    >  @param elements An array of members elements
//                                    >  @return {@code this} builder for use in a chained invocation
//                                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                            ^^^^^^^^ definition local 15
//                                                     display_name elements
//                                                     signature_documentation
//                                                     > User[] elements
//                                                     enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#addMembers(+1).
//                                                   ⌃ enclosing_range_end local 15
//           ⌄ enclosing_range_start local 16
        for (User element : elements) {
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                ^^^^^^^ definition local 16
//                        kind Variable
//                        display_name element
//                        signature_documentation
//                        > User element
//                        enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#addMembers(+1).
//                          ^^^^^^^^ reference local 15
//                      ⌃ enclosing_range_end local 16
          this.members.add(Objects.requireNonNull(element, "members element"));
//             ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
//                     ^^^ reference semanticdb maven jdk 21 java/util/List#add().
//                         ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                                 ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                                ^^^^^^^ reference local 16
        }
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(+1).
  
  
      /**
       * Sets or replaces all elements for {@link AbstractTeam#getMembers() members} list.
       * @param elements An iterable of members elements
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setMembers().
      @GeneratedFrom(attribute = "getMembers")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                    ⌄ enclosing_range_start local 17
      public final Builder setMembers(Iterable<? extends User> elements) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                         ^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setMembers().
//                                    kind Method
//                                    display_name setMembers
//                                    signature_documentation
//                                    > @GeneratedFrom(attribute = "getMembers")
//                                    > public final Builder setMembers(Iterable<? extends User> elements)
//                                    documentation
//                                    > Sets or replaces all elements for {@link AbstractTeam#getMembers() members} list.
//                                    >  @param elements An iterable of members elements
//                                    >  @return {@code this} builder for use in a chained invocation
//                                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                    relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                    ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                                       ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                                             ^^^^^^^^ definition local 17
//                                                                      display_name elements
//                                                                      signature_documentation
//                                                                      > Iterable<? extends User> elements
//                                                                      enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#setMembers().
//                                                                    ⌃ enclosing_range_end local 17
        this.members.clear();
//           ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
//                   ^^^^^ reference semanticdb maven jdk 21 java/util/List#clear().
        return addAllMembers(elements);
//             ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers().
//                           ^^^^^^^^ reference local 17
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setMembers().
  
      /**
       * Adds elements to {@link AbstractTeam#getMembers() members} list.
       * @param elements An iterable of members elements
       * @return {@code this} builder for use in a chained invocation
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers().
      @GeneratedFrom(attribute = "getMembers")
//     ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#
//                   ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/style/GeneratedFrom#attribute().
//                                       ⌄ enclosing_range_start local 18
      public final Builder addAllMembers(Iterable<? extends User> elements) {
//                 ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
//                         ^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers().
//                                       kind Method
//                                       display_name addAllMembers
//                                       signature_documentation
//                                       > @GeneratedFrom(attribute = "getMembers")
//                                       > public final Builder addAllMembers(Iterable<? extends User> elements)
//                                       documentation
//                                       > Adds elements to {@link AbstractTeam#getMembers() members} list.
//                                       >  @param elements An iterable of members elements
//                                       >  @return {@code this} builder for use in a chained invocation
//                                       relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). definition
//                                       relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers(). implementation reference
//                                       ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                                          ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                                                                ^^^^^^^^ definition local 18
//                                                                         display_name elements
//                                                                         signature_documentation
//                                                                         > Iterable<? extends User> elements
//                                                                         enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#addAllMembers().
//                                                                       ⌃ enclosing_range_end local 18
//           ⌄ enclosing_range_start local 19
        for (User element : elements) {
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//                ^^^^^^^ definition local 19
//                        kind Variable
//                        display_name element
//                        signature_documentation
//                        > User element
//                        enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#addAllMembers().
//                          ^^^^^^^^ reference local 18
//                      ⌃ enclosing_range_end local 19
          this.members.add(Objects.requireNonNull(element, "members element"));
//             ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
//                     ^^^ reference semanticdb maven jdk 21 java/util/List#add().
//                         ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                                 ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                                ^^^^^^^ reference local 19
        }
        return this;
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers().
  
      /**
       * Builds a new {@link Team Team}.
       * @return An immutable instance of Team
       * @throws java.lang.IllegalStateException if any required attributes are missing
       */
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#build().
      public Team build() {
//           ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                ^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#build().
//                      kind Method
//                      display_name build
//                      signature_documentation
//                      > public Team build()
//                      documentation
//                      > Builds a new {@link Team Team}.
//                      >  @return An immutable instance of Team
//                      >  @throws java.lang.IllegalStateException if any required attributes are missing
        if (initBits != 0) {
//          ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#initBits.
          throw new IllegalStateException(formatRequiredAttributesMessage());
//                  ^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/lang/IllegalStateException#`<init>`(+1).
//                                        ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#formatRequiredAttributesMessage().
        }
        return new Team(name, createUnmodifiableList(true, members));
//                 ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#`<init>`().
//                      ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#name.
//                            ^^^^^^^^^^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().
//                                                         ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#members.
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#build().
  
//    ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#formatRequiredAttributesMessage().
      private String formatRequiredAttributesMessage() {
//            ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#formatRequiredAttributesMessage().
//                                                   kind Method
//                                                   display_name formatRequiredAttributesMessage
//                                                   signature_documentation
//                                                   > private String formatRequiredAttributesMessage()
//      ⌄ enclosing_range_start local 20
        List<String> attributes = new ArrayList<>();
//      ^^^^ reference semanticdb maven jdk 21 java/util/List#
//           ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                   ^^^^^^^^^^ definition local 20
//                              kind Variable
//                              display_name attributes
//                              signature_documentation
//                              > List<String> attributes
//                              enclosing_symbol semanticdb maven . . com/example/model/Team#Builder#formatRequiredAttributesMessage().
//                                    ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+1).
//                                                 ⌃ enclosing_range_end local 20
        if ((initBits & INIT_BIT_NAME) != 0) attributes.add("name");
//           ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#initBits.
//                      ^^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#INIT_BIT_NAME.
//                                           ^^^^^^^^^^ reference local 20
//                                                      ^^^ reference semanticdb maven jdk 21 java/util/List#add().
        return "Cannot build Team, some of required attributes are not set " + attributes;
//                                                                             ^^^^^^^^^^ reference local 20
      }
//    ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#formatRequiredAttributesMessage().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().
//                                            ⌄ enclosing_range_start local 21
//                                                                            ⌄ enclosing_range_start local 22
//                                                                                                ⌄ enclosing_range_start local 23
    private static <T> List<T> createSafeList(Iterable<? extends T> iterable, boolean checkNulls, boolean skipNulls) {
//                  ^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//                    kind TypeParameter
//                    display_name T
//                    signature_documentation
//                    > T
//                     ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                          ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//                             ^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().
//                                            kind StaticMethod
//                                            display_name createSafeList
//                                            signature_documentation
//                                            > private static <T> List<T> createSafeList(Iterable<? extends T> iterable, boolean checkNulls, boolean skipNulls)
//                                            ^^^^^^^^ reference semanticdb maven jdk 21 java/lang/Iterable#
//                                                               ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//                                                                  ^^^^^^^^ definition local 21
//                                                                           display_name iterable
//                                                                           signature_documentation
//                                                                           > Iterable<? extends T> iterable
//                                                                           enclosing_symbol semanticdb maven . . com/example/model/Team#createSafeList().
//                                                                                    ^^^^^^^^^^ definition local 22
//                                                                                               display_name checkNulls
//                                                                                               signature_documentation
//                                                                                               > boolean checkNulls
//                                                                                               enclosing_symbol semanticdb maven . . com/example/model/Team#createSafeList().
//                                                                                                        ^^^^^^^^^ definition local 23
//                                                                                                                  display_name skipNulls
//                                                                                                                  signature_documentation
//                                                                                                                  > boolean skipNulls
//                                                                                                                  enclosing_symbol semanticdb maven . . com/example/model/Team#createSafeList().
//                                                                         ⌃ enclosing_range_end local 21
//                                                                                             ⌃ enclosing_range_end local 22
//                                                                                                                ⌃ enclosing_range_end local 23
//    ⌄ enclosing_range_start local 24
      ArrayList<T> list;
//    ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
//              ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//                 ^^^^ definition local 24
//                      kind Variable
//                      display_name list
//                      signature_documentation
//                      > ArrayList<T> list
//                      enclosing_symbol semanticdb maven . . com/example/model/Team#createSafeList().
//                     ⌃ enclosing_range_end local 24
      if (iterable instanceof Collection<?>) {
//        ^^^^^^^^ reference local 21
//                            ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collection#
//      ⌄ enclosing_range_start local 25
        int size = ((Collection<?>) iterable).size();
//          ^^^^ definition local 25
//               kind Variable
//               display_name size
//               signature_documentation
//               > int size
//               enclosing_symbol semanticdb maven . . com/example/model/Team#createSafeList().
//                   ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collection#
//                                  ^^^^^^^^ reference local 21
//                                            ^^^^ reference semanticdb maven jdk 21 java/util/Collection#size().
//                                                  ⌃ enclosing_range_end local 25
        if (size == 0) return Collections.emptyList();
//          ^^^^ reference local 25
//                            ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                                        ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#emptyList().
        list = new ArrayList<>(size);
//      ^^^^ reference local 24
//                 ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`().
//                             ^^^^ reference local 25
      } else {
        list = new ArrayList<>();
//      ^^^^ reference local 24
//                 ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+1).
      }
//         ⌄ enclosing_range_start local 26
      for (T element : iterable) {
//         ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//           ^^^^^^^ definition local 26
//                   kind Variable
//                   display_name element
//                   signature_documentation
//                   > T element
//                   enclosing_symbol semanticdb maven . . com/example/model/Team#createSafeList().
//                     ^^^^^^^^ reference local 21
//                 ⌃ enclosing_range_end local 26
        if (skipNulls && element == null) continue;
//          ^^^^^^^^^ reference local 23
//                       ^^^^^^^ reference local 26
        if (checkNulls) Objects.requireNonNull(element, "element");
//          ^^^^^^^^^^ reference local 22
//                      ^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#
//                              ^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Objects#requireNonNull(+1).
//                                             ^^^^^^^ reference local 26
        list.add(element);
//      ^^^^ reference local 24
//           ^^^ reference semanticdb maven jdk 21 java/util/ArrayList#add().
//               ^^^^^^^ reference local 26
      }
      return list;
//           ^^^^ reference local 24
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().[T]
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createSafeList().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().[T]
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().
//                                                    ⌄ enclosing_range_start local 27
//                                                                   ⌄ enclosing_range_start local 28
    private static <T> List<T> createUnmodifiableList(boolean clone, List<? extends T> list) {
//                  ^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().[T]
//                    kind TypeParameter
//                    display_name T
//                    signature_documentation
//                    > T
//                     ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                          ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().[T]
//                             ^^^^^^^^^^^^^^^^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().
//                                                    kind StaticMethod
//                                                    display_name createUnmodifiableList
//                                                    signature_documentation
//                                                    > private static <T> List<T> createUnmodifiableList(boolean clone, List<? extends T> list)
//                                                            ^^^^^ definition local 27
//                                                                  display_name clone
//                                                                  signature_documentation
//                                                                  > boolean clone
//                                                                  enclosing_symbol semanticdb maven . . com/example/model/Team#createUnmodifiableList().
//                                                                   ^^^^ reference semanticdb maven jdk 21 java/util/List#
//                                                                                  ^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().[T]
//                                                                                     ^^^^ definition local 28
//                                                                                          display_name list
//                                                                                          signature_documentation
//                                                                                          > List<? extends T> list
//                                                                                          enclosing_symbol semanticdb maven . . com/example/model/Team#createUnmodifiableList().
//                                                                ⌃ enclosing_range_end local 27
//                                                                                        ⌃ enclosing_range_end local 28
      switch(list.size()) {
//           ^^^^ reference local 28
//                ^^^^ reference semanticdb maven jdk 21 java/util/List#size().
      case 0: return Collections.emptyList();
//                   ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                               ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#emptyList().
      case 1: return Collections.singletonList(list.get(0));
//                   ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                               ^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#singletonList().
//                                             ^^^^ reference local 28
//                                                  ^^^ reference semanticdb maven jdk 21 java/util/List#get().
      default:
        if (clone) {
//          ^^^^^ reference local 27
          return Collections.unmodifiableList(new ArrayList<>(list));
//               ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                           ^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#unmodifiableList().
//                                                ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#`<init>`(+2).
//                                                            ^^^^ reference local 28
        } else {
          if (list instanceof ArrayList<?>) {
//            ^^^^ reference local 28
//                            ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
            ((ArrayList<?>) list).trimToSize();
//            ^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#
//                          ^^^^ reference local 28
//                                ^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/ArrayList#trimToSize().
          }
          return Collections.unmodifiableList(list);
//               ^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#
//                           ^^^^^^^^^^^^^^^^ reference semanticdb maven jdk 21 java/util/Collections#unmodifiableList().
//                                            ^^^^ reference local 28
        }
      }
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().[T]
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#createUnmodifiableList().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
  
