package Lib;
import javax.swing.*;
import java.awt.*;

public class RollingBall extends JPanel {
    private int ballX = 200; 
    private int ballY = 200; 
    private int radius = 50; 

    public RollingBall() {
        setPreferredSize(new Dimension(500, 400));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
     
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

       
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillArc(ballX - radius, ballY - radius, radius * 2, radius * 2, 0, 180);
        

        g2d.setColor(Color.BLACK);
        g2d.drawArc(ballX - radius, ballY - radius, radius * 2, radius * 2, 180, 180);
        
       
        g2d.drawLine(ballX - radius, ballY, ballX + radius, ballY); 
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Create Ball - Static");
        RollingBall panel = new RollingBall();
        frame.add(panel);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
