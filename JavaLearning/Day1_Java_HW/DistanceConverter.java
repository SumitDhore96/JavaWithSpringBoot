public class DistanceConverter {
    public static void main(String[] args) {
        double kilometres = 5.5;
        double metres = kilometres * 1000;
        double centimetres = kilometres * 100000;

        System.out.println("Kilometres: " + kilometres + " km");
        System.out.println("Metres: " + metres + " m");
        System.out.println("Centimetres: " + centimetres + " cm");
    }
}