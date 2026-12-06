package naughtyvoices.naughty;

import java.sql.SQLException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import naughtyvoices.naughty.utilities.SqlConnection;

@SpringBootTest
class NaughtyApplicationTests {

	@Test
	void contextLoads() {
	}


	public void testDatabaseConnection() {
    String sql = "{call register_teacher_document(?,?,?,?,?,?,?,?)}";

    try (
        Connection conn = SqlConnection.getConnection();
        CallableStatement stmt = conn.prepareCall(sql)
    ) {

        System.out.println("Connection established");

        stmt.setInt(1, 17);
        stmt.setString(2, "UNCLASSIFIED");
        stmt.setString(3, "test.pdf");
        stmt.setString(4, "test-uuid.pdf");
        stmt.setString(5, "/tmp/test-uuid.pdf");
        stmt.setString(6, "application/pdf");
        stmt.setLong(7, 1024);

        stmt.registerOutParameter(8, Types.SMALLINT);

        System.out.println("Parameters configured");

        stmt.execute();

        System.out.println(
            "Result: " + stmt.getInt(8)
        );

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
