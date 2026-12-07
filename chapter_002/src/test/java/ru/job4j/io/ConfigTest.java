package ru.job4j.io;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.*;

public class ConfigTest {
    @Test
    public void whenPairWithoutComment() {
        String path = "..//app.proppperties";
        Config config = new Config(path);
        config.load();
        assertThat(
                config.value("name"),
                is("Petr Arsentev")
        );
    }

    @Test
    public void whenPairWithComment() {
        String path = "..//app.proppperties";
        Config config = new Config(path);
        config.load();

        assertThat(
                config.value("name"),
                is("Petr Arsentev")
        );
    }
}
