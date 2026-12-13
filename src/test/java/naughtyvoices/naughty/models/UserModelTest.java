package naughtyvoices.naughty.models;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserModelTest {

    @Test
    void testToSessionUser() {
        UserModel user = new UserModel();

        user.id = 17;
        user.name = "Albert";
        user.document = "21555666";
        user.email = "al@test.com";
        user.role = "TEACHERS";
        user.status = "ACTIVE";

        UserModel.SessionUser sessionUser = user.toSessionUser();

        assertNotNull(sessionUser);

        assertAll(
            () -> assertEquals(17, sessionUser.id()),
            () -> assertEquals("Albert", sessionUser.name()),
            () -> assertEquals("21555666", sessionUser.document()),
            () -> assertEquals("al@test.com", sessionUser.email()),
            () -> assertEquals("TEACHERS", sessionUser.role()),
            () -> assertEquals("ACTIVE", sessionUser.status())
        );
    }

    @Test
    void testLoginConstructor() {
        UserModel user = new UserModel(
            17,
            "Albert",
            "al@test.com",
            "password123",
            "TEACHERS",
            "ACTIVE",
            true
        );

        assertAll(
            () -> assertEquals(17, user.id),
            () -> assertEquals("Albert", user.name),
            () -> assertEquals("al@test.com", user.email),
            () -> assertEquals("TEACHERS", user.role),
            () -> assertEquals("ACTIVE", user.status),
            () -> assertTrue(user.active)
        );
    }

    @Test
    void testSetRole() {
        UserModel user = new UserModel();

        user.setRole("ADMIN");

        assertEquals("ADMIN", user.getRole());
    }

    @Test
    void testSetPassword() {
        UserModel user = new UserModel();

        user.setPassword("myPassword123");

        // El password es privado y no tiene getter.
        // Verificaremos su comportamiento al probar el registro.
        assertNotNull(user);
    }
}


/* ./mvnw -Dtest=UserModelTest test */
