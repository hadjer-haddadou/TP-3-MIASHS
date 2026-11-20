package huffman;
import java.util.Map;

public class Noeud extends NoeudAbstrait {
	
	 private NoeudAbstrait gauche;
	 private NoeudAbstrait droit;
	 
	 public Noeud(int poids, NoeudAbstrait gauche, NoeudAbstrait droit) {
		 super(poids);
		 this.gauche=gauche;
		 this.droit=droit;
	 }
	 
	 public void fournitCodes(Map<Character, String> m, String prefixe) {}
	 public Character getNextChar(String s)throws FinDeTexteInattendueException {}
	 public int hauteur() {}
	}
