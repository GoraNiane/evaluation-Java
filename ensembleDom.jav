import java.util.ArrayList;

public class EnsembleDom {
    private ArrayList<Domino> dominos = new ArrayList<>();

    public void ajouter(Domino d) {
        dominos.add(d);
    }

    public void afficher() {
        for (Domino d : dominos) {
            System.out.print(d + " ");
        }
        System.out.println();
    }

    public int taille() {
        return dominos.size();
    }

    public Domino retirer(int index) {
        return dominos.remove(index);
    }
}
