import java.util.*;

public class cafefinder {

    // Method to calculate distance using Haversine Formula
    static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Earth radius in km

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2)
                * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Sample cafes with coordinates (simulated)
        ArrayList<Cafe> cafes = new ArrayList<>();
        cafes.add(new Cafe("Cafe Aroma", 28.5245, 77.2066));   // Saket
        cafes.add(new Cafe("Brew House", 28.6315, 77.2167));   // CP
        cafes.add(new Cafe("Coffee Corner", 28.6512, 77.1908)); // Karol Bagh
        cafes.add(new Cafe("Bean Street", 28.5649, 77.2341));   // Lajpat Nagar

        System.out.print("Enter your latitude: ");
        double userLat = sc.nextDouble();

        System.out.print("Enter your longitude: ");
        double userLon = sc.nextDouble();

        System.out.println("\nNearby Cafes:");

        // Map to store cafe and distance
        Map<String, Double> distanceMap = new HashMap<>();

        for (Cafe c : cafes) {
            double distance = calculateDistance(userLat, userLon, c.latitude, c.longitude);
            distanceMap.put(c.name, distance);
        }

        // Sort cafes by distance
        distanceMap.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry ->
                        System.out.printf("%s - %.2f km away%n", entry.getKey(), entry.getValue())
                );
    }
}
