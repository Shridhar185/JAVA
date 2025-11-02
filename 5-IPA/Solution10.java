/*
Problem:

Create a class Journalist with the following attributes:
- id (int)
- name (String)
- experience (int) in years
- region (String)

Tasks:

1. Write getters, setters, and a parameterized constructor in the above-mentioned attribute sequence.

2. Create a class Solution with main method.

Implement two static methods in Solution:

➤ findAverageExperienceByRegion:
- Input: array of Journalist objects, String region
- Return: average experience (double) of journalists from the given region (case-insensitive match)
- If no journalist is found from that region, return 0

➤ searchJournalistById:
- Input: array of Journalist objects, int id
- Return: Journalist object having the mentioned id if found; else return null

Main method tasks:

- Take input as per below format:

Sample Input 1:
3
201
Ravi
10
South
202
Leena
6
North
203
Amit
8
South
South
202

Sample Output 1:
Average experience: 9.0
id-202
name-Leena
experience-6
region-North

Sample Input 2:
3
201
Ravi
10
South
202
Leena
6
North
203
Amit
8
South
South
209

Sample Output 2:
Average experience: 9.0
No Journalist found with the given id.


*/











import java.util.*;

class Journalist {
    private int id;
    private String name;
    private int experience;
    private String region;

    // Parameterized constructor
    public Journalist(int id, String name, int experience, String region) {
        this.id = id;
        this.name = name;
        this.experience = experience;
        this.region = region;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getExperience() {
        return experience;
    }
    public void setExperience(int experience) {
        this.experience = experience;
    }
    public String getRegion() {
        return region;
    }
    public void setRegion(String region) {
        this.region = region;
    }
}

public class Solution10 {

    public static double findAverageExperienceByRegion(Journalist[] journalists, String region) {
        int sum = 0;
        int count = 0;

        for (Journalist j : journalists) {
            if (j.getRegion().equalsIgnoreCase(region)) {
                sum += j.getExperience();
                count++;
            }
        }

        if (count == 0) {
            return 0;
        } else {
            return (double) sum / count;
        }
    }

    public static Journalist searchJournalistById(Journalist[] journalists, int id) {
        for (Journalist j : journalists) {
            if (j.getId() == id) {
                return j;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        Journalist[] journalists = new Journalist[n];

        for (int i = 0; i < n; i++) {
            int id = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            int experience = Integer.parseInt(sc.nextLine());
            String region = sc.nextLine();
            journalists[i] = new Journalist(id, name, experience, region);
        }

        String regionInput = sc.nextLine();
        int idInput = Integer.parseInt(sc.nextLine());

        // Task 1: findAverageExperienceByRegion
        double avg = findAverageExperienceByRegion(journalists, regionInput);
        if (avg > 0) {
            System.out.println("Average experience: " + avg);
        } else {
            System.out.println("No Journalist found from the given region.");
        }

        // Task 2: searchJournalistById
        Journalist result = searchJournalistById(journalists, idInput);
        if (result != null) {
            System.out.println("id-" + result.getId());
            System.out.println("name-" + result.getName());
            System.out.println("experience-" + result.getExperience());
            System.out.println("region-" + result.getRegion());
        } else {
            System.out.println("No Journalist found with the given id.");
        }

        sc.close();
    }
}
