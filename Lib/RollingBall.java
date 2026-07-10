package Lib;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RollingBall extends JPanel implements ActionListener {
    private int x = 200;
    private int y = 100;
    private int radius = 40;
    private double angle = 0;
    private Timer timer;

    public RollingBall() {
        timer = new Timer(20, this); // อัปเดตเฟรมเรตทุก 20 มิลลิวินาที
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // เลื่อนจุดศูนย์กลางไปที่ตัวลูกบอล และสั่งหมุนตามมุม
        g2d.translate(x, y);
        g2d.rotate(angle);
        
        // วาดครึ่งบน
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillArc(-radius, -radius, radius * 2, radius * 2, 0, 180);
        
        // วาดเส้นขอบลูกบอล
        g2d.setColor(Color.BLACK);
        g2d.drawOval(-radius, -radius, radius * 2, radius * 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // กลิ้งไปทางซ้าย ค่า X ต้องลดลง
        x -= 3; 
        
        // เมื่อไปทางซ้าย มุมต้องหมุนทวนเข็มนาฬิกา (ค่าติดลบ)
        angle -= 3.0 / radius; 
        
        // เช็คเงื่อนไข: ถ้าบอลหลุดขอบจอซ้ายไปแล้ว ให้ไปโผล่ที่ขอบขวา
        if (x < -radius) {
            x = getWidth() + radius;
        }
        repaint(); // สั่งให้วาดหน้าจอใหม่
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Rolling Ball Animation");
        RollingBall ballPanel = new RollingBall();
        frame.add(ballPanel);
        frame.setSize(500, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}