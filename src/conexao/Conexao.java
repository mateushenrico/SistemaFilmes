package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://srv1148.hstgr.io:3306/u262124046_teste_java";

    private static final String USUARIO = "u262124046_teste_java";
    private static final String SENHA = "#Circuit0555";

    public static Connection conectar() {

        try {

            return DriverManager.getConnection(URL, USUARIO, SENHA);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Erro ao conectar no banco!\n" + e.getMessage());

            return null;
        }
    }
}