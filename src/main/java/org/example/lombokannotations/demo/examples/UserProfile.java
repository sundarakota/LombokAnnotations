package org.example.lombokannotations.demo.examples;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import lombok.With;

@Getter
@With
@ToString
@AllArgsConstructor
public class UserProfile {

    private final String username;
    private final boolean emailNotificationsEnabled;
}
