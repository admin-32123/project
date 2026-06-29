package scheduling;

import utils.DBconnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete_scheduling extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // Components
    private JLabel titleLabel, codeLabel;
    private JTextField codeField;
    private JButton deleteButton, resetButton, exitButton;

    public Delete_scheduling() {
        // Window setup
        this.setTitle("删除排班信息");
        this.setSize(700, 450);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.setResizable(false);
        getContentPane().setBackground(new Color(240, 248, 255)); // Light blue background

        // Add padding around content
        JPanel contentPanel = new JPanel(new BorderLayout(20, 30));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        contentPanel.setOpaque(false);
        this.add(contentPanel, BorderLayout.CENTER);

        // Title panel
        titleLabel = new JLabel("删除排班信息", JLabel.CENTER);
        titleLabel.setFont(new Font("黑体", Font.BOLD, 34));
        titleLabel.setForeground(new Color(0, 0, 139)); // Dark blue text
        contentPanel.add(titleLabel, BorderLayout.NORTH);

        // Main content panel
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Padding

        // Code input
        codeLabel = new JLabel("排班编号:");
        codeLabel.setFont(new Font("黑体", Font.PLAIN, 26));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        inputPanel.add(codeLabel, gbc);

        codeField = new JTextField(15);
        codeField.setFont(new Font("黑体", Font.PLAIN, 24));
        codeField.setPreferredSize(new Dimension(250, 40));
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        inputPanel.add(codeField, gbc);

        contentPanel.add(inputPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        buttonPanel.setOpaque(false);

        deleteButton = createStyledButton("删除", new Color(220, 60, 60)); // Red
        resetButton = createStyledButton("重置", new Color(70, 130, 180)); // Steel blue
        exitButton = createStyledButton("退出", new Color(100, 100, 100)); // Gray

        buttonPanel.add(deleteButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(exitButton);

        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Event listeners
        deleteButton.addActionListener(this);
        resetButton.addActionListener(this);
        exitButton.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        this.setVisible(true);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("黑体", Font.BOLD, 26));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(140, 50));
        button.setBorder(BorderFactory.createRaisedBevelBorder());
        return button;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == deleteButton) {
            String code = codeField.getText().trim();
            if (code.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入排班编号", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String sql = "SELECT * FROM scheduling WHERE code = '" + code + "'";
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt = null;
            ResultSet rs = null;
            
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                if (rs.next()) {
                    int confirm = JOptionPane.showConfirmDialog(
                        this, 
                        "确定要删除排班编号为 " + code + " 的记录吗？", 
                        "确认删除", 
                        JOptionPane.YES_NO_OPTION
                    );
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        sql = "DELETE FROM scheduling WHERE code = '" + code + "'";
                        int n = stmt.executeUpdate(sql);
                        if (n > 0) {
                            JOptionPane.showMessageDialog(this, "删除成功", "操作成功", JOptionPane.INFORMATION_MESSAGE);
                            codeField.setText("");
                        } else {
                            JOptionPane.showMessageDialog(this, "删除失败", "操作失败", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "此编号不存在", "查询结果", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e1) {
                JOptionPane.showMessageDialog(this, "数据库错误: " + e1.getMessage(), "操作失败", JOptionPane.ERROR_MESSAGE);
                e1.printStackTrace();
            } finally {
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == resetButton) {
            codeField.setText("");
        } else if (e.getSource() == exitButton) {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Delete_scheduling());
    }
}