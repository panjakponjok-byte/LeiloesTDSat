import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {
    public void cadastrarProduto(ProdutosDTO produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        try (var conexao = new conectaDAO().connectDB();
             var comando = conexao.prepareStatement(sql)) {
            comando.setString(1, produto.getNome());
            comando.setInt(2, produto.getValor());
            comando.setString(3, produto.getStatus());
            if (comando.executeUpdate() != 1) {
                throw new SQLException("O cadastro não foi confirmado.");
            }
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() {
        return new ArrayList<>();
    }
}
