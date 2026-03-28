package org.example.lombokannotations.demo.examples;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString(exclude = "internalCode")
@EqualsAndHashCode(of = "name")
public class Team {

    private String name;
    private int memberCount;
    private String internalCode;
}

