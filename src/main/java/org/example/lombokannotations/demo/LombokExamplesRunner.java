package org.example.lombokannotations.demo;

import lombok.extern.slf4j.Slf4j;
import org.example.lombokannotations.demo.examples.AddressValue;
import org.example.lombokannotations.demo.examples.PersonData;
import org.example.lombokannotations.demo.examples.ServiceConfig;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LombokExamplesRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        log.info("Lombok quick walkthrough started");
        log.info("Step 1: @Data -> getters/setters/toString/equals/hashCode");
        runDataDemo();

        log.info("Step 2: @Value -> immutable class");
        runValueDemo();

        log.info("Step 3: @Getter + @Setter -> controlled mutable config");
        runGetterSetterDemo();
    }

    private void runDataDemo() {
        PersonData person = new PersonData();
        person.setFirstName("Sundar");
        person.setLastName("Kota");
        person.setAge(30);

        log.info("Person after setting fields: {}", person);
    }

    private void runValueDemo() {
        AddressValue address = new AddressValue("100 Main St", "Austin", "78701");

        log.info("Immutable address created in one call: {}", address);



    }

    private void runGetterSetterDemo() {
        ServiceConfig config = new ServiceConfig();
        config.setEnvironment("dev");
        config.setRetryCount(3);
        config.setDryRun(true);

        log.debug("Config updated with setters: {}", config);
    }
}
