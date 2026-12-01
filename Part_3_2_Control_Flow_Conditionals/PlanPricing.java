enum Plan { BASIC, STANDARD, PREMIUM }

public class PlanPricing {

    static double price(Plan plan) {
        return switch (plan) {
            case BASIC -> 7.99;
            case STANDARD -> 12.99;
            case PREMIUM -> {
                System.out.println("4K on");
                yield 17.99;
            }
        };
    }

    static void perks(Plan plan) {
        switch (plan) {
            case PREMIUM: System.out.println("Ultra HD 4K");
            case STANDARD: System.out.println("Full HD");
            case BASIC: System.out.println("Unlimited movies");
        }
    }

    static String label(int screens) {
        return switch (screens) {
            case 1 -> "Solo";
            case 2, 3, 4 -> "Family";
            default -> "Party";
        };
    }

    public static void main(String[] args) {
        System.out.println(price(Plan.BASIC));
        System.out.println(price(Plan.STANDARD));
        System.out.println(price(Plan.PREMIUM));
        perks(Plan.PREMIUM);
        perks(Plan.BASIC);
        System.out.println(label(1) + " " + label(3) + " " + label(6));
    }
}
