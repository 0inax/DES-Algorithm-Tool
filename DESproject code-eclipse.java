package project;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.util.Base64;
public class DESproject extends JFrame {
	// Text area where the user types the message to encrypt or decrypt
    private JTextArea inputTextArea;
// Text area to display the result (encrypted or decrypted text)
    private JTextArea outputTextArea;
    private JButton encryptButton, decryptButton, clearButton, copyButton;
    private SecretKey key;

    public DESproject () {
        setTitle("🔒 DES Tool ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        Color primary = new Color(176, 137, 255);
        Color secondary = new Color(255, 205, 230);
        Color bg = Color.WHITE;

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(bg);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("🔐 DES Encrypt / Decrypt ");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        titleLabel.setForeground(primary);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        JLabel inputLabel = new JLabel("Enter Text:");
        gbc.gridy = 1; gbc.gridwidth = 1;
        mainPanel.add(inputLabel, gbc);

// Text area where the user types the message to encrypt or decrypt
        inputTextArea = new JTextArea(5, 30);
        inputTextArea.setLineWrap(true);
        JScrollPane inputScroll = new JScrollPane(inputTextArea);
        gbc.gridx = 1;
        mainPanel.add(inputScroll, gbc);

        encryptButton = new JButton("Encrypt");
        encryptButton.setBackground(primary);
        encryptButton.setForeground(Color.WHITE);
        decryptButton = new JButton("Decrypt");
        decryptButton.setBackground(primary);
        decryptButton.setForeground(Color.WHITE);
        clearButton = new JButton("Clear");
        clearButton.setBackground(secondary);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(bg);
        buttonPanel.add(encryptButton);
        buttonPanel.add(decryptButton);
        buttonPanel.add(clearButton);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);

        JLabel outputLabel = new JLabel("Output:");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        mainPanel.add(outputLabel, gbc);

// Text area to display the result (encrypted or decrypted text)
        outputTextArea = new JTextArea(5, 30);
        outputTextArea.setLineWrap(true);
        outputTextArea.setWrapStyleWord(true);
        outputTextArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(outputTextArea);
        gbc.gridx = 1;
        mainPanel.add(outputScroll, gbc);

        copyButton = new JButton("Copy Output");
        copyButton.setBackground(secondary);
        gbc.gridx = 1; gbc.gridy = 4;
        mainPanel.add(copyButton, gbc);

        add(mainPanel, BorderLayout.CENTER);
        setVisible(true);

        try {
// Automatically generate a secret key for DES encryption
            KeyGenerator keyGen = KeyGenerator.getInstance("DES");
            key = keyGen.generateKey();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Key Generation Failed!");
        }

        encryptButton.addActionListener(e -> {
            try {
// Get the Cipher object with DES algorithm in ECB mode and PKCS5 padding
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
// Initialize the Cipher for encryption using the key
                cipher.init(Cipher.ENCRYPT_MODE, key);
// Encrypt the input text and store the result
                byte[] encrypted = cipher.doFinal(inputTextArea.getText().getBytes());
// Encode the encrypted byte array into a readable Base64 string
                outputTextArea.setText(Base64.getEncoder().encodeToString(encrypted));
            } catch (Exception ex) {
                outputTextArea.setText("Error: " + ex.getMessage());
            }
        });

        decryptButton.addActionListener(e -> {
            try {
// Get the Cipher object with DES algorithm in ECB mode and PKCS5 padding
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
// Initialize the Cipher for decryption using the same key
                cipher.init(Cipher.DECRYPT_MODE, key);
// Decode the Base64 string back into a byte array for decryption
                byte[] decoded = Base64.getDecoder().decode(outputTextArea.getText());
// Decrypt the Base64 encoded text and display the original message
                outputTextArea.setText(new String(cipher.doFinal(decoded)));
            } catch (Exception ex) {
                outputTextArea.setText("Error: " + ex.getMessage());
            }
        });

// Clear both input and output fields
        clearButton.addActionListener(e -> {
            inputTextArea.setText("");
            outputTextArea.setText("");
        });

// Copy the result text to the clipboard
        copyButton.addActionListener(e -> {
            StringSelection selection = new StringSelection(outputTextArea.getText());
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(DESproject::new);
    }

}
