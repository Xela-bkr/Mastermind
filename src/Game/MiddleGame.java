package Game;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class MiddleGame {
	
	
	static int[][] Matrice = new int[10][6]; // Matrice stockant les combinaisons du joueur et les indices
	static int[] codeSecret = new int[4];
	static int vie = 10; // Nombre de tentarives possibles
	static boolean win = false;
	
	public static void codeSecret() { // Génération d'un code secret à 4 chiffres
		Random rand = new Random();
		for(int i = 0; i<4 ; i++) {
			codeSecret[i] = rand.nextInt(4) + 1;
		}
		
	}
	public static void verifier() {
		Boolean inCode = false;
		int bienPlace = 0;
		int malPlace = 0;
		
		for(int i = 0; i<4; i++) {
			if(Matrice[10-vie][i] == codeSecret[i]) {
				bienPlace += 1 ;
			}
			else if(Matrice[10-vie][i] != codeSecret[i]) {
				for(int j = 0; j<4; j++) {
					if(Matrice[10-vie][i] == codeSecret[j]) {
						inCode = true ;
						malPlace += 1 ;
					}
				}
			}
		}
		if(bienPlace== 4) {
			System.out.println("Vous avez gagné");
			win = true;
		}
		Matrice[10-vie][4] = bienPlace ;
		Matrice[10-vie][5] = malPlace ;
	}
	
	public static void main(String[] args) {
		
		String Reset = "\u001B[0m";
		String Red = "\u001B[31m";
		String Gras = "\u001B[1m" ;
		String Souligne = "\u001B[4m";
		String Violet = "\u001B[35m";
		String Bleu = "\u001B[34m" ;
		String Vert = "\u001B[32m" ;
		String Cyan = "\u001B[36m";
		codeSecret(); // Initialisation du code secret
		
		while(vie != 0 && win == false) {
			System.out.println(Arrays.toString(codeSecret));
			System.out.println("-".repeat(128));
			System.out.print(Gras + " ".repeat(53) + "Entrez une combinaison\n" + Reset);
			Scanner scan = new Scanner(System.in);
			
			for(int i = 0 ; i<4 ; i++) {
				System.out.print(String.format(Gras + "	chiffre n°%d : " + Reset, i+1));
				Matrice[10-vie][i] = scan.nextInt();
				//System.out.print("|");
				System.out.println("      -----------------");
			}
			
			verifier();
			System.out.println(String.format("%nCombinaison : "+ Cyan + "%d  %d  %d  %d"+ Reset + Vert + "		%d"+Reset+" chiffres bien placés"+"	   |	"+ Red + "%d"+ Reset +" chiffres mal placés   |   Essais restants : "+ Violet +"%d"+ Reset ,Matrice[10-vie][0] ,Matrice[10-vie][1], Matrice[10-vie][2], Matrice[10-vie][3], Matrice[10-vie][4], Matrice[10-vie][5], vie-1));
			//System.out.println(Arrays.toString(Matrice[10-vie]));
			vie -=1;
		}
		if(vie == 0) {
			System.out.println("-".repeat(142));
			System.out.println("-".repeat(142));
			System.out.println("-".repeat(64) + Red +"Vous avez perdu"+ Reset + "-".repeat(64));
			System.out.println("-".repeat(142));
			System.out.println("-".repeat(142));
			System.out.println(String.format(Gras + "					Le code secret est :              "+ Cyan +"%d   %d   %d   %d" + Reset, codeSecret[0], codeSecret[1], codeSecret[2], codeSecret[3]));
			
		}
		if(win == true) {
			System.out.println("-".repeat(142));
			System.out.println("-".repeat(142));
			System.out.println("-".repeat(64) + Vert +"Vous avez Gagné"+ Reset + "-".repeat(64));
			System.out.println("-".repeat(142));
			System.out.println("-".repeat(142));
		}
		
		
	}

}
