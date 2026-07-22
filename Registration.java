// import java.util.HashSet;
// import java.util.ArrayList;


/**
 * Write a description of class Registration here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


// NOTE:  Registration no longer has any static collections. 
// It only knows about one registration at a time. All tracking moves to the planner.
public abstract class Registration
{
    private Participant participant;
    private CampusActivity activity;


    public Registration(Participant participant, CampusActivity activity){
        this.participant = participant;
        this.activity = activity;
    }

    public Participant getParticipant() {
        return participant;
    }

    public CampusActivity getActivity() {
        return activity;
    }

    public abstract String getRegistrationDetails();


    
    public static Registration createRegistration(Participant participant, CampusActivity activity){
        if(activity.getFreeSpots() > 0){
            activity.incrementEnrollment();
            
            // organizers get volunteer registration, students get standard
            if (participant instanceof OrganizerParticipant) {
                return new VolunteerRegistration(participant, activity);
            }
        
            return new StandardRegistration(participant, activity);
        }
        return new WaitingListRegistration(participant, activity);
    }


}