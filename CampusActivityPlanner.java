import java.util.*;
import java.util.stream.Collectors;

/**
 * CampusActivityPlanner manages activities and registrations, handling the core functionality of the Campus Activity Planner application.
 *
 * @author (Ahnaf Akif)
 * @version (1.1)
 */


public class CampusActivityPlanner {


    private TreeSet<CampusActivity> activities;
    private ArrayList<Registration> registrations;
    private HashMap<String, CampusActivity> activityMap;



    // sets up all collections and loads sample activities
    public CampusActivityPlanner() {


        activities = new TreeSet<>();
        registrations = new ArrayList<>();
        activityMap = new HashMap<>();

    }

        public void loadActivities(ArrayList<CampusActivity> initialActivities) {
            for (CampusActivity a : initialActivities) {
                this.activities.add(a);
                this.activityMap.put(a.getID(), a);

        }
    }



    public void addActivity(CampusActivity a){
        activities.add(a);

    }

  /*
    public String register(Participant p, CampusActivity a){
        Registration reg = Registration.registerParticipant(p,a);

        if(reg == null) {
            return "Participant already registered";
        }

        return reg.getRegistrationDetails();
    }

    public ArrayList<Registration>
    getRegistrationsForActivity(String id) {

        ArrayList<Registration> result =
                new ArrayList<>();

        for(Registration r :
                Registration.getRegistrations()) {

            if(r.getActivity()
                    .getID()
                    .equals(id)) {

                result.add(r);
            }
        }

        return result;
    }
    */

    // returns all activities as a list, sorted by date via TreeSet
    public ArrayList<CampusActivity> getAllActivities(){

        return new ArrayList<>(activities);
    }





    // looks up a single activity by its id using the HashMap
    public CampusActivity getActivityById(String id) {
        return activityMap.get(id);
    }

    // returns activities sorted alphabetically by name using a Comparator
    // comparator was implemented in CampusActivity
    public ArrayList<CampusActivity> getActivitiesSortedByName() {
        ArrayList<CampusActivity> sorted = new ArrayList<>(activities);
        sorted.sort(Comparator.comparing(CampusActivity::getName));
        return sorted;
    }

    // uses a stream to return only activities that still have spots available
    public ArrayList<CampusActivity> getAvailableActivities() {
        return activities.stream()
                .filter(a -> a.getFreeSpots() > 0)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    // registers a participant for a specific activity
    public String register(Participant p, CampusActivity a) {

        // loop through registrations and check both the participant id and activity id
        for (Registration r : registrations) {
            boolean sameParticipant = r.getParticipant().getParticipantId().equals(p.getParticipantId());
            boolean sameActivity = r.getActivity().getID().equals(a.getID());
            if (sameParticipant && sameActivity) {
                return "You are already registered for " + a.getName();
            }
        }

        // not a duplicate for this activity so go ahead and create the registration
        Registration reg = Registration.createRegistration(p, a);
        registrations.add(reg);
        return reg.getRegistrationDetails();
    }

    // overloaded version that also accepts a note
    public String register(Participant p, CampusActivity a, String comment) {
        for (Registration r : registrations) {
            boolean sameParticipant = r.getParticipant().getParticipantId().equals(p.getParticipantId());
            boolean sameActivity = r.getActivity().getID().equals(a.getID());
            if (sameParticipant && sameActivity) {
                return "You are already registered for " + a.getName();
            }
        }
        // print the note here directly instead of going through Registration
        System.out.println("Registration note for " + p.getName() + ": " + comment);
        Registration reg = Registration.createRegistration(p, a);
        registrations.add(reg);
        return reg.getRegistrationDetails();
    }

    // returns all registrations for a specific activity id
    public ArrayList<Registration> getRegistrationsForActivity(String id) {
        ArrayList<Registration> result = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getActivity().getID().equals(id)) {
                result.add(r);
            }
        }
        return result;
    }

    // uses a stream to count total number of registrations
    public long getTotalRegistrationCount() {
        return registrations.stream().count();
    }
}