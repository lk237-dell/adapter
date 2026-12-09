package codemodifie;

public class Triangle {
    public float base;
    public float hauteur;
    public float cote1;
    public float cote2;

    public Triangle(float base, float hauteur, float cote1, float cote2) {
        this.base = base;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float Aire() {
        return base * hauteur / 2;
    }

    public float périmètre() {
        return base + cote1 + cote2;
    }
}