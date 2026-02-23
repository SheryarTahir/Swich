public class Switch {
    public static void main(String[] args) {
        String Day = "Wednesday";

        String result = "";
        result = switch (Day) {
            case "Saturday", "Sunday" -> "6 am"; // instead of -> we use : yield
            case "Monday" -> "8 am";
            default -> "7 am";
        };
        System.out.println(result);
    }
}
