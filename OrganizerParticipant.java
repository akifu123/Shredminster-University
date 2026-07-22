/**
 * Write a description of class OrganizerParticipant here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrganizerParticipant extends Participant
{
    public OrganizerParticipant(String participantId, String name){
        super(participantId, name);
    }
    
    
    //****************************************
    //********** ADDITIONAL CODE *************
    //****************************************
    
    // returns the type of participant as an organizer
    @Override
    public String getParticipantType(){
        return "Organizer";
    }
}