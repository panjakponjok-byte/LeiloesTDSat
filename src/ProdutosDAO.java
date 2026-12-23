import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {
    public boolean venderProduto(java.math.BigInteger id) throws SQLException {
        if (id == null || id.signum() <= 0 || id.bitLength() > 64) {
            throw new IllegalArgumentException("Informe um ID de produto válido.");
        }
        // A condição na própria atualização evita duas vendas simultâneas do mesmo item.
        String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status = 'A Venda'";
        try (var conexao = new conectaDAO().connectDB();
             var comando = conexao.prepareStatement(sql)) {
            comando.setBigDecimal(1, new java.math.BigDecimal(id));
            return comando.executeUpdate() == 1;
        }
    }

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
        return consultar("SELECT id, nome, valor, status FROM produtos ORDER BY id");
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() throws SQLException {
        return consultar("SELECT id, nome, valor, status FROM produtos WHERE status = 'Vendido' ORDER BY id");
    }

    private ArrayList<ProdutosDTO> consultar(String sql) throws SQLException {
        ArrayList<ProdutosDTO> produtos = new ArrayList<>();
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
