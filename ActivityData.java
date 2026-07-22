import java.util.ArrayList;


/**
 * Creates the actual activities available to students.
 *
 * @author Inno Paolo Burgos de Leoz
 * @version 1.0
 */


/**public class ActivityData {
    // creates hardcoded activities
    public static ArrayList<CampusActivity> createActivities() {

        ArrayList<CampusActivity> activities = new ArrayList<>();

        // workshop
        Workshop w1 = new Workshop(
                "ACT01",
                "Shred or Be Shred: Extreme Guitar Masterclass",
                "2026-06-01",
                2,
                "one guitar, two hands, zero fear"
        );

        Workshop w2 = new Workshop(
                "ACT02",
                "How to Write a Power Ballad and Ugly Cry on Stage",
                "2026-06-05",
                5,
                "notebook, pen, FRESH TEARS"
        );

        // guest lecture
        GuestLecture g1 = new GuestLecture(
                "ACT03",
                "I Ate a Whole Pizza Before the Gig and You Can Too!!!",
                "2026-06-08",
                3,
                "Jack Black"
        );

        // sports activity
        SportsActivity s1 = new SportsActivity(
                "ACT04",
                "The Annual Air Guitar World Championship of Shredminster",
                "2026-06-14",
                4,
                "solo competitors"
        );

        activities.add(w1);
        activities.add(w2);
        activities.add(g1);
        activities.add(s1);

        return activities;
    }

    // TEMPORARY test method to see on console
    // DELETE THIS if you need a main to test your code
    public static void main(String[] args) {

        System.out.println("=== SHREDMINSTER UNIVERSITY ACTIVITY PLANNER ===");
        System.out.println();
    
        // ── TEST 1: Activities load correctly ──────────────────
        System.out.println("--- TEST 1: Loading Activities ---");
        CampusActivityPlanner planner = new CampusActivityPlanner();
        ArrayList<CampusActivity> allActivities = planner.getAllActivities();
    
        for (CampusActivity a : allActivities) {
            System.out.println(a.getActivityInfo());
            System.out.println("Free spots: " + a.getFreeSpots());
            System.out.println("-----------🎸-----------");
        }
        System.out.println();
    
        // ── TEST 2: Get activity by ID ──────────────────────────
        System.out.println("--- TEST 2: Get Activity By ID ---");
        CampusActivity found = planner.getActivityById("ACT01");
        if (found != null) {
            System.out.println("Found: " + found.getName());
        } else {
            System.out.println("ERROR: activity not found");
        }
        System.out.println();
    
        // ── TEST 3: Sort by name ────────────────────────────────
        System.out.println("--- TEST 3: Activities Sorted By Name ---");
        ArrayList<CampusActivity> byName = planner.getActivitiesSortedByName();
        for (CampusActivity a : byName) {
            System.out.println(a.getName());
        }
        System.out.println();
    
        // ── TEST 4: Register a participant ──────────────────────
        System.out.println("--- TEST 4: Registering a Participant ---");
        Participant student = new StudentParticipant("STU001", "Jack Black");
        CampusActivity target = planner.getActivityById("ACT01");
        String result = planner.register(student, target);
        System.out.println(result);
        System.out.println("Free spots after registration: " + target.getFreeSpots());
        System.out.println();
    
        // ── TEST 5: Duplicate registration blocked ──────────────
        System.out.println("--- TEST 5: Duplicate Registration Blocked ---");
        String duplicate = planner.register(student, target);
        System.out.println(duplicate);
        System.out.println();
    
        // ── TEST 6: Overloaded register with comment ────────────
        System.out.println("--- TEST 6: Register With Comment ---");
        Participant organizer = new OrganizerParticipant("ORG001", "Dio");
        String withComment = planner.register(organizer, target, "needs front row access");
        System.out.println(withComment);
        System.out.println();
    
        // ── TEST 7: Waiting list triggers when full ─────────────
        System.out.println("--- TEST 7: Waiting List ---");
        CampusActivity smallActivity = planner.getActivityById("ACT02");
        // fill up ACT02 completely
        for (int i = 0; i < smallActivity.getMaxCapacity(); i++) {
            Participant filler = new StudentParticipant("FILL" + i, "Filler Student " + i);
            planner.register(filler, smallActivity);
        }
        // this one should go to waiting list
        Participant lateStudent = new StudentParticipant("STU999", "Late Larry");
        String waitingResult = planner.register(lateStudent, smallActivity);
        System.out.println("Late registration result: " + waitingResult);
        System.out.println();
    
        // ── TEST 8: Available activities stream ─────────────────
        System.out.println("--- TEST 8: Available Activities ---");
        ArrayList<CampusActivity> available = planner.getAvailableActivities();
        System.out.println("Activities with spots remaining: " + available.size());
        for (CampusActivity a : available) {
            System.out.println(a.getName() + " - " + a.getFreeSpots() + " spots left");
        }
        System.out.println();
    
        // ── TEST 9: Registrations for a specific activity ───────
        System.out.println("--- TEST 9: Registrations For ACT01 ---");
        ArrayList<Registration> act01Registrations = planner.getRegistrationsForActivity("ACT01");
        System.out.println("Total registrations for ACT01: " + act01Registrations.size());
        for (Registration r : act01Registrations) {
            System.out.println(r.getRegistrationDetails());
        }
        System.out.println();
    
        // ── TEST 10: Total registration count ───────────────────
        System.out.println("--- TEST 10: Total Registration Count ---");
        System.out.println("Total registrations across all activities: "
                + planner.getTotalRegistrationCount());
        System.out.println();
    
        System.out.println("=== ALL TESTS COMPLETE ===");
    }
}
 */