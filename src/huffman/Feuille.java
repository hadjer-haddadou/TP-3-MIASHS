package huffman;
import java.util.Map;

public class Feuille extends NoeudAbstrait {

	private Character caractere;

	public Feuille(Character c, int poids) {
		super(poids);
		this.caractere=c;
	}
	public void fournitCodes(Map<Character, String> m, String prefixe) {
		if(prefixe.isEmpty()) {
			m.put(this.caractere, "0");
		} else {
			m.put(this.caractere, prefixe);
		}
	}
	
	public Character getNextChar(String s) throws FinDeTexteInattendueException {
		return this.caractere;
	}

	public Character getCaractere() {
		return this.caractere;
	}

	@Override
	public int hauteur() {
		return 0;
	}
}