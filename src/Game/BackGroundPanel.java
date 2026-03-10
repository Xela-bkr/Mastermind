package Game;
import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BackGroundPanel extends JPanel {
	Timer timer;

    private Image backgroundImage;

    public BackGroundPanel(String imagePath) {
        try {
            backgroundImage = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
     
        timer = new Timer(100, new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
        		//System.out.println("repainted bg");
        		revalidate();
            	repaint();
        	}
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
    	
    	super.paintComponent(g);
    	if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    	
       
    }
    public void setNewBackground(String path) {
    	try {
    		backgroundImage = ImageIO.read(new File(path));
    	}
    	catch(IOException e) {
    		e.printStackTrace();
    	}
    	
    }
}
