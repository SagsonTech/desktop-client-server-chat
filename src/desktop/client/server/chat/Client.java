package desktop.client.server.chat;

import static desktop.client.server.chat.Server.CLOSE_MESSAGE;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Client extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Client.class.getName());
    private static Socket client;
    private static DataInputStream dataInputStream;
    private static DataOutputStream dataOutputStream;
    private static final String HOST_ADDRESS = "127.0.0.1";
    private static final int HOST_PORT = 5000;
    private static Scanner sc = new Scanner(System.in);
    
    public Client() {
        initComponents();
        
        sendButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                sendButtonActionHandler(e);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headingLabel = new javax.swing.JLabel();
        messageInput = new javax.swing.JTextField();
        sendButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        chatArea = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        headingLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        headingLabel.setForeground(new java.awt.Color(0, 153, 153));
        headingLabel.setText("Client");

        messageInput.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        sendButton.setBackground(new java.awt.Color(0, 153, 153));
        sendButton.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        sendButton.setForeground(new java.awt.Color(255, 255, 255));
        sendButton.setText("Send");

        chatArea.setEditable(false);
        chatArea.setBackground(new java.awt.Color(255, 255, 255));
        chatArea.setColumns(20);
        chatArea.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        chatArea.setForeground(new java.awt.Color(0, 102, 102));
        chatArea.setRows(5);
        chatArea.setCaretColor(new java.awt.Color(0, 102, 51));
        jScrollPane1.setViewportView(chatArea);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(headingLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(messageInput, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sendButton, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane1)
                    .addContainerGap()))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(headingLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(409, 409, 409)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(messageInput, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addComponent(sendButton, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(43, 43, 43)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(44, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Client().setVisible(true));
        
        try {
            client = new Socket(HOST_ADDRESS, HOST_PORT);
            
            dataInputStream = new DataInputStream(client.getInputStream());
            dataOutputStream = new DataOutputStream(client.getOutputStream());
            
            String clientMessage;
            while (!(clientMessage = dataInputStream.readUTF()).trim().equalsIgnoreCase(CLOSE_MESSAGE)) {
                chatArea.append("Server: " + clientMessage.trim() + "\n");
            }

            System.out.println("Client is closing...");
            client.close();
        } catch (IOException exp) {
            System.out.println(exp.getMessage());
        }
    }
    
    private void sendButtonActionHandler(java.awt.event.ActionEvent event) {
        String message = messageInput.getText().trim();
        if (message.isEmpty() || message.isBlank() || dataOutputStream == null) {
            return;
        }

        try {
            dataOutputStream.writeUTF(message);
            chatArea.append("Me: " + message + "\n");
            messageInput.setText("");

            if (message.equalsIgnoreCase(CLOSE_MESSAGE)) {
                System.exit(1);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private static javax.swing.JTextArea chatArea;
    private static javax.swing.JLabel headingLabel;
    private javax.swing.JScrollPane jScrollPane1;
    private static javax.swing.JTextField messageInput;
    private static javax.swing.JButton sendButton;
    // End of variables declaration//GEN-END:variables
}
