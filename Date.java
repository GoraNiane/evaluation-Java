public class MaDate {
    private int jour, mois, annee;

    public MaDate(int j, int m, int a) {
        this.jour = j;
        this.mois = m;
        this.annee = a;
    }

    public boolean estBissextile() {
        return (annee % 4 == 0 && annee % 100 != 0) || (annee % 400 == 0);
    }

    public int nbJoursMois() {
        int[] jours = {31, (estBissextile() ? 29 : 28), 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        return jours[mois - 1];
    }

    public boolean avant(MaDate d) {
        if (annee < d.annee) return true;
        if (annee == d.annee && mois < d.mois) return true;
        return annee == d.annee && mois == d.mois && jour < d.jour;
    }

    public String toString() {
        return jour + "/" + mois + "/" + annee;
    }
}
