public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }


    public Locker find(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public Locker put(Student student) {
        if (find(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            // "<" (not "<=") keeps the smaller number when sizes are equal
            if (l.isFree() && l.getSize() >= student.getBagSize()
                    && (best == null || l.getSize() < best.getSize())) {
                best = l;
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker l = find(name);
        if (l == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        l.take();
        return l;
    }

    private String line(Locker l, boolean withEmpty) {
        String s = "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
        if (l.isFree()) {
            return s + "free";
        }
        s += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l";
        if (withEmpty) {
            s += ", empty " + l.getEmptySpace() + " l";
        }
        return s;
    }

    public String status() {
        String s = "";
        for (int i = 0; i < count; i++) {
            s += line(lockers[i], false) + "\n";
        }
        return s;
    }

    public String report() {
        String s = "";
        int occupied = 0, freeVol = 0, occVol = 0, bags = 0;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            s += line(l, true) + "\n";
            if (l.isFree()) {
                freeVol += l.getSize();
            } else {
                occupied++;
                occVol += l.getSize();
                bags += l.getOwner().getBagSize();
            }
        }
        s += "Occupied lockers: " + occupied + " of " + count + "\n";
        s += "Free volume: " + freeVol + " l\n";
        s += "Occupied volume: " + occVol + " l (bags " + bags + " l, empty " + (occVol - bags) + " l)\n";
        return s;
    }
}
