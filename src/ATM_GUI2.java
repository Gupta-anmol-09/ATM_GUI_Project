import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

    public class ATM_GUI2 extends JFrame implements ActionListener {
        private double balance = 50000.00;
        int PIN = 12345;
        private boolean authenticated = false;

        // GUI Componentse
        private final JLabel label;
        private final JPasswordField inputField;
        private final JButton btnEnter;
        private final JButton btnCheckBalance;
        private final JButton btnDeposit;
        private final JButton btnWithdraw;
        private final JButton btnExit;
        private final JTextArea outputArea;

        public ATM_GUI2() {
            // Frame setup
            setTitle("💳 ATM MACHINE");
            setSize(500, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null); // Center on screen
            setLayout(new BorderLayout(10, 10));

            // Top panel (PIN Entry)
            JPanel topPanel = new JPanel(new FlowLayout());
            label = new JLabel("Enter PIN: ");
            inputField = new JPasswordField(10);
            btnEnter = new JButton("Enter");
            btnEnter.addActionListener(this);

            topPanel.add(label);
            topPanel.add(inputField);
            topPanel.add(btnEnter);

            // Center panel (ATM Options in Grid)
            JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
            btnCheckBalance = new JButton("Check Balance");
            btnDeposit = new JButton("Deposit");
            btnWithdraw = new JButton("Withdraw");
            btnExit = new JButton("Exit");

            Font btnFont = new Font("Arial", Font.BOLD, 15);
            btnCheckBalance.setFont(btnFont);
            btnDeposit.setFont(btnFont);
            btnWithdraw.setFont(btnFont);
            btnExit.setFont(btnFont);

            btnCheckBalance.addActionListener(this);
            btnDeposit.addActionListener(this);
            btnWithdraw.addActionListener(this);
            btnExit.addActionListener(this);

            buttonPanel.add(btnCheckBalance);
            buttonPanel.add(btnDeposit);
            buttonPanel.add(btnWithdraw);
            buttonPanel.add(btnExit);

            // Bottom panel (Output)
            outputArea = new JTextArea(10, 40);
            outputArea.setEditable(false);
            outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
            outputArea.setBackground(Color.WHITE);
            outputArea.setForeground(Color.GREEN);
            JScrollPane scrollPane = new JScrollPane(outputArea);

            // Add panels to frame
            add(topPanel, BorderLayout.NORTH);
            add(buttonPanel, BorderLayout.CENTER);
            add(scrollPane, BorderLayout.SOUTH);

            setVisible(true);
        }

        public void actionPerformed(ActionEvent e) {
            try {
                if (!authenticated) {
                    if (e.getSource() == btnEnter) {
                        String pinText = new String(inputField.getPassword()).trim();
                        if (pinText.isEmpty()) {
                            outputArea.append("⚠ Please enter PIN!\n");
                            return;
                        }
                        int enteredPin = Integer.parseInt(pinText);

                        if (enteredPin == PIN) {
                            authenticated = true;
                            outputArea.append("✅ PIN Correct! Welcome.\n");
                        } else {
                            outputArea.append("❌ Wrong PIN. Try again.\n");
                        }
                    } else {
                        outputArea.append("⚠ Please enter PIN first!\n");
                    }
                    return;
                }

                if (e.getSource() == btnCheckBalance) {
                    outputArea.append("💰 Current Balance: $" + balance + "\n");
                }
                else if (e.getSource() == btnDeposit) {
                    String amtStr = JOptionPane.showInputDialog(this, "Enter deposit amount:");
                    if (amtStr == null || amtStr.trim().isEmpty()) return;
                    double amt = Double.parseDouble(amtStr);
                    if (amt > 0) {
                        balance += amt;
                        outputArea.append("✅ Deposited $" + amt + "\n");
                    } else {
                        outputArea.append("⚠ Invalid deposit amount\n");
                    }
                }
                else if (e.getSource() == btnWithdraw) {
                    String amtStr = JOptionPane.showInputDialog(this, "Enter withdraw amount:");
                    if (amtStr == null || amtStr.trim().isEmpty()) return;
                    double amt = Double.parseDouble(amtStr);
                    if (amt > 0 && amt <= balance) {
                        balance -= amt;
                        outputArea.append("✅ Withdrawn $" + amt + "\n");
                    } else if (amt > balance) {
                        outputArea.append("⚠ Insufficient funds\n");
                    } else {
                        outputArea.append("⚠ Invalid withdrawal amount\n");
                    }
                }
                else if (e.getSource() == btnExit) {
                    outputArea.append("👋 Thank you for using ATM!\n");
                    System.exit(0);
                }

            } catch (NumberFormatException ex) {
                outputArea.append("⚠ Invalid number entered. Try again.\n");
            } catch (Exception ex) {
                outputArea.append("❌ Error: " + ex.getMessage() + "\n");
            }
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new ATM_GUI2());
        }
    }

