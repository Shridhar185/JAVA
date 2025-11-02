/*
Create a class Photographer with the following attributes:
- id (int)
- name (String)
- specialization (String)
- rating (double)

1. Write getters, setters, and a parameterized constructor in the above-mentioned attribute sequence.


2. Create a class Solution with main method.

Implement two static methods in Solution:

➤ countPhotographersBySpecialization:
- Input: array of Photographer objects, String specialization
- Return: count of photographers matching the specialization (case-insensitive)
- If none found, return 0

➤ getSecondHighestRatedPhotographer:
- Input: array of Photographer objects
- Return: Photographer object with second highest rating
- If multiple photographers have same rating, return the first among them in input order
- If there is no second highest (only one unique rating or fewer than two photographers), return null

Main method tasks:

- Take input as per below format:

Sample Input 1:
4
101
Meera
Wildlife
4.1
102
Raj
Portrait
4.2
103
Anita
wildlife
4.5
104
Veer
Fashion
4.8
Wildlife

Sample Output 1:
Number of photographers in Wildlife: 2
id-103
name-Anita
specialization-wildlife
rating-4.5

Sample Input 2:
4
101
Meera
Wildlife
4.9
102
Raj
Portrait
4.2
103
Anita
Wildlife
4.5
104
Veer
Fashion
4.8
Home Decor

Sample Output 2:
No photographers found for the given specialization.
id-104
name-Veer
specialization-Fashion
rating-4.8
 
*/








import java.util.*;

class Photographer {
    private int id;
    private String name;
    private String specialization;
    private double rating;

    // Parameterized constructor
    public Photographer(int id, String name, String specialization, double rating) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.rating = rating;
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

    public String getSpecialization() {
        return specialization;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getRating() {
        return rating;
    }
    public void setRating(double rating) {
        this.rating = rating;
    }
}

public class Solution9 {

    public static int countPhotographersBySpecialization(Photographer[] photographers, String specialization) {
        int count = 0;
        for (Photographer p : photographers) {
            if (p.getSpecialization().equalsIgnoreCase(specialization)) {
                count++;
            }
        }
        return count;
    }

    public static Photographer getSecondHighestRatedPhotographer(Photographer[] photographers) {
        if (photographers.length < 2) {
            return null;
        }

        double first = Double.NEGATIVE_INFINITY;
        double second = Double.NEGATIVE_INFINITY;

        // Find first highest and second highest ratings
        for (Photographer p : photographers) {
            double rating = p.getRating();
            if (rating > first) {
                second = first;
                first = rating;
            } else if (rating < first && rating > second) {
                second = rating;
            }
        }

        // If second remains NEGATIVE_INFINITY, no second highest exists
        if (second == Double.NEGATIVE_INFINITY) {
            return null;
        }

        // Find the first photographer with the second highest rating in input order
        for (Photographer p : photographers) {
            if (p.getRating() == second) {
                return p;
            }
        }

        return null;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());
        Photographer[] photographers = new Photographer[n];

        for (int i = 0; i < n; i++) {
            int id = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            String specialization = sc.nextLine();
            double rating = Double.parseDouble(sc.nextLine());
            photographers[i] = new Photographer(id, name, specialization, rating);
        }

        String specializationInput = sc.nextLine();

        // Task 1: Count photographers by specialization
        int count = countPhotographersBySpecialization(photographers, specializationInput);
        if (count > 0) {
            System.out.println("Number of photographers in " + specializationInput + ": " + count);
        } else {
            System.out.println("No photographers found for the given specialization.");
        }

        // Task 2: Get second highest rated photographer
        Photographer secondHighest = getSecondHighestRatedPhotographer(photographers);
        if (secondHighest != null) {
            System.out.println("id-" + secondHighest.getId());
            System.out.println("name-" + secondHighest.getName());
            System.out.println("specialization-" + secondHighest.getSpecialization());
            System.out.println("rating-" + secondHighest.getRating());
        } else {
            System.out.println("Second highest rated photographer not available.");
        }

        sc.close();
    }
}

