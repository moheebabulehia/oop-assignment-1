import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        LockerRoom room;
        try {
            int n = Integer.parseInt(sc.nextLine().trim());
            room = new LockerRoom(n);
        } catch (Exception e) {
            System.out.println("Error: the first line must be the number of lockers (1 or more)");
            return;
        }
        if (!sc.hasNextLine()) {
            System.out.println("Error: the second line must be the locker sizes");
            return;
        }
        String[] sizes = sc.nextLine().trim().split("\\s+");
        for (String s : sizes) {
            try {
                room.addLocker(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("Error: \"" + s + "\" is not a number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.print(room.status());


        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] w = line.split("\\s+");
            try {
                if (w[0].equals("put") && w.length == 3) {
                    Student st = new Student(w[1], Integer.parseInt(w[2]));
                    Locker l = room.put(st);
                    System.out.println(w[1] + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)");
                } else if (w[0].equals("take") && w.length == 2) {
                    Locker l = room.take(w[1]);
                    System.out.println(w[1] + " took the bag from locker " + l.getNumber());
                } else if (w[0].equals("where") && w.length == 2) {
                    Locker l = room.find(w[1]);
                    if (l == null) {
                        System.out.println("Error: " + w[1] + " has no locker");
                    } else {
                        System.out.println(w[1] + ": locker " + l.getNumber());
                    }
                } else if (w[0].equals("status")) {
                    System.out.print(room.status());
                } else if (w[0].equals("report")) {
                    System.out.print(room.report());
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: the size must be a number");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}