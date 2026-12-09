package codemodifie;

public class AdaptTriangle implements Icarre {
    private Triangle triangle;

    public AdaptTriangle(float cote) {
        triangle = new Triangle(cote, cote, cote, cote);
    }

    @Override
    public float Aire() {
        return triangle.Aire();
    }

    @Override
    public float Périmètre() {
        return triangle.périmètre();
    }
}