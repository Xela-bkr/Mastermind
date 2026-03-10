package Game;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import Component.RoundButton;
import Component.RoundLabel;

public class GeneralGameUI {
	
	public String mode; // Mode = easy / middle / hard
	public BackGroundPanel EasyGamePanel = new BackGroundPanel("EasyGameBackground0.png");// Panel principal 
	public JPanel section1Panel = new JPanel();
	public JPanel section2Panel = new JPanel();
	public JPanel section3Panel = new JPanel();
	public GridBagLayout section1Layout = new GridBagLayout();
	public BoxLayout section2Layout = new BoxLayout(section2Panel, BoxLayout.Y_AXIS);
	public GridBagLayout section3Layout = new GridBagLayout();
	public GridLayout EasyGameLayout = new GridLayout(); // layout = gridbaglayout
	public RoundButton[][] boutons; // Déclaration de la matrice de boutons
	public RoundButton[][] pastilles;
	public Boolean win = false; // Victoire définie commee fausse par défaut
	public int vie; // Déclaration du nombre de vies ---> En fonction du niveau
	public GridBagConstraints gbc = new GridBagConstraints(); // gbc principal pour gérer les composants dans le grigbaglayout
	public GridBagConstraints gbc3 = new GridBagConstraints();
	public Color[] codeCouleur;
	public int goodAnswer = 0;// Nombre de bonne réponses initialisé à chaque tour
	public int badAnswer = 0;// Nombre de mauvaises réponses initialisé à chaque tour
	public JButton valider; // bouton valider permettant de valider la combinaison de couleur sélectionnée.
	public int Y_Anchor; // Axe Y --> position à partir de laquelle tous les composants du jeu sont placés. Variable en fonction de niveaux cf. setMode.
	public JPanel winSectionPanel = new JPanel();
	public JPanel LooseSectionPanel = new JPanel();
	public ArrayList<String> data = new ArrayList<String>();
	public String Identifiant;
	private Color violet = new Color(91, 37, 213);
	private Color orouge = new Color(230, 78, 30);
	
 	public GeneralGameUI(String level) {
		mode = level.toUpperCase(); 
		if(mode.equals("HIDDEN")) {
			EasyGamePanel.setNewBackground("violet0.png");
		}
		setMatrice();
		
		EasyGamePanel.setLayout(EasyGameLayout);
		EasyGamePanel.setBackground(new Color(0, 0, 0, 0));
		EasyGamePanel.setOpaque(false);
		
		section1Panel.setLayout(section1Layout);
		section1Panel.setBackground(new Color(0, 0, 0, 0));
		section1Panel.setOpaque(false);
		
		section2Panel.setLayout(section2Layout);
		section2Panel.setBackground(new Color(0, 0, 0, 0));
		section2Panel.setOpaque(false);
		
		section3Panel.setLayout(section3Layout);
		section3Panel.setBackground(new Color(0, 0, 0, 0));
		section3Panel.setOpaque(false);
		
		EasyGamePanel.add(section1Panel);
		EasyGamePanel.add(section2Panel);
		EasyGamePanel.add(section3Panel);
		
		InitUI(); // Initialisation de l'interface de base 
		
	}
	
	public void InitUI() {
		genererCodeCouleur();
		/////////////////////////////////////// Paramétrage de la Section1 ////////////////////////////////////////:
        
		for(int i = 0; i<Y_Anchor; i++) {
			for(int j = 0; j<codeCouleur.length; j++) {
				final int row = i;
		        final int col = j;
				boutons[i][j] = new RoundButton(20, Color.white);
				if(mode.equals("EASY")) {
					boutons[i][j].addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) {
							Color color = boutons[row][col].getColor();
							if(color.equals(Color.red)) {
								boutons[row][col].changeColor(Color.YELLOW);
							}
							if(color.equals(Color.yellow)) {
								boutons[row][col].changeColor(Color.blue);
							}
							if(color.equals(Color.blue)) {
								boutons[row][col].changeColor(Color.green);
							}
							if(color.equals(Color.green)) {
								boutons[row][col].changeColor(Color.red);
							}
							if(color.equals(Color.white)) {
								boutons[row][col].changeColor(Color.red);
								
							}
						}});
				}
				if(mode.equals("HARD") || mode.equals("MIDDLE")) {
					boutons[i][j].addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) {
							Color color = boutons[row][col].getColor();
							if(color.equals(Color.red)) {
								boutons[row][col].changeColor(Color.green);
							}
							if(color.equals(Color.yellow)) {
								boutons[row][col].changeColor(Color.blue);
							}
							if(color.equals(Color.blue)) {
								boutons[row][col].changeColor(Color.magenta);
							}
							if(color.equals(Color.green)) {
								boutons[row][col].changeColor(Color.cyan);
							}
							if(color.equals(Color.white)) {
								boutons[row][col].changeColor(Color.magenta);
							}
							if(color.equals(Color.magenta)) {
								boutons[row][col].changeColor(Color.red);
							}
							if(color.equals(Color.cyan)) {
								boutons[row][col].changeColor(Color.yellow);
							}
						}});
				}
				if(mode.equals("HIDDEN")) {
					boutons[i][j].addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent e) {
							Color color = boutons[row][col].getColor();
							if(color.equals(Color.red)) {
								boutons[row][col].changeColor(orouge);
							}
							if(color.equals(Color.yellow)) {
								boutons[row][col].changeColor(Color.green);
							}
							if(color.equals(Color.blue)) {
								boutons[row][col].changeColor(Color.yellow);
							}
							if(color.equals(Color.green)) {
								boutons[row][col].changeColor(violet);
							}
							if(color.equals(Color.white)) {
								boutons[row][col].changeColor(orouge);
							}
							if(color.equals(Color.magenta)) {
								boutons[row][col].changeColor(Color.cyan);
							}
							if(color.equals(Color.cyan)) {
								boutons[row][col].changeColor(Color.red);
							}
							if(color.equals(orouge)) {
								boutons[row][col].changeColor(Color.blue);
							}
							if(color.equals(violet)) {
								boutons[row][col].changeColor(Color.magenta);
							}
						}});
				}
					
				//placement de la matrice de boutons
				gbc.gridy = row;
				gbc.gridx = col;
				gbc.anchor = GridBagConstraints.CENTER;
				gbc.insets = new Insets(5, 5, 5, 5);
				section1Panel.add(boutons[i][j], gbc);
				
			}// boucle j
		}//boucle i
		
		JButton VLine0 = new JButton();
		VLine0.setBackground(Color.white);
		VLine0.setBorder(BorderFactory.createLineBorder(Color.RED));
		VLine0.setPreferredSize(new Dimension(300, 3));
		
		String exp = "<html>Cliquer sur les boutons pour changer leurs couleurs<br>"
				+ "Pour confirmer votre saisie, cliquer sur le bouton \"Valider\"<br>"
				+ "Des pastilles de couleur blanches à droite vont apparaitre<br>"
				+ "A vous de jouer !<br> ";
		JLabel explanation = new JLabel(exp);
		explanation.setFont(new Font("Algerian", Font.PLAIN, 8));
		explanation.setHorizontalAlignment(SwingConstants.CENTER);
		explanation.setVerticalAlignment(SwingConstants.CENTER);
		explanation.setForeground(Color.white);
		
		gbc.gridx = 0;
		gbc.gridwidth = 2;
		gbc.gridy = Y_Anchor + 2;
		gbc.fill = GridBagConstraints.NONE;
		
		///////////////////////////////:Paramétrage de la section2//////////////////////////////////////////////////
		
		ImageIcon imgMo = new ImageIcon("moy1.png");
		Image imgM = imgMo.getImage().getScaledInstance(200, 80, Image.SCALE_SMOOTH);
		ImageIcon iconM = new ImageIcon(imgM);
		
		valider = new JButton("VALIDER");
		valider.setIcon(iconM);
		valider.setOpaque(false);
		valider.setContentAreaFilled(false);
		valider.setFocusPainted(true);
		valider.setBorderPainted(false);
        valider.setFont(new Font("Algerian", Font.BOLD, 25));
        valider.setPreferredSize(new Dimension(200, 80));
        valider.setForeground(Color.WHITE);
        valider.setHorizontalTextPosition(SwingConstants.CENTER);
        valider.setVerticalTextPosition(SwingConstants.CENTER);
        valider.addActionListener(e -> Valider());
        valider.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        ImageIcon imgRe = new ImageIcon("hard1.png");
		Image imgR = imgRe.getImage().getScaledInstance(200, 80, Image.SCALE_SMOOTH);
		ImageIcon iconR = new ImageIcon(imgR);
		
        JButton Recommencer = new JButton("Recommencer");
        Recommencer.setIcon(iconR);
        Recommencer.setFont(new Font("Algerian", Font.BOLD, 24));
        Recommencer.setBackground(new Color(100, 112, 154));
        Recommencer.setPreferredSize(new Dimension(200, 80));
        Recommencer.setForeground(Color.WHITE);
        Recommencer.setOpaque(false);
        Recommencer.setBorderPainted(false);
        Recommencer.setFocusPainted(false);
        Recommencer.setHorizontalTextPosition(SwingConstants.CENTER);
        Recommencer.setVerticalTextPosition(SwingConstants.CENTER);
        Recommencer.addActionListener(e -> reset());
        Recommencer.setAlignmentX(Component.CENTER_ALIGNMENT);
		// Affichage du bouton Valider en fonction de l'essai. (=vie)
		  
        String expVtxt = "<html>Faites un code couleur en cliquant sur les boutons d'une même ligne<br>"
        		+ "Cliquer sur le bouton \"Valider\" pour confirmer votre code couleur<br>"
        		+ "Observez les indices sur la droite de l'écran.\n\n<br>"
        		+ "Cliquer sur \"Recommencer\" pour redémarrer la partie</html>";
        
		JLabel explanationV = new JLabel(expVtxt);
		explanationV.setFont(new Font("Algerian", Font.PLAIN, 20));
		explanationV.setHorizontalAlignment(SwingConstants.CENTER);
		explanationV.setVerticalAlignment(SwingConstants.CENTER);
		explanationV.setForeground(Color.white);
		explanationV.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JPanel subPanel = new JPanel();
		subPanel.setLayout(new BoxLayout(subPanel, BoxLayout.X_AXIS));
		subPanel.add(valider);
		subPanel.add(Box.createHorizontalStrut(1));
		subPanel.add(Recommencer);
		subPanel.setOpaque(false);
		subPanel.setBackground(new Color(0, 0, 0, 0));
		
		section2Panel.add(Box.createHorizontalStrut(50));
		section2Panel.add(explanationV);
		section2Panel.add(subPanel);
		section2Panel.add(Box.createHorizontalStrut(100));
		
		section2Panel.add(Box.createHorizontalStrut(80));
		
		///////////////////////////////////: Paramétrage de la section3 //////////////////////////////////////////////////////////////
		
		for(int i = 0; i<Y_Anchor; i++) {
			for(int j = 0; j<codeCouleur.length; j++) {
				RoundButton rl = new RoundButton(20, Color.black);
				pastilles[i][j] = rl;
				
				gbc3.gridy = i;
				gbc3.gridx = j;
				gbc3.anchor = GridBagConstraints.CENTER;
				gbc3.gridwidth = 1;
				gbc3.gridheight = 1;
				gbc3.anchor = GridBagConstraints.CENTER;
				gbc3.insets = new Insets(5, 5, 5, 5);
				section3Panel.add(rl, gbc3);
			}
		}
		
		String txt3 = "<html>Une pastille verte indique qu'une couleur est bien placée<br>"
				+ "Une pastille rouge indique qu'une couleur est mal placée<br>"
				+ "Attention : les ronds de couleurs n'indiquent pas l'ordre des bonnes couleurs</html>";
		JLabel exp3 = new JLabel(txt3);
		exp3.setFont(new Font("Algerian", Font.PLAIN, 8));
		exp3.setHorizontalAlignment(SwingConstants.CENTER);
		exp3.setVerticalAlignment(SwingConstants.CENTER);
		exp3.setForeground(Color.white);
		
		gbc.gridx = 0;
		gbc.gridy = Y_Anchor + 1;
		gbc.fill = GridBagConstraints.HORIZONTAL;
		
		gbc.gridx = 0;
		gbc.gridy = Y_Anchor + 2;
		gbc.fill = GridBagConstraints.NONE;
		
	}// fonction
	
	public void Valider() {
		if(vie >= 1) {
			Color col;
			for(int i = 0; i<codeCouleur.length; i++) {
				col = boutons[Y_Anchor - vie][i].getColor();
				if(col.equals(codeCouleur[i])){
					goodAnswer += 1;
				}
			}
			badAnswer = codeCouleur.length-goodAnswer;
			if(goodAnswer == codeCouleur.length) {
				win = true;
				winUI();
			}
			if(goodAnswer == codeCouleur.length && vie == 1) {
				winUI();
			}
			if(vie == 1 && goodAnswer != codeCouleur.length) {
				for(int i = 0; i<goodAnswer; i++) {
						
					pastilles[Y_Anchor - vie][i].changeColor(Color.green);
				}
				for(int i = goodAnswer; i < goodAnswer + badAnswer; i++) {
					pastilles[Y_Anchor - vie][i].changeColor(Color.red);
				}
				LooseUI();
			}
			for(int i = 0; i<goodAnswer; i++) {
					
				pastilles[Y_Anchor - vie][i].changeColor(Color.green);
			}
			for(int i = goodAnswer; i < goodAnswer + badAnswer; i++) {
				pastilles[Y_Anchor - vie][i].changeColor(Color.red);
			}
		}
		vie--;   
	    goodAnswer = 0;
		badAnswer = 0;
	}
	
	public void genererCodeCouleur() {
		if(mode.equals("EASY")) {
			int[] c = new int[4];
			int index = 0;
			Random r = new Random();
			while(contains(0, c) == true) {
				int n = r.nextInt(4) + 1;
				if (!contains(n, c)) {
		            c[index] = n;
		            index ++;// Ajouter le nombre unique à la liste
		        }
			}
			System.out.println("Code numérique : "+ Arrays.toString(c));
			for(int i = 0; i<4; i++) {
				switch(c[i]) {
				case 1 : 
					codeCouleur[i] = Color.blue;
					break;
				case 2 :
					codeCouleur[i] = Color.green;
					break;
				case 3 :
					codeCouleur[i] = Color.red;
					break;
				case 4 : 
					codeCouleur[i] = Color.yellow;
					break;
				}
			}
		}
		if(mode.equals("MIDDLE")) {
			int[] c = new int[6];
			Arrays.fill(c, 0);
			int index = 0;
			Random r = new Random();
			while(contains(0, c) == true) {
				int n = r.nextInt(6) + 1;
				if (!contains(n, c)) {
		            c[index] = n;
		            index ++;// Ajouter le nombre unique à la liste
		        }
			}
			System.out.println("Code numérique : "+ Arrays.toString(c));
			for(int i = 0; i<6; i++) {
				switch(c[i]) {
				case 1 : 
					codeCouleur[i] = Color.blue;
					break;
				case 2 :
					codeCouleur[i] = Color.green;
					break;
				case 3 :
					codeCouleur[i] = Color.red;
					break;
				case 4 : 
					codeCouleur[i] = Color.yellow;
					break;
				case 5:
					codeCouleur[i] = Color.cyan;
					break;
				case 6:
					codeCouleur[i] = Color.magenta;
					break;
				}
			}
		}
		if(mode.equals("HARD")) {
			int[] numbers = new int[6];
			int[] c = new int[6];
			Arrays.fill(c, 0);
			int index = 0;
			Random r = new Random();
			while(contains(0, c) == true) {
				int n = r.nextInt(6) + 1;
		        c[index] = n;
		        index ++;
		        
			}
			System.out.println("Code numérique : "+ Arrays.toString(c));
			for(int i = 0; i<6; i++) {
				switch(c[i]) {
				case 1 : 
					codeCouleur[i] = Color.blue;
					break;
				case 2 :
					codeCouleur[i] = Color.green;
					break;
				case 3 :
					codeCouleur[i] = Color.red;
					break;
				case 4 : 
					codeCouleur[i] = Color.yellow;
					break;
				case 5:
					codeCouleur[i] = Color.cyan;
					break;
				case 6:
					codeCouleur[i] = Color.magenta;
					break;
				}
			}
			
		}
		if(mode.equals("HIDDEN")) {
			int[] numbers = new int[8];
			int[] c = new int[8];
			//Arrays.fill(c, 0);
			int index = 0;
			Random r = new Random();
			while(contains(0, c) == true) {
				int n = r.nextInt(8) + 1;
		        c[index] = n;
		        index ++;
		        
			}
			System.out.println("Code numérique : "+ Arrays.toString(c));
			for(int i = 0; i<8; i++) {
				switch(c[i]) {
				case 1 : 
					codeCouleur[i] = Color.blue;
					break;
				case 2 :
					codeCouleur[i] = Color.green;
					break;
				case 3 :
					codeCouleur[i] = Color.red;
					break;
				case 4 : 
					codeCouleur[i] = Color.yellow;
					break;
				case 5:
					codeCouleur[i] = Color.cyan;
					break;
				case 6:
					codeCouleur[i] = Color.magenta;
					break;
				case 7:
					codeCouleur[i] = violet;
					break;
				case 8:
					codeCouleur[i] = orouge;
					break;
				}
			}
		}
		
	}
	public void setMatrice() {
		if(this.mode.equals("EASY")) {
			boutons = new RoundButton[12][4];
			pastilles = new RoundButton[12][4];
			Y_Anchor = 12;
			vie = 12;
			codeCouleur = new Color[4];
		} else if(this.mode.equals("MIDDLE")) {
			boutons = new RoundButton[10][6];
			pastilles = new RoundButton[10][6];
			Y_Anchor = 10;
			vie = 10;
			codeCouleur = new Color[6];
		} else if(this.mode.equals("HARD")) {
			boutons = new RoundButton[8][6];
			pastilles = new RoundButton[8][6];
			Y_Anchor = 8;
			vie = 8;
			codeCouleur = new Color[6];
		} else if(this.mode.equals("HIDDEN")) {
			boutons = new RoundButton[8][8];
			pastilles = new RoundButton[8][8];
			Y_Anchor = 8;
			vie = 8;
			codeCouleur = new Color[8];
		}
	}
	public Boolean contains(int n, int[] tab) {
		for(int i = 0; i<tab.length; i++) {
			if(n == tab[i]) {
				return true;
			}
			
		}
		return false;
	}
	public void LooseUI() {
		
		File file = new File("DefaultFile.txt");
		if(file.exists()) {
			try {
				FileReader reader = new FileReader(file);
				BufferedReader breader = new BufferedReader(reader);
				Identifiant = breader.readLine();
				reader.close();
				breader.close();
				
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			
		}
		File file1 = new File(Identifiant+".txt");
		if(file1.exists()) {
			try {
				FileWriter writer = new FileWriter(file1, true);
				BufferedWriter bw = new BufferedWriter(writer);
				
				bw.write("Loose");
				bw.newLine();
				bw.write("0");
				bw.newLine();
				bw.write(mode);
				bw.newLine();
				
				bw.close();
				writer.close();
			}
			catch(IOException e) {
				e.printStackTrace();
			}
		}
		
		EasyGamePanel.remove(section1Panel);
		EasyGamePanel.remove(section2Panel);
		EasyGamePanel.remove(section3Panel);
		
		LooseSectionPanel.setBackground(new Color(0, 0, 0, 0));
		BackGroundPanel LooseMainPanel1 = new BackGroundPanel("loose2.png");
		BoxLayout LooseMainLayout = new BoxLayout(LooseSectionPanel, BoxLayout.Y_AXIS);
		LooseSectionPanel.setLayout(LooseMainLayout);
		LooseSectionPanel.setOpaque(false);
		LooseSectionPanel.setBackground(new Color(0, 0, 0, 0));
		
		JPanel subPanelColorCode = new JPanel();
		subPanelColorCode.setBackground(new Color(0, 0, 0, 0));
		BoxLayout subPanelColorLayout = new BoxLayout(subPanelColorCode, BoxLayout.X_AXIS);
		subPanelColorCode.setLayout(subPanelColorLayout);
		
		
		JLabel Loosetext = new JLabel("VOUS AVEZ PERDU");
		Loosetext.setFont(new Font("Algerian", Font.BOLD, 25));
		Loosetext.setHorizontalAlignment(SwingConstants.CENTER);
		Loosetext.setVerticalAlignment(SwingConstants.CENTER);
		Loosetext.setForeground(Color.white);
		Loosetext.setAlignmentX(Component.CENTER_ALIGNMENT);
			
		JLabel codeCouleurLabel = new JLabel("Le code couleur était : ");
		codeCouleurLabel.setFont(new Font("Algerian", Font.BOLD, 25));
		codeCouleurLabel.setHorizontalAlignment(SwingConstants.CENTER);
		codeCouleurLabel.setVerticalAlignment(SwingConstants.CENTER);
		codeCouleurLabel.setForeground(Color.white);
		codeCouleurLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
			
		JButton back = new JButton("<< Menu");
		back.setFont(new Font("Algerian", Font.PLAIN, 15));
		back.setPreferredSize(new Dimension(150, 50));
		back.setBackground(new Color(80, 100, 160));
		back.setHorizontalTextPosition(SwingConstants.CENTER);
		back.setVerticalTextPosition(SwingConstants.CENTER);
		
			
		JButton tryAgain = new JButton("Recommencer");
		tryAgain.setFont(new Font("Algerian", Font.PLAIN, 15));
		tryAgain.setPreferredSize(new Dimension(150, 50));
		tryAgain.setBackground(new Color(80, 100, 160));
		tryAgain.setHorizontalTextPosition(SwingConstants.CENTER);
		tryAgain.setVerticalTextPosition(SwingConstants.CENTER);
		tryAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
		tryAgain.addActionListener(e -> reset());
		tryAgain.setForeground(Color.white);
		
		for(int i = 0; i<codeCouleur.length; i++) {
			RoundLabel rb = new RoundLabel(20, codeCouleur[i]);
			rb.setColor(codeCouleur[i]);
			subPanelColorCode.add(rb);
			subPanelColorCode.add(Box.createRigidArea(new Dimension(10, 20)));
		}
		subPanelColorCode.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		LooseSectionPanel.add(Box.createRigidArea(new Dimension(300, 90)));
		LooseSectionPanel.add(Loosetext);
		LooseSectionPanel.add(Box.createRigidArea(new Dimension(300, 60)));
		LooseSectionPanel.add(codeCouleurLabel);
		LooseSectionPanel.add(Box.createRigidArea(new Dimension(300, 60)));
		LooseSectionPanel.add(subPanelColorCode);
		LooseSectionPanel.add(Box.createRigidArea(new Dimension(300, 40)));
		LooseSectionPanel.add(tryAgain);
		LooseSectionPanel.add(Box.createRigidArea(new Dimension(300, 10)));
		LooseSectionPanel.add(Box.createRigidArea(new Dimension(300, 30)));
		LooseSectionPanel.setBackground(new Color(0, 0, 0, 0));
		LooseSectionPanel.setOpaque(false);
		LooseMainPanel1.add(LooseSectionPanel);
		
		EasyGamePanel.add(LooseMainPanel1);
		EasyGamePanel.revalidate();
		EasyGamePanel.repaint();
		win = false;
		
	}
	
	public void winUI() {
		
		File file = new File("DefaultFile.txt");
		if(file.exists()) {
			try {
				FileReader reader = new FileReader(file);
				BufferedReader breader = new BufferedReader(reader);
				Identifiant = breader.readLine();
				reader.close();
				breader.close();
				
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
			
		}
		File file1 = new File(Identifiant+".txt");
		if(file1.exists()) {
			try {
				FileWriter writer = new FileWriter(file1, true);
				BufferedWriter bw = new BufferedWriter(writer);
				
				bw.write("Win");
				bw.newLine();
				bw.write((String.valueOf(vie)));
				bw.newLine();
				bw.write(mode);
				bw.newLine();
				
				bw.close();
				writer.close();
			}
			catch(IOException e) {
				e.printStackTrace();
			}
		}
        
		EasyGamePanel.remove(section1Panel);
		EasyGamePanel.remove(section2Panel);
		EasyGamePanel.remove(section3Panel);
		
		
		
		winSectionPanel.setBackground(new Color(0, 0, 0, 0));
		BoxLayout winMainLayout = new BoxLayout(winSectionPanel, BoxLayout.Y_AXIS);
		winSectionPanel.setLayout(winMainLayout);
		winSectionPanel.setOpaque(false);
		winSectionPanel.setBackground(new Color(0, 0, 0, 0));
		
		BackGroundPanel WinMainPanel1 = new BackGroundPanel("loose2.png");
		BoxLayout WinMainLayout = new BoxLayout(LooseSectionPanel, BoxLayout.Y_AXIS);
		
		JPanel subPanelColorCode = new JPanel();
		subPanelColorCode.setBackground(new Color(0, 0, 0, 0));
		BoxLayout subPanelColorLayout = new BoxLayout(subPanelColorCode, BoxLayout.X_AXIS);
		subPanelColorCode.setLayout(subPanelColorLayout);
		
		
		JLabel wintext = new JLabel("VOUS AVEZ GAGNE");
		wintext.setFont(new Font("Algerian", Font.BOLD, 25));
		wintext.setHorizontalAlignment(SwingConstants.CENTER);
		wintext.setVerticalAlignment(SwingConstants.CENTER);
		wintext.setForeground(Color.white);
		wintext.setAlignmentX(Component.CENTER_ALIGNMENT);
			
		JLabel codeCouleurLabel = new JLabel("Le code couleur est : ");
		codeCouleurLabel.setFont(new Font("Algerian", Font.BOLD, 25));
		codeCouleurLabel.setHorizontalAlignment(SwingConstants.CENTER);
		codeCouleurLabel.setVerticalAlignment(SwingConstants.CENTER);
		codeCouleurLabel.setForeground(Color.white);
		codeCouleurLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
			
		JButton back = new JButton("<< Menu");
		back.setFont(new Font("Algerian", Font.PLAIN, 15));
		back.setPreferredSize(new Dimension(150, 50));
		back.setBackground(new Color(80, 100, 160));
		back.setHorizontalTextPosition(SwingConstants.CENTER);
		back.setVerticalTextPosition(SwingConstants.CENTER);
		
			
		JButton tryAgain = new JButton("Recommencer");
		tryAgain.setFont(new Font("Algerian", Font.PLAIN, 20));
		tryAgain.setPreferredSize(new Dimension(150, 50));
		tryAgain.setBackground(new Color(80, 100, 160));
		tryAgain.setHorizontalTextPosition(SwingConstants.CENTER);
		tryAgain.setVerticalTextPosition(SwingConstants.CENTER);
		tryAgain.setAlignmentX(Component.CENTER_ALIGNMENT);
		tryAgain.addActionListener(e -> reset());
		tryAgain.setForeground(Color.white);
		
		for(int i = 0; i<codeCouleur.length; i++) {
			RoundLabel rb = new RoundLabel(20, codeCouleur[i]);
			subPanelColorCode.add(rb);
			subPanelColorCode.add(Box.createRigidArea(new Dimension(10, 20)));
		}
		subPanelColorCode.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		winSectionPanel.add(Box.createRigidArea(new Dimension(300, 90)));
		winSectionPanel.add(wintext);
		winSectionPanel.add(Box.createRigidArea(new Dimension(300, 60)));
		winSectionPanel.add(codeCouleurLabel);
		winSectionPanel.add(Box.createRigidArea(new Dimension(300, 60)));
		winSectionPanel.add(subPanelColorCode);
		winSectionPanel.add(Box.createRigidArea(new Dimension(300, 40)));
		winSectionPanel.add(tryAgain);
		winSectionPanel.add(Box.createRigidArea(new Dimension(300, 10)));
		
		winSectionPanel.add(Box.createRigidArea(new Dimension(300, 30)));
		winSectionPanel.setBackground(new Color(0, 0, 0, 0));
		winSectionPanel.setOpaque(false);
		
		WinMainPanel1.add(winSectionPanel);
		
		EasyGamePanel.add(WinMainPanel1);
		EasyGamePanel.revalidate();
		EasyGamePanel.repaint();
		win = true;
	}
	
	public BackGroundPanel getPanel() {
		return EasyGamePanel;
	}
	
	public void reset() {
		LooseSectionPanel.removeAll();
		LooseSectionPanel.revalidate();
		LooseSectionPanel.repaint();
		
		winSectionPanel.removeAll();
		winSectionPanel.revalidate();
		winSectionPanel.repaint();
		
		EasyGamePanel.removeAll();
		EasyGamePanel.add(section1Panel);
		EasyGamePanel.add(section2Panel);
		EasyGamePanel.add(section3Panel);
		EasyGamePanel.revalidate();
		EasyGamePanel.repaint();
		if(mode.equals("EASY")) {
			vie = 12;
			for(int i = 0; i<12 ; i++) {
				for(int j = 0; j<4; j++) {
					if(boutons[i][j] != null) {
						boutons[i][j].changeColor(Color.white);
					}
					if(pastilles[i][j] != null) {
						pastilles[i][j].changeColor(Color.black);
					}
				}
			}
		}
		else if(mode.equals("MIDDLE")){
			vie = 10;
			for(int i = 0; i<10 ; i++) {
				for(int j = 0; j<6; j++) {
					if(boutons[i][j] != null) {
						boutons[i][j].changeColor(Color.white);
					}
					if(pastilles[i][j] != null) {
						pastilles[i][j].changeColor(Color.black);
					}
				}
			}
		}
		else if(mode.equals("HARD")){
			vie = 8;
			for(int i = 0; i<8 ; i++) {
				for(int j = 0; j<6; j++) {
					if(boutons[i][j] != null) {
						boutons[i][j].changeColor(Color.white);
					}
					if(pastilles[i][j] != null) {
						pastilles[i][j].changeColor(Color.black);
					}
				}
			}
		}
		else if(mode.equals("HIDDEN")){
			vie = 8;
			for(int i = 0; i<8 ; i++) {
				for(int j = 0; j<8; j++) {
					if(boutons[i][j] != null) {
						boutons[i][j].changeColor(Color.white);
					}
					if(pastilles[i][j] != null) {
						pastilles[i][j].changeColor(Color.black);
					}
				}
			}
		}
		win = false;
		EasyGamePanel.revalidate();
		EasyGamePanel.repaint();
		genererCodeCouleur();
	}
	
	public GridLayout getLayout() {
		return EasyGameLayout;
	}
	public String getMode() {
		return this.mode;
	}
	public Integer getVie() {
		return this.vie;
	}
	public Boolean getVictoire() {
		return this.win;
	}
	

}
