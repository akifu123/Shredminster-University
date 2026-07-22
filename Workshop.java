/**
 * Workshop activity type that overrides CampusActivity.
 * 
 *
 * @author Inno Paolo Burgos de Leoz
 * @version 1.0
 */


public class Workshop extends CampusActivity {
    private String materialsNeeded;

    
    public Workshop(String id, String name, String date, int maxCapacity, String materialsNeeded) {
        super(id, name, date, maxCapacity);
        this.materialsNeeded = materialsNeeded;
    }

    
    // fills in the abstract method to provide workshop specific structure
    @Override
    public String getActivityInfo() {
        return getName() + " ~~ Workshop "
                + "~~ Date: " + getDate()
                + " ~~ Spots Left: " + getFreeSpots()
                + " ~~ Bring: " + materialsNeeded;
    }
}