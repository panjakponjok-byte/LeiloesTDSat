import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class conectaDAO {
    public Connection connectDB() throws SQLException {
        Path arquivo = Path.of(System.getProperty("user.home"), ".leiloes", "banco.properties");
        Properties dados = new Properties();
        try (var leitor = Files.newBufferedReader(arquivo)) {
            dados.load(leitor);
        } catch (IOException | IllegalArgumentException erro) {
            throw new SQLException("Confira o arquivo .leiloes/banco.properties.", erro);
        }
        String banco = dados.getProperty("banco", "uc11");
        if (!banco.matches("[a-zA-Z0-9_]+") || dados.getProperty("usuario", "").isBlank()) {
            throw new SQLException("Confira banco e usuario em banco.properties.");
        }
        String url = "jdbc:mysql://127.0.0.1:3306/" + banco
                + "?connectTimeout=4000&socketTimeout=10000&sslMode=REQUIRED&characterEncoding=UTF-8";
        return DriverManager.getConnection(url, dados.getProperty("usuario"), dados.getProperty("senha", ""));
    }
}
