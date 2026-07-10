package Lib;
import javax.swing.*;
import java.awt.*;

public class RollingBall extends JPanel {
    // กำหนดตำแหน่งให้อยู่ตรงกลางหน้าจอ
    private int x = 200; 
    private int y = 100;
    private int radius = 40;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // ทำให้เส้นขอบลูกบอลดูเรียบเนียนขึ้น
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // ย้ายจุดอ้างอิงไปที่กึ่งกลางของลูกบอล
        g2d.translate(x, y);
        
        // วาดครึ่งบนเป็นสีเทาเข้ม/ดำ (มุม 0 ถึง 180 องศา)
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillArc(-radius, -radius, radius * 2, radius * 2, 0, 180);
        
        // วาดเส้นขอบวงกลมสีดำรอบนอก
        g2d.setColor(Color.BLACK);
        g2d.drawOval(-radius, -radius, radius * 2, radius * 2);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Rolling Ball");
        RollingBall ballPanel = new RollingBall();
        frame.add(ballPanel);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null); // ให้อยู่กลางจอ
        frame.setVisible(true);
    }
}