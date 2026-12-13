package naughtyvoices.naughty.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class XUserModelTest {

    @Test
    void testToSessionUser() {

        // Arrange: preparar el usuario
        UserModel user = new UserModel();

        user.id = 17;
        user.name = "Albert";
        user.document = "21555666";
        user.email = "al@test.com";
        user.status = "ACTIVE";

        // Act: ejecutar el método
        UserModel.SessionUser sessionUser =
                user.toSessionUser();

        // Assert: comprobar los resultados
        assertNotNull(sessionUser);

        assertAll(
            () -> assertEquals(17, sessionUser.id()),
            () -> assertEquals("Albert", sessionUser.name()),
            () -> assertEquals("21555666", sessionUser.document()),
            () -> assertEquals("al@test.com", sessionUser.email()),
            () -> assertEquals("ACTIVE", sessionUser.status())
        );
    }
}




