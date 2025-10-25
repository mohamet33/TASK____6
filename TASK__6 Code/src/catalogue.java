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
