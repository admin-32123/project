package scheduling;

import utils.DBconnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.*;
import java.util.Objects;

public class Add_scheduling extends JDialog implements ActionListener {
    private static final long serialVersionUID = 1L;

    private JPanel mainPanel, buttonPanel;
    private JLabel titleLabel;
    
    // Form fields
    private JLabel JLcode, JLlineCode, JLbusLinense, JLtcNumber, JLtcTime, JLuserCode, JLstartTime;
    private JTextField JTcode, JTlineCode, JTbusLinense, JTtcNumber, JTtcTime, JTuserCode, JTstartTime;
    
    // Buttons
    private JButton JB1, JB2, JB3;

    // SQL queries
    private String sql, sql1, sql2, sql3, sql4;

    public Add_scheduling() {
        // Main window setup
        this.setTitle("添加排班信息");
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10, 10));
        this.setResizable(false);
        
        // Add padding around the main content
        this.getRootPane().setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title panel
        titleLabel = new JLabel("添加排班信息", JLabel.CENTER);
        titleLabel.setFont(new Font("黑体", Font.BOLD, 32));
        this.add(titleLabel, BorderLayout.NORTH);

        // Main form panel
        mainPanel = new JPanel(new GridLayout(7, 2, 20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Create form fields with consistent styling
        Font labelFont = new Font("黑体", Font.PLAIN, 24);
        Font fieldFont = new Font("黑体", Font.PLAIN, 22);
        Dimension fieldSize = new Dimension(250, 35);

        JLcode = createLabel("排班编号:", labelFont);
        JTcode = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLcode, JTcode);

        JLlineCode = createLabel("线路编号:", labelFont);
        JTlineCode = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLlineCode, JTlineCode);

        JLbusLinense = createLabel("车辆信息:", labelFont);
        JTbusLinense = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLbusLinense, JTbusLinense);

        JLtcNumber = createLabel("趟次:", labelFont);
        JTtcNumber = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLtcNumber, JTtcNumber);

        JLtcTime = createLabel("每趟时间(分钟):", labelFont);
        JTtcTime = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLtcTime, JTtcTime);

        JLuserCode = createLabel("司机ID:", labelFont);
        JTuserCode = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLuserCode, JTuserCode);

        JLstartTime = createLabel("始发时间(HH:MM):", labelFont);
        JTstartTime = createTextField(fieldFont, fieldSize);
        addFieldToPanel(JLstartTime, JTstartTime);

        this.add(mainPanel, BorderLayout.CENTER);

        // Button panel
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JB1 = createButton("添加", labelFont);
        JB2 = createButton("重置", labelFont);
        JB3 = createButton("退出", labelFont);

        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);

        this.add(buttonPanel, BorderLayout.SOUTH);

        // Event listeners
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        this.setVisible(true);
    }

    // Helper methods for creating UI components
    private JLabel createLabel(String text, Font font) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        return label;
    }

    private JTextField createTextField(Font font, Dimension size) {
        JTextField field = new JTextField();
        field.setFont(font);
        field.setPreferredSize(size);
        return field;
    }

    private JButton createButton(String text, Font font) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(new Dimension(150, 45));
        return button;
    }

    private void addFieldToPanel(JLabel label, JTextField field) {
        JPanel labelPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        labelPanel.add(label);
        
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fieldPanel.add(field);
        
        mainPanel.add(labelPanel);
        mainPanel.add(fieldPanel);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            // 获取输入值
            String code = JTcode.getText();
            String lineCode = JTlineCode.getText();
            String busLinense = JTbusLinense.getText();
            String tcNumber = JTtcNumber.getText();
            String tcTime = JTtcTime.getText();
            String userCode = JTuserCode.getText();
            String startTime = JTstartTime.getText();

            // 检查输入是否为空
            if (code.isEmpty() || lineCode.isEmpty() || busLinense.isEmpty() || 
                tcNumber.isEmpty() || tcTime.isEmpty() || userCode.isEmpty() || startTime.isEmpty()) {
                JOptionPane.showMessageDialog(null, "所有字段均为必填项", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt1 = null;
            ResultSet rs1 = null;
            Statement stmt2 = null;
            ResultSet rs2 = null;
            PreparedStatement stmt3 = null;
            ResultSet rs3 = null;
            PreparedStatement stmt4 = null;
            ResultSet rs4 = null;
            
            try {
                con.setAutoCommit(false); // 开启事务
                
                stmt1 = con.createStatement();
                // 检查排班编号是否已存在
                sql1 = "SELECT * FROM scheduling WHERE code = '" + code + "'";
                rs1 = stmt1.executeQuery(sql1);
                
                if (rs1.next()) {
                    JOptionPane.showMessageDialog(null, "该排班编号已经存在", "冲突检测", JOptionPane.WARNING_MESSAGE);
                    rs1.close();
                    con.rollback();
                    return;
                }
                rs1.close();
                
                stmt2 = con.createStatement();
                // 检查线路是否存在
                sql2 = "SELECT * FROM line WHERE lineCode = '" + lineCode + "'";
                rs2 = stmt2.executeQuery(sql2);
                
                if (!rs2.next()) {
                    JOptionPane.showMessageDialog(null, "该线路编号不存在", "数据错误", JOptionPane.WARNING_MESSAGE);
                    rs2.close();
                    con.rollback();
                    return;
                }
                rs2.close();
                
                // 检查司机在相同时间是否有排班
                stmt3 = con.prepareStatement(
                    "SELECT * FROM scheduling WHERE userCode = ? AND startTime = ?"
                );
                stmt3.setString(1, userCode);
                stmt3.setString(2, startTime);
                rs3 = stmt3.executeQuery();
                
                if (rs3.next()) {
                    JOptionPane.showMessageDialog(null, "该司机在相同时间已有排班", "时间冲突", JOptionPane.WARNING_MESSAGE);
                    rs3.close();
                    con.rollback();
                    return;
                }
                rs3.close();
                
                // 新增：检查车辆在相同时间是否有排班
                stmt4 = con.prepareStatement(
                    "SELECT * FROM scheduling WHERE busLinense = ? AND startTime = ?"
                );
                stmt4.setString(1, busLinense);
                stmt4.setString(2, startTime);
                rs4 = stmt4.executeQuery();
                
                if (rs4.next()) {
                    JOptionPane.showMessageDialog(null, "该车辆在相同时间已有排班", "时间冲突", JOptionPane.WARNING_MESSAGE);
                    rs4.close();
                    con.rollback();
                    return;
                }
                rs4.close();
                
                // 所有检查通过，执行插入
                sql = "INSERT INTO scheduling (code, lineCode, busLinense, tcNumber, tcTime, userCode, startTime) " +
                      "VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.setString(1, code);
                pstmt.setString(2, lineCode);
                pstmt.setString(3, busLinense);
                pstmt.setString(4, tcNumber);
                pstmt.setString(5, tcTime);
                pstmt.setString(6, userCode);
                pstmt.setString(7, startTime);
                
                int i = pstmt.executeUpdate();
                pstmt.close();
                
                if (i > 0) {
                    con.commit();
                    JOptionPane.showMessageDialog(null, "添加成功", "操作结果", JOptionPane.INFORMATION_MESSAGE);
                    // 清空输入框
                    JTcode.setText("");
                    JTlineCode.setText("");
                    JTbusLinense.setText("");
                    JTtcNumber.setText("");
                    JTtcTime.setText("");
                    JTuserCode.setText("");
                    JTstartTime.setText("");
                } else {
                    con.rollback();
                    JOptionPane.showMessageDialog(null, "添加失败", "操作结果", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e1) {
                try {
                    con.rollback();
                } catch (SQLException e2) {
                    e2.printStackTrace();
                }
                JOptionPane.showMessageDialog(null, "数据库错误: " + e1.getMessage(), "系统错误", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                // 确保资源关闭和事务恢复
                DBconnector.closeResource(con, stmt1, rs1);
                DBconnector.closeResource(null, stmt2, rs2);
                DBconnector.closeResource(null, stmt3, rs3);
                DBconnector.closeResource(null, stmt4, rs4);
                try {
                    if (con != null) {
                        con.setAutoCommit(true);
                    }
                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
        } else if (e.getSource() == JB2) {
            // 重置输入框
            JTcode.setText("");
            JTlineCode.setText("");
            JTbusLinense.setText("");
            JTtcNumber.setText("");
            JTtcTime.setText("");
            JTuserCode.setText("");
            JTstartTime.setText("");
        } else if (e.getSource() == JB3) {
            // 关闭对话框
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Add_scheduling();
    }
}
