import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.awt.Font;
import javax.swing.UIManager;

final class Tema {
    static final Color FUNDO = new Color(0x282A36), PAINEL = new Color(0x44475A),
            TEXTO = new Color(0xF8F8F2), ROXO = new Color(0xBD93F9), CIANO = new Color(0x8BE9FD);

    private Tema() {}

    static void instalar() {
        FlatDarkLaf.setup();
        UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 14));
        aplicar(FUNDO, "Panel.background OptionPane.background Table.background Viewport.background "
                + "TableHeader.background Button.default.foreground Table.selectionForeground");
        aplicar(PAINEL, "Button.background TextField.background Table.alternateRowColor");
        aplicar(TEXTO, "Button.foreground Label.foreground TextField.foreground Table.foreground");
        aplicar(ROXO, "Component.focusColor Component.focusedBorderColor Button.default.background Button.borderColor");
        aplicar(CIANO, "TableHeader.foreground Table.selectionBackground Component.borderColor TextField.caretForeground");
        UIManager.put("Table.rowHeight", 26);
        UIManager.put("Button.margin", new java.awt.Insets(5, 9, 5, 9));
        UIManager.put("OptionPane.icon.informationColor", CIANO);
        UIManager.put("OptionPane.icon.errorColor", new Color(0xFF5555));
        UIManager.put("Component.focusWidth", 3);
    }

    private static void aplicar(Color cor, String chaves) {
        for (String chave : chaves.split(" ")) UIManager.put(chave, cor);
    }
}
