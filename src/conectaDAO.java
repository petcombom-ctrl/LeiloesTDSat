
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.JOptionPane;

public class conectaDAO {

    public Connection connectDB() {

        try {
            Path arquivo = Paths.get(
                System.getProperty("user.home"),
                ".leiloes-tdsat",
                "db.properties"
            );

            Properties config = new Properties();

            try (FileInputStream entrada =
                    new FileInputStream(arquivo.toFile())) {
                config.load(entrada);
            }

            String url = config.getProperty("db.url");
            String usuario = config.getProperty("db.user");
            String senha = config.getProperty("db.password");

            return DriverManager.getConnection(url, usuario, senha);

        } catch (IOException | SQLException erro) {

            JOptionPane.showMessageDialog(
                null,
                "Erro ao conectar ao banco de dados: "
                + erro.getMessage()
            );

            return null;
        }
    }
}
