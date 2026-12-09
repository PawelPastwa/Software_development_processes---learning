package operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static java.time.Duration.ofSeconds;

import org.example.operations.LongOperation;
import org.junit.jupiter.api.Test;

class LongOperationTest {

    @Test
    void timeoutExceededWithResult() {
        LongOperation operation = new LongOperation();

        int result = assertTimeout(ofSeconds(6), () -> {
            return operation.executeSlowly();
        });
        assertEquals(200, result);
    }

    @Test
    void timeoutPreemptivelyExceeded() {
        LongOperation operation = new LongOperation();

        // Wykonanie zostanie przerwane natychmiast po przekroczeniu limitu.
        assertTimeoutPreemptively(ofSeconds(1), () -> {
            operation.executeSlowly();
        });
    }
}