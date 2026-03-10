package Game;
import java.util.Scanner;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class DataBase {
	protected String identifiant = null ;
	protected String mdp = null;
	protected String filePath = null;
	protected File file;
	
	public DataBase() {
		String pathFile = identifiant + ".txt";
    	file = new File(pathFile);
    	if(file.exists()) {
    		return ;
    		//MessageBox indiquant que le nom d'utilisateur est pris
    	}
    	else if(!file.exists() && identifiant != null && mdp != null) {
    		try {
    			file.createNewFile();
    			FileWriter writer = new FileWriter(file);
    			BufferedWriter bw = new BufferedWriter(writer);
    			bw.write(identifiant);
    			bw.newLine();
    			bw.write(mdp);
    			bw.newLine();
    			bw.close();
    			writer.close();
    			// Ecrire dans le fichier Mot de passe et Identifiant.
    		}
    		catch (IOException e1) {
    			// Exception non traitée.
    		}
    	}
	}
	
	public void enregistrerPartie() {
		if(file.exists()) {
			try {
				FileWriter writer = new FileWriter(file);
				BufferedWriter bw = new BufferedWriter(writer);
				
			}
			catch(IOException e1) {
				//
			}
		}
	}
	

}
