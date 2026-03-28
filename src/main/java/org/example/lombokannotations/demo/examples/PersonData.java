package org.example.lombokannotations.demo.examples;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonData {

    private String firstName;
    private String lastName;
    private int age;
}

