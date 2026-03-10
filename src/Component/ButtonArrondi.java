package Component;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import javax.swing.*;

public class ButtonArrondi extends JButton {
    private String text;
    private int radius;
    private Color col;
    private Icon icon;
    private String IconPos;

    // Constructeur avec texte, rayon et couleur
    public ButtonArrondi(String texte, int radius, Color color) {
        this.text = texte;
        this.radius = radius;
        this.col = color;
        setBorderPainted(false);
        setOpaque(false);
        this.IconPos = "Center"; // Position de l'icône par défaut
        setText(texte);
    }

    // Constructeur avec texte, rayon et icône
    public ButtonArrondi(String texte, int radius, Icon icon) {
        this.text = texte;
        this.radius = radius;
        this.icon = icon;
        setBorderPainted(false);
        setOpaque(false);
        this.IconPos = "Center"; // Position de l'icône par défaut
        setIcon(icon);  // Mettre l'icône initiale
        setText(texte);
    }

    // Constructeur avec rayon et icône
    public ButtonArrondi(int radius, Icon icon) {
        this.radius = radius;
        this.icon = icon;
        setBorderPainted(false);
        setOpaque(false);
        this.IconPos = "Center"; // Position de l'icône par défaut
        setIcon(icon);  // Mettre l'icône initiale
        //etText(text);
    }

    // Méthode pour dessiner le bouton
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g); // Appel au paintComponent parent

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(col); // Remplir le bouton avec la couleur
        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // Vérifier si l'icône est définie et redimensionner
        if (icon != null) {
            Image image = ((ImageIcon) icon).getImage();
            Image resizedImage = image.getScaledInstance(getWidth(), getHeight(), Image.SCALE_SMOOTH);
            icon = new ImageIcon(resizedImage);  // Redéfinir l'icône avec l'image redimensionnée

            setIcon(icon);  // Appliquer l'icône redimensionnée
        }
        setText(text);
    }

    // Définir la position de l'icône
    public void setPositionIcon(int pos) {
        switch (pos) {
            case 1:
                IconPos = "Left";
                break;
            case 2:
                IconPos = "Center";
                break;
            case 3:
                IconPos = "Right";
                break;
        }
    }
}
