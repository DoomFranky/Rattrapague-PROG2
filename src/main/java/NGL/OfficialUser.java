package NGL;

public class OfficialUser extends AnonimeUser{
    private final String lastName;
    private final String fisrtName;
    private final String email;

    public OfficialUser (int id,String lastName,String firstName, String email){
        super(id);
        this.lastName = lastName;
        this.fisrtName = firstName;
        this.email = email;
    }
    public String GetLastName(){
        return this.lastName;
    }
    public String GetFirstName(){
        return this.fisrtName;
    }
    public String GetEmail(){
        return this.email;
    }
}
