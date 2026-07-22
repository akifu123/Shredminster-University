/**
 * Write a description of class StudentParticipant here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class StudentParticipant extends Participant
{
    public StudentParticipant(String participantId, String name){
        super(participantId,name);
    }

    
    //****************************************
    //********** ADDITIONAL CODE *************
    //****************************************
    
    // returns the type of participant as a student
    @Override
    public String getParticipantType(){
        return "Student";
    }
}