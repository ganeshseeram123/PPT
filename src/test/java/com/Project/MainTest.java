package com.Project;
import com.Project1.Main3;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    void testMessage() {
        int j = 15;
        assertEquals(j, Main3.k, "All the main classes didnt run executed successfully");
    }
}