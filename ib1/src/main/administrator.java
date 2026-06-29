package main;

import bus.Add_bus;
import bus.Delete_bus;
import bus.Get_bus;
import bus.Update_bus;
import line.Add_line;
import line.Delete_line;
import line.Get_line;
import line.Update_line;
import scheduling.*;
import station.Add_station;
import station.Delete_station;
import station.Get_stations;
import station.Update_station;
import users.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class administrator extends JFrame {
    private static final long serialVersionUID = 1L;
    
    // 浅色系配色方案
    private static final Color PRIMARY_COLOR = new Color(100, 149, 237); // 主色调 - 浅蓝色
    private static final Color SECONDARY_COLOR = new Color(220, 240, 255); // 辅助色 - 更浅的蓝色
    private static final Color BG_COLOR = new Color(250, 252, 255); // 背景色 - 接近白色
    private static final Color NAV_BG_COLOR = new Color(245, 248, 251); // 导航栏背景
    private static final Color CARD_COLOR = new Color(255, 255, 255); // 卡片背景 - 白色
    private static final Color TEXT_COLOR = new Color(80, 80, 80); // 文字颜色 - 深灰色
    
    // 功能按钮列表（使用集合代替数组，便于管理）
    private List<JButton> functionButtons = new ArrayList<>();
    
    // 功能名称
    private final String[] functionNames = {
        "增加员工", "删除员工", "修改员工", "查询员工",
        "增加排班", "删除排班", "修改排班", "查询排班",
        "增加站点", "删除站点", "修改站点", "查询站点",
        "增加线路", "删除线路", "修改线路", "查询线路",
        "增加车辆", "删除车辆", "修改车辆", "查询车辆",
        "修改密码", "返回登录"
    };
    
    // 导航按钮
    private List<JButton> navButtons = new ArrayList<>();
    private final String[] navTitles = {
        "员工管理", "排班管理", "站点管理", 
        "线路管理", "车辆管理", "系统设置"
    };
    
    // 当前选中的导航项
    private int currentNavIndex = 0;
    private JPanel mainContentPanel;
    private JPanel bodyPanel;

    public administrator() {
        // 标题
        this.setTitle("管理员工作平台");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 800);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        
        // 创建主面板
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.setContentPane(mainPanel);
        
        // 添加顶部标题栏
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // 添加主体内容区
        bodyPanel = new JPanel(new BorderLayout());
        bodyPanel.setBackground(BG_COLOR);
        
        // 添加左侧导航栏
        bodyPanel.add(createNavigationPanel(), BorderLayout.WEST);
        
        // 添加右侧内容区
        mainContentPanel = createContentPanel(0); // 默认显示员工管理
        bodyPanel.add(mainContentPanel, BorderLayout.CENTER);
        
        mainPanel.add(bodyPanel, BorderLayout.CENTER);
        
        // 添加底部状态栏
        mainPanel.add(createFooterPanel(), BorderLayout.SOUTH);
        
        this.setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(255, 255, 255)); 
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(15, 30, 15, 30)
        ));
        
        // 系统标题
        JLabel titleLabel = new JLabel("公交管理系统 - 管理员平台");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        // 用户信息
        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        userPanel.setOpaque(false);
        
        JLabel welcomeLabel = new JLabel("管理员，您好！");
        welcomeLabel.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        welcomeLabel.setForeground(new Color(100, 100, 100));
        userPanel.add(welcomeLabel);
        
        headerPanel.add(userPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private JPanel createNavigationPanel() {
        JPanel navPanel = new JPanel();
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBackground(NAV_BG_COLOR);
        navPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));
        navPanel.setPreferredSize(new Dimension(200, 0));
        
        // 添加导航标题
        JLabel navTitle = new JLabel("功能导航");
        navTitle.setFont(new Font("微软雅黑", Font.BOLD, 20));
        navTitle.setForeground(TEXT_COLOR);
        navTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        navTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        navPanel.add(navTitle);
        
        // 创建导航按钮
        for (int i = 0; i < navTitles.length; i++) {
            JButton button = createNavButton(navTitles[i], i);
            navButtons.add(button);
            navPanel.add(button);
            navPanel.add(Box.createVerticalStrut(10));
        }
        
        // 添加空白空间使按钮居中
        navPanel.add(Box.createVerticalGlue());
        
        return navPanel;
    }
    
    private JButton createNavButton(String title, int index) {
        JButton button = new JButton(title);
        button.setFont(new Font("微软雅黑", Font.PLAIN, 18));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(180, 50));
        button.setBackground(index == 0 ? PRIMARY_COLOR : NAV_BG_COLOR);
        button.setForeground(index == 0 ? Color.WHITE : TEXT_COLOR);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // 设置按钮样式
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        
        // 添加动作监听
        button.addActionListener(e -> {
            // 更新按钮状态
            for (int i = 0; i < navButtons.size(); i++) {
                navButtons.get(i).setBackground(i == index ? PRIMARY_COLOR : NAV_BG_COLOR);
                navButtons.get(i).setForeground(i == index ? Color.WHITE : TEXT_COLOR);
            }
            
            // 更新内容面板
            currentNavIndex = index;
            updateContentPanel();
        });
        
        return button;
    }
    
    private void updateContentPanel() {
        // 移除旧的内容面板
        bodyPanel.remove(mainContentPanel);
        
        // 创建新的内容面板
        mainContentPanel = createContentPanel(currentNavIndex);
        bodyPanel.add(mainContentPanel, BorderLayout.CENTER);
        
        // 刷新界面
        bodyPanel.revalidate();
        bodyPanel.repaint();
    }
    
    private JPanel createContentPanel(int categoryIndex) {
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BG_COLOR);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // 添加类别标题
        JLabel categoryLabel = new JLabel(navTitles[categoryIndex]);
        categoryLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        categoryLabel.setForeground(TEXT_COLOR);
        categoryLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        contentPanel.add(categoryLabel, BorderLayout.NORTH);
        
        // 添加功能卡片
        JPanel cardPanel = new JPanel(new GridLayout(0, 2, 20, 20)); // 2列，自动行数
        cardPanel.setOpaque(false);
        
        // 计算当前类别的起始索引和功能数量
        int startIndex = categoryIndex * 4;
        int count = (categoryIndex == 5) ? 2 : 4; // 系统设置只有2个功能
        
        // 创建功能按钮并添加到列表
        for (int i = startIndex; i < startIndex + count; i++) {
            JButton button = createFunctionCard(functionNames[i], PRIMARY_COLOR, i);
            cardPanel.add(button);
            functionButtons.add(button);
        }
        
        // 添加到滚动面板
        JScrollPane scrollPane = new JScrollPane(cardPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(BG_COLOR);
        scrollPane.setOpaque(false);
        
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        return contentPanel;
    }
    
    private JButton createFunctionCard(String title, Color color, final int index) {
        JButton button = new JButton(title);
        button.setFont(new Font("微软雅黑", Font.BOLD, 18));
        button.setBackground(CARD_COLOR);
        button.setForeground(TEXT_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(20, 15, 20, 15)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        
        // 添加动作监听器
        button.addActionListener(e -> handleFunctionAction(index));
        
        // 悬停效果
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(color, 2),
                    BorderFactory.createEmptyBorder(20, 15, 20, 15)
                ));
                button.setBackground(new Color(245, 249, 255));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                    BorderFactory.createEmptyBorder(20, 15, 20, 15)
                ));
                button.setBackground(CARD_COLOR);
            }
        });
        
        return button;
    }

    private void handleFunctionAction(int index) {
        switch (index) {
            // 员工管理
            case 0: new Add_users(); break;
            case 1: new Delete_users(); break;
            case 2: new Update_users(); break;
            case 3: new Get_users(); break;
                
            // 排班管理
            case 4: new Add_scheduling(); break;
            case 5: new Delete_scheduling(); break;
            case 6: new Update_scheduling(); break;
            case 7: new Get_schedulings(); break;
                
            // 站点管理
            case 8: new Add_station(); break;
            case 9: new Delete_station(); break;
            case 10: new Update_station(); break;
            case 11: new Get_stations(); break;
                
            // 线路管理
            case 12: new Add_line(); break;
            case 13: new Delete_line(); break;
            case 14: new Update_line(); break;
            case 15: new Get_line(); break;
                
            // 车辆管理
            case 16: new Add_bus(); break;
            case 17: new Delete_bus(); break;
            case 18: new Update_bus(); break;
            case 19: new Get_bus(); break;
                
            // 系统设置
            case 20: new UpdataPassword(); break;
            case 21: 
                this.dispose();
                new Login();
                break;
        }
    }

    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(new Color(250, 250, 250));
        footerPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));
        
        // 左侧系统信息
        JLabel statusLabel = new JLabel("系统状态: 运行中 | 用户: 管理员");
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(150, 150, 150));
        footerPanel.add(statusLabel, BorderLayout.WEST);
        
        // 右侧版权信息
        JLabel copyrightLabel = new JLabel("© 2025 IB智慧公交系统");
        copyrightLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        copyrightLabel.setForeground(new Color(150, 150, 150));
        footerPanel.add(copyrightLabel, BorderLayout.EAST);
        
        return footerPanel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // 设置系统UI风格
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            new administrator();
        });
    }
}