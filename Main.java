import java.util.*;
import java.io.*;

class Problem {
    String name, platform, topic, difficulty;

    Problem(String n, String p, String t, String d) {
        name = n;
        platform = p;
        topic = t;
        difficulty = d;
    }

    public String toString() {
        return name + "," + platform + "," + topic + "," + difficulty;
    }
}

public class Main {

    static ArrayList<Problem> list = new ArrayList<>();
    static final String FILE = "data.txt";

    static void loadFromFile() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                list.add(new Problem(p[0], p[1], p[2], p[3]));
            }
            br.close();
        } catch (Exception e) {}
    }

    static void saveToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));
            for (Problem p : list) {
                bw.write(p.toString());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {}
    }

    static void addProblem(Scanner sc) {
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Platform: ");
        String platform = sc.next();
        System.out.print("Topic: ");
        String topic = sc.next();
        System.out.print("Difficulty: ");
        String diff = sc.next();

        list.add(new Problem(name, platform, topic, diff));
        saveToFile();
    }

    static void showAll() {
        for (Problem p : list) {
            System.out.println(p.name + " | " + p.platform + " | " + p.topic + " | " + p.difficulty);
        }
    }

    static void countByTopic() {
        HashMap<String, Integer> map = new HashMap<>();
        for (Problem p : list) {
            map.put(p.topic, map.getOrDefault(p.topic, 0) + 1);
        }
        for (String t : map.keySet()) {
            System.out.println(t + " : " + map.get(t));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadFromFile();

        while (true) {
            System.out.println("\n1.Add  2.Show  3.Count  4.Exit");
            int ch = sc.nextInt();

            if (ch == 1) addProblem(sc);
            else if (ch == 2) showAll();
            else if (ch == 3) countByTopic();
            else break;
        }
    }
}