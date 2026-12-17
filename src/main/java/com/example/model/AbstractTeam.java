package com.example.model;

import com.example.style.HubSpotStyle;
import java.util.List;
import org.immutables.value.Value;

/** Generates {@code Team}: the {@code Abstract} prefix is trimmed. */
@Value.Immutable
@HubSpotStyle
public abstract class AbstractTeam {
  public abstract String getName();

  public abstract List<User> getMembers();

  @Value.Derived
  public int getSize() {
    return getMembers().size();
  }
}
