/**
 * Write a description of class Participant here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public abstract class Participant
{
    private final String participantId;
    private String name;

    public Participant(String participantId, String name){
        this.participantId = participantId;
        this.name = name;
    }

    public String getParticipantId(){
        return participantId;
    }

    public String getName(){
        return name;
    }

    
    
    //****************************************
    //********** ADDITIONAL CODE *************
    //****************************************
    
    // returns the type of participant as a string, implemented by each subclass
    public abstract String getParticipantType();
}