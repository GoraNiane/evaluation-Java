public class Domino {
    private int gauche, droite;

    public Domino(int g, int d) {
        gauche = g;
        droite = d;
    }

    public void rotate() {
        int temp = gauche;
        gauche = droite;
        droite = temp;
    }

    public boolean peutJouerSur(Domino d) {
        return gauche == d.gauche || gauche == d.droite || droite == d.gauche || droite == d.droite;
    }

    public String toString() {
        return "[" + gauche + "|" + droite + "]";
    }
}
