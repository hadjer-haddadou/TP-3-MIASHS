package huffman;
import java.util.Map;

public abstract class NoeudAbstrait implements Comparable<NoeudAbstrait>  {

	 private int poids;
	 
	 public NoeudAbstrait(int poids) {
		 this.poids=poids;
	 }
	 
	 public NoeudAbstrait() {
		 this.poids = 0;
	 }
	 
	 public int getPoids() {
		 return this.poids;
	 }
	 
	 public int compareTo(NoeudAbstrait n) {
		 return Integer.compare(this.poids, n.poids);
	 }
	 
	 public abstract void fournitCodes(Map<Character, String> m, String prefixe);
	 public abstract Character getNextChar(String s) {
		 
	throws FinDeTexteInattendueException;
	 }
	 public abstract int hauteur();
	}
}
