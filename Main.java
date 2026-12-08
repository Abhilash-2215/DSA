import java.util.PriorityQueue;

class Patient implements Comparable<Patient> {
    int id;
    String name;
    int priority;

    Patient(int id, String name, int priority) {
        this.id = id;
        this.name = name;
        this.priority = priority;
    }

    public int compareTo(Patient p) {
        return this.priority - p.priority;
    }
}

public class Main {
    public static void main(String[] args) {

        PriorityQueue<Patient> pq = new PriorityQueue<>();

        pq.add(new Patient(101, "Ravi", 2));
        pq.add(new Patient(102, "Anu", 1));
        pq.add(new Patient(103, "Kiran", 3));

        Patient next = pq.peek();
        System.out.println("Next Patient: " + next.name);

        Patient treated = pq.poll();
        System.out.println("Treated: " + treated.name);

        next = pq.peek();
        System.out.println("Next Patient: " + next.name);
    }
}