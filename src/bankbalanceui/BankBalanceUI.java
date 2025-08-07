package bankbalanceui;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class BankBalanceUI extends JFrame implements ActionListener {

   private JLabel balanceLabel;   
   private JLabel inputLabel; 
   private JTextField balanceField;  
   private JTextField inputField;  
   private JButton depositButton;   
   private JButton withdrawButton;
   private JPanel buttonsPanel;
   public int balance = 0;
   

   /* Constructor creates GUI components and adds GUI components
      using a GridBagLayout. */
   BankBalanceUI() {
      // Used to specify GUI component layout
      GridBagConstraints positionConst = null;

      // Set frame's title
      setTitle("Bank Balance");

      // Set hourly and yearly salary labels
      balanceLabel = new JLabel("Remaining Balance is: ");
      inputLabel = new JLabel("Enter amount and choose an option:");

      inputField = new JTextField(15);
      inputField.setEditable(true);
      inputField.setText("0");
      
      balanceField = new JTextField(15);
      balanceField.setEditable(false);
      balanceField.setText("0");

      // Create a "Calculate" button
      depositButton = new JButton("Deposit");
      
      // Create a "Calculate" button
      withdrawButton = new JButton("Withdraw");
      
      buttonsPanel = new JPanel();
      
      buttonsPanel.add(depositButton);
      buttonsPanel.add(withdrawButton);
      
      // colors background red so i know i have a panel
      buttonsPanel.setBackground(Color.red);
      
      // Use "this" class to handle button presses
      depositButton.addActionListener(this);
      
      // Use "this" class to handle button presses
      withdrawButton.addActionListener(this);

      // Use a GridBagLayout
      setLayout(new GridBagLayout());
      positionConst = new GridBagConstraints();

      // Specify component's grid location
      positionConst.gridx = 0;
      positionConst.gridy = 0;
      
      // 10 pixels of padding around component
      positionConst.insets = new Insets(10, 10, 10, 10);

      positionConst.gridx = 1;
      positionConst.gridy = 0;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(inputField, positionConst);
      
      positionConst.gridx = 0;
      positionConst.gridy = 0;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(inputLabel, positionConst);
      
      positionConst.gridx = 1;
      positionConst.gridy = 1;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(balanceField, positionConst);

      positionConst.gridx = 0;
      positionConst.gridy = 1;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(balanceLabel, positionConst);

      positionConst.gridx = 0;
      positionConst.gridy = 2;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(depositButton, positionConst);
      
      positionConst.gridx = 1;
      positionConst.gridy = 2;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(withdrawButton, positionConst);
      
      positionConst.gridx = 0;
      positionConst.gridy = 0;
      positionConst.insets = new Insets(10, 10, 10, 10);
      add(buttonsPanel, positionConst);
   }

   /* Method is automatically called when an event 
      occurs (e.g, button is pressed) is called for all buttons */
   @Override
   public void actionPerformed(ActionEvent event) {
      String userInput;      // User specified dollar input
      int dollarAmount;        // converted dollar amount to int


      // Get source of event (2 buttons in GUI)
      JButton sourceEvent = (JButton) event.getSource();
      
      // Get user's dollar input
      userInput = inputField.getText();
      
      // Convert from String to an integer
      dollarAmount = Integer.parseInt(userInput);


      // User pressed the deposit button
      if (sourceEvent == depositButton) {
    	// Display calculated balance
          balanceField.setText(Integer.toString(balance += dollarAmount));
          
      // User pressed the withdraw button 
      } else if(sourceEvent == withdrawButton) {
    	// Display calculated balance
          balanceField.setText(Integer.toString(balance -= dollarAmount));
      }
   }
   


   
   public static void main(String[] args) {
      
	   BankBalanceUI myFrame = new BankBalanceUI();

      myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      myFrame.pack();
      myFrame.setVisible(true);
   }
}