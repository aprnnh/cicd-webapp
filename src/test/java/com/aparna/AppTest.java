package com.aparna;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void messageMentionsPipeline() {
        assertTrue(App.message().contains("pipeline"));
    }
}
