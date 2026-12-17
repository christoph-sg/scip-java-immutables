package com.example;

import com.example.model.Team;
import com.example.model.User;

/** Uses the generated members, so the index has references into generated code. */
public final class Main {
  private Main() {}

  public static void main(String[] args) {
    User alice = User
      .builder()
      .setId(1)
      .setEmail("alice@example.com")
      .setActive(true)
      .addRoles("admin")
      .build();

    User bob = alice.withId(2).withEmail("bob@example.com").withNickname("bobby");

    Team team = Team.builder().setName("core").addMembers(alice, bob).build();

    System.out.println(team.getName() + " has " + team.getSize() + " members");
    System.out.println(bob.getNickname().orElse("-") + " " + bob.isActive());
  }
}
