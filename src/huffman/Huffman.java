package huffman;
import java.util.Map;
import java.util.HashMap;

public class Huffman {

	//calcul des freq de chq char
	//freq char = nb d'occurence / nb total de char du texte 
	// On associe ensuite un code binaire à
	//association de code binaire avec char , les char les plus freq ont un code binaire court  (inverse avec char  moins freq)
	// nous travaillons à partir des nombres d’occurrences plutôt que des fréquences ;
	// chaine de char contenant  0 ou 1 (donc simulation)	

	// ------------------- simplification -------------------------
	// arbre  binaire : noeud non feuille a deux fils , feuille : char du texte 
	// tout les noeuds sont pondéré par le nb d'occurence tot des char associés au sous arbre
	// decmpte des char effectué construction arbre
	// 1 noeud feuille pr chaque char , triées dans la liste dans l'ordre croissant du nb d'occurence de chq char
	// 2 retirer les 2 elem les plus faibles (nb occ faible)
	// 3 constrction un nv noeud de l'arbre ayant pour fils les elements retirés, puis associe  un nb d'occ = somme des nb d'occurence de ces 2 elements
	// 4 placer le nv noeud dans la liste, reste triée
	// 5 on reprend on 2 tant que la liste a au -  elem, quand y'en a 1 seul, = racine de l'arbre 


	// L’arbre de Huffman détermine le code binaire qui est ensuite associé à chaque caractère. Ce code
	// correspond au parcours effectué depuis la racine de l’arbre pour atteindre le caractère:le fils gauche : 0, fils droit 1
	//  un dictionnaire associant un code binaire à chaque caractère pour coder des textes, l’arbre étant surtout utile dans le décodage. 

	// retirer les 2 premiers  de la liste (les plus petits,ordre croissant)




	//renvoie une Map qui associe à chaque caractère le nombre de ses occurrences dans le texte fourni en paramètre.

	private Map<Character, String> dictionnaire;
	private NoeudAbstrait arbre;

	public Huffman(String texte) {
		initArbre(compteCaracteres(texte));
		initDictionnaire();
	}

	private Map<Character, Integer> compteCaracteres(String texte) {
		Map<Character, Integer> comptes = new HashMap<>();

		for (int i = 0; i < texte.length(); i++) {
			char c = texte.charAt(i);
			if (comptes.containsKey(c)) {
				comptes.put(c, comptes.get(c) + 1);
			} else {
				comptes.put(c, 1);
			}
		}

		return comptes;
	} 


	private void initArbre(Map<Character, Integer> comptes) {
		//algo detaillé dans l'énoncé
		ListeTriee liste = new ListeTriee();

		//étape 1
		for (Character c : comptes.keySet()) {
			liste.add(new Feuille(c, comptes.get(c)));
		}
		//étape 2
		while (comptes.size() >= 2) {
			NoeudAbstrait n1 = liste.removeFirst();
			NoeudAbstrait n2 = liste.removeFirst();
			//étape 3
			Noeud parent = new Noeud(n1.getPoids() + n2.getPoids(), n1, n2);
			//étape 4
			liste.add(parent);
		}

	}

	private void initDictionnaire() {
		this.dictionnaire = new HashMap<>();
		if (this.arbre != null) {
			this.arbre.fournitCodes(this.dictionnaire, "");
		}
	}

	public NoeudAbstrait getArbre() {
		return arbre;
	}
	public Map<Character, String> getDictionnaire() {
		return dictionnaire;
	}

	public String code(String texte) throws CaractereInconnuException {
		String res ="";

		for(int i = 0; i<texte.length(); i++) {
			char c = texte.charAt(i);

			if(! this.dictionnaire.containsKey(c)) {
				throw new CaractereInconnuException();
			}
			res = res + this.dictionnaire.get(c);
		}
		return res;
	}


	public String decode(String texte) throws FinDeTexteInattendueException {
		if (this.arbre == null && !texte.isEmpty()) {
			throw new FinDeTexteInattendueException();
		}

		String res = "";
		int i = 0;

		while (i < texte.length()) {
			Character c = this.arbre.getNextChar(texte.substring(i));
			res = res + c;
			i = i + this.dictionnaire.get(c).length();
		}

		return res;
	}
}





