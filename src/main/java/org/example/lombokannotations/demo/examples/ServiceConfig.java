package org.example.lombokannotations.demo.examples;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class ServiceConfig {

    private String environment;

    private int retryCount;
    private boolean dryRun;
}

