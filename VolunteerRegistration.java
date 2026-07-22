/**
 * Write a description of class VolunteerRegistration here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */


public class VolunteerRegistration extends Registration
{
    public VolunteerRegistration(Participant participant, CampusActivity activity){
        super(participant, activity);
    }

    public String getRegistrationDetails(){
        return getParticipant().getName() + " registered as volunteer for " + getActivity().getName();
    }
}