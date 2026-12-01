public class BingeWatch {

    public static void main(String[] args) {
        int episodesLeft = 8;
        int minutesLeft = 30;
        int watched = 0;
        while (episodesLeft > 0 && minutesLeft >= 45) {
            watched++;
            episodesLeft--;
            minutesLeft -= 45;
            System.out.println("Episode " + watched + " watched, " + minutesLeft + " min left");
        }
        System.out.println("Stopped after " + watched + " episodes");
        int seconds = 3;
        do {
            System.out.println("Next episode in " + seconds);
            seconds--;
        } while (seconds > 0);
    }
}
