import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class create_c4_icon {
    public static void main(String[] args) throws Exception {
        // Create a Connect Four icon - 4 circles in a row
        BufferedImage img = new BufferedImage(100, 60, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        
        // Enable anti-aliasing
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw a grid-like background
        g.setColor(new Color(50, 100, 200, 180));
        g.fillRoundRect(5, 5, 90, 50, 10, 10);
        
        // Draw 4 connected circles (2 red, 2 yellow)
        int startX = 15;
        int y = 30;
        int diameter = 16;
        int spacing = 20;
        
        // Red circles
        g.setColor(new Color(220, 50, 50));
        g.fillOval(startX, y - diameter/2, diameter, diameter);
        g.fillOval(startX + spacing * 2, y - diameter/2, diameter, diameter);
        
        // Yellow circles
        g.setColor(new Color(255, 220, 50));
        g.fillOval(startX + spacing, y - diameter/2, diameter, diameter);
        g.fillOval(startX + spacing * 3, y - diameter/2, diameter, diameter);
        
        // Add subtle border to circles
        g.setColor(new Color(0, 0, 0, 100));
        g.setStroke(new BasicStroke(1.5f));
        for (int i = 0; i < 4; i++) {
            g.drawOval(startX + spacing * i, y - diameter/2, diameter, diameter);
        }
        
        g.dispose();
        
        ImageIO.write(img, "png", new File("Frontend/resources/connect4_icon.png"));
        System.out.println("Connect Four icon created!");
    }
}
