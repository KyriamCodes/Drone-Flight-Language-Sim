package no.uio.aeroscript.type;

public class Memory {

    //Things for concurrence:
    //if requestStatus is false, no input is being requested,
    // if true, userinput is requested
    protected Boolean requestStatus = false;

    protected String reactionEvent;



    public void inputRequest (){
        requestStatus = true;
    }

    public void clearRequest (){
        requestStatus = false;
    }

    public Boolean getRequestStatus(){
        return requestStatus;
    }

    public void setReactionEvent (String reactionString){
        reactionEvent = reactionString;
    }

    public String getReactionEvent (){
        return reactionEvent;
    }

    public void clearReactionEvent (){
        reactionEvent = null;
    }



}
