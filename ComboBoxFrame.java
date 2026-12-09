
import java.awt.FlowLayout;
import java.awt.event.ItemEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;

public class ComboBoxFrame extends JFrame {

    private JComboBox<String> imagesJComboBox;
    private JLabel imageLabel;

    private String[] imageNames = {
        "bug1.gif",
        "bug2.gif",
        "travelbug.gif",
        "buganim.gif"
    };

    private ImageIcon[] icons = {
        new ImageIcon("bug1.gif"),
        new ImageIcon("bug2.gif"),
        new ImageIcon("travelbug.gif"),
        new ImageIcon("buganim.gif")
    };

    public ComboBoxFrame() {

        super("Testing JComboBox");
        setLayout(new FlowLayout());

        imagesJComboBox = new JComboBox<>(imageNames);
        imagesJComboBox.setMaximumRowCount(3);

        imageLabel = new JLabel(icons[0]);

        imagesJComboBox.addItemListener(event -> {
            if (event.getStateChange() == ItemEvent.SELECTED) {
                imageLabel.setIcon(
                    icons[imagesJComboBox.getSelectedIndex()]
                );
            }
        });

        add(imagesJComboBox);
        add(imageLabel);
    }
}
