package onboarding.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PingControllerTest {
    @Test
    void returnsOk() {
        assertEquals("ok", new PingController().ping().get("status"));
    }
}
