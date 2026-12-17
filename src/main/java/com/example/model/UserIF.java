package com.example.model;

import com.example.style.HubSpotStyle;
import java.util.List;
import java.util.Optional;
import org.immutables.value.Value;

/** Generates {@code User}: the {@code IF} suffix is trimmed. */
@Value.Immutable
@HubSpotStyle
public interface UserIF {
  long getId();

  String getEmail();

  boolean isActive();

  Optional<String> getNickname();

  List<String> getRoles();

  @Value.Default
  default int getLoginCount() {
    return 0;
  }
}
