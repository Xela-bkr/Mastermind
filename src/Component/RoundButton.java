package Component;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class RoundButton extends JButton {
	
	private String text = null;
	private int rayon = 20;
	private Color color = Color.RED;
	private int XAXIS = 0;
	private int YAXIS = 0;
	private Boolean changeCol = true;
	
	public RoundButton(String text, int rayon) {
		this.rayon = rayon;
		setPreferredSize(new Dimension(rayon*2, rayon*2));
		DefaultEffects(false);
		
	}
	
	public RoundButton(String text, int rayon, Color color) {
		this.text = text;
		this.rayon = rayon;
		this.color = color;
		setPreferredSize(new Dimension(rayon*2, rayon*2));
		DefaultEffects(false);
		
	}
	public RoundButton(int rayon, Color color) {
		this.rayon = rayon;
		this.color = color;
		setPreferredSize(new Dimension(rayon*2, rayon*2));
		DefaultEffects(false);
	
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		Ellipse2D.Double round = new Ellipse2D.Double(0, 0, rayon*2, rayon*2);
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		g2d.setClip(round);
		g2d.setColor(this.color);
		g2d.fill(round);
		g2d.setClip(null);
	}
	@Override
    public boolean contains(int x, int y) {
        // La zone cliquable est maintenant un cercle, donc on vérifie si (x, y) est à l'intérieur du cercle
        int dx = x - getWidth() / 2;
        int dy = y - getHeight() / 2;
        return dx * dx + dy * dy <= rayon * rayon;
    }
	
	public void DefaultEffects(Boolean b) {
		if(b == false) {
			setBackground(new Color(0, 0, 0, 0));
			setOpaque(false);
		    setContentAreaFilled(true);
		    setFocusPainted(true);
		    setBorderPainted(false);
		}
	}
	
	public Color getColor() {
		//setOpaque(true);
		
		return this.color;
		
		
	}
	
	public void changeColor(Color color) {
		if(changeCol == true) {
			this.color = color;
			repaint();
		}
	}
	
	public void changeColorEnable(Boolean b) {
		this.changeCol = b;
	}
	
	public void setAxis(int x, int y) {
		
		this.XAXIS = x;
		this.YAXIS = y;
	}
	
	public void setXAxis(int x) {
		this.XAXIS = x;
	}
	
	public void setYAxis(int y) {
		this.YAXIS = y;
	}
	
	public Integer getXAxis() {
		return XAXIS;
	}
	
	public Integer getYAxis() {
		return YAXIS;
	}
	
	public Integer getRay() {
		return this.rayon;
	}
}
