package bank;
import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*; 

public class BankManagement extends JFrame {
		
//====================Login Page====================
	
        JTextField userField;
        JPasswordField passField;
        JLabel msg;
        JButton loginBtn;
        JButton cancelBtn;

        static String username = "admin";
        private static int password = 1234;
        static int balance = 2000;

        public BankManagement() {
        	setExtendedState(JFrame.MAXIMIZED_BOTH);
        	setLayout(null);
            setTitle("Login Page");
            setSize(800, 500);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(null);
            
            JLabel heading = new JLabel("BANK - LOGIN PAGE");
            heading.setFont(new Font("century", Font.BOLD, 22));
            heading.setForeground(Color.WHITE);
            heading.setBounds(400, 50, 300, 40);
            add(heading);
            
            getContentPane().setBackground(new Color(30, 30, 30));


            JLabel userLabel = new JLabel("Username:");
            userLabel.setFont(new Font("century", Font.BOLD, 18));
            userLabel.setForeground(Color.CYAN);   // change color here
            userLabel.setBounds(390, 120, 150, 30);
            add(userLabel);

            userField = new JTextField();
            userField.setBounds(510, 120, 150, 30);
            userField.setFont(new Font("century", Font.BOLD, 18));
            add(userField);

            JLabel passLabel = new JLabel("Password:");
            passLabel.setFont(new Font("century", Font.BOLD, 18));
            passLabel.setForeground(Color.cyan);   // change color here
            passLabel.setBounds(390, 200, 150, 30);
            add(passLabel);


            passField = new JPasswordField();
            passField.setBounds(510, 200, 150, 30);
            passField.setFont(new Font("century", Font.BOLD, 18));
            add(passField);

            loginBtn = new JButton("LOGIN");
            loginBtn.setFont(new Font("century", Font.BOLD, 18));
            loginBtn.setForeground(Color.black);
            loginBtn.setBackground(Color.cyan); 
            loginBtn.setFocusPainted(false); 
            loginBtn.setBorderPainted(false);
            loginBtn.setBounds(390, 300, 120, 40);
            add(loginBtn);
            
            cancelBtn = new JButton("CANCEL");
            cancelBtn.setFont(new Font("century", Font.BOLD, 18));
            cancelBtn.setForeground(Color.black);
            cancelBtn.setBackground(Color.cyan); 
            cancelBtn.setFocusPainted(false); 
            cancelBtn.setBorderPainted(false);
            cancelBtn.setBounds(540, 300, 120, 40);
            add(cancelBtn);
            
            cancelBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    userField.setText("");
                    passField.setText("");
                }
            });

//            add(cancelBtn);

            msg = new JLabel("");
            msg.setBounds(50, 200, 250, 30);
            add(msg);

            loginBtn.addActionListener(new ActionListener() {
               @Override
                public void actionPerformed(ActionEvent e) {

                    String userLabel = userField.getText().trim();
                    String passLabel = new String(passField.getPassword()).trim();

                    if (userLabel.equals(username) && passLabel.equals(String.valueOf(password))) 
                    {
                        JOptionPane.showMessageDialog(null, "Login Success!");

                       openSelectionPage();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid Login");
                    }
                }
            });
        }
        public static void main(String args[]) {
        	new BankManagement().setVisible(true);
}

//====================== Selection Page ========================
public void openSelectionPage() {

    getContentPane().removeAll();  
    repaint();
    revalidate();

    setLayout(null);

    JLabel heading = new JLabel("BANK SELECTION PAGE");
    heading.setFont(new Font("century", Font.BOLD, 28));
    heading.setForeground(Color.WHITE);
    heading.setBounds(370, 50, 400, 60);
    add(heading);

    JButton depositBtn = new JButton("Deposit");
    depositBtn.setBounds(480, 130, 150, 50);
    depositBtn.setBackground(Color.cyan);
    add(depositBtn);
    
    depositBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            openDepositPage();
        }
    });


    JButton withdrawBtn = new JButton("Withdraw");
    withdrawBtn.setBounds(480, 190, 150, 50);
    withdrawBtn.setBackground(Color.cyan);
    add(withdrawBtn);
    
    withdrawBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        	openWithdrawPage();
        }
    });

    JButton balanceBtn = new JButton("Balance");
    balanceBtn.setBounds(480, 250, 150, 50);
    balanceBtn.setBackground(Color.cyan);
    add(balanceBtn);
    
    balanceBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        	openBalancePage();
        }
    });

    JButton transferBtn = new JButton("Transfer");
    transferBtn.setBounds(480, 310, 150, 50);
    transferBtn.setBackground(Color.cyan);
    add(transferBtn);
    
    transferBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        	openTransferPage();
        }
    });

    JButton accountBtn = new JButton("Account Details");
    accountBtn.setBounds(480, 370, 150, 50);
    accountBtn.setBackground(Color.cyan);
    add(accountBtn);
    
    accountBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        	openAccountDetailsPage();
        }
    });


    JButton exitBtn = new JButton("Exit");
    exitBtn.setBounds(480, 430, 150, 50);
    exitBtn.setBackground(Color.cyan);
    exitBtn.addActionListener(e -> System.exit(0));
    add(exitBtn);
}

//========================= Deposit Page ===================
public void openDepositPage() {

    getContentPane().removeAll();
    repaint();
    revalidate();
    setLayout(null);

    JLabel heading = new JLabel("DEPOSIT AMOUNT");
    heading.setFont(new Font("Century", Font.BOLD, 28));
    heading.setForeground(Color.WHITE);
    heading.setBounds(400, 40, 400, 40);
    add(heading);

    JLabel amtLabel = new JLabel("Enter Amount:");
    amtLabel.setFont(new Font("Century", Font.BOLD, 18));
    amtLabel.setForeground(Color.CYAN);
    amtLabel.setBounds(350, 150, 200, 30);
    add(amtLabel);

    JTextField amtField = new JTextField();
    amtField.setFont(new Font("Century", Font.PLAIN, 18));
    amtField.setBounds(520, 150, 200, 30);
    add(amtField);

    JButton depositNow = new JButton("DEPOSIT");
    depositNow.setFont(new Font("Century", Font.BOLD, 18));
    depositNow.setForeground(Color.black);
    depositNow.setBackground(Color.cyan);
    depositNow.setBorderPainted(false);
    depositNow.setBounds(380, 250, 150, 40);
    add(depositNow);

    JButton backBtn = new JButton("BACK");
    backBtn.setFont(new Font("Century", Font.BOLD, 18));
    backBtn.setForeground(Color.black);
    backBtn.setBackground(Color.cyan);
    backBtn.setBorderPainted(false);
    backBtn.setBounds(560, 250, 150, 40);
    add(backBtn);

    depositNow.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int amount = Integer.parseInt(amtField.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(null, "Enter valid amount!");
                    return;
                }

                balance += amount;
                JOptionPane.showMessageDialog(null, 
                    "Amount Deposited!\nNew Balance: ₹" + balance);

                openSelectionPage();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Enter numbers only!");
            }
        }
    });

    backBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            openSelectionPage();
        }
    });
}

//======================== Withdraw Page =======================
public void openWithdrawPage() {

 getContentPane().removeAll();
 repaint();
 revalidate();

 setLayout(null);
 getContentPane().setBackground(new Color(30, 30, 30));

 JLabel heading = new JLabel("WITHDRAW AMOUNT");
 heading.setFont(new Font("Arial", Font.BOLD, 28));
 heading.setForeground(Color.WHITE);
 heading.setBounds(400, 40, 400, 40);
 add(heading);

 JLabel amountLabel = new JLabel("Enter Amount:");
 amountLabel.setFont(new Font("century", Font.BOLD, 18));
 amountLabel.setForeground(Color.CYAN);
 amountLabel.setBounds(400, 150, 200, 30);
 add(amountLabel);

 JTextField amountField = new JTextField();
 amountField.setFont(new Font("century", Font.BOLD, 18));
 amountField.setBounds(550, 150, 150, 30);
 add(amountField);

 JButton withdrawBtn = new JButton("WITHDRAW");
 withdrawBtn.setFont(new Font("century", Font.BOLD, 18));
 withdrawBtn.setBackground(Color.CYAN);
 withdrawBtn.setForeground(Color.BLACK);
 withdrawBtn.setBounds(380, 250, 150, 40);
 add(withdrawBtn);

 JButton backBtn = new JButton("BACK");
 backBtn.setFont(new Font("century", Font.BOLD, 18));
 backBtn.setBackground(Color.CYAN);
 backBtn.setForeground(Color.BLACK);
 backBtn.setBounds(560, 250, 150, 40);
 add(backBtn);

 withdrawBtn.addActionListener(e -> {
     try {
         int amt = Integer.parseInt(amountField.getText());

         if (amt <= 0) {
             JOptionPane.showMessageDialog(null, "Enter valid amount!");
             return;
         }
         if (amt > balance) {
             JOptionPane.showMessageDialog(null, "Insufficient Balance!");
             return;
         }

         balance -= amt;
         JOptionPane.showMessageDialog(null, "Withdraw Successful!\nNew Balance: ₹" + balance);
          openSelectionPage();
     } catch (Exception ex) {
         JOptionPane.showMessageDialog(null, "Enter numbers only!");
     }
 });
 backBtn.addActionListener(new ActionListener() {
     @Override
     public void actionPerformed(ActionEvent e) {
         openSelectionPage();
     }
 });

}

//===========================Bank Balance =======================
public void openBalancePage() {

    getContentPane().removeAll();  
    repaint();
    revalidate();

    setLayout(null);
    getContentPane().setBackground(new Color(30, 30, 30));
   
    
    JLabel heading = new JLabel("CHECK BALANCE");
    heading.setFont(new Font("Century", Font.BOLD, 28));
    heading.setForeground(Color.WHITE);
    heading.setBounds(420, 50, 400, 40);
    add(heading);


 
    JLabel balLabel = new JLabel("Your Balance : Rs. " + balance);
    balLabel.setFont(new Font("Century", Font.BOLD, 26));
    balLabel.setForeground(Color.CYAN);
    balLabel.setBounds(400, 160, 400, 40);
    add(balLabel);

    
    JButton backBtn = new JButton("BACK");
    backBtn.setFont(new Font("Century", Font.BOLD, 18));
    backBtn.setForeground(Color.WHITE);
    backBtn.setBackground(Color.cyan);
    backBtn.setFocusPainted(false);
    backBtn.setBorderPainted(false);
    backBtn.setBounds(500, 300, 140, 40);
    add(backBtn);

    backBtn.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            openSelectionPage();
        }
    });
}

//========================== Transfer Money ===============

public void openTransferPage() {

    getContentPane().removeAll();
    repaint();
    revalidate();
    setLayout(null);

    JLabel heading = new JLabel("MONEY TRANSFER PAGE");
    heading.setFont(new Font("century", Font.BOLD, 28));
    heading.setForeground(Color.WHITE);
    heading.setBounds(400, 20, 400, 40);
    add(heading);

    JLabel nameLbl = new JLabel("Customer Name:");
    nameLbl.setFont(new Font("century", Font.BOLD, 18));
    nameLbl.setForeground(Color.cyan);
    nameLbl.setBounds(410, 100, 150, 30);
    add(nameLbl);
    JTextField nameField = new JTextField();
    nameField.setBounds(580, 100, 200, 30);
    nameField.setFont(new Font("century", Font.BOLD, 18));
    add(nameField);

    JLabel accLbl = new JLabel("Account No:");
    accLbl.setForeground(Color.cyan);
    accLbl.setFont(new Font("century", Font.BOLD, 18));
    accLbl.setBounds(410, 150, 150, 30);
    add(accLbl);
    JTextField accField = new JTextField();
    accField.setFont(new Font("century", Font.BOLD, 18));
    accField.setBounds(580, 150, 200, 30);
    add(accField);

    JLabel bankLbl = new JLabel("Bank Name:");
    bankLbl.setFont(new Font("century", Font.BOLD, 18));
    bankLbl.setForeground(Color.cyan);
    bankLbl.setBounds(410, 250, 150, 30);
    add(bankLbl);
    JTextField bankField = new JTextField();
    bankField.setBounds(580, 250, 200, 30);
    bankField.setFont(new Font("century", Font.BOLD, 18));
    add(bankField);
    
    
    JLabel branchLbl = new JLabel("Branch:");
    branchLbl.setForeground(Color.cyan);
    branchLbl.setFont(new Font("century", Font.BOLD, 18));
    branchLbl.setBounds(410, 200, 150, 30);
    add(branchLbl);
    JTextField branchField = new JTextField();
    branchField.setBounds(580, 200, 200, 30);
    branchField.setFont(new Font("century", Font.BOLD, 18));
    add(branchField);

    

    JLabel cityLbl = new JLabel("City:");
    cityLbl.setFont(new Font("century", Font.BOLD, 18));
    cityLbl.setForeground(Color.cyan);
    cityLbl.setBounds(410, 300, 150, 30);
    add(cityLbl);
    JTextField cityField = new JTextField();
    cityField.setBounds(580, 300, 200, 30);
    cityField.setFont(new Font("century", Font.BOLD, 18));
    add(cityField);

    JLabel mobileLbl = new JLabel("Mobile No:");
    mobileLbl.setFont(new Font("century", Font.BOLD, 18));
    mobileLbl.setForeground(Color.cyan);
    mobileLbl.setBounds(410, 350, 150, 30);
    add(mobileLbl);
    JTextField mobileField = new JTextField();
    mobileField.setBounds(580, 350, 200, 30);
    mobileField.setFont(new Font("century", Font.BOLD, 18));
    add(mobileField);

    
    JLabel amtLbl = new JLabel("Send Amount:");
    amtLbl.setForeground(Color.cyan);
    amtLbl.setFont(new Font("century", Font.BOLD, 18));
    amtLbl.setBounds(410, 450, 150, 30);
    add(amtLbl);

    JTextField amountField = new JTextField();
    amountField.setBounds(580, 450, 200, 30);
    amountField.setFont(new Font("century", Font.BOLD, 18));
    add(amountField);
    

    JLabel balLbl = new JLabel("Your Balance: " + balance);
    balLbl.setForeground(Color.cyan);
    balLbl.setFont(new Font("Arial", Font.BOLD, 20));
    balLbl.setBounds(500, 400, 300, 30);
    add(balLbl);

    JButton transferBtn = new JButton("TRANSFER");
    transferBtn.setBounds(420, 500, 150, 40);
    transferBtn.setBackground(Color.CYAN);
    transferBtn.setForeground(Color.BLACK);
    transferBtn.setFont(new Font("Arial", Font.BOLD, 16));
    add(transferBtn);
    
    JButton backBtn = new JButton("BACK");
    backBtn.setBounds(660, 500, 120, 40);
    backBtn.setBackground(Color.CYAN);
    backBtn.setForeground(Color.BLACK);
    backBtn.setFont(new Font("Arial", Font.BOLD, 16));
    add(backBtn);


    
    transferBtn.addActionListener(e -> {
    	String cust = nameField.getText().trim();
        String acc = accField.getText().trim();
        String bank = bankField.getText().trim();
        String branch = branchField.getText().trim();
        String city = cityField.getText().trim();
        String mob = mobileField.getText().trim();
        String amtTxt = amountField.getText().trim();

        if(cust.isEmpty() || acc.isEmpty() || bank.isEmpty() ||branch.isEmpty()||
                city.isEmpty() || mob.isEmpty() || amtTxt.isEmpty()){
            JOptionPane.showMessageDialog(null, "Fill ALL fields!");
            return;
        }

       
        if(acc.length() != 10 || !acc.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null, "Account number must be 10 digits!");
            return;
        }

        
        if(mob.length() != 10 || !mob.matches("[0-9]+")) {
            JOptionPane.showMessageDialog(null, "Mobile number must be 10 digits!");
            return;}
        try {
            int amt = Integer.parseInt(amountField.getText());
            if (amt > balance) {
                JOptionPane.showMessageDialog(null, "Insufficient Balance!");
                return;
            }
            if(amt <= 0){
                JOptionPane.showMessageDialog(null, "Amount must be greater than 0!");
                return;
            }
 // ================== INSERT INTO DATABASE ==================
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/tts?useSSL=false&serverTimezone=UTC",
                    "root",
                    ""  
                );

                String sql = "INSERT INTO transfer_table "
                           + "(customer_name, account_no, bank_name, branch, city, mobile, amount) "
                           + "VALUES (?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, cust);
                pst.setString(2, acc);
                pst.setString(3, bank);
                pst.setString(4, branch);
                pst.setString(5, city);
                pst.setString(6, mob);
                pst.setInt(7, amt);

                pst.executeUpdate();

                pst.close();
                con.close();

            } catch (Exception dbEx) {
            	dbEx.printStackTrace();  
                JOptionPane.showMessageDialog(null, "Database Error: " + dbEx.getMessage());
                return;
            }

            balance -= amt;
            JOptionPane.showMessageDialog(null, "₹" + amt + " Transferred Successfully!");

            balLbl.setText("Your Balance: " + balance);
            openSelectionPage();

        } 
        catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Enter Valid Amount!");
        }
    });
    	
}
//============================Account Details=========================
public void openAccountDetailsPage() {

    getContentPane().removeAll();
    repaint();
    revalidate();
    setLayout(null);

    JLabel heading = new JLabel("ACCOUNT DETAILS");
    heading.setFont(new Font("century", Font.BOLD, 26));
    heading.setForeground(Color.WHITE);
    heading.setBounds(400, 20, 400, 40);
    add(heading);

    JLabel nameLabel = new JLabel("Customer Name :  Isaivani");
    nameLabel.setFont(new Font("century", Font.PLAIN, 18));
    nameLabel.setForeground(Color.cyan);
    nameLabel.setBounds(420, 100, 400, 30);
    add(nameLabel);

    JLabel accNum = new JLabel("Account Number :  9876543210");
    accNum.setFont(new Font("century", Font.PLAIN, 18));
    accNum.setForeground(Color.cyan);
    accNum.setBounds(420, 150, 400, 30);
    add(accNum);

    JLabel branch = new JLabel("Branch :  Shevapet Main");
    branch.setFont(new Font("century", Font.PLAIN, 18));
    branch.setForeground(Color.cyan);
    branch.setBounds(420, 200, 400, 30);
    add(branch);

    JLabel bank = new JLabel("Bank Name :  YES BANK");
    bank.setFont(new Font("century", Font.PLAIN, 18));
    bank.setForeground(Color.cyan);
    bank.setBounds(420, 250, 400, 30);
    add(bank);

    JLabel city = new JLabel("City :  Salem");
    city.setFont(new Font("century", Font.PLAIN, 18));
    city.setForeground(Color.cyan);
    city.setBounds(420, 300, 400, 30);
    add(city);

    JLabel mobile = new JLabel("Mobile No :  9600827830");
    mobile.setFont(new Font("century", Font.PLAIN, 18));
    mobile.setForeground(Color.cyan);
    mobile.setBounds(420, 350, 400, 30);
    add(mobile);

    JLabel balanceLbl = new JLabel("Current Balance :  Rs. " + balance);
    balanceLbl.setFont(new Font("century", Font.BOLD, 20));
    balanceLbl.setForeground(Color.CYAN);
    balanceLbl.setBounds(420, 400, 400, 30);
    add(balanceLbl);

    JButton backBtn = new JButton("BACK");
    backBtn.setFont(new Font("century", Font.BOLD, 18));
    backBtn.setBackground(Color.CYAN);
    backBtn.setForeground(Color.BLACK);
    backBtn.setBounds(470, 450, 150, 40);
    backBtn.addActionListener(e -> openSelectionPage());
    add(backBtn);
}

}

