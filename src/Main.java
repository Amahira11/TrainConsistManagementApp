import java.util.*;

public class Main {

    static List<String> trainConsist = new ArrayList<>();
    static Set<String> bogieIds = new HashSet<>();
    static LinkedList<String> orderedConsist = new LinkedList<>();
    static LinkedHashSet<String> formationSet = new LinkedHashSet<>();
    static Map<String, Integer> bogieCapacityMap = new HashMap<>();

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===\n");

        useCase1_InitTrain();
        useCase2_PassengerBogies();
        useCase3_UniqueBogieIDs();
        useCase4_OrderedConsist();
        useCase5_LinkedHashSetFormation();
        useCase6_BogieCapacityMapping();

    }

    public static void useCase1_InitTrain() {

        System.out.println("----- UC1: Initialize Train -----");

        System.out.println("Train initialized.");
        System.out.println("Initial bogie count: " + trainConsist.size());

        System.out.println();
    }

    public static void useCase2_PassengerBogies() {

        System.out.println("----- UC2: Passenger Bogie Operations -----");

        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("After adding bogies:");
        System.out.println(trainConsist);

        trainConsist.remove("AC Chair");

        System.out.println("\nAfter removing AC Chair:");
        System.out.println(trainConsist);

        if (trainConsist.contains("Sleeper")) {
            System.out.println("\nSleeper bogie is present.");
        }

        System.out.println("\nFinal Train Consist:");
        System.out.println(trainConsist);

        System.out.println();
    }

    public static void useCase3_UniqueBogieIDs() {

        System.out.println("----- UC3: Unique Bogie IDs (HashSet) -----");

        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        System.out.println("Bogie IDs (duplicates ignored):");
        System.out.println(bogieIds);

        System.out.println("Total unique bogies: " + bogieIds.size());

        System.out.println();
    }

    public static void useCase4_OrderedConsist() {

        System.out.println("----- UC4: Ordered Train Consist (LinkedList) -----");

        orderedConsist.add("Engine");
        orderedConsist.add("Sleeper");
        orderedConsist.add("AC");
        orderedConsist.add("Cargo");
        orderedConsist.add("Guard");

        System.out.println("Initial Train Order:");
        System.out.println(orderedConsist);

        orderedConsist.add(2, "Pantry");

        System.out.println("\nAfter adding Pantry at position 2:");
        System.out.println(orderedConsist);

        orderedConsist.removeFirst();
        orderedConsist.removeLast();

        System.out.println("\nAfter removing first and last:");
        System.out.println(orderedConsist);

        System.out.println();
    }

    public static void useCase5_LinkedHashSetFormation() {

        System.out.println("----- UC5: Train Formation (LinkedHashSet) -----");

        formationSet.add("Engine");
        formationSet.add("Sleeper");
        formationSet.add("Cargo");
        formationSet.add("Guard");

        formationSet.add("Sleeper");

        System.out.println("Final Train Formation (No duplicates, ordered):");
        System.out.println(formationSet);

        System.out.println();
    }

    public static void useCase6_BogieCapacityMapping() {

        System.out.println("----- UC6: Bogie Capacity Mapping (HashMap) -----");

        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 54);
        bogieCapacityMap.put("First Class", 24);

        System.out.println("Bogie Capacity Details:");

        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println(entry.getKey() + " → Capacity: " + entry.getValue());
        }

        System.out.println();
    }
}