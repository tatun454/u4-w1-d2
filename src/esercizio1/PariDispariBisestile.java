package esercizio1;

public class PariDispariBisestile {
    public static boolean stringaPariDispari(String s) {
        return s.length() % 2 == 0;
    }

    public static boolean annoBisestile(int anno) {
        if (anno % 4 != 0) return false;
        if (anno % 100 == 0 && anno % 400 != 0) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(stringaPariDispari("ciao")); // true
        System.out.println(annoBisestile(2024)); // true
        System.out.println(annoBisestile(1900)); // false
    }
}
