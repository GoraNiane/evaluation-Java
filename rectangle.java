public class Rectangle {
    private double longueur, largeur;
    private PointR2 origine;

    public Rectangle(PointR2 origine, double longueur, double largeur) {
        this.origine = origine;
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public double perimetre() {
        return 2 * (longueur + largeur);
    }

    public double surface() {
        return longueur * largeur;
    }

    public void symetrie() {
        origine = new PointR2(-origine.getX(), -origine.getY());
    }

    public boolean contient(PointR2 p) {
        return p.getX() >= origine.getX() && p.getX() <= origine.getX() + longueur
            && p.getY() >= origine.getY() && p.getY() <= origine.getY() + largeur;
    }
}
