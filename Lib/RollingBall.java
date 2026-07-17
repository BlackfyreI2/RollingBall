package Lib;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener
import java.awt.geom.AffineTransform;

public class RollingBall extends JPanel implements ActionListener {
    private double ballX = 250;
    private double ballY = 200; 
    private int radius = 50;
    private double angle = 0; 
    private Timer timer;
import javax.swing.*;
import java.awt.*;

public class RollingBall extends JPanel {
    private int ballX = 200; 
    private int ballY = 200; 
    private int radius = 50; 

    public RollingBall() {
        setPreferredSize(new Dimension(500, 400));
        setBackground(Color.WHITE);
    
        timer = new Timer(16, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        AffineTransform oldTransform = g2d.getTransform();
        
      
        g2d.translate(ballX, ballY);
        g2d.rotate(angle);

       
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillArc(-radius, -radius, radius * 2, radius * 2, 0, 180);
        
        g2d.setColor(Color.BLACK);
        g2d.drawArc(-radius, -radius, radius * 2, radius * 2, 180, 180);
        g2d.drawLine(-radius, 0, radius, 0);

        
        g2d.setTransform(oldTransform);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double speed = 2.0; 
        ballX -= speed; 
        
       
        angle -= speed / radius;

        
        if (ballX < -radius) {
            ballX = getWidth() + radius;
        }

        repaint(); 
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Rolling Ball - Animation");
     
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
