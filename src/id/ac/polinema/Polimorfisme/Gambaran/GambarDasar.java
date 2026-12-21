package id.ac.polinema.Polimorfisme.Gambaran;

public class GambarDasar {
    interface Vegetarian { }
    static class Animal { }
    static class Deer extends Animal implements Vegetarian { }
    static class Lion extends Animal { }

    public static void main(String[] args) {
        Deer d = new Deer();
        Lion l = new Lion();

        Animal a = d;
        Animal a2 = l;
        Vegetarian v = d;


        System.out.println("a merujuk objek " + a.getClass().getSimpleName());
        System.out.println("a2 merujuk objek " + a2.getClass().getSimpleName());
        System.out.println("v merujuk objek " + v.getClass().getSimpleName());
    }
}
