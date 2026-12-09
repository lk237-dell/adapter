package codemodifie;


public class Client {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        //calculer l'aire et le périmètre d'un carré
        Carre carre = new Carre(10);
        System.out.println(carre.Aire());
        System.out.println(carre.Périmètre());

        //calculer l'aire et le périmètre d'un rectangle

        AdaptRectangle adRectangle = new AdaptRectangle(new Rectangle(12, 2));

        System.out.println(" l'aire du rectangle est:" + adRectangle.Aire());
        System.out.println("le périmètre du rectangle est: " + adRectangle.Périmètre());

        //calculer l'aire et le périmètre d'un triangle

        AdaptTriangle adTriangle = new AdaptTriangle(10);

        System.out.println(" l'aire du triangle est:" + adTriangle.Aire());
        System.out.println("le périmètre du triangle est: " + adTriangle.Périmètre());

    }

}