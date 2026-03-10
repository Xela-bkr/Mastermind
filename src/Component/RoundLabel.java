package Component;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class RoundLabel extends JButton{
	
	private Color color;
	private int ray;
	
	public RoundLabel(int rayon, Color color) {
		this.color = color;
		this.ray = rayon;
		DefaultEffects(false);
		
	}
	
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		Graphics2D g2d = (Graphics2D) g;
		Ellipse2D.Double circle = new Ellipse2D.Double(0, 0, ray*2, ray*2);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		g2d.setClip(circle);
		g2d.setColor(this.color);
		g2d.fill(circle);
		g2d.setClip(null);
	}
	
	public void DefaultEffects(Boolean b) {
		if(b == false) {
			setBackground(new Color(0,0,0,0));
			setOpaque(false);
			setContentAreaFilled(false);
			setFocusPainted(false);
			setBorderPainted(false);
		}
	}
	public void setColor(Color couleur) {
		this.color = couleur;
	}
	

}
