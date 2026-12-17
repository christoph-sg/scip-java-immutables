  package com.example;
//        ^^^ reference semanticdb maven . . com/
//            ^^^^^^^ reference semanticdb maven . . com/example/
  
  import com.example.model.Team;
//       ^^^ reference semanticdb maven . . com/
//           ^^^^^^^ reference semanticdb maven . . com/example/
//                   ^^^^^ reference semanticdb maven . . com/example/model/
//                         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
  import com.example.model.User;
//       ^^^ reference semanticdb maven . . com/
//           ^^^^^^^ reference semanticdb maven . . com/example/
//                   ^^^^^ reference semanticdb maven . . com/example/model/
//                         ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
  
  /** Uses the generated members, so the index has references into generated code. */
//⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#
  public final class Main {
//                   ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#
//                        kind Class
//                        display_name Main
//                        signature_documentation
//                        > public final class Main
//                        documentation
//                        > Uses the generated members, so the index has references into generated code.
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#`<init>`().
    private Main() {}
//          ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#`<init>`().
//               kind Constructor
//               display_name <init>
//               signature_documentation
//               > private Main()
//                  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#`<init>`().
  
//  ⌄ enclosing_range_start semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#main().
//                          ⌄ enclosing_range_start local 0
    public static void main(String[] args) {
//                     ^^^^ definition semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#main().
//                          kind StaticMethod
//                          display_name main
//                          signature_documentation
//                          > public static void main(String[] args)
//                          ^^^^^^ reference semanticdb maven jdk 21 java/lang/String#
//                                   ^^^^ definition local 0
//                                        display_name args
//                                        signature_documentation
//                                        > String[] args
//                                        enclosing_symbol semanticdb maven . . com/example/Main#main().
//                                      ⌃ enclosing_range_end local 0
//    ⌄ enclosing_range_start local 1
      User alice = User
//    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//         ^^^^^ definition local 1
//               kind Variable
//               display_name alice
//               signature_documentation
//               > User alice
//               enclosing_symbol semanticdb maven . . com/example/Main#main().
//                 ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
        .builder()
//       ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#builder().
        .setId(1)
//       ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setId().
        .setEmail("alice@example.com")
//       ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setEmail().
        .setActive(true)
//       ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#setActive().
        .addRoles("admin")
//       ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#addRoles().
        .build();
//       ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#Builder#build().
//              ⌃ enclosing_range_end local 1
  
//    ⌄ enclosing_range_start local 2
      User bob = alice.withId(2).withEmail("bob@example.com").withNickname("bobby");
//    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#
//         ^^^ definition local 2
//             kind Variable
//             display_name bob
//             signature_documentation
//             > User bob
//             enclosing_symbol semanticdb maven . . com/example/Main#main().
//               ^^^^^ reference local 1
//                     ^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withId().
//                               ^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withEmail().
//                                                            ^^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#withNickname().
//                                                                                 ⌃ enclosing_range_end local 2
  
//    ⌄ enclosing_range_start local 3
      Team team = Team.builder().setName("core").addMembers(alice, bob).build();
//    ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//         ^^^^ definition local 3
//              kind Variable
//              display_name team
//              signature_documentation
//              > Team team
//              enclosing_symbol semanticdb maven . . com/example/Main#main().
//                ^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#
//                     ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#builder().
//                               ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#setName().
//                                               ^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#addMembers(+1).
//                                                          ^^^^^ reference local 1
//                                                                 ^^^ reference local 2
//                                                                      ^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#Builder#build().
//                                                                             ⌃ enclosing_range_end local 3
  
      System.out.println(team.getName() + " has " + team.getSize() + " members");
//    ^^^^^^ reference semanticdb maven jdk 21 java/lang/System#
//           ^^^ reference semanticdb maven jdk 21 java/lang/System#out.
//               ^^^^^^^ reference semanticdb maven jdk 21 java/io/PrintStream#println(+8).
//                       ^^^^ reference local 3
//                            ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getName().
//                                                  ^^^^ reference local 3
//                                                       ^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/Team#getSize().
      System.out.println(bob.getNickname().orElse("-") + " " + bob.isActive());
//    ^^^^^^ reference semanticdb maven jdk 21 java/lang/System#
//           ^^^ reference semanticdb maven jdk 21 java/lang/System#out.
//               ^^^^^^^ reference semanticdb maven jdk 21 java/io/PrintStream#println(+8).
//                       ^^^ reference local 2
//                           ^^^^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#getNickname().
//                                         ^^^^^^ reference semanticdb maven jdk 21 java/util/Optional#orElse().
//                                                             ^^^ reference local 2
//                                                                 ^^^^^^^^ reference semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/model/User#isActive().
    }
//  ⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#main().
  }
//⌃ enclosing_range_end semanticdb maven maven/com.example/scip-java-immutables 0.1.0-SNAPSHOT com/example/Main#
  
