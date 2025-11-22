/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package jFrame;

import com.toedter.calendar.JDateChooser;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author Anand
 */
public class ReturnBook extends javax.swing.JFrame {

    /**
     * Creates new form ReturnBook
     */
    public ReturnBook() {
        initComponents();
        Section();
        demo();

    }

//    to fetch the issue book details from the database and display into pane..
    public void getIssueBookDetails() {
        String AccessionNo = txt_accessionNo.getText();
        String EnrollmentNo = txt_enrollmentNo.getText();

        try {
            Connection con = DbConnection.getConnection();
            String sql = "select * from issue_book_details where accession_no = ? and enrollment_no = ? and status = ?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, AccessionNo);
            pst.setString(2, EnrollmentNo);
            pst.setString(3, "pending");

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
//                demo();
                showb();
                lbl_BookName.setText(rs.getString("book_name"));
                lbl_isbn.setText(rs.getString("isbn"));
                lbl_StudentName.setText(rs.getString("student_name"));
                lbl_IssueDate.setText(rs.getString("issue_date"));
                lbl_DueDate.setText(rs.getString("due_date"));
                if (!lbl_BookName.getText().isEmpty()) {
                    lbl_BookError.setText("");
                }

            } else {
                lbl_BookError.setText("No Record Found");

                lbl_BookName.setText("");
                lbl_StudentName.setText("");
                lbl_IssueDate.setText("");
                lbl_DueDate.setText("");

            }

        } catch (Exception e) {
            System.out.print(e);
        }
    }

//    return the book 
    public boolean returnBook() {
        boolean IsReturned = false;
        String AccessionNo = txt_accessionNo.getText();
        java.util.Date ReturnDate = Date_ReturnDate.getDate();

        Long l1 = ReturnDate.getTime();

        java.sql.Date uReturnDate = new java.sql.Date(l1);

        try {
            Connection con = DbConnection.getConnection();
            String sql = "update issue_book_details set status = ?,return_date = ? where accession_no = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "returned");
            pst.setDate(2, uReturnDate);
            pst.setString(3, AccessionNo);

            int rowCount = pst.executeUpdate();
            if (rowCount > 0) {
                IsReturned = true;
            } else {
                IsReturned = false;
            }
        } catch (Exception e) {
            System.out.print(e);
        }
        return IsReturned;
    }

//    Book quantity text fild code here...
    public void BookQuantity() {

        String Isbn_no = lbl_isbn.getText();
        try {
            Connection con = DbConnection.getConnection();
            String sql = "Select * from book_details where isbn = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, Isbn_no);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                lbl_bookQuantity.setText(rs.getString("quantity"));
            } else {
                lbl_bookQuantity.setText("");
            }

        } catch (Exception e) {
            System.out.println(e);
        }

    }

    //  Book Quantity update when Issu book ....
    public void updateBookCount() {
        String ISBN_No = lbl_isbn.getText();
        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("update book_details set quantity = quantity + 1 where isbn = ?");
            pst.setString(1, ISBN_No);

            int rowCount = pst.executeUpdate();

            if (rowCount > 0) {
//                JOptionPane.showMessageDialog(this, "Book count Updated");
                int initialCount = Integer.parseInt(lbl_bookQuantity.getText());
                lbl_bookQuantity.setText(Integer.toString(initialCount + 1));
            } else {
//                JOptionPane.showMessageDialog(this, "Can't Updated count Book Count");
            }
        } catch (Exception e) {
            System.out.print(e);
        }
    }

    public void showb() {
        String enrollment = txt_enrollmentNo.getText();
        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("Select * from student_details where enrollment_no = ?");

            pst.setString(1, enrollment);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                lbl_Booknum.setText(rs.getString("ibn"));
            } else {
                lbl_Booknum.setText("");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void twoupdate() {
        String enrollment = txt_enrollmentNo.getText();
        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("update student_details set ibn = ibn - 1 where enrollment_no = ?");
            pst.setString(1, enrollment);

            int rowCount = pst.executeUpdate();

            if (rowCount > 0) {
                int initialCount = Integer.parseInt(lbl_Booknum.getText());
                lbl_Booknum.setText(Integer.toString(initialCount - 1));
            } else {
//                
            }
        } catch (Exception e) {
            System.out.print(e);
        }
    }

    private void Section() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("book.png")));
    }

//    return date automatice set...
    public void demo() {
        JDateChooser jDateChooser = new JDateChooser();
        // Get the current date
        java.util.Date currentDate = new java.util.Date();
        // Set the current date to the JDateChooser
        Date_ReturnDate.setDate(currentDate);
    }

    public void showFIne() {
        String enrollment = txt_enrollmentNo.getText();
        String AccessionNo = txt_accessionNo.getText();

        try {
            Connection con = DbConnection.getConnection();
            PreparedStatement pst = con.prepareStatement("Select * from issue_book_details where enrollment_no = ? and accession_no = ?");

            pst.setString(1, enrollment);
            pst.setString(2, AccessionNo);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                txt_Totel_fine.setText(rs.getString("fine"));
            } else {
                txt_Totel_fine.setText("");
                JOptionPane.showMessageDialog(this, "Fine Can't show");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void Pay() {

        String EnrollmentNo = txt_enrollmentNo.getText();
        String AccessionNo = txt_accessionNo.getText();
        try {
            Connection con = (Connection) DbConnection.getConnection();
            String Sql = "UPDATE issue_book_details SET fine = ? WHERE enrollment_no = ? AND accession_no = ?";
            PreparedStatement pst = con.prepareStatement(Sql);

            pst.setString(1, "0");
            pst.setString(2, EnrollmentNo);
            pst.setString(3, AccessionNo);

            int rowCount = pst.executeUpdate();

            if (rowCount > 0) {
//                JOptionPane.showMessageDialog(this, "Amount Paid Successfully");
                JOptionPane.showMessageDialog(this, "You want to Pay");
            } else {
                JOptionPane.showMessageDialog(this, "Amount not Paid ");
            }

//            // Close resources
            pst.close();
            con.close();
        } catch (Exception e) {
            System.out.print(e);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        rSMaterialButtonCircle3 = new rojerusan.RSMaterialButtonCircle();
        rSMaterialButtonCircle5 = new rojerusan.RSMaterialButtonCircle();
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        txt_accessionNo = new app.bolivia.swing.JCTextField();
        jLabel13 = new javax.swing.JLabel();
        txt_enrollmentNo = new app.bolivia.swing.JCTextField();
        jPanel9 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        lbl_BookName = new javax.swing.JLabel();
        lbl_StudentName = new javax.swing.JLabel();
        lbl_IssueDate = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        lbl_BookError = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        lbl_DueDate = new javax.swing.JLabel();
        lbl_bookQuantity = new javax.swing.JLabel();
        jLabel1000101 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lbl_isbn = new javax.swing.JLabel();
        lbl_Booknum = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        kGradientPanel1 = new keeptoo.KGradientPanel();
        jLabel14 = new javax.swing.JLabel();
        Date_ReturnDate = new com.toedter.calendar.JDateChooser();
        btn_return = new necesario.RSMaterialButtonCircle();
        rSMaterialButtonCircle4 = new rojerusan.RSMaterialButtonCircle();
        txt_Totel_fine = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMinimumSize(new java.awt.Dimension(1400, 770));
        jPanel1.setPreferredSize(new java.awt.Dimension(1400, 770));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rSMaterialButtonCircle3.setText("<<");
        rSMaterialButtonCircle3.setFont(new java.awt.Font("Serif", 1, 36)); // NOI18N
        rSMaterialButtonCircle3.setPreferredSize(new java.awt.Dimension(80, 60));
        rSMaterialButtonCircle3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rSMaterialButtonCircle3MouseClicked(evt);
            }
        });
        jPanel1.add(rSMaterialButtonCircle3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        rSMaterialButtonCircle5.setText("X");
        rSMaterialButtonCircle5.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        rSMaterialButtonCircle5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rSMaterialButtonCircle5MouseClicked(evt);
            }
        });
        jPanel1.add(rSMaterialButtonCircle5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1320, 0, 80, 70));

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 0, 51));
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/AddNewBookIcons/icons8_Books_52px_1.png"))); // NOI18N
        jLabel7.setText("   Return Book");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 110, 230, 100));

        jPanel2.setBackground(new java.awt.Color(255, 0, 51));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 325, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 190, 325, 5));

        jLabel10.setBackground(new java.awt.Color(255, 51, 51));
        jLabel10.setFont(new java.awt.Font("Sylfaen", 0, 20)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 51, 51));
        jLabel10.setText("Accession  No:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 240, 150, 30));

        txt_accessionNo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(255, 0, 51)));
        txt_accessionNo.setFont(new java.awt.Font("Segoe UI", 0, 17)); // NOI18N
        txt_accessionNo.setPlaceholder("Accession No : ");
        txt_accessionNo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_accessionNoKeyTyped(evt);
            }
        });
        jPanel1.add(txt_accessionNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 220, 250, 40));

        jLabel13.setBackground(new java.awt.Color(255, 51, 51));
        jLabel13.setFont(new java.awt.Font("Sylfaen", 0, 20)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 51, 51));
        jLabel13.setText("Roll No:");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 310, 150, 30));

        txt_enrollmentNo.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 3, 0, new java.awt.Color(255, 0, 51)));
        txt_enrollmentNo.setFont(new java.awt.Font("Segoe UI", 0, 17)); // NOI18N
        txt_enrollmentNo.setPlaceholder("Roll No :");
        txt_enrollmentNo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_enrollmentNoFocusLost(evt);
            }
        });
        txt_enrollmentNo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_enrollmentNoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_enrollmentNoKeyTyped(evt);
            }
        });
        jPanel1.add(txt_enrollmentNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(1120, 290, 250, 40));

        jPanel9.setBackground(new java.awt.Color(255, 0, 51));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setFont(new java.awt.Font("Segoe UI Semibold", 0, 24)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/AddNewBookIcons/AddNewBookIcons/icons8_Literature_100px_1.png"))); // NOI18N
        jLabel22.setText("BookDetails");
        jPanel9.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 100, -1, -1));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(340, 5));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 340, Short.MAX_VALUE)
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );

        jPanel9.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 210, 340, 5));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Book name :");
        jPanel9.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, -1, -1));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Student Name :");
        jPanel9.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, -1, -1));

        lbl_BookName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_BookName.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(lbl_BookName, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, 190, 25));

        lbl_StudentName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_StudentName.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(lbl_StudentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 400, 190, 25));

        lbl_IssueDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_IssueDate.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(lbl_IssueDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 460, 190, 25));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Issue Date :");
        jPanel9.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 460, -1, -1));

        lbl_BookError.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        lbl_BookError.setForeground(new java.awt.Color(255, 204, 0));
        jPanel9.add(lbl_BookError, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 700, 370, 30));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("Due Date :");
        jPanel9.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 520, -1, -1));

        lbl_DueDate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lbl_DueDate.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(lbl_DueDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 520, 190, 25));

        lbl_bookQuantity.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_bookQuantity.setForeground(new java.awt.Color(242, 242, 242));
        jPanel9.add(lbl_bookQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 580, 190, 25));

        jLabel1000101.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel1000101.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1000101.setText("Book Quantity");
        jPanel9.add(jLabel1000101, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, -1, -1));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("ISBN No :");
        jPanel9.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, -1, -1));

        lbl_isbn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_isbn.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(lbl_isbn, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 340, 190, 25));

        lbl_Booknum.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lbl_Booknum.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(lbl_Booknum, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 640, 190, 25));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("No of IssueBook :");
        jPanel9.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 640, -1, -1));

        jPanel1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 0, 440, 768));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/icons/library-2.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-70, 110, 580, 520));

        kGradientPanel1.setInheritsPopupMenu(true);
        kGradientPanel1.setkEndColor(new java.awt.Color(255, 255, 255));
        kGradientPanel1.setkGradientFocus(250);
        kGradientPanel1.setkStartColor(new java.awt.Color(51, 255, 255));
        kGradientPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setBackground(new java.awt.Color(255, 51, 51));
        jLabel14.setFont(new java.awt.Font("Sylfaen", 0, 20)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 51, 51));
        jLabel14.setText("Return Date :");
        kGradientPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 380, 120, 30));

        Date_ReturnDate.setBackground(new java.awt.Color(255, 51, 51));
        Date_ReturnDate.setDateFormatString("dd-MM-yyyy");
        Date_ReturnDate.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        kGradientPanel1.add(Date_ReturnDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 370, 250, 30));

        btn_return.setBackground(new java.awt.Color(255, 51, 51));
        btn_return.setText("Return Book");
        btn_return.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btn_return.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_returnActionPerformed(evt);
            }
        });
        kGradientPanel1.add(btn_return, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 570, 340, 60));

        rSMaterialButtonCircle4.setText("Reset");
        rSMaterialButtonCircle4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        rSMaterialButtonCircle4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonCircle4ActionPerformed(evt);
            }
        });
        kGradientPanel1.add(rSMaterialButtonCircle4, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 650, 340, 60));

        txt_Totel_fine.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txt_Totel_fine.setForeground(new java.awt.Color(255, 0, 51));
        kGradientPanel1.add(txt_Totel_fine, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 430, 140, 30));

        jLabel16.setBackground(new java.awt.Color(255, 51, 51));
        jLabel16.setFont(new java.awt.Font("Sylfaen", 0, 20)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 51, 51));
        jLabel16.setText("Total Fine :");
        kGradientPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 440, 120, 30));

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setText("Pay");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        kGradientPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 430, 80, 30));

        jPanel1.add(kGradientPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 0, 890, 770));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        setSize(new java.awt.Dimension(1400, 770));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rSMaterialButtonCircle5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle5MouseClicked
        HomePage home = new HomePage();
        home.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rSMaterialButtonCircle5MouseClicked

    private void btn_returnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_returnActionPerformed
        if (returnBook() == true) {
            JOptionPane.showMessageDialog(this, "Book Returned Successfully");
            updateBookCount();
            twoupdate();
        } else {
            JOptionPane.showMessageDialog(this, "Book Returned Unsuccessfully");
        }
    }//GEN-LAST:event_btn_returnActionPerformed

    private void rSMaterialButtonCircle3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle3MouseClicked
        HomePage home = new HomePage();
        home.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rSMaterialButtonCircle3MouseClicked

    private void txt_enrollmentNoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_enrollmentNoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            getIssueBookDetails();
            BookQuantity();
            showFIne();
        }      // TODO add your handling code here:
    }//GEN-LAST:event_txt_enrollmentNoKeyPressed

    private void rSMaterialButtonCircle4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle4ActionPerformed
        // Pagfe reset  code here:
        ReturnBook book = new ReturnBook();
        book.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_rSMaterialButtonCircle4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Pay();
        showFIne();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void txt_enrollmentNoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_enrollmentNoFocusLost
        getIssueBookDetails();
        BookQuantity();
        showFIne();   // TODO add your handling code here:
    }//GEN-LAST:event_txt_enrollmentNoFocusLost

    private void txt_accessionNoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_accessionNoKeyTyped
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }        // TODO add your handling code here:
    }//GEN-LAST:event_txt_accessionNoKeyTyped

    private void txt_enrollmentNoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_enrollmentNoKeyTyped
    if(!Character.isDigit(evt.getKeyChar())){
            evt.consume();
        }        // TODO add your handling code here:
    }//GEN-LAST:event_txt_enrollmentNoKeyTyped

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReturnBook.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReturnBook().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser Date_ReturnDate;
    private necesario.RSMaterialButtonCircle btn_return;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel1000101;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel9;
    private keeptoo.KGradientPanel kGradientPanel1;
    private javax.swing.JLabel lbl_BookError;
    private javax.swing.JLabel lbl_BookName;
    private javax.swing.JLabel lbl_Booknum;
    private javax.swing.JLabel lbl_DueDate;
    private javax.swing.JLabel lbl_IssueDate;
    private javax.swing.JLabel lbl_StudentName;
    private javax.swing.JLabel lbl_bookQuantity;
    private javax.swing.JLabel lbl_isbn;
    private rojerusan.RSMaterialButtonCircle rSMaterialButtonCircle3;
    private rojerusan.RSMaterialButtonCircle rSMaterialButtonCircle4;
    private rojerusan.RSMaterialButtonCircle rSMaterialButtonCircle5;
    private javax.swing.JTextField txt_Totel_fine;
    private app.bolivia.swing.JCTextField txt_accessionNo;
    private app.bolivia.swing.JCTextField txt_enrollmentNo;
    // End of variables declaration//GEN-END:variables
}
