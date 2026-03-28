package org.example.lombokannotations.demo.examples;

import java.util.List;

import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import lombok.ToString;

@Builder(toBuilder = true)
@Getter
@ToString
public class TaskBoard {

    private String title;

    @Singular("task")
    private List<String> tasks;
}

