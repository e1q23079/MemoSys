
// Frame.java
// import other necessary packages
import javax.swing.*;

// import Load and Note classes as needed
public class Frame extends JFrame {

    private JTextArea textArea;

    // Constructor
    public Frame() {
        setTitle("Note Application");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();

        textArea.setText(Note.loadNote());

        JButton saveButton = new JButton("Save");

        saveButton.addActionListener(e -> {
            String note = textArea.getText();
            Note.saveNote(note);
            JOptionPane.showMessageDialog(this, "Note saved successfully!");
        });

        add(new JScrollPane(textArea), "Center");
        add(saveButton, "South");

        setVisible(true);
    }
}