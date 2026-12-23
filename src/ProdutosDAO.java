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

    public ArrayList<ProdutosDTO> listarProdutos() throws SQLException {
        ArrayList<ProdutosDTO> produtos = new ArrayList<>();
        String sql = "SELECT id, nome, valor, status FROM produtos ORDER BY id";
        try (var conexao = new conectaDAO().connectDB();
             var comando = conexao.prepareStatement(sql);
             var resultado = comando.executeQuery()) {
            while (resultado.next()) {
                ProdutosDTO produto = new ProdutosDTO();
                produto.setId(resultado.getBigDecimal("id").toBigIntegerExact());
                produto.setNome(resultado.getString("nome"));
                produto.setValor(resultado.getObject("valor", Integer.class));
                produto.setStatus(resultado.getString("status"));
                produtos.add(produto);
            }
        }
        return produtos;
    }
}
