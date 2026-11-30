record Movie(String title, int minutes) { }

record Series(String title, int seasons) { }

public class HomeScreen {

    static void show(Object item) {
        if (item instanceof Movie m && m.minutes() > 120) {
            System.out.println(m.title() + ": long movie");
        } else if (item instanceof Movie m) {
            System.out.println(m.title() + ": " + m.minutes() + " min");
        } else if (item instanceof Series s) {
            System.out.println(s.title() + ": " + s.seasons() + " seasons");
        } else {
            System.out.println("Not playable");
        }
    }

    static void play(Object item) {
        if (!(item instanceof Movie m)) {
            System.out.println("Only movies start right away");
            return;
        }
        System.out.println("Playing " + m.title());
    }

    public static void main(String[] args) {
        int hour = 21;
        if (hour < 18) {
            System.out.println("Afternoon picks");
        } else {
            System.out.println("Prime time picks");
        }
        show(new Movie("Dune", 155));
        show(new Movie("Soul", 100));
        show(new Series("Dark", 3));
        show("Trailer");
        play(new Movie("Dune", 155));
        play(new Series("Dark", 3));
    }
}
