package Swing;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.swing.*;
import java.awt.*;
import java.util.Properties;

public class MailSendingGui extends JFrame{
    private JTextField  receiverField, subjectField;
    private JTextField senderField;
    private JTextArea messageArea;
    private JButton sendButton;

    public MailSendingGui () {
        setTitle("Email Sender");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(4, 2));
        panel.add(new JLabel("Sender Email:"));
        senderField = new JTextField("rpjmalla@gmail.com");
        panel.add(senderField);

        panel.add(new JLabel("Receiver Email:"));
        receiverField = new JTextField();
        panel.add(receiverField);

        panel.add(new JLabel("Subject:"));
        subjectField = new JTextField();
        panel.add(subjectField);

        add(panel, BorderLayout.NORTH);

        messageArea = new JTextArea();
        add(new JScrollPane(messageArea), BorderLayout.CENTER);

        sendButton = new JButton("Send Email");
        add(sendButton, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendEmail());
    }

    private void sendEmail() {
        String sender = "rpjmalla@gmail.com";
        String password="pvuu bqya tucw ohry";
        String receiver = receiverField.getText();
        String subject = subjectField.getText();
        String msg = messageArea.getText();

        try {
            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");

            Session session = Session.getInstance(props, new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(sender, password);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(sender));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(receiver));
            message.setSubject(subject);
            message.setText(msg);

            Transport.send(message);

            JOptionPane.showMessageDialog(this, "Email Sent Successfully!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to send email: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MailSendingGui().setVisible(true));
    }
}
