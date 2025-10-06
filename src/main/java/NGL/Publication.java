package NGL;

import java.util.ArrayList;

public class Publication {
    private final int id;
    private final User user;
    private ArrayList<Messague> messagueList = new ArrayList<Messague>();
    
    public Publication(int id, User user, ArrayList<Messague> messagueList){
        this.id = id;
        this.user = user;
        this.messagueList = messagueList;
    }

    public int GetId(){
        return this.id;
    }
    public User GetUser(){
        return this.user;
    }
    public ArrayList<Messague> GetMessagueList(){
        return this.messagueList;
    }

    public ArrayList<User> MessagueSende(){
        return this.messagueList.stream().map(messagueList);
    }
}
