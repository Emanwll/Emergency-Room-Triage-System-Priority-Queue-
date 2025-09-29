package labexam;
import java.util.*;
	
	class Patient implements Comparable<Patient> {
		
			private String name;
			private int priority;
			private String conditions;
			private String arrivalTime;

			
	public Patient (String name, int priority, String conditions, String arrivalTime)	
	{
		this.name = name;
		this.priority = priority;
		this.conditions = conditions;
		this.arrivalTime = arrivalTime;
	}
	@Override
	public int compareTo(Patient other) {
		// TODO Auto-generated method stub
		
        if (this.priority != other.priority) {
            return Integer.compare(this.priority, other.priority);
	}
        return this.arrivalTime.compareTo(other.arrivalTime);
        	
	}
	
	@Override
    public String toString() {
        return "[P" + this.priority + "]" + this.name + " - " + this.conditions + " (" + this.arrivalTime + ")";

	}
	
}
	
	class ETQueue {
	    private PriorityQueue<Patient> queue;

	    public ETQueue() {
	        queue = new PriorityQueue<>();
	    }
	    
	    public void arrive(String name, int priority, String condition, String time) {
	        Patient p = new Patient(name, priority, condition, time);
	        queue.add(p);
}
	
	    public void treatNext() {
	        if (queue.isEmpty()) {
	            System.out.println("No patients to treat.");
	        } else {
	            System.out.println("\nTreating patient now...");
	            Patient treated = queue.poll();
	            System.out.println("Treated: " + treated);
	        }
	    }

	    public void displayQueue() {
	        System.out.println("\n--- UPDATED QUEUE ---");
	        System.out.println("Patients Waiting: " + queue.size());
	        
	        List<Patient> list = new ArrayList<>(queue);
	        Collections.sort(list);

	        int index = 1;
	        for (Patient p : list) {
	            System.out.println(" " + index + ". " + p);
	            index++;
	        }
	    }
	    
	    public class cceexam2 {
	        public static void main(String[] args) {
	            ETQueue et = new ETQueue();

	            et.arrive("Pedro Cruz", 1, "Head injury - NOW UNCONSCIOUS ⚠️", "23:52");
	            et.arrive("Carlos Mendoza", 2, "Compound fracture - leg", "23:50");
	            et.arrive("Lisa Wang", 2, "Severe asthma attack", "23:56");
	            et.arrive("Maria Santos", 3, "Deep laceration on arm", "23:48");
	            et.arrive("Ana Lim", 4, "Sprained ankle", "23:49");

	            et.displayQueue();
	            et.treatNext();
	            et.displayQueue();
	        }
	    }
	}
	 	    

