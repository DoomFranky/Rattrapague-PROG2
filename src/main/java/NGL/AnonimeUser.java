package NGL;

public class AnonimeUser extends User{
    public AnonimeUser(int id){
        super(id);
    }
    @Override
    public String toString(){
        return "OfficialUser: [ "+getId()+" ]";
    }
}
