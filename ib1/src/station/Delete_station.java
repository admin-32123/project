package station;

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

public class Delete_station extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // 颜色定义
    private final Color BG_COLOR = new Color(245, 248, 250);
    private final Color HEADER_COLOR = new Color(70, 130, 180);
    private final Color BUTTON_COLOR = new Color(220, 80, 80);
    private final Color BUTTON_HOVER_COLOR = new Color(200, 60, 60);
    private final Color FIELD_COLOR = Color.WHITE;

    // 字体定义
    private final Font TITLE_FONT = new Font("微软雅黑", Font.BOLD, 28);
    private final Font LABEL_FONT = new Font("微软雅黑", Font.BOLD, 18);
    private final Font FIELD_FONT = new Font("微软雅黑", Font.PLAIN, 16);
    private final Font BUTTON_FONT = new Font("微软雅黑", Font.BOLD, 16);

    private JLabel JLstationCode = new JLabel("站点编号:");
    private JTextField JTstationCode = new JTextField();

    private JButton JB1 = new JButton("删除");
    private JButton JB2 = new JButton("重置");
    private JButton JB3 = new JButton("退出");

    private String sql = "";

    public Delete_station() {
        // 设置窗口
        this.setTitle("删除站点信息");
        this.setSize(700, 500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setBackground(BG_COLOR);
        this.setLayout(new BorderLayout());
        this.setResizable(false);

        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 创建标题面板
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(HEADER_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        
        JLabel titleLabel = new JLabel("删除站点信息");
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // 创建警告图标
        JLabel warningIcon = new JLabel();
        warningIcon.setIcon(UIManager.getIcon("OptionPane.warningIcon"));
        warningIcon.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        headerPanel.add(warningIcon);

        // 创建表单面板
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(BG_COLOR);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // 站点编号标签
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLstationCode.setFont(LABEL_FONT);
        JLstationCode.setForeground(new Color(50, 50, 50));
        formPanel.add(JLstationCode, gbc);
        
        // 站点编号输入框
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JTstationCode.setFont(FIELD_FONT);
        JTstationCode.setPreferredSize(new Dimension(300, 35));
        JTstationCode.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        JTstationCode.setBackground(FIELD_COLOR);
        formPanel.add(JTstationCode, gbc);
        
        // 添加说明文本
        JLabel instructionLabel = new JLabel("<html><div style='text-align:center;'>"
                + "请输入要删除的站点编号<br>删除操作不可恢复，请谨慎操作！</div></html>");
        instructionLabel.setFont(new Font("微软雅黑", Font.ITALIC, 14));
        instructionLabel.setForeground(new Color(120, 120, 120));
        instructionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(30, 0, 20, 0);
        formPanel.add(instructionLabel, gbc);

        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // 配置按钮
        configureButton(JB1, BUTTON_COLOR);
        configureButton(JB2, new Color(100, 149, 237));
        configureButton(JB3, new Color(120, 120, 120));
        
        JB1.setPreferredSize(new Dimension(120, 40));
        JB2.setPreferredSize(new Dimension(120, 40));
        JB3.setPreferredSize(new Dimension(120, 40));
        
        buttonPanel.add(JB1);
        buttonPanel.add(JB2);
        buttonPanel.add(JB3);

        // 添加事件监听
        JB1.addActionListener(this);
        JB2.addActionListener(this);
        JB3.addActionListener(this);

        // 添加组件到主面板
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        this.add(mainPanel);
        this.setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    private void configureButton(JButton button, Color bgColor) {
        button.setFont(BUTTON_FONT);
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // 添加悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == JB1) {
            String stationCode = JTstationCode.getText().trim();
            if (stationCode.isEmpty()) {
                JOptionPane.showMessageDialog(this, "请输入站点编号", "输入错误", JOptionPane.WARNING_MESSAGE);
                return;
            }

            station station = new station();
            station.setStationCode(stationCode);

            sql = "select * from station where stationCode='" + station.getStationCode() + "'";
            DBconnector conn = new DBconnector();
            Connection con = conn.getConnection();
            Statement stmt = null;
            ResultSet rs = null;
            
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(sql);
                
                if (rs.next()) {
                    // 确认删除对话框
                    int confirm = JOptionPane.showConfirmDialog(
                        this, 
                        "确定要删除站点 " + station.getStationCode() + " 吗？",
                        "确认删除",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    
                    if (confirm != JOptionPane.YES_OPTION) {
                        return;
                    }
                    
                    sql = "delete from station where stationCode='" + station.getStationCode() + "'";
                    int n = stmt.executeUpdate(sql);
                    
                    if (n > 0) {
                        JOptionPane.showMessageDialog(this, "删除成功", "操作成功", JOptionPane.INFORMATION_MESSAGE);
                        JTstationCode.setText("");
                    } else {
                        JOptionPane.showMessageDialog(this, "删除失败", "操作失败", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "此编号不存在", "警告", JOptionPane.WARNING_MESSAGE);
                }
            } catch (SQLException e1) {
                if (e1.getMessage().contains("foreign key constraint")) {
                    JOptionPane.showMessageDialog(this, 
                        "该站点存在于线路中,无法删除!", 
                        "删除失败", 
                        JOptionPane.ERROR_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "数据库错误: " + e1.getMessage(), 
                        "错误", 
                        JOptionPane.ERROR_MESSAGE
                    );
                }
                e1.printStackTrace();
            } finally {
                // 关闭资源
                DBconnector.closeResource(con, stmt, rs);
            }
        } else if (e.getSource() == JB2) {
            JTstationCode.setText("");
        } else {
            this.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Delete_station();
        });
    }
}