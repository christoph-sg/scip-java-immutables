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
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName().
    public abstract String getName();
//                  ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                         ^^^^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getName().
//                                 kind AbstractMethod
//                                 display_name getName
//                                 signature_documentation
//                                 > public abstract String getName()
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setName(). implementation reference
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getName(). implementation reference
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#name. implementation reference
//                                 relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withName(). implementation reference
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
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addAllMembers(). implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(). implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(+1). implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setMembers(). implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getMembers(). implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#members. implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers(). implementation reference
//                                        relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#withMembers(+1). implementation reference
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
//                     relationship semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#size. implementation reference
      return getMembers().size();
//           ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getMembers().
//                        ^^^^ reference semanticdb maven jdk 21 java/util/List#size().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#getSize().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/AbstractTeam#
  
