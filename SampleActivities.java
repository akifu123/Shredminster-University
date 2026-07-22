import java.util.ArrayList;




public class SampleActivities {
    private ArrayList<CampusActivity> activities= new ArrayList<>();
     public SampleActivities(){
         activities.add(new Workshop(
                 "ACT01",
                 "Shred Lab: Lead Guitar Mastery",
                 "04-06-2026",
                 20,
                 "Lead Guitar"

                 ));
         activities.add(new SportsActivity (
                 "ACT02",
                 "Shredding Zone: The battle of Shred Gods",
                 "07-07-2026",
                 20,
                 "3"

         ));
         activities.add(new SportsActivity(
                 "ACT03",
                 "ShredArena Championship",
                 "020-07-2026",
                 20,
                 "3"

         ));
     }

     public ArrayList<CampusActivity> getActivities(){
         return new ArrayList<>(this.activities);
     }

}
