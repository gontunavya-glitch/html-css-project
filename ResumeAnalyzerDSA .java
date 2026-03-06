import java.util.*;

public class ResumeAnalyzerDSA {

    // ---------- Linear Search ----------
    static int linearSearch(String arr[], String key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    // ---------- Binary Search ----------
    static int binarySearch(String arr[], String key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            int res = key.compareTo(arr[mid]);

            if (res == 0)
                return mid;

            if (res > 0)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    // ---------- Bubble Sort ----------
    static void bubbleSort(String arr[]) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Resume Analyzer using DSA ===");

        // Resume skills input
        String skills[] = {"Java", "DSA"};

        // ---------- Sorting ----------
        bubbleSort(skills);

        System.out.println("\nSorted Skills:");
        for (String s : skills)
            System.out.println(s);

        // ---------- Linear Search ----------
        System.out.print("\nEnter skill to search (Linear Search): ");
        String key = sc.next();

        int result = linearSearch(skills, key);

        if (result != -1)
            System.out.println("Skill Found at position " + result);
        else
            System.out.println("Skill Not Found");

        // ---------- Binary Search ----------
        int result2 = binarySearch(skills, key);

        if (result2 != -1)
            System.out.println("Skill Found using Binary Search");
        else
            System.out.println("Skill Not Found");

        // ---------- Stack ----------
        Stack<String> stack = new Stack<>();

        stack.push("Java");
        stack.push("DSA");

        System.out.println("\nTop Skill in Stack: " + stack.peek());

        stack.pop();

        System.out.println("After Pop Top Skill: " + stack.peek());

        // ---------- Queue ----------
        Queue<String> queue = new LinkedList<>();

        queue.add("Resume1");
        queue.add("Resume2");
        queue.add("Resume3");

        System.out.println("\nProcessing: " + queue.poll());
        System.out.println("Next Resume: " + queue.peek());

        // ---------- Hashing ----------
        HashMap<String, Integer> skillMap = new HashMap<>();

        skillMap.put("Java", 5);
        skillMap.put("DSA", 5);

        System.out.println("\nJava Rating: " + skillMap.get("Java"));

        if (skillMap.containsKey("DSA"))
            System.out.println("DSA Skill Found in HashMap");

        // ---------- Priority Queue ----------
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(80);
        pq.add(95);
        pq.add(70);
        pq.add(90);

        System.out.println("\nTop Resume Score: " + pq.peek());

        sc.close();
    }
}