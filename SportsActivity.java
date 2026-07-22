/**
 * Sports activity type that overrides CampusActivity.
 *
 * @author Inno Paolo Burgos de Leoz
 * @version 1.0
 */


public class SportsActivity extends CampusActivity {
    private String teamSize;

    
    public SportsActivity(String id, String name, String date, int maxCapacity, String teamSize) {
        super(id, name, date, maxCapacity);
        this.teamSize = teamSize;
    }

    
    // fills in the abstract method to provide workshop specific structure
    @Override
    public String getActivityInfo() {
        return getName() + " ~~ Sports ~~ "
                + teamSize
                + " ~~ Date: " + getDate()
                + " ~~ Spots Left: " + getFreeSpots();
    }
}