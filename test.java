
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class test  extends JFrame{
    public void paint(Graphics g){
        Image img = new ImageIcon("sky.png").getImage();
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(img, 0,0, this);
        
    }
}
