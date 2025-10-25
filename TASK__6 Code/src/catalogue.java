import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class catalogue {
    public JFrame catalogueFrame;
    public JPanel cataloguePanel;
    public JTextField catalogueField;
    public ArrayList<ItemCard> itemCards;

    public catalogue() {
        catalogueFrame = new JFrame("Catalogue of Fruit");
        catalogueFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        catalogueFrame.setSize(900, 600);
        catalogueFrame.setLocationRelativeTo(null);
        catalogueFrame.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        catalogueField = new JTextField();
        catalogueField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        catalogueField.setToolTipText("Search Fruits...");
        panel.add(catalogueField, BorderLayout.CENTER);
        catalogueFrame.add(panel, BorderLayout.NORTH);

        cataloguePanel = new JPanel();
        cataloguePanel.setLayout(new GridLayout(0, 4, 15, 15));
        cataloguePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scroll = new JScrollPane(cataloguePanel);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        catalogueFrame.add(scroll, BorderLayout.CENTER);

        itemCards = new ArrayList<>();
        addItems();

        catalogueField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }
        });

        catalogueFrame.setVisible(true);
    }

