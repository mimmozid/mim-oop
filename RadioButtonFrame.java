
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;

public class RadioButtonFrame extends JFrame {

    private JTextField textField;

    private JRadioButton plainButton;
    private JRadioButton boldButton;
    private JRadioButton italicButton;
    private JRadioButton boldItalicButton;

    public RadioButtonFrame() {

        super("RadioButton Test");
        setLayout(new FlowLayout());

        textField = new JTextField("Watch the font style change", 25);
        add(textField);

        plainButton = new JRadioButton("Plain", true);
        boldButton = new JRadioButton("Bold");
        italicButton = new JRadioButton("Italic");
        boldItalicButton = new JRadioButton("Bold/Italic");

        ButtonGroup group = new ButtonGroup();

        group.add(plainButton);
        group.add(boldButton);
        group.add(italicButton);
        group.add(boldItalicButton);

        add(plainButton);
        add(boldButton);
        add(italicButton);
        add(boldItalicButton);

        plainButton.addActionListener(e ->
            textField.setFont(new Font("Serif", Font.PLAIN, 14)));

        boldButton.addActionListener(e ->
            textField.setFont(new Font("Serif", Font.BOLD, 14)));

        italicButton.addActionListener(e ->
            textField.setFont(new Font("Serif", Font.ITALIC, 14)));

        boldItalicButton.addActionListener(e ->
            textField.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 14)));
    }
}
