import java.util.List;

public class TopPicks {

    public static void main(String[] args) {
        String[] top = {"Orbit", "Harbor", "Echo"};
        System.out.println("Top picks of the week:");
        for (int i = 0; i < top.length; i++) {
            System.out.println((i + 1) + ". " + top[i]);
        }
        System.out.println("Countdown:");
        for (int i = top.length - 1; i >= 0; i--) {
            System.out.println("#" + (i + 1) + " " + top[i]);
        }
        List<Integer> runtimes = List.of(112, 48, 95);
        int total = 0;
        for (int minutes : runtimes) {
            total += minutes;
        }
        System.out.println("Total watch time: " + total + " min");
    }
}
