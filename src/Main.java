import java.util.*;
import java.util.stream.*;
import java.util.regex.*;


class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + "(" + capacity + ")";
    }
}

class PassengerBogie extends Bogie {
    public PassengerBogie(String name, int capacity) throws InvalidCapacityException {
        super(name, capacity);
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }
    }
}

class GoodsBogie {
    String type;
    String cargo;

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return type + "(" + cargo + ")";
    }
}

public class Main {

    static List<String> trainConsist = new ArrayList<>();
    static Set<String> bogieIds = new HashSet<>();
    static LinkedList<String> orderedConsist = new LinkedList<>();
    static LinkedHashSet<String> formationSet = new LinkedHashSet<>();
    static Map<String, Integer> bogieCapacityMap = new HashMap<>();
    static List<PassengerBogie> passengerBogies = new ArrayList<>();
    static List<GoodsBogie> goodsBogies = new ArrayList<>();

    public static void main(String[] args) throws InvalidCapacityException {

        System.out.println("=== Train Consist Management App ===\n");

        useCase1_InitTrain();
        useCase2_PassengerBogies();
        useCase3_UniqueBogieIDs();
        useCase4_OrderedConsist();
        useCase5_LinkedHashSetFormation();
        useCase6_BogieCapacityMapping();
        useCase7_SortBogiesByCapacity();
        useCase8_FilterPassengerBogies();
        useCase9_GroupBogiesByType();
        useCase10_TotalSeats();
        useCase11_ValidateTrainAndCargoCodes();
        useCase12_SafetyCompliance();
        useCase13_PerformanceComparison();
        useCase14_HandleInvalidBogieCapacity();
    }

    public static void useCase1_InitTrain() {
        System.out.println("----- UC1: Initialize Train -----");
        System.out.println("Train initialized. Initial bogie count: " + trainConsist.size() + "\n");
    }

    public static void useCase2_PassengerBogies() {
        System.out.println("----- UC2: Passenger Bogie Operations -----");
        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("After adding bogies: " + trainConsist);

        trainConsist.remove("AC Chair");
        System.out.println("After removing AC Chair: " + trainConsist);

        if (trainConsist.contains("Sleeper")) System.out.println("Sleeper bogie is present.");
        System.out.println("Final Train Consist: " + trainConsist + "\n");
    }

    public static void useCase3_UniqueBogieIDs() {
        System.out.println("----- UC3: Unique Bogie IDs (HashSet) -----");
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101");
        System.out.println("Bogie IDs (duplicates ignored): " + bogieIds);
        System.out.println("Total unique bogies: " + bogieIds.size() + "\n");
    }

    public static void useCase4_OrderedConsist() {
        System.out.println("----- UC4: Ordered Train Consist (LinkedList) -----");
        orderedConsist.add("Engine");
        orderedConsist.add("Sleeper");
        orderedConsist.add("AC");
        orderedConsist.add("Cargo");
        orderedConsist.add("Guard");

        System.out.println("Initial Train Order: " + orderedConsist);
        orderedConsist.add(2, "Pantry");
        System.out.println("After adding Pantry at position 2: " + orderedConsist);
        orderedConsist.removeFirst();
        orderedConsist.removeLast();
        System.out.println("After removing first and last: " + orderedConsist + "\n");
    }

    public static void useCase5_LinkedHashSetFormation() {
        System.out.println("----- UC5: Train Formation (LinkedHashSet) -----");
        formationSet.add("Engine");
        formationSet.add("Sleeper");
        formationSet.add("Cargo");
        formationSet.add("Guard");
        formationSet.add("Sleeper");
        System.out.println("Final Train Formation (No duplicates, ordered): " + formationSet + "\n");
    }

    public static void useCase6_BogieCapacityMapping() {
        System.out.println("----- UC6: Bogie Capacity Mapping (HashMap) -----");
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 54);
        bogieCapacityMap.put("First Class", 24);

        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println(entry.getKey() + " → Capacity: " + entry.getValue());
        }
        System.out.println();
    }

    public static void useCase7_SortBogiesByCapacity() throws InvalidCapacityException {
        System.out.println("----- UC7: Sort Passenger Bogies by Capacity -----");
        passengerBogies.add(new PassengerBogie("Sleeper", 72));
        passengerBogies.add(new PassengerBogie("AC Chair", 54));
        passengerBogies.add(new PassengerBogie("First Class", 24));

        passengerBogies.sort(Comparator.comparingInt(b -> b.capacity));
        System.out.println("Sorted Passenger Bogies by Capacity: " + passengerBogies + "\n");
    }

    public static void useCase8_FilterPassengerBogies() {
        System.out.println("----- UC8: Filter Passenger Bogies Using Streams -----");
        List<PassengerBogie> highCapacity = passengerBogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());
        System.out.println("Passenger Bogies with capacity > 60: " + highCapacity + "\n");
    }

    public static void useCase9_GroupBogiesByType() {
        System.out.println("----- UC9: Group Bogies by Type -----");
        Map<String, List<PassengerBogie>> grouped = passengerBogies.stream()
                .collect(Collectors.groupingBy(b -> b.name));
        System.out.println("Grouped Bogies by Type: " + grouped + "\n");
    }

    public static void useCase10_TotalSeats() {
        System.out.println("----- UC10: Count Total Seats in Train -----");
        int totalSeats = passengerBogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);
        System.out.println("Total Seating Capacity: " + totalSeats + "\n");
    }

    public static void useCase11_ValidateTrainAndCargoCodes() {
        System.out.println("----- UC11: Validate Train ID & Cargo Codes -----");
        String trainID = "TRN-1234";
        String cargoCode = "PET-AB";

        boolean validTrainID = Pattern.matches("TRN-\\d{4}", trainID);
        boolean validCargoCode = Pattern.matches("PET-[A-Z]{2}", cargoCode);

        System.out.println("Train ID " + trainID + " valid? " + validTrainID);
        System.out.println("Cargo Code " + cargoCode + " valid? " + validCargoCode + "\n");
    }

    public static void useCase12_SafetyCompliance() {
        System.out.println("----- UC12: Safety Compliance Check for Goods Bogies -----");
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Rectangular", "Coal"));

        boolean safe = goodsBogies.stream().allMatch(b -> {
            if (b.type.equals("Cylindrical")) return b.cargo.equals("Petroleum");
            return true;
        });

        System.out.println("Train Safety Compliant? " + safe + "\n");
    }

    public static void useCase13_PerformanceComparison() {
        System.out.println("----- UC13: Performance Comparison (Loops vs Streams) -----");
        List<PassengerBogie> largeList = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            try {
                largeList.add(new PassengerBogie("Bogie" + i, 50 + i % 50));
            } catch (InvalidCapacityException e) {}
        }

        long startLoop = System.nanoTime();
        List<PassengerBogie> loopFiltered = new ArrayList<>();
        for (PassengerBogie b : largeList) if (b.capacity > 60) loopFiltered.add(b);
        long endLoop = System.nanoTime();

        long startStream = System.nanoTime();
        List<PassengerBogie> streamFiltered = largeList.stream().filter(b -> b.capacity > 60).collect(Collectors.toList());
        long endStream = System.nanoTime();

        System.out.println("Loop Filter Time: " + (endLoop - startLoop) + " ns");
        System.out.println("Stream Filter Time: " + (endStream - startStream) + " ns\n");
    }

    public static void useCase14_HandleInvalidBogieCapacity() {
        System.out.println("----- UC14: Handle Invalid Bogie Capacity (Custom Exception) -----");
        try {
            PassengerBogie invalidBogie = new PassengerBogie("Invalid", -10);
        } catch (InvalidCapacityException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        System.out.println("Valid Passenger Bogies can still be created.\n");
    }
}