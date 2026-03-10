package Game;
import java.util.Scanner;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class MainMenu {
	public static String identifiant = null;
	private static String mdp = null;
	public static String filePath = "DefaultPath.txt";
	
	public static void GameMenu() {
		
		String Reset = "\u001B[0m";
		String Red = "\u001B[31m";
		String witeHighlight = "\u001B[7m";
		String Orange = "\u001B[33m";
		String Barre = "\u001B[9m" ;
		String Gras = "\u001B[1m" ;
		String Souligne = "\u001B[4m";
		String Violet = "\u001B[35m";
		String Bleu = "\u001B[34m" ;
		String Vert = "\u001B[32m" ;
		String Cyan = "\u001B[36m";
		String JauneClair = "\u001B[103m";
		
		System.out.println(Gras + "-".repeat(142) + Reset);
		boolean gamestate = true;
		while(gamestate == true) {
			Scanner scan = new Scanner(System.in);
			System.out.print(String.format("\n"+"     Taper"+ Gras + Vert +" \"%s\"" + Reset +" : niveau facile%n%n     Taper "+ Gras + Orange +"\"%s\""+ Reset +" : niveau moyen%n%n     Taper " + Gras + Red +"\"%s\"" + Reset + " : niveau difficile%n%n     Taper " + Gras + Bleu + "\"%s\"" + Reset + " : retour au menu", "f", "m", "d", "r"));
			System.out.print("\n\n" + "        Votre choix : ");
			String choix = scan.nextLine();
			switch(choix) {
			case "f" : 
				System.out.println(Gras + " ".repeat(58)+"Niveau Facile" + Reset);
				EasyGame jeu = new EasyGame() ;
				jeu.main(null);
				// jeu facile
				break;
			case "m" : 
				System.out.println(Gras + " ".repeat(58)+"Niveau Moyen" + Reset);
				MiddleGame mg = new MiddleGame() ;
				mg.main(null);
				break;
			case "d" :
				System.out.println(Gras + " ".repeat(56) + "Niveau Difficile" + Reset);
				HardGame hg = new HardGame();
				hg.main(null);
				break;
			case "r" :
				System.out.println("Retour au menu");
				gamestate = false;
				break;
			}
		}
		
	}
	public static void AfficherHistorique() {
		System.out.print("affichage de l'historique");
	}
	public static void NewUserAccount() {
		
		String Reset = "\u001B[0m";
		String Red = "\u001B[31m";
		String witeHighlight = "\u001B[7m";
		String Orange = "\u001B[33m";
		String Barre = "\u001B[9m" ;
		String Gras = "\u001B[1m" ;
		String Souligne = "\u001B[4m";
		String Violet = "\u001B[35m";
		String Bleu = "\u001B[34m" ;
		String Vert = "\u001B[32m" ;
		String Cyan = "\u001B[36m";
		
		
		System.out.println(Gras + "\nBienvenue parmi nous. Nous allons créer votre compte ensemble." + Reset);
		System.out.print("\nVeuillez renseigner un identifiant : ");
		Scanner scan = new Scanner(System.in);
		
		
		if(scan.hasNextLine()) {
			identifiant = scan.nextLine();
		}
		else {
			System.out.print("\n" + "Erreur de saisie. Veuillez recommencer : ");
			scan.next();
		}
		
		
		identifiant = scan.nextLine();
		filePath = identifiant+".txt";
		
		System.out.print("\n" + "Veuillez renseigner un mot de passe : ");
		String motdePasse = scan.nextLine();
		System.out.print("\n" + "Entrez à nouveau le mot de passe pour le confirmer : ");
		String motdePasse2 = scan.nextLine();
		if(motdePasse.equals(motdePasse2)) {
			mdp = motdePasse;
			System.out.print("\n"+"Saisie Valide");
		}
		else {
			while(!scan.nextLine().equals(motdePasse)){
				System.out.print("\n" + "Saisie invalide, recommencer : ");
				scan.next();
			}
		}
		File fichier = new File(filePath);
		try {
			fichier.createNewFile();
			FileWriter writer = new FileWriter(filePath);
			writer.write(identifiant + ";" + mdp);
			
		} catch(IOException e) {
			System.out.println("erreur lors de la créaton du fichier");
		}
		if(fichier.exists()) {
			System.out.println(Violet + "Fichier créé avec succès. Bienvenue parmi nous" + Reset);
		}
		
	}
	public static void Login() {
		// Lecture du fichier lié à l'identifiant saisi par l'utilisateur pour récupérer le mot de passe associé.
		String[] identifiants = new String[2];
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
		    String premiereLigne = reader.readLine();
		    String[] ident = premiereLigne.split(";");
		    ident[0] = identifiants[0];
		    ident[1] = identifiants[1];
		     } 
			catch (IOException e) {
		            System.err.println("Erreur lors de la lecture du fichier : " + e.getMessage());
		        }	
		
		// L'utilisateur va saisir son mot de passe
		Scanner scanner = new Scanner(System.in);
		System.out.println("		Mot de passe : ");
		
		if(scanner.hasNextLine()) {
			if(scanner.nextLine().equals(identifiants[1])) {
				mdp = identifiants[1];
				AfficherHistorique();
			}
			else {
				while(!scanner.nextLine().equals(identifiants[1])){
					System.out.println("Mot de passe incorrect");
					scanner.next();
				}
			}
		}
		else {
			while(scanner.hasNextLine() == false) {
				scanner.next();
			}
		}
	}
	
	public static void main(String[] args) {
		String Reset = "\u001B[0m";
		String Red = "\u001B[31m";
		String witeHighlight = "\u001B[7m";
		String Orange = "\u001B[33m";
		String Barre = "\u001B[9m" ;
		String Gras = "\u001B[1m" ;
		String Souligne = "\u001B[4m";
		String Violet = "\u001B[35m";
		String Bleu = "\u001B[34m" ;
		String Vert = "\u001B[32m" ;
		String Cyan = "\u001B[36m";
		
		System.out.print(Gras + " ".repeat(52)+ Souligne +"Welcome to the MasterMind\n\n" + Reset);	
		int choix = 0;
		while(choix != 4) {
			System.out.println(Gras + "			"+ Souligne +"Menu Principal\n\n"+Reset);
			System.out.print(String.format("     Taper "+Gras + Orange +"\"%d\"" + Reset+" pour jouer au Mastermind%n%n     Taper "+ Gras + Orange +"\"%d\"" + Reset +" pour consulter votre historique%n%n     Taper "+ Gras + Orange +"\"%d\""+ Reset +" pour en savoir plus à propos de nous et du jeu%n%n     Taper "+ Gras + Orange +"\"%d\""+ Reset+" pour quitter%n", 1, 2, 3, 4));
			System.out.print("\n"+ "        Votre choix : ");
			Scanner scan = new Scanner(System.in);
			
			choix = scan.nextInt();
			switch(choix) {
			case 1 : 
				System.out.println("-".repeat(128)); /////////////////////////////////////////////////////////////////
				System.out.println(Gras +" ".repeat(55) + "Menu du MasterMind "+ Reset);
				GameMenu();
				break;
			case 2 : 
				//System.out.println("Consultation de l'historique du joueur");
				String idProvisoire = null;
				if(identifiant == null && mdp == null) {
					System.out.println("\n"+" ".repeat(43)+ "Historique indisponible sans identification\n"+" ".repeat(20) +"Si vous avez déjà un compte, veuillez renseigner votre identifiant et votre mot de passe\n\n" +" ".repeat(32)+ Gras + Souligne + "Si vous n'avez pas de compte, tapez " + witeHighlight + "nnn" + Reset + Gras + Souligne +" dans la case identifiant"+ Reset);
					Scanner scan1 = new Scanner(System.in);
					System.out.print("\n\n"+"        Identifiant : ");
					if(scan1.hasNextLine()) {
						identifiant = scan1.nextLine();
						if(identifiant.equals("nnn")) {
							NewUserAccount();
							break;
						}
						else {
							File fichier = new File(identifiant + ".txt");
							if(fichier.exists()) {
								filePath = identifiant + ".txt";
								Login();
							}
							scan1.close();
						}
					}
					else {
						System.out.println("Saisie invalide");
						scan1.next();
					}
					
				}
				else {
					AfficherHistorique();
					break;
				}
				break;
			case 3 :
				System.out.println("A propos");
				System.out.println("Introduction : \r\n\n"
						+ "Dans le programme du Parcours Innovation, on doit réaliser un jeu codé en Java, notre jeu est le fameux Mastermind. Créé dans les années 1970,\nMastermind a connu un succès international, devenant un classique des jeux de société. Il a été adapté en plusieurs versions et reste\npopulaire grâce à sa simplicité et à son aspect stratégique.\r\n\n"
						+ "Règles du jeu\r\n"
						+ "\n"
						+ "Le but de Mastermind est de découvrir une combinaison secrète de couleurs choisie par le codeur. \nL’hackeur doit deviner cette combinaison en un nombre limité d'essais, généralement 12.\r\n"
						+ "  1.	Mise en Place : Le codeur choisit secrètement une combinaison de quatre billes.\r\n"
						+ "  2.	Essais : L’hackeur propose une combinaison en plaçant des billes sur le plateau.\r\n"
						+ "     •	Indications : Après chaque essai, le codeur fournit des indices :\r\n"
						+ "            o	Une bille noire indique qu'une couleur est correcte et bien placée.\r\n"
						+ "            o	Une bille grise indique qu'une couleur est correcte mais mal placée.\r\n"
						+ "  3.	Victoire : L’hackeur gagne s'il trouve la combinaison avant d'épuiser ses essais.\r\n\n"
						+ "Il y a 3 niveaux différents (Facile, Moyen et Difficile) :\r\n\n"
						+ "    •	Pour le niveau Facile, il y a 12 essais avec toutes les indications. \r\n"
						+ "    •	Pour le niveau Moyen, il y a 10 essais avec toutes les indications.\r\n"
						+ "    •	Pour le niveau Difficile, il y a 10 essais avec seulement l’indication de la bille noire.\r\n"
						+ "");
				break;
			case 4 :
				System.out.println("Vous avez quitté le jeu. Redémarrer le code pour recommencer.");
				break;
			}
		}
	}

}
