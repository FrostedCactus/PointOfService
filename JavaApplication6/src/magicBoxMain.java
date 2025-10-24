
import java.awt.Image;
import java.text.MessageFormat;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
//import javax.swing.Image;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
//import javax.swing.JButton;



/**
 *
 * @author Ronaldo
 */
public class magicBoxMain extends javax.swing.JFrame {

    /**
     * Creates new form magicBoxMain
     */
    public magicBoxMain() {
        initComponents();
        
        /*ImageIcon icon = new ImageIcon(getClass().getResource("C:/Users/Ronaldo/OneDrive/Documents/NetBeansProjects/JavaApplication6/src/image/logout.png"));
        Image img = icon.getImage();
        Image newImg = img.getScaledInstance(70,80, Image.SCALE_SMOOTH);
        ImageIcon newIcon = new ImageIcon(newImg);
        jtxtExit.setIcon(newIcon);*/
        
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jButton40 = new javax.swing.JButton();
        jtxtPint = new javax.swing.JButton();
        jButton42 = new javax.swing.JButton();
        jButton43 = new javax.swing.JButton();
        jButton44 = new javax.swing.JButton();
        jButton45 = new javax.swing.JButton();
        jButton46 = new javax.swing.JButton();
        jButton47 = new javax.swing.JButton();
        jButton48 = new javax.swing.JButton();
        jButton49 = new javax.swing.JButton();
        jButton50 = new javax.swing.JButton();
        jButton51 = new javax.swing.JButton();
        jButton52 = new javax.swing.JButton();
        jButton53 = new javax.swing.JButton();
        jButton54 = new javax.swing.JButton();
        jButton55 = new javax.swing.JButton();
        jButton56 = new javax.swing.JButton();
        jButton57 = new javax.swing.JButton();
        jButton58 = new javax.swing.JButton();
        jButton59 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jbtn1 = new javax.swing.JButton();
        jbtn3 = new javax.swing.JButton();
        jbtn2 = new javax.swing.JButton();
        jbtn6 = new javax.swing.JButton();
        jbtn5 = new javax.swing.JButton();
        jbtn4 = new javax.swing.JButton();
        jbtn9 = new javax.swing.JButton();
        jbtn8 = new javax.swing.JButton();
        jbtn7 = new javax.swing.JButton();
        jbtn0 = new javax.swing.JButton();
        jbtnComma = new javax.swing.JButton();
        jbtnClear = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jtxtTotal = new javax.swing.JTextField();
        jtxtSubTotal = new javax.swing.JTextField();
        jtxtTax = new javax.swing.JTextField();
        jPanel10 = new javax.swing.JPanel();
        jbtnRemove = new javax.swing.JButton();
        jbtnPrint = new javax.swing.JButton();
        jbtnPay = new javax.swing.JButton();
        jbtnReset = new javax.swing.JButton();
        jtxtExit = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jtxtDisplay = new javax.swing.JTextField();
        jtxtChange = new javax.swing.JTextField();
        jcbPayment = new javax.swing.JComboBox<>();
        jtxtBarCode = new javax.swing.JTextField();
        jComboBox2 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton40.setBackground(new java.awt.Color(204, 204, 204));
        jButton40.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton40, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, 120, 120));

        jtxtPint.setBackground(new java.awt.Color(204, 204, 204));
        jtxtPint.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jtxtPint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/pint.gif"))); // NOI18N
        jtxtPint.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jtxtPint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtPintActionPerformed(evt);
            }
        });
        jPanel2.add(jtxtPint, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 120, 120));

        jButton42.setBackground(new java.awt.Color(204, 204, 204));
        jButton42.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton42, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, 120, 120));

        jButton43.setBackground(new java.awt.Color(204, 204, 204));
        jButton43.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton43.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton43ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton43, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, 120, 120));

        jButton44.setBackground(new java.awt.Color(204, 204, 204));
        jButton44.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton44.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton44ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton44, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 10, 120, 120));

        jButton45.setBackground(new java.awt.Color(204, 204, 204));
        jButton45.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton45, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, 120, 120));

        jButton46.setBackground(new java.awt.Color(204, 204, 204));
        jButton46.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton46, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 140, 120, 120));

        jButton47.setBackground(new java.awt.Color(204, 204, 204));
        jButton47.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton47.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton47ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton47, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 140, 120, 120));

        jButton48.setBackground(new java.awt.Color(204, 204, 204));
        jButton48.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton48.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton48ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton48, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 140, 120, 120));

        jButton49.setBackground(new java.awt.Color(204, 204, 204));
        jButton49.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton49, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 140, 120, 120));

        jButton50.setBackground(new java.awt.Color(204, 204, 204));
        jButton50.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton50, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 120, 120));

        jButton51.setBackground(new java.awt.Color(204, 204, 204));
        jButton51.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton51, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 270, 120, 120));

        jButton52.setBackground(new java.awt.Color(204, 204, 204));
        jButton52.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton52.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton52ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton52, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 270, 120, 120));

        jButton53.setBackground(new java.awt.Color(204, 204, 204));
        jButton53.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton53.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton53ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton53, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 270, 120, 120));

        jButton54.setBackground(new java.awt.Color(204, 204, 204));
        jButton54.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton54, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 270, 120, 120));

        jButton55.setBackground(new java.awt.Color(204, 204, 204));
        jButton55.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton55, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 120, 120));

        jButton56.setBackground(new java.awt.Color(204, 204, 204));
        jButton56.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton56, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 400, 120, 120));

        jButton57.setBackground(new java.awt.Color(204, 204, 204));
        jButton57.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton57.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton57ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton57, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 400, 120, 120));

        jButton58.setBackground(new java.awt.Color(204, 204, 204));
        jButton58.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton58.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton58ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton58, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 400, 120, 120));

        jButton59.setBackground(new java.awt.Color(204, 204, 204));
        jButton59.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jPanel2.add(jButton59, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 400, 120, 120));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 730, 530));

        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtn1.setBackground(new java.awt.Color(204, 204, 204));
        jbtn1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn1.setText("1");
        jbtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn1ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 70, 80));

        jbtn3.setBackground(new java.awt.Color(204, 204, 204));
        jbtn3.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn3.setText("3");
        jbtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn3ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 200, 70, 80));

        jbtn2.setBackground(new java.awt.Color(204, 204, 204));
        jbtn2.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn2.setText("2");
        jbtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn2ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 200, 70, 80));

        jbtn6.setBackground(new java.awt.Color(204, 204, 204));
        jbtn6.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn6.setText("6");
        jbtn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn6ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn6, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 110, 70, 80));

        jbtn5.setBackground(new java.awt.Color(204, 204, 204));
        jbtn5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn5.setText("5");
        jbtn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn5ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 110, 70, 80));

        jbtn4.setBackground(new java.awt.Color(204, 204, 204));
        jbtn4.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn4.setText("4");
        jbtn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn4ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 70, 80));

        jbtn9.setBackground(new java.awt.Color(204, 204, 204));
        jbtn9.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn9.setText("9");
        jbtn9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn9ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn9, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 20, 70, 80));

        jbtn8.setBackground(new java.awt.Color(204, 204, 204));
        jbtn8.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn8.setText("8");
        jbtn8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn8ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn8, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 20, 70, 80));

        jbtn7.setBackground(new java.awt.Color(204, 204, 204));
        jbtn7.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn7.setText("7");
        jbtn7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn7ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 70, 80));

        jbtn0.setBackground(new java.awt.Color(204, 204, 204));
        jbtn0.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtn0.setText("0");
        jbtn0.setBorder(null);
        jbtn0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtn0ActionPerformed(evt);
            }
        });
        jPanel3.add(jbtn0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, 70, 80));

        jbtnComma.setBackground(new java.awt.Color(204, 204, 204));
        jbtnComma.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtnComma.setText(".");
        jbtnComma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnCommaActionPerformed(evt);
            }
        });
        jPanel3.add(jbtnComma, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 70, 80));

        jbtnClear.setBackground(new java.awt.Color(204, 204, 204));
        jbtnClear.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jbtnClear.setText("C");
        jbtnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnClearActionPerformed(evt);
            }
        });
        jPanel3.add(jbtnClear, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 290, 70, 80));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 80, 270, 390));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Qty", "Amount"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 10, 310, 480));

        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel8.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Total");
        jPanel8.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 70, 30));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("SubTotal");
        jPanel8.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 70, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setText("Tax");
        jPanel8.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 70, 30));

        jtxtTotal.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel8.add(jtxtTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 90, 140, 30));

        jtxtSubTotal.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel8.add(jtxtSubTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, 140, 30));

        jtxtTax.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel8.add(jtxtTax, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 50, 140, 30));

        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 440, 130));

        jPanel10.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jbtnRemove.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbtnRemove.setText("Remove");
        jbtnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnRemoveActionPerformed(evt);
            }
        });
        jPanel10.add(jbtnRemove, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, 120, 40));

        jbtnPrint.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbtnPrint.setText("Print");
        jbtnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnPrintActionPerformed(evt);
            }
        });
        jPanel10.add(jbtnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 120, 40));

        jbtnPay.setBackground(new java.awt.Color(102, 102, 102));
        jbtnPay.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbtnPay.setText("Pay");
        jbtnPay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnPayActionPerformed(evt);
            }
        });
        jPanel10.add(jbtnPay, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 120, 40));

        jbtnReset.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbtnReset.setText("Reset");
        jbtnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtnResetActionPerformed(evt);
            }
        });
        jPanel10.add(jbtnReset, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, 120, 40));

        jtxtExit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/login-.gif"))); // NOI18N
        jtxtExit.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jtxtExit.setPreferredSize(new java.awt.Dimension(70, 80));
        jtxtExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtExitActionPerformed(evt);
            }
        });
        jPanel10.add(jtxtExit, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 20, 70, 80));

        jPanel1.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 10, 410, 130));

        jPanel11.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.LOWERED));
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setText("Cash");
        jPanel11.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 70, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setText("Payment Method");
        jPanel11.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 160, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Change");
        jPanel11.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 70, 30));

        jtxtDisplay.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel11.add(jtxtDisplay, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 50, 160, 30));

        jtxtChange.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel11.add(jtxtChange, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 90, 160, 30));

        jcbPayment.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jcbPayment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cash", "Visa/Master card", "Voucher" }));
        jPanel11.add(jcbPayment, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, 160, 30));

        jPanel1.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 10, 450, 130));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 550, 1340, 150));

        jtxtBarCode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtxtBarCodeActionPerformed(evt);
            }
        });
        getContentPane().add(jtxtBarCode, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 490, 310, 50));

        jComboBox2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Switch Cashier", "Manage", "Administrator", " ", " " }));
        getContentPane().add(jComboBox2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 20, 170, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
//=====================================================funtions==================================================================
    
    private void jButton43ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton43ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton43ActionPerformed

    private void jButton44ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton44ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton44ActionPerformed

    private void jButton47ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton47ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton47ActionPerformed

    private void jButton48ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton48ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton48ActionPerformed

    private void jButton52ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton52ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton52ActionPerformed

    private void jButton53ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton53ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton53ActionPerformed

    private void jButton57ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton57ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton57ActionPerformed

    private void jButton58ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton58ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton58ActionPerformed

    private void jtxtBarCodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtBarCodeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtxtBarCodeActionPerformed

    public void ItemCost(){
        
        double sum = 0;
        
        for(int i =0; i<jTable1.getRowCount();i++){
            
            sum = sum + Double.parseDouble(jTable1.getValueAt(i, 2).toString());
        }
        jtxtSubTotal.setText(Double.toString(sum));
        double cTotal1 =  Double.parseDouble(jtxtSubTotal.getText());
        
        double cTax = (cTotal1 * 3.9/100);
        
        String iTaxTotal = String.format("$ %.2f", cTax);
        jtxtTax.setText(iTaxTotal);
        
        String iSubTotal = String.format("$ %.2f", cTotal1);
        jtxtSubTotal.setText(iSubTotal);
        
        String iTotal = String.format("$ %.2f", cTotal1 + cTax);
        jtxtTotal.setText(iTotal);
        
        /*String BarCode = String.format("Total is %.2f", cTotal1 + cTax);
        jTxtBarcode.setText(BarCode);*/
    }
    //=====================================================funtion change==================================================================
    
    public void Change(){
        
        double sum = 0;
        double tax = 3.9;
        double cash = Double.parseDouble(jtxtDisplay.getText());
        
        for(int i =0; i<jTable1.getRowCount();i++){
            
            sum = sum + Double.parseDouble(jTable1.getValueAt(i, 2).toString());
        }
        
        double cTax = (sum * 3.9/100);
        double cChange = (cash-(sum + cTax));
        
        String ChangeGiven = String.format("$ %.2f", cChange);
        jtxtChange.setText(ChangeGiven);
    }
    
    
    
    
    
    private void jbtn7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn7ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn7.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn7.getText();
            jtxtDisplay.setText(Enternumber);
        }
        
    }//GEN-LAST:event_jbtn7ActionPerformed

    private void jtxtPintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtPintActionPerformed
        double PriceOfItem = 0.75;
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.addRow(new Object[]{"Black Label Pint","1",PriceOfItem});
        ItemCost();
    }//GEN-LAST:event_jtxtPintActionPerformed

    private void jbtn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn4ActionPerformed
       String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn4.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn4.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn4ActionPerformed

    private void jbtn8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn8ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn8.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn8.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn8ActionPerformed

    private void jbtn9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn9ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn9.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn9.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn9ActionPerformed

    private void jbtn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn5ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn5.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn5.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn5ActionPerformed

    private void jbtn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn6ActionPerformed
       String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn6.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn6.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn6ActionPerformed

    private void jbtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn1ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn1.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn1.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn1ActionPerformed

    private void jbtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn2ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn2.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn2.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn2ActionPerformed

    private void jbtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn3ActionPerformed
        String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn3.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn3.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn3ActionPerformed

    private void jbtn0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtn0ActionPerformed
       String Enternumber = jtxtDisplay.getText();
        
        if (Enternumber == ""){
            
            jtxtDisplay.setText(jbtn0.getText());
            
        }else{
            Enternumber = jtxtDisplay.getText()+ jbtn0.getText();
            jtxtDisplay.setText(Enternumber);
        }
    }//GEN-LAST:event_jbtn0ActionPerformed

    private void jbtnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnClearActionPerformed
       jtxtDisplay.setText("");
       jtxtChange.setText("");
       
    }//GEN-LAST:event_jbtnClearActionPerformed

    private void jbtnCommaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnCommaActionPerformed
        if(! jtxtDisplay.getText().contains(".")){
            
            jtxtDisplay.setText(jtxtDisplay.getText()+ jbtnComma.getText());
        }
    }//GEN-LAST:event_jbtnCommaActionPerformed

    private void jbtnPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnPayActionPerformed
        
        if(jcbPayment.getSelectedItem().equals("Cash")){
            Change();
        }else{
            jtxtChange.setText("");
            jtxtDisplay.setText("");
        }
    }//GEN-LAST:event_jbtnPayActionPerformed

    private void jbtnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnResetActionPerformed
        
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        
        jtxtChange.setText("");
        jtxtTax.setText("");
        jtxtTotal.setText("");
        jtxtSubTotal.setText("");
        jtxtDisplay.setText("");
        jtxtBarCode.setText("");
    }//GEN-LAST:event_jbtnResetActionPerformed

    private void jbtnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnPrintActionPerformed
       MessageFormat header = new MessageFormat("Printing in progress");
       MessageFormat footer = new MessageFormat("Page{0, number, integer");
       
       try{
           
           jTable1.print(JTable.PrintMode.NORMAL, header,footer);
       }
       catch(java.awt.print.PrinterException e){
           
           System.err.format("No Printer found",e.getMessage());
       }
    }//GEN-LAST:event_jbtnPrintActionPerformed

    private void jbtnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtnRemoveActionPerformed
       DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
       
       int RemoveItem = jTable1.getSelectedRow();
       if (RemoveItem >=0){
           model.removeRow(RemoveItem);
       }
       ItemCost();
       
        if(jcbPayment.getSelectedItem().equals("Cash")){
            
            Change();
        }else{
            jtxtChange.setText("");
            jtxtDisplay.setText("");
        }
    }//GEN-LAST:event_jbtnRemoveActionPerformed

    private JFrame frame;
    
    private void jtxtExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtxtExitActionPerformed
        
        frame = new JFrame("Exit");
        if(JOptionPane.showConfirmDialog(frame,"Confirm Exit","Point of sale",
                JOptionPane.YES_NO_OPTION )== JOptionPane.YES_NO_OPTION){
            
            System.exit(0);
        }
    }//GEN-LAST:event_jtxtExitActionPerformed

 
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(magicBoxMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(magicBoxMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(magicBoxMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(magicBoxMain.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new magicBoxMain().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton40;
    private javax.swing.JButton jButton42;
    private javax.swing.JButton jButton43;
    private javax.swing.JButton jButton44;
    private javax.swing.JButton jButton45;
    private javax.swing.JButton jButton46;
    private javax.swing.JButton jButton47;
    private javax.swing.JButton jButton48;
    private javax.swing.JButton jButton49;
    private javax.swing.JButton jButton50;
    private javax.swing.JButton jButton51;
    private javax.swing.JButton jButton52;
    private javax.swing.JButton jButton53;
    private javax.swing.JButton jButton54;
    private javax.swing.JButton jButton55;
    private javax.swing.JButton jButton56;
    private javax.swing.JButton jButton57;
    private javax.swing.JButton jButton58;
    private javax.swing.JButton jButton59;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbtn0;
    private javax.swing.JButton jbtn1;
    private javax.swing.JButton jbtn2;
    private javax.swing.JButton jbtn3;
    private javax.swing.JButton jbtn4;
    private javax.swing.JButton jbtn5;
    private javax.swing.JButton jbtn6;
    private javax.swing.JButton jbtn7;
    private javax.swing.JButton jbtn8;
    private javax.swing.JButton jbtn9;
    private javax.swing.JButton jbtnClear;
    private javax.swing.JButton jbtnComma;
    private javax.swing.JButton jbtnPay;
    private javax.swing.JButton jbtnPrint;
    private javax.swing.JButton jbtnRemove;
    private javax.swing.JButton jbtnReset;
    private javax.swing.JComboBox<String> jcbPayment;
    private javax.swing.JTextField jtxtBarCode;
    private javax.swing.JTextField jtxtChange;
    private javax.swing.JTextField jtxtDisplay;
    private javax.swing.JButton jtxtExit;
    private javax.swing.JButton jtxtPint;
    private javax.swing.JTextField jtxtSubTotal;
    private javax.swing.JTextField jtxtTax;
    private javax.swing.JTextField jtxtTotal;
    // End of variables declaration//GEN-END:variables
}
