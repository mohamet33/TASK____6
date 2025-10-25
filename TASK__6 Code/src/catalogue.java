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

    public class ItemCard {
        public String title;
        public JPanel panel;

        public ItemCard(String title, String description, String image) {
            this.title = title;

            panel = new JPanel();
            panel.setLayout(new BorderLayout());
            panel.setPreferredSize(new Dimension(180, 250));
            panel.setBackground(Color.white);
            panel.setBorder(BorderFactory.createLineBorder(Color.blue, 2));
            panel.setCursor(new Cursor(Cursor.HAND_CURSOR));

            ImageIcon xoxo = new ImageIcon(image);
            Image jojo = xoxo.getImage().getScaledInstance(160, 120, Image.SCALE_SMOOTH);
            JLabel img = new JLabel(new ImageIcon(jojo));
            img.setHorizontalAlignment(SwingConstants.CENTER);
            panel.add(img, BorderLayout.NORTH);

            JLabel label = new JLabel(title, SwingConstants.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 14));
            label.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            panel.add(label, BorderLayout.CENTER);

            JTextArea group2 = new JTextArea(description);
            group2.setLineWrap(true);
            group2.setWrapStyleWord(true);
            group2.setEditable(false);
            group2.setBackground(Color.white);
            group2.setFont(new Font("SansSerif", Font.BOLD, 12));
            group2.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            panel.add(group2, BorderLayout.SOUTH);

            panel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    panel.setBorder(BorderFactory.createLineBorder(new Color(100, 149, 237), 3));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    panel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    showOfDetails(title, description, image);
                }
            });

            JButton button = new JButton("View More");
            button.addActionListener(e -> showOfDetails(title, description, image));
            JPanel buttonP = new JPanel();
            buttonP.add(button);
            panel.add(buttonP, BorderLayout.PAGE_END);
        }

        public String getTitle() {
            return title;
        }

        public JPanel getPanel() {
            return panel;
        }
        public void showOfDetails(String title, String description, String image) {
            ImageIcon icon = new ImageIcon(image);
            Image scal = icon.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
            JLabel labelI = new JLabel(new ImageIcon(scal));
            JTextArea groupMembers = new JTextArea(description + "\n\nWould you like to add to favorites?");
            groupMembers.setEditable(false);
            groupMembers.setLineWrap(true);
            groupMembers.setWrapStyleWord(true);
            groupMembers.setBackground(null);
            Object[] options = {"Add to Favorites", "Close"};
            int choice = JOptionPane.showOptionDialog(catalogueFrame, new Object[]{labelI, groupMembers},
                    title, JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[1]);

            if (choice == JOptionPane.YES_NO_OPTION) {
                JOptionPane.showMessageDialog(catalogueFrame, title + "added to favorites");
            }
        }
    }
}
