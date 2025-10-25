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

    public void addItems() {
        addCard("Apple", "A sweet red fruit rich in fiber and vitamin C.", "src/images/apple.jpg");
        addCard("Banana", "A soft, yellow tropical fruit high in potassium.", "src/images/banana.jpg");
        addCard("Orange", "A juicy citrus fruit loaded with vitamin C.", "src/images/orange.jpg");
        addCard("Mango", "A tropical delight known as the king of fruits.", "src/images/mango.jpg");
        addCard("Grapes", "Small, juicy fruits that grow in bunches.", "src/images/grapes.jpg");
        addCard("Pineapple", "A spiky tropical fruit with tangy taste.", "src/images/pineapple.jpg");
        addCard("Watermelon", "A large green fruit with sweet red flesh.", "src/images/watermelon.jpg");
        addCard("Strawberry", "A red heart-shaped fruit loved worldwide.", "src/images/strawberry.jpg");
    }

    public void addCard(String title, String description, String image) {
        ItemCard xo = new ItemCard(title, description, image);
        itemCards.add(xo);
        cataloguePanel.add(xo.getPanel());
    }

    public void filter() {
        String key = catalogueField.getText().toLowerCase();
        cataloguePanel.removeAll();
        for (ItemCard xo : itemCards) {
            if (xo.getTitle().toLowerCase().contains(key)) {
                cataloguePanel.add(xo.getPanel());
            }
        }

        cataloguePanel.revalidate();
        cataloguePanel.repaint();
    }