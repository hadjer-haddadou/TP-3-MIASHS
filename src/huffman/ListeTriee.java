package huffman;

import java.util.Collection;
import java.util.LinkedList;

public class ListeTriee extends LinkedList<NoeudAbstrait> {

// utilisée pour construire l'arbre, en plus des services de linkedlist, listetriee : maintien les elemnts ordre croissant, 
// utilise compareto definit dans noeudabstrait 
//elems de la listes sont immutable, redefinition de la methode add maintien l'ordre
	
	public ListeTriee() {
        super();
    }

    public ListeTriee(Collection<? extends NoeudAbstrait> c) {
        super();
        this.addAll(c);
    }

    
    public boolean add(NoeudAbstrait n) {
        for (int i = 0; i < this.size(); i++) {
            NoeudAbstrait idx = this.get(i);
            if (n.compareTo(idx) <= 0) {
                super.add(i, n);
                return true;
            }
        }
        return super.add(n);
    }

    // j'ai pas bien compris a quoi nous sert addAll dans ce tp psq en plus dans le cours c dit que c'est optionnel
    public boolean addAll(Collection<? extends NoeudAbstrait> c) {
        boolean modifie = false;
        for (NoeudAbstrait n : c) {
            if (this.add(n)) {
                modifie = true;
            }
        }
        return modifie;
    }
}