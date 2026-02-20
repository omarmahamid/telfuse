package io.telfuse;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class TelfuseApplicationTest {

    @Test
    void startsWithoutFailure() {
        assertDoesNotThrow(() -> TelfuseApplication.main(new String[0]));
    }
}
