public class ResumeWatching {

    public static void main(String[] args) {
        int[][] watched = {{45, 45, 45}, {45, 12, 0}, {0, 0}};
        int finished = 0;
        for (int[] season : watched) {
            for (int minutes : season) {
                if (minutes < 45) continue;
                finished++;
            }
        }
        System.out.println("Finished episodes: " + finished);
        RESUME: for (int s = 0; s < watched.length; s++) {
            for (int e = 0; e < watched[s].length; e++) {
                if (watched[s][e] == 45) continue;
                System.out.println("Resume S" + (s + 1) + "E" + (e + 1));
                break RESUME;
            }
        }
        int[] next = resumeAt(watched);
        System.out.println("From the method: S" + next[0] + "E" + next[1]);
    }

    static int[] resumeAt(int[][] watched) {
        for (int s = 0; s < watched.length; s++) {
            for (int e = 0; e < watched[s].length; e++) {
                if (watched[s][e] < 45) return new int[] {s + 1, e + 1};
            }
        }
        return null;
    }
}
