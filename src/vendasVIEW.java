import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JDialog {
    private final JLabel resumo = new JLabel("Consultando vendas...");
    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"ID", "Nome", "Valor", "Status"}, 0) {
        @Override public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    public vendasVIEW(JFrame origem) {
        super(origem, "Leilões | Vendas", true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        JPanel painel = new JPanel(new BorderLayout(12, 16));
        painel.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        JLabel titulo = new JLabel("Produtos vendidos");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        titulo.setForeground(Tema.CIANO);
        painel.add(titulo, BorderLayout.NORTH);
        JTable tabela = new JTable(modelo);
        tabela.getAccessibleContext().setAccessibleName("Produtos vendidos");
        tabela.getTableHeader().setReorderingAllowed(false);
        tabela.getColumnModel().getColumn(1).setPreferredWidth(240);
        tabela.setFillsViewportHeight(true);
        painel.add(new JScrollPane(tabela));
        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(e -> dispose());
        JPanel rodape = new JPanel(new BorderLayout());
        rodape.add(resumo);
        rodape.add(voltar, BorderLayout.EAST);
        painel.add(rodape, BorderLayout.SOUTH);
        setContentPane(painel);
        getRootPane().setDefaultButton(voltar);
        setMinimumSize(new Dimension(540, 320));
        setSize(600, 410);
        setLocationRelativeTo(origem);
        consultar();
    }

    private void consultar() {
        new SwingWorker<List<ProdutosDTO>, Void>() {
            @Override protected List<ProdutosDTO> doInBackground() throws SQLException {
                return new ProdutosDAO().listarProdutosVendidos();
            }

            @Override protected void done() {
                if (!isDisplayable()) return;
                try {
                    var itens = get();
                    for (ProdutosDTO p : itens) {
                        modelo.addRow(new Object[]{p.getId(), p.getNome(), p.getValor(), p.getStatus()});
                    }
                    resumo.setText(itens.isEmpty() ? "Nenhuma venda registrada." : "Total de vendas: " + itens.size());
                } catch (InterruptedException erro) {
                    Thread.currentThread().interrupt();
                    resumo.setText("Consulta interrompida.");
                } catch (ExecutionException erro) {
                    resumo.setText("Falha na consulta. Confira o MySQL e tente novamente.");
                }
            }
        }.execute();
    }
}
