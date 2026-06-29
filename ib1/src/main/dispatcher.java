package main;

import bus.Get_bus;
import line.Get_line;
import scheduling.Add_scheduling;
import scheduling.Get_schedulings;
import scheduling.Update_scheduling;
import station.Get_stations;
import users.Get_users;
import users.UpdataPassword;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class dispatcher extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    // 简洁配色方案
    private static final Color PRIMARY_COLOR = new Color(70, 130, 180); // 主色调
    private static final Color SECONDARY_COLOR = new Color(95, 158, 160); // 辅助色
    private static final Color BG_COLOR = new Color(245, 248, 251); // 背景色
    private static final Color CARD_COLOR = new Color(255, 255, 255); // 卡片背景
    private static final Color TEXT_COLOR = new Color(60, 60, 60); // 文字颜色
    private static final Color ACCENT_COLOR = new Color(100, 149, 237); // 强调色
    
    // 功能卡片数组
    private JButton[] functionButtons = new JButton[9];
    
    // 功能名称和描述
    private final String[] functionNames = {
        "员工信息", "车辆信息", "线路信息", 
        "站点信息", "排班查询", "排班添加", 
        "排班修改", "修改密码", "返回登录"
    };
    
    private final String[] functionDescriptions = {
        "查看和管理员工信息", "查询车辆详细信息", "管理公交线路信息",
        "查看和编辑站点信息", "查询现有排班计划", "添加新的排班计划",
        "修改现有排班信息", "修改账户登录密码", "返回系统登录界面"
    };

    public dispatcher() {
        // 标题
        this.setTitle("调度员工作平台");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 800);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        
        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        this.setContentPane(mainPanel);
        
        // 添加顶部标题栏
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // 添加功能面板
        mainPanel.add(createFunctionPanel(), BorderLayout.CENTER);
        
        // 添加底部状态栏
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        this.setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(255, 255, 255, 220)); // 半透明白色
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));
        
        // 系统标题
        JLabel titleLabel = new JLabel("公交调度管理系统");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 32));
        titleLabel.setForeground(PRIMARY_COLOR);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // 用户信息
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        userPanel.setOpaque(false);
        
        JLabel welcomeLabel = new JLabel("调度员，您好！");
        welcomeLabel.setFont(new Font("微软雅黑", Font.BOLD, 18));
        welcomeLabel.setForeground(new Color(100, 100, 100));
        userPanel.add(welcomeLabel);
        
        headerPanel.add(userPanel, BorderLayout.EAST);
        
        return headerPanel;
    }

    private JPanel createFunctionPanel() {
        JPanel functionPanel = new JPanel(new BorderLayout());
        functionPanel.setOpaque(false);
        functionPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 添加标题
        JLabel sectionTitle = new JLabel("调度管理功能");
        sectionTitle.setFont(new Font("微软雅黑", Font.BOLD, 28));
        sectionTitle.setForeground(TEXT_COLOR);
        sectionTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        functionPanel.add(sectionTitle, BorderLayout.NORTH);
        
        // 添加功能卡片
        JPanel cardPanel = new JPanel(new GridLayout(3, 3, 20, 20)); // 3行3列
        cardPanel.setOpaque(false);
        
        // 创建功能卡片
        for (int i = 0; i < functionNames.length; i++) {
            functionButtons[i] = createFunctionCard(
                functionNames[i], 
                functionDescriptions[i],
                getColorForFunction(i)
            );
            functionButtons[i].addActionListener(this);
            cardPanel.add(functionButtons[i]);
        }
        
        functionPanel.add(cardPanel, BorderLayout.CENTER);
        
        return functionPanel;
    }
    
    private Color getColorForFunction(int index) {
        // 为不同功能分配不同颜色
        if (index < 4) { // 查询类功能
            return new Color(100, 149, 237); // 蓝色
        } else if (index < 7) { // 排班管理
            return new Color(70, 200, 180); // 绿色
        } else { // 系统功能
            return new Color(255, 153, 153); // 红色
        }
    }
    
    private JButton createFunctionCard(String title, String description, Color color) {
        JButton button = new JButton();
        button.setLayout(new BorderLayout(5, 5));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(30, 15, 30, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // 主面板（垂直排列）
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        
        // 标题（居中显示）
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // 描述（居中显示）
        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        descLabel.setForeground(new Color(240, 240, 240));
        descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // 添加间距
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(titleLabel);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(descLabel);
        contentPanel.add(Box.createVerticalStrut(10));
        
        button.add(contentPanel, BorderLayout.CENTER);
        
        // 悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.brighter());
                button.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
                button.setBorder(BorderFactory.createEmptyBorder(30, 15, 30, 15));
            }
        });
        
        return button;
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(250, 250, 250));
        footerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(12, 30, 12, 30)
        ));
        
        // 左侧系统信息
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        infoPanel.setOpaque(false);
        
        JLabel statusLabel = new JLabel("系统状态: 运行中");
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(120, 120, 120));
        infoPanel.add(statusLabel);
        
        footerPanel.add(infoPanel, BorderLayout.WEST);
        
        // 右侧版权信息
        JLabel copyrightLabel = new JLabel("© 2025 IB智慧公交系统 | 调度管理平台");
        copyrightLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        copyrightLabel.setForeground(new Color(120, 120, 120));
        footerPanel.add(copyrightLabel, BorderLayout.EAST);
        
        return footerPanel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // 员工信息
        if (e.getSource() == functionButtons[0]) {
            new Get_users();
        }
        // 车辆信息
        else if (e.getSource() == functionButtons[1]) {
            new Get_bus();
        }
        // 线路信息
        else if (e.getSource() == functionButtons[2]) {
            new Get_line();
        }
        // 站点信息
        else if (e.getSource() == functionButtons[3]) {
            new Get_stations();
        }
        // 排班查询
        else if (e.getSource() == functionButtons[4]) {
            new Get_schedulings();
        }
        // 排班添加
        else if (e.getSource() == functionButtons[5]) {
            new Add_scheduling();
        }
        // 排班修改
        else if (e.getSource() == functionButtons[6]) {
            new Update_scheduling();
        }
        // 修改密码
        else if (e.getSource() == functionButtons[7]) {
            new UpdataPassword();
        }
        // 返回登录
        else if (e.getSource() == functionButtons[8]) {
            this.dispose();
            new Login();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // 设置系统UI风格
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            new dispatcher();
        });
    }
}