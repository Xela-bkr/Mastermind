package Game;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.Border;
import javax.swing.Timer;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import Game.BackGroundPanel;
import Component.RoundButton;
import Component.RoundLabel;
import Component.ButtonArrondi;
import Game.EasyGameUI;

public class UserInterface {
	private JFrame fenetre;
	private ArrayList<JPanel> cardsPanel = new ArrayList<JPanel>();
	private GeneralGameUI eg = new GeneralGameUI("EASY");
	private GeneralGameUI mg = new GeneralGameUI("MIDDLE");
	private GeneralGameUI hg = new GeneralGameUI("HARD");
	private GeneralGameUI hiddenLevel = new GeneralGameUI("HIDDEN");
	private String[] Identifiants = new String[2];
	
	UserInterface(String[] args) {
		
		this.fenetre = new JFrame();
		this.fenetre.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Structure de base du jeu
		JPanel mainPanel = new JPanel();
		CardLayout mainLayout = new CardLayout();
		mainPanel.setLayout(mainLayout);
		
		//---------------------------------------------- Tool Bar ------------------------------------------------------------------
		JToolBar tlbr = new JToolBar();
		
		ImageIcon imgic = new ImageIcon("house0.png");
		Image img = imgic.getImage().getScaledInstance(27, 27, Image.SCALE_SMOOTH);
		ImageIcon icon = new ImageIcon(img);
		
		
		JButton backToMenu = new JButton("Menu Principal");
		backToMenu.setIcon(icon);
		backToMenu.setFont(new Font("Algerian", Font.PLAIN, 15));
		backToMenu.setForeground(Color.white);
		backToMenu.setBackground(new Color(50, 100, 160));
		backToMenu.setHorizontalTextPosition(SwingConstants.LEFT);
		backToMenu.setVerticalTextPosition(SwingConstants.CENTER);
		backToMenu.setPreferredSize(new Dimension(200, 30));
		backToMenu.setFocusPainted(false);
		backToMenu.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "MainMenu");
                eg.reset();
                mg.reset();
                hg.reset();
                hiddenLevel.reset();
            }
        });
		tlbr.setBackground(new Color(0, 0, 50));
		
		tlbr.add(backToMenu);
		//-----------------------------------------------------------------------------------------------------------------------
		BackGroundPanel AnimationPanel = new BackGroundPanel("bg3.png");
		AnimationPanel.setLayout(new BoxLayout(AnimationPanel, BoxLayout.X_AXIS));
		AnimationPanel.setBackground(Color.black);
		AnimationPanel.add(Box.createHorizontalStrut(40));
		
		String[] Title = {"M", "A", "S", "T", "E", "R", "M", "I", "N", "D"};
		JLabel[] Lettres = new JLabel[Title.length];
		
		for(int i = 0; i<Title.length; i++) {
			JLabel lettre = new JLabel(Title[i]);
			lettre.setFont(new Font("Algerian", Font.PLAIN, 190));
			lettre.setVerticalAlignment(SwingConstants.CENTER);
			lettre.setForeground(new Color(255, 255, 255, 255));
			lettre.setVisible(false);
			Lettres[i] = lettre;
			AnimationPanel.add(lettre);
		}
		mainPanel.add(AnimationPanel, "Animation");
		int[] Index = {0};
		int[] delay = {0};
        Timer timer = new Timer(400, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(delay[0] == 0) {
                	delay[0] = 1;
                	return;
                }
                if(Index[0]<=9) {
                	mainLayout.show(mainPanel, "Animation");
                    Lettres[Index[0]].setVisible(true);
                    Index[0]++;
                }
                if(Index[0]>9) {
                	for(int i = 0; i<Lettres.length; i++) {
                		if(i == 0) {
                			Border b0 = BorderFactory.createMatteBorder(5, 5, 5, 0, new Color(97, 153, 146));
                			Border b1 = BorderFactory.createEmptyBorder(10, 10, 10, 0);
                			Border b2 = BorderFactory.createCompoundBorder(b0, b1);
                			Lettres[i].setBorder(b2);
                		}
                		if(i>0 && i<9) {
                			Border b0 = BorderFactory.createMatteBorder(5, 0, 5, 0, new Color(97, 143, 146));
                			Border b1 = BorderFactory.createEmptyBorder(10, 0, 10, 0);
                			Border b2 = BorderFactory.createCompoundBorder(b0, b1);
                			Lettres[i].setBorder(b2);
                		}
                		if(i==9) {
                			Border b0 = BorderFactory.createMatteBorder(5, 0, 5, 5, new Color(97, 143, 146));
                			Border b1 = BorderFactory.createEmptyBorder(10, 0, 10, 10);
                			Border b2 = BorderFactory.createCompoundBorder(b0, b1);
                			Lettres[i].setBorder(b2);
                		}
                	}
                	
                }
            }
        });

        timer.start(); 
        Timer stopTimer = new Timer(7200, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                timer.stop();
                System.out.println("Timer arrêté !");
                mainPanel.remove(AnimationPanel);
                mainLayout.show(mainPanel, "Main Menu");
            }
        });
        stopTimer.setRepeats(false);
        stopTimer.start();
		//----------------------------------------------- Menu Principal -------------------------------------------------
		BackGroundPanel mainMenuPanel = new BackGroundPanel("EasyGameBackground0.png");
		GridBagLayout mainMenuLayout = new GridBagLayout();
		mainMenuPanel.setLayout(mainMenuLayout);
		
		JLabel mainTitle = new JLabel("MasterMind");
		mainTitle.setFont(new Font("Algerian", Font.PLAIN, 100));
		mainTitle.setForeground(Color.white);
		mainTitle.setHorizontalAlignment(SwingConstants.CENTER);
		mainTitle.setVerticalAlignment(SwingConstants.CENTER);
		
		
		JLabel jouer = new JLabel("JOUER  ");
		jouer.setFont(new Font("Algerian", Font.PLAIN ,70));
		jouer.setHorizontalTextPosition(SwingConstants.CENTER);
		jouer.setVerticalTextPosition(SwingConstants.CENTER);
		jouer.setForeground(Color.WHITE);
		
		JLabel connecter = new JLabel("SE CONNECTER");
		connecter.setHorizontalAlignment(SwingConstants.CENTER);
		connecter.setVerticalAlignment(SwingConstants.CENTER);
		connecter.setForeground(Color.WHITE);
		connecter.setFont(new Font("Algerian", Font.BOLD, 25));
		
		JLabel ou = new JLabel("OU");
		ou.setHorizontalAlignment(SwingConstants.CENTER);
		ou.setVerticalAlignment(SwingConstants.CENTER);
		ou.setForeground(Color.WHITE);
		ou.setFont(new Font("Algerian", Font.PLAIN, 30));
		
		JTextField nomField = new JTextField(20);
		nomField.setText("Nom d'utilisateur : ");
		nomField.setFont(new Font("Arial",Font.PLAIN | Font.ITALIC, 14));
		nomField.setBackground(Color.WHITE);
		nomField.addFocusListener((FocusListener) new FocusListener(){	
			public void focusGained(FocusEvent e) {
				if(nomField.getText().equals("Nom d'utilisateur : ")) {
					nomField.setText("");
				}
				nomField.selectAll();
			}

			@Override
			public void focusLost(FocusEvent e) {
				if(nomField.getText().trim().isEmpty()) {
					nomField.setText("Nom d'utilisateur : ");
				}
				else {
				nomField.selectAll();
				}
			}});
		
		JTextField pwdField = new JTextField(20);
		pwdField.setText("Mot de passe : ");
		pwdField.setFont(new Font("Arial",Font.PLAIN | Font.ITALIC, 14));
		pwdField.setBackground(Color.WHITE);
		pwdField.addFocusListener((FocusListener) new FocusListener(){	
			public void focusGained(FocusEvent e) {
				if(pwdField.getText().equals("Mot de passe : ")) {
					pwdField.setText("");
				}
				pwdField.selectAll();
			}

			@Override
			public void focusLost(FocusEvent e) {
				if(pwdField.getText().trim().isEmpty()) {
					pwdField.setText("Mot de passe : ");
				}
				else{
					pwdField.selectAll();
				}
				
			}});
		pwdField.setAlignmentX(SwingConstants.LEFT);
		
		ImageIcon imgva = new ImageIcon("valider.png");
		Image imgv = imgva.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		ImageIcon iconv = new ImageIcon(imgv);
		
		JButton connected = new JButton("Valider  ");
		connected.setIcon(iconv);
		connected.setBackground(Color.white);
		connected.setPreferredSize(new Dimension(150, 35));
		connected.setFont(new Font("Algerian", Font.PLAIN, 20));
		connected.setHorizontalTextPosition(SwingConstants.LEFT);
        connected.setVerticalTextPosition(SwingConstants.CENTER);
        connected.setForeground(Color.black);
        connected.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!nomField.getText().isEmpty() && !nomField.getText().equals("Nom d'utilisateur : ")) {
                	if(!pwdField.getText().isEmpty() && !pwdField.getText().equals("Mot de passe : ")) {
                		Identifiants[0] = nomField.getText();
                		Identifiants[1] = pwdField.getText();
                		File file = new File(Identifiants[0]+".txt");
                		if(file.exists()) {
                			JOptionPane.showMessageDialog(null, String.format("Bonjour %s", Identifiants[0]) , "Bienvenue !", JOptionPane.INFORMATION_MESSAGE);
                		}
                		else {
                			JOptionPane.showMessageDialog(null, "Cet identifiant n'existe pas. Créez un compte pour vous connecter.", "Identifiant", JOptionPane.ERROR_MESSAGE);
                		}
                		File defaultFile = new File("DefaultFile.txt");
                		if(!defaultFile.exists()) {
                			try {
                				defaultFile.createNewFile();
                				JOptionPane.showMessageDialog(null, String.format("Nous sommes ravis de vous revoir %s", Identifiants[0]), "Welcome back !", JOptionPane.OK_OPTION);
                			}
                			catch(IOException e1) {
                				e1.printStackTrace();
                			}
                		}
                		else if(defaultFile.exists()) {
                			try {
                				FileWriter fw = new FileWriter(defaultFile);
                				fw.write(Identifiants[0]);
                				fw.close();
                			}
                			catch(IOException e3) {
                				e3.printStackTrace();
                			}
                		}
                	}
                	else {
                		JOptionPane.showMessageDialog(null, "Saisir un mot de passe ! ", "Erreur de mot de passe", JOptionPane.WARNING_MESSAGE);
                	}
                }
                else {
                	JOptionPane.showMessageDialog(null, "Saisir un Identifiant !", "Erreur identifiant", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
        connected.setBorder(BorderFactory.createLineBorder(Color.blue));
        connected.setAlignmentX(SwingConstants.WEST);
		
        ImageIcon imgin = new ImageIcon("register.png");
		Image imgins = imgin.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
		ImageIcon iconin = new ImageIcon(imgins);
		
		JButton inscrire = new JButton("S'INSCRIRE  ");
		inscrire.setIcon(iconin);
		inscrire.setHorizontalTextPosition(SwingConstants.LEFT);
		inscrire.setPreferredSize(new Dimension(190, 50));
		inscrire.setBackground(Color.WHITE);
		inscrire.setFont(new Font("Algerian", Font.PLAIN, 20));
		inscrire.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "Register");
            }
        });
		
		ImageIcon imgFa = new ImageIcon("hard1.png");
		Image imgF = imgFa.getImage().getScaledInstance(300, 100, Image.SCALE_SMOOTH);
		ImageIcon iconF = new ImageIcon(imgF);
		
		JButton Facile = new JButton("FACILE");
		Facile.setIcon(iconF);
		Facile.setBackground(new Color(0, 0, 0, 0));
		Facile.setOpaque(false);
		Facile.setFocusPainted(true);
		Facile.setBorderPainted(false);
		Facile.setFont(new Font("Algerian", Font.BOLD, 30));
		Facile.setPreferredSize(new Dimension(300, 80));
		Facile.setHorizontalTextPosition(SwingConstants.CENTER);
        Facile.setVerticalTextPosition(SwingConstants.CENTER);
        Facile.setForeground(Color.white);
        Facile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "Easy Game");
            }
        });
        Facile.setBorder(BorderFactory.createLineBorder(Color.GREEN));
		
        ImageIcon imgMo = new ImageIcon("moy1.png");
		Image imgM = imgMo.getImage().getScaledInstance(300, 100, Image.SCALE_SMOOTH);
		ImageIcon iconM = new ImageIcon(imgM);
		
        JButton Moyen = new JButton("MOYEN");
        Moyen.setIcon(iconM);
        Moyen.setFont(new Font("Algerian", Font.BOLD, 30));
        Moyen.setOpaque(false);
        Moyen.setBorderPainted(false);
        Moyen.setFocusPainted(true);
        Moyen.setBackground(new Color(255, 208, 27));
        Moyen.setPreferredSize(new Dimension(300, 80));
        Moyen.setForeground(Color.WHITE);
        Moyen.setHorizontalTextPosition(SwingConstants.CENTER);
        Moyen.setVerticalTextPosition(SwingConstants.CENTER);
        Moyen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "Middle Game");
            }
        });
        Moyen.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        
        ImageIcon imgDi = new ImageIcon("moyen1.png");
		Image imgD = imgDi.getImage().getScaledInstance(300, 100, Image.SCALE_SMOOTH);
		ImageIcon iconD = new ImageIcon(imgD);
		
        JButton Difficile = new JButton("Difficile\n");
        Difficile.setIcon(iconD);
        Difficile.setFont(new Font("Algerian", Font.BOLD, 30));
        Difficile.setBackground(new Color(192, 0, 0));
        Difficile.setBorderPainted(false);
        Difficile.setOpaque(false);
        Difficile.setFocusPainted(true);
        Difficile.setPreferredSize(new Dimension(300, 80));
        Difficile.setForeground(Color.WHITE);
        Difficile.setHorizontalTextPosition(SwingConstants.CENTER);
        Difficile.setVerticalTextPosition(SwingConstants.CENTER);
        Difficile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "Hard Game");
            }
        });
        Difficile.setBorder(BorderFactory.createLineBorder(Color.RED));
        
        ImageIcon imgic1 = new ImageIcon("parchemin0.png");
		Image img1 = imgic1.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon icon1 = new ImageIcon(img1);
		
        JButton historique = new JButton("HISTORIQUE  ");
        historique.setIcon(icon1);
        historique.setFont(new Font("Algerian", Font.BOLD, 25));
        historique.setBackground(new Color(255, 153, 51));
        historique.setPreferredSize(new Dimension(250, 80));
        historique.setForeground(Color.WHITE);
        historique.setOpaque(false);
        historique.setContentAreaFilled(false);
        historique.setBorderPainted(false);
        historique.setFocusPainted(false);
        historique.setHorizontalTextPosition(SwingConstants.LEFT);
        historique.setVerticalTextPosition(SwingConstants.CENTER);
        historique.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "History");
            }
        });
        historique.setBorder(BorderFactory.createLineBorder(Color.orange));
        
        ImageIcon imginf = new ImageIcon("info.png");
		Image imginfo = imginf.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
		ImageIcon iconinfo = new ImageIcon(imginfo);
		
        JButton about = new JButton("A PROPOS  ");
        about.setIcon(iconinfo);
        about.setFont(new Font("Algerian", Font.BOLD, 25));
        about.setBackground(new Color(255, 153, 51));
        about.setPreferredSize(new Dimension(250, 80));
        about.setBorderPainted(false);
        about.setContentAreaFilled(false);
        about.setOpaque(false);
        about.setFocusPainted(false);
        about.setForeground(Color.WHITE);
        about.setHorizontalTextPosition(SwingConstants.LEFT);
        about.setVerticalTextPosition(SwingConstants.CENTER);
        about.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "A Propos");
            }
        });
        about.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        
		JButton HLine = new JButton();
		HLine.setBackground(Color.white);
		HLine.setPreferredSize(new Dimension(600, 3));
		HLine.setBorder(BorderFactory.createLineBorder(Color.BLUE));
		HLine.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				mainLayout.show(mainPanel, "Hidden Game");
			}
		});
		
		JButton VLine = new JButton();
		VLine.setBackground(Color.white);
		VLine.setPreferredSize(new Dimension(3, 600));
		VLine.setBorder(BorderFactory.createLineBorder(Color.BLUE));
		
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.gridheight = 4;
		gbc.gridwidth = 11;
		gbc.insets = new Insets(10, 0, 30, 15);
		gbc.anchor =  GridBagConstraints.EAST;
		mainMenuPanel.add(jouer, gbc);
		
		gbc.anchor =  GridBagConstraints.CENTER;
		gbc.gridx = 0;
		gbc.gridy = 5;
		gbc.gridheight = 2;
		gbc.gridwidth = 4;
		gbc.insets = new Insets(0, 0, 20, 10);
		mainMenuPanel.add(Facile, gbc);
		
		gbc.gridx = 4;
		gbc.gridy = 5;
		gbc.insets = new Insets(0, 10, 20, 10);
		mainMenuPanel.add(Moyen, gbc);
		
		gbc.gridx = 8;
		gbc.insets = new Insets(0, 10, 20, 15);
		mainMenuPanel.add(Difficile, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 8;
		gbc.gridheight = 1;
		gbc.gridwidth = 13;
		mainMenuPanel.add(HLine, gbc);
		gbc.gridx = 2;
		gbc.gridy = 9;
		gbc.gridheight = 1;
		gbc.gridwidth = 4;
		gbc.insets = new Insets(0, 0, 30, 4);
		mainMenuPanel.add(historique, gbc);
		
		gbc.gridx = 8;
		gbc.insets = new Insets(0, 4, 30, 0);
		mainMenuPanel.add(about, gbc);
		
		gbc.gridx = 12;
		gbc.gridy = 0;
		gbc.gridheight = 10;
		gbc.gridwidth = 1;
		gbc.insets = new Insets(10, 0, 0, 0);
		mainMenuPanel.add(VLine, gbc);
		
		gbc.gridx = 14;
		gbc.gridy = 0;
		gbc.gridheight = 2;
		gbc.gridwidth = 6;
		gbc.insets = new Insets(10, 10, 20, 0);
		mainMenuPanel.add(connecter, gbc);
		
		gbc.gridy = 3;
		gbc.gridx = 13;
		gbc.gridheight = 1;
		gbc.gridwidth = 5;
		gbc.insets = new Insets(0, 10, 5, 0);
		mainMenuPanel.add(nomField, gbc);
		
		gbc.gridy = 4;
		gbc.insets = new Insets(5, 10, 10, 0);
		mainMenuPanel.add(pwdField, gbc);
	
		gbc.gridy = 5;
		gbc.insets = new Insets(10, 0, 30, 0);
		mainMenuPanel.add(connected, gbc);
		
		gbc.gridx = 15;
		gbc.gridy = 6;
		gbc.gridheight = 1;
		gbc.gridwidth = 3;
		gbc.insets = new Insets(0, 10, 15, 10);
		mainMenuPanel.add(ou, gbc);
		
		gbc.gridx = 14;
		gbc.gridy = 8;
		gbc.gridheight = 1;
		gbc.gridwidth = 5;
		gbc.insets = new Insets(0, 1, 1, 1);
		mainMenuPanel.add(inscrire, gbc);
		
		mainPanel.add(mainMenuPanel, "MainMenu");
	
		//----------------------------------------------- Niveau Facile -------------------------------------------------
		BackGroundPanel EasyGamePanel = eg.getPanel();
		GridLayout EasyGameLayout = eg.getLayout();
		EasyGamePanel.setLayout(EasyGameLayout);
		mainPanel.add(EasyGamePanel, "Easy Game");
		//------------------------------------------------Niveau Moyen --------------------------------------------------
		BackGroundPanel MidGamePanel = mg.getPanel();
		GridLayout MidGameLayout = mg.getLayout();
		MidGamePanel.setLayout(MidGameLayout);
		mainPanel.add(MidGamePanel, "Middle Game");
		//-----------------------------------------------Niveau Difficile ----------------------------------------------
		BackGroundPanel HardGamePanel = hg.getPanel();
		GridLayout HardGameLayout = hg.getLayout();
		HardGamePanel.setLayout(HardGameLayout);
		mainPanel.add(HardGamePanel, "Hard Game");
		//------------------------------------------------- Hidden level ----------------------------------------------
		BackGroundPanel HiddenGamePanel = hiddenLevel.getPanel();
		GridLayout HiddenGameLayout = hiddenLevel.getLayout();
		HiddenGamePanel.setLayout(HiddenGameLayout);
		mainPanel.add(HiddenGamePanel, "Hidden Game");
		//------------------------------------------------ Historique ------------------------------------------------
		File defaultFile = new File("DefaultFile.txt");
		if(!defaultFile.exists()) {
			try {
				defaultFile.createNewFile();
			}
			catch(IOException e) {
				e.printStackTrace();
			}
		}
		
		BackGroundPanel HistoryPanel = new BackGroundPanel("EasyGameBackGround0.png");
		HistoryPanel.setLayout(new GridBagLayout());
		
		Timer timerH = new Timer(1000, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				HistoryPanel.removeAll();
				
				JLabel lvl = new JLabel("Etat : ");
				setTextLabel(lvl);
				
				JLabel difficulte = new JLabel("Difficulté : ");
				setTextLabel(difficulte);
				
				JLabel life = new JLabel("Vies restanes : ");
				setTextLabel(life);
				
				GridBagConstraints gbch = new GridBagConstraints();
				gbch.insets = new Insets(10, 10, 10, 10);
				gbch.gridx = 0; 
				gbch.gridy = 0; 
				HistoryPanel.add(difficulte, gbch);
				gbch.gridy = 1;
				HistoryPanel.add(lvl, gbch);
				gbch.gridy = 2;
				HistoryPanel.add(life, gbch);
				
				ArrayList<String> vies = new ArrayList<String>();
				ArrayList<String> Niveaux = new ArrayList<String>();
				ArrayList<String> Etat = new ArrayList<String>();
				
				
				File file = new File(Identifiants[0]+".txt");
				if(file.exists()) {
					try {
						FileReader reader = new FileReader(file);
						BufferedReader breader = new BufferedReader(reader);
						String line = breader.readLine();
						while(line != null) {
							if(line.equals("Loose") || line.equals("Win")) {
								Etat.add(line);
							}
							else if(line.equals("EASY") || line.equals("MIDDLE") || line.equals("HARD") || line.equals("HIDDEN")) {
								Niveaux.add(line);
							}
							else {
								vies.add(line);
							}
							line = breader.readLine();
						}
						breader.close();
						reader.close();
					
					}
					catch(IOException e1) {
						e1.printStackTrace();
					}
					
					System.out.println(Etat);
					System.out.println(vies);
					System.out.println(Niveaux);
					for (int i = 0; i < Niveaux.size(); i++) {
		                gbch.gridx = i + 1; // Chaque joueur dans une colonne différente

		                // Niveau
		                gbch.gridy = 0;
		                JLabel niveauLabel = new JLabel(Niveaux.get(i));
		                setTextLabel(niveauLabel);
		                HistoryPanel.add(niveauLabel, gbch);

		                // État (Win/Loose)
		                gbch.gridy = 1;
		                JLabel etatLabel = new JLabel(Etat.get(i));
		                setTextLabel(etatLabel);
		                HistoryPanel.add(etatLabel, gbch);

		                // Vies restantes
		                gbch.gridy = 2;
		                JLabel vieLabel = new JLabel(vies.get(i));
		                setTextLabel(vieLabel);
		                HistoryPanel.add(vieLabel, gbch);
		            }

					Niveaux.clear();
					vies.clear();
					Etat.clear();
					HistoryPanel.revalidate();
					HistoryPanel.repaint();
				}
			}
		});
		timerH.start();
		
		JScrollPane scrlpaneH = new JScrollPane(HistoryPanel);
		scrlpaneH.getHorizontalScrollBar().setUnitIncrement(20);
		mainPanel.add(scrlpaneH, "History");
		//----------------------------------------------------- A Propos ---------------------------------------------------------------------
		BackGroundPanel aproposBgp = new BackGroundPanel("EasyGameBackground0.png");
		BoxLayout aproposLayout = new BoxLayout(aproposBgp, BoxLayout.Y_AXIS);
		aproposBgp.setLayout(aproposLayout);
		aproposBgp.setBorder(new EmptyBorder(40, 40, 40, 80));
		
		JLabel Introduction = new JLabel("Introduction");
		setsubTitle(Introduction);
        
        String text1 = "<html>Romain Bouvet et Alexandre Bakiri sont fiers de vous présenter cette version du jeu de MasterMind codé<br>"
        		+ "entièrement en Java. Ce projet nous a permis non seulement de nous familiariser avec ce langage,<br>"
        		+ "mais aussi de découvrir les multiples possibilités qu’il offre. C’est la combinaison de deux esprits,<br>"
        		+ "l’un pragmatique et l’autre créatif, qui a fait émerger de projet. Cette section « A propos » contient<br>"
        		+ "l’ensemble des informations dont vous avez besoins pour comprendre les règles du jeu,<br>"
        		+ "ainsi que ses origines. Un peu d’histoire ne peut pas vous faire de mal !<br>"
        		+ " <br>"
        		+ " <br>"
        		+ " </html>";
        		
       
        JLabel textIntro = new JLabel(text1);
        setTextLabel(textIntro);
        
        JLabel originalRules = new JLabel("Règles du jeu original");
        setsubTitle(originalRules);
        
        String text2 = "<html>Le jeu Mastermind se joue à deux : un codificateur et un décodeur. Vous jouerez le rôle du décodeur<br>"
        		+ "tandis que l’ordinateur jouera celui du codificateur (celui qui génère le code couleur).<br>"
        		+ "Le principe est simple : le codificateur choisit une combinaison de quatre ou cinq couleurs <br>"
        		+ "(selon les versions) qu’il cache derrière un écran, sans révéler ni les couleurs choisies ni leur disposition.<br>"
        		+ "Rien ne l’empêche d’utiliser plusieurs fois la même couleur, et certaines versions modernes disposent<br>"
        		+ "même d’un système intégré pour garantir cette discrétion.<br> "
        		+ "De l’autre côté, le décodeur doit percer ce mystère en un nombre limité de coups : 10 ou 12 tentatives au maximum.<br>"
        		+ "Pour cela, il place à chaque tour des pions dans une rangée, cherchant à deviner à la fois<br>"
        		+ "la couleur et la position exactes des pions. Après chaque tentative, le codificateur fournit des indices :<br>"
        		+ "une pastille noire indique une couleur bien placée, tandis qu’une pastille blanche signale une couleur"
        		+ "<br> correcte mais mal placée. Si aucune couleur ne correspond, rien n’est indiqué.<br>"
        		+ "Ces indices permettent au décodeur d’affiner progressivement ses choix pour s’approcher de la solution.<br>"
        		+ "La manche se termine lorsque le décodeur parvient à recréer exactement la combinaison cachée<br>"
        		+ "ou lorsqu’il n’a plus de coups disponibles. À ce moment, le codificateur marque un point pour <br>"
        		+ "chaque rangée utilisée par le décodeur. Les rôles s’inversent à chaque manche, et la partie se joue<br>"
        		+ "en un nombre pair de manches pour équilibrer les chances.<br>"
        		+ "Le joueur ayant cumulé le plus de points à la fin de toutes les manches est déclaré vainqueur."
        		+ " <br>"
        		+ " <br>"
        		+ "</html>";
        JLabel rules = new JLabel(text2);
        setTextLabel(rules);
        
        JLabel ouRules = new JLabel("Notre version du jeu");
        setsubTitle(ouRules);
        
        String text3 = "<html>Dans notre version du jeu, nous vous proposons trois niveaux de difficulté : <br>"
        		+ "•	Facile : une combinaison de 4 couleurs sans doublons est à deviner. Vous disposez de 12 essais pour trouver le code secret. <br>"
        		+ "•	Moyen : une combinaison de 6 couleurs sans doublons est à deviner. Vous disposez de 10 essais pour trouver le code secret.<br>"
        		+ "•	Difficile : une combinaison de 6 couleurs avec doublons est à deviner. Vous disposez de 8 essais pour trouver le code secret.<br>"
        		+ "A chaque tour, après avoir validé votre saisie, des indications vont apparaître sur la droite de l’écran. <br>"
        		+ "Un point vert indique qu’une couleur parmi le code que vous avez saisi est bien placée. Un point rouge indique le contraire.<br>"
        		+ "Attention : la position des indices ne correspond pas à la position de la saisie. <br>"
        		+ "<br>"
        		+ "Bon courage !<br>"
        		+ "</html>";
        
        JLabel ord = new JLabel(text3);
        setTextLabel(ord);
        
		JButton quitterA = new JButton("QUITTER");
        quitterA.setFont(new Font("Algerian", Font.BOLD, 12));
        quitterA.setBackground(new Color(69, 112, 154));
        quitterA.setPreferredSize(new Dimension(180, 50));
        quitterA.setForeground(Color.WHITE);
        quitterA.setHorizontalTextPosition(SwingConstants.CENTER);
        quitterA.setVerticalTextPosition(SwingConstants.CENTER);
        quitterA.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainLayout.show(mainPanel, "MainMenu");
            }
        });
        
        JLabel[] labels = {Introduction, textIntro, originalRules, rules, ouRules, ord};
        for(int i = 0; i<labels.length; i++) {
        	aproposBgp.add(labels[i]);
        }
       
		JScrollPane scrollpane = new JScrollPane(aproposBgp);
		scrollpane.getVerticalScrollBar().setUnitIncrement(20);
		mainPanel.add(scrollpane, "A Propos");
		cardsPanel.add(HardGamePanel);
		
		//------------------------------------------------------------------ S'inscrire ----------------------------------------------------------------------
		BackGroundPanel RegisterPanel = new BackGroundPanel("EasyGameBackground0.png");
		BoxLayout RegisterPanelLayout = new BoxLayout(RegisterPanel, BoxLayout.X_AXIS);
		RegisterPanel.setLayout(RegisterPanelLayout);
		
		JPanel subPanelLeft = new JPanel();
		subPanelLeft.setBackground(new Color(0, 0, 0, 0));
		BoxLayout leftLayout = new BoxLayout(subPanelLeft, BoxLayout.Y_AXIS);
		subPanelLeft.setLayout(leftLayout);
		
		JPanel subPanelRight = new JPanel();
		subPanelRight.setBackground(new Color(0, 0, 0, 0));
		BoxLayout rightLayout = new BoxLayout(subPanelRight, BoxLayout.Y_AXIS);
		subPanelRight.setLayout(rightLayout);
		
		//------------------------------------------------------Partie de droite-----------------------------------------
		
		JLabel welc = new JLabel("Bienvenue dans le formulaire d'inscription");
		welc.setFont(new Font("Algerian", Font.BOLD, 30));
		welc.setHorizontalAlignment(SwingConstants.CENTER);
		welc.setVerticalAlignment(SwingConstants.CENTER);
		welc.setForeground(Color.white);
		
		String descText = "<html>Créer un compte vous permet d’enregistrer vos parties et de suivre votre progression aussi longtemps que possible.<br>"
				+ "Nous sommes ravis de vous compter parmi nos nouveaux adhérents.<br>"
				+ "En effectuant cette inscription, veillez à bien sauvegarder votre identifiant et votre mot de passe dans un coin de votre tête<br>"
				+ "car la récupération de mot de passe oublié est impossible. Si vous ne vous rappelez pas votre mot de passe, votre compte est perdu.<br>"
				+ " <br>"
				+ "Vous pouvez accéder à l’ensemble de votre historique de jeu dans l’onglet « Historique » du menu principal. \r\n"
				+ "\r\n"
				+ "Une fois votre inscription finalisée, il ne vous reste plus qu’à profiter du jeu, ainsi que de son niveau caché dissimulé quelque part.<br>"
				+ "A vous de le trouver ! Aucune aide ne vous sera donnée. \r\n"
				+ "</html>";
		
		JLabel LeftText = new JLabel(descText);
		LeftText.setFont(new Font("Algerian", Font.PLAIN, 20));
		LeftText.setHorizontalAlignment(SwingConstants.CENTER);
		LeftText.setVerticalAlignment(SwingConstants.CENTER);
		LeftText.setForeground(Color.white);
		
		subPanelLeft.add(welc);
		subPanelLeft.add(Box.createVerticalStrut(30));
		subPanelLeft.add(LeftText);
		
		RegisterPanel.add(subPanelLeft);

		//--------------------------------------------------Partie de gauche------------------------------------------ 
		
		String Mdp;
		
		JLabel Identifier = new JLabel("Renseigner votre identifiant");
		Identifier.setFont(new Font("Algerian", Font.BOLD, 25));
		Identifier.setHorizontalAlignment(SwingConstants.CENTER);
		Identifier.setVerticalAlignment(SwingConstants.CENTER);
		Identifier.setForeground(Color.white);
		
		JTextField IdentTF = new JTextField(18);
		IdentTF.setText("Identifiant : ");
		IdentTF.setFont(new Font("Cambria", Font.ITALIC, 20));
		IdentTF.setPreferredSize(new Dimension(300, 50));
		IdentTF.addFocusListener((FocusListener) new FocusListener(){	
			public void focusGained(FocusEvent e) {
				if(IdentTF.getText().equals("Identifiant : ")) {
					IdentTF.setText("");
				}
				IdentTF.selectAll();
			}
			@Override
			public void focusLost(FocusEvent e) {
				if(IdentTF.getText().trim().isEmpty()) {
					IdentTF.setText("Identifiant : ");
				} else {
					Identifiants[0] = IdentTF.getText();
				}
			}});
		
		JLabel pwdlbl = new JLabel("Renseigner votre mot de passe");
		pwdlbl.setFont(new Font("Algerian", Font.BOLD, 25));
		pwdlbl.setHorizontalAlignment(SwingConstants.CENTER);
		pwdlbl.setVerticalAlignment(SwingConstants.CENTER);
		pwdlbl.setForeground(Color.white);
		
		JTextField pwd = new JTextField(18);
		pwd.setText("Mot de passe : ");
		pwd.setFont(new Font("Cambria", Font.ITALIC, 20));
		pwd.setPreferredSize(new Dimension(300, 50));
		pwd.addFocusListener((FocusListener) new FocusListener(){	
			public void focusGained(FocusEvent e) {
				if(pwd.getText().equals("Mot de passe : ")) {
					pwd.setText("");
				}
				pwd.selectAll();
			}
			@Override
			public void focusLost(FocusEvent e) {
				if(pwd.getText().trim().isEmpty()) {
					pwd.setText("Mot de passe : ");
				}
				else {
				Identifiants[1] = pwd.getText();
				}
			}});
		JButton validerIdent = new JButton("Valider votre saisie");
		validerIdent.setFont(new Font("Algerian", Font.PLAIN, 18 ));
		validerIdent.setBackground(new Color(50, 100, 120));
		validerIdent.setForeground(Color.white);
	    validerIdent.addActionListener(new ActionListener() {
	    	@Override
	    	public void actionPerformed(ActionEvent e) {
	    		File file = new File(Identifiants[0]+".txt");
	    		if(pwd.getText().equals("Mot de passe : ") || pwd.getText().trim().isEmpty()) {
	    			JOptionPane.showMessageDialog(null, "Veuillez renseigner un mot de passe", "Mot de passe", JOptionPane.ERROR_MESSAGE);
	    			return;
	    		}
	    		if(IdentTF.getText().equals("Identifiant : ") || IdentTF.getText().trim().isEmpty()) {
	    			JOptionPane.showMessageDialog(null, "Veuillez renseigner un identifiant", "identifiant", JOptionPane.ERROR_MESSAGE);
	    			return;
	    		}
	    		if(!file.exists()) {
	    			try {
	    				file.createNewFile();
	    				JOptionPane.showMessageDialog(null, String.format("Compte créé avec succès. Bienvenue %s\nVous pouvez retourner au menu principal", Identifiants[0]), "Compte créé", JOptionPane.INFORMATION_MESSAGE);
	    			}
	    			catch(IOException e1) {
	    				e1.printStackTrace();
	    				JOptionPane.showMessageDialog(null, "Erreur lors de la création de votre compte\nRéessayez ou réessayez avec un nouvel identifiant", "File Erreur", JOptionPane.ERROR_MESSAGE);
	    			}
	    		}
	    		else {
	    			JOptionPane.showMessageDialog(null, "Votre identifiant existe déjà\nVeuillez en saisir un autre", "Erreur Identifiant", JOptionPane.ERROR_MESSAGE);
	    		}
	    	}
	    });
		validerIdent.setPreferredSize(new Dimension(200, 100));
		
        subPanelRight.add(Box.createVerticalStrut(79));
		subPanelRight.add(Identifier);
		subPanelRight.add(Box.createVerticalStrut(15));
		subPanelRight.add(IdentTF);
		subPanelRight.add(Box.createVerticalStrut(40));
		subPanelRight.add(pwdlbl);
		subPanelRight.add(Box.createVerticalStrut(15));
		subPanelRight.add(pwd);
		subPanelRight.add(Box.createVerticalStrut(40));
		subPanelRight.add(validerIdent);
		subPanelRight.add(Box.createVerticalStrut(20));
		subPanelRight.add(Box.createRigidArea(new Dimension(0, 250)));
		RegisterPanel.add(subPanelRight);
		RegisterPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		mainPanel.add(RegisterPanel, "Register");
		
		//--------------------------------------------------------------------------------------------------------------
		fenetre.add(tlbr, BorderLayout.NORTH);
		fenetre.add(mainPanel);
    }
	public void show() {
		this.fenetre.setVisible(true);
	}
	public static void main(final String[] args) {
		SwingUtilities.invokeLater(() -> new UserInterface(args).show());
	}
	public void setsubTitle(JLabel label) {
		label.setFont(new Font("Algerian", Font.BOLD, 40));
		label.setForeground(Color.WHITE);
        label.setHorizontalTextPosition(SwingConstants.CENTER);
        label.setVerticalTextPosition(SwingConstants.CENTER);
	}
	public void setTextLabel(JLabel label) {
        label.setFont(new Font("Algerian", Font.PLAIN, 18));
        label.setForeground(Color.WHITE);
        label.setHorizontalTextPosition(SwingConstants.CENTER);
        label.setVerticalTextPosition(SwingConstants.CENTER);
	}
}
