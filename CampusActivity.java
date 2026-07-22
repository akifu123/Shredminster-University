/**
 * Abstract class that stores common activity information and
 * represents a campus activity.
 *
 * @author Inno Paolo Burgos de Leoz
 * @version 1.0
 */


public abstract class CampusActivity implements Comparable {
    private final String id;
    private String name;
    private String date;
    private int maxCapacity;
    private int participants = 0; // initial participants of newly created activities always zero!


    public CampusActivity(String id, String name, String date, int maxCapacity) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.maxCapacity = maxCapacity;
    }


    // to be implemented by different activity type classes
    public abstract String getActivityInfo();


    // overrides 
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (!(o instanceof CampusActivity)) return false;

        // convert parameter 'o' to (CampusActivity) to get access to id field
        CampusActivity otherObject = (CampusActivity) o;
        return id.equals(otherObject.id);
    }


    // based on id to match our equals() method
    // uses the built in hash code for string
    // ensures equal objects produce the same hash code.
    @Override
    public int hashCode() {
        return id.hashCode();
    }


    // sort activities by date, earliest first
    @Override
    public int compareTo(Object o) {
        CampusActivity otherActivity = (CampusActivity) o;
        return this.date.compareTo(otherActivity.date);
    }


    // increments activity participants by 1
    public void incrementEnrollment() {
        participants++;
    }


    // returns how many spots are still open
    public int getFreeSpots() {
        int spots = maxCapacity - participants;
        return spots;
    }


    // returns a readable string in the format: Activity Name (Date)
    @Override
    public String toString() {
        return name + " (" + date + ")";
    }


    // getters
    public String getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getParticipants() {
        return participants;
    }
}

