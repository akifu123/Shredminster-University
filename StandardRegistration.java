/**
 * Write a description of class StandardRegistration here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public class StandardRegistration extends Registration
{
    public StandardRegistration(Participant participant, CampusActivity activity){
        super(participant, activity);
    }

    public String getRegistrationDetails(){
        return getParticipant().getName() + " is registered for " + getActivity().getName();
    }

}