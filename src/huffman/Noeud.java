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

	public void fournitCodes(Map<Character, String> m, String prefixe) {
		this.gauche.fournitCodes(m, prefixe + "0");
		this.droit.fournitCodes(m, prefixe + "1");
	}

	@Override
	public Character getNextChar(String s) throws FinDeTexteInattendueException {
	    if (s == null || s.isEmpty()) {
	        throw new FinDeTexteInattendueException();
	    }

	    char prm = s.charAt(0);
	    if (prm == '0') {
	        return this.gauche.getNextChar(s.substring(1));
	    } else if (prm == '1') {
	        return this.droit.getNextChar(s.substring(1));
	    } else {
	        throw new FinDeTexteInattendueException();
	    }
	}

	public int hauteur() {
		return 1 + Math.max(this.gauche.hauteur(), this.droit.hauteur());
	}
	public NoeudAbstrait getGauche() {
		return this.gauche;
	}

	public NoeudAbstrait getDroit() {
		return this.droit;
	}

	
	
}
