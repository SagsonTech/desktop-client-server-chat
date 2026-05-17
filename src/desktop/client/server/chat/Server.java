package desktop.client.server.chat;

import java.awt.event.ActionEvent;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Server extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Server.class.getName());
    private static ServerSocket serverSocket;
    private static Socket server;
    private static DataInputStream dataInputStream;
    private static DataOutputStream dataOutputStream;
    public static final int SERVER_PORT = 5000;
    private static Scanner sc = new Scanner(System.in);
    public static final String CLOSE_MESSAGE = "over";

    public Server() {
        initComponents();

        sendButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendButtonActionHandler(e);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        chatArea = new javax.swing.JTextArea();
        messageInput = new javax.swing.JTextField();
        sendButton = new javax.swing.JButton();
        headingLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        chatArea.setEditable(false);
        chatArea.setBackground(new java.awt.Color(255, 255, 255));
        chatArea.setColumns(20);
        chatArea.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N
        chatArea.setForeground(new java.awt.Color(0, 102, 51));
        chatArea.setRows(5);
        chatArea.setCaretColor(new java.awt.Color(0, 102, 51));
        jScrollPane1.setViewportView(chatArea);

        messageInput.setFont(new java.awt.Font("Trebuchet MS", 0, 14)); // NOI18N

        sendButton.setBackground(new java.awt.Color(0, 102, 51));
        sendButton.setFont(new java.awt.Font("Trebuchet MS", 1, 14)); // NOI18N
        sendButton.setForeground(new java.awt.Color(255, 255, 255));
        sendButton.setText("Send");

        headingLabel.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        headingLabel.setForeground(new java.awt.Color(0, 102, 51));
        headingLabel.setText("Server");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(messageInput, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sendButton, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(headingLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(headingLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(messageInput)
                    .addComponent(sendButton, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new Server().setVisible(true));

        try {
            serverSocket = new ServerSocket(SERVER_PORT);
            server = serverSocket.accept();
            System.out.println("Server has been created on PORT: " + SERVER_PORT);
            System.out.println("Waiting for client...");

            dataInputStream = new DataInputStream(server.getInputStream());
            dataOutputStream = new DataOutputStream(server.getOutputStream());
            
            String clientMessage;
            while (!(clientMessage = dataInputStream.readUTF()).trim().equalsIgnoreCase(CLOSE_MESSAGE)) {
                chatArea.append("Client: " + clientMessage.trim() + "\n");
            }

            System.out.println("Server is closing...");
            server.close();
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
