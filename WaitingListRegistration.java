/**
 * Write a description of class WaitingListRegistration here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public class WaitingListRegistration extends Registration
{
    public WaitingListRegistration (Participant participant, CampusActivity activity){
        super(participant, activity);
    }

    public String getRegistrationDetails(){
        return getParticipant().getName() + " was added to the waiting list for " + getActivity().getName();
    }
}