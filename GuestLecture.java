/**
 * Guest Lecture activity type that overrides CampusActivity.
 *
 * @author Inno Paolo Burgos de Leoz
 * @version 1.0
 */


public class GuestLecture extends CampusActivity {
    private String speakerName;

    
    public GuestLecture(String id, String name, String date, int maxCapacity, String speakerName) {
        super(id, name, date, maxCapacity);
        this.speakerName = speakerName;
    }

    
    // fills in the abstract method to provide workshop specific structure
    @Override
    public String getActivityInfo() {
        return getName() + " ~~ Guest Lecture "
                + "~~ Speaker: " + speakerName
                + " ~~ Date: " + getDate()
                + " ~~ Spots left: " + getFreeSpots();
    }
}