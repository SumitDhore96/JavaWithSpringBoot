public class SixSubjectsPercentage {
    public static void main(String[] args) {
        int s1 = 82, s2 = 76, s3 = 89, s4 = 91, s5 = 84, s6 = 78;

        int total = s1 + s2 + s3 + s4 + s5 + s6;
        double percentage = (total / 600.0) * 100;

        System.out.println("Total Marks (out of 600): " + total);
        System.out.println("Percentage: " + percentage + "%");
    }
}