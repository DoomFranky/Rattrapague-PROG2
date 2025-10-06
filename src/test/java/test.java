import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import NGL.AnonimeUser;
import NGL.Messague;
import NGL.OfficialUser;
import NGL.Publication;
import NGL.User;


public class test {
    @Test
    public void UserCreated(){
        OfficialUser Randy = new OfficialUser(0, "Raoul", "Randy", "randy@gmail.com");
        AnonimeUser Toi = new AnonimeUser(1);
        Messague OK = new Messague(Toi, 0, "2025/13/02", false,"OK");
        Messague Salut = new Messague(Toi, 1,"2025/13/02", true,"Salut");

        Messague JeTeConnais = new Messague(Randy, 2, "2025/13/02", false,"Je te connais");
        Messague Oui = new Messague(Randy, 3, "2025/13/02", false,"Oui");
        Messague CommentVasTu = new Messague(Randy, 4, "2025/13/02",true,"Comment vas tu ?");
        Messague Bonsoir = new Messague(Randy, 5, "2025/13/02", true, "Bonsoir");

        Publication mesMessagues = new Publication(0, Randy, [OK,JeTeConnais,Oui,Bonsoir]);

        Assertions.assertEquals(mesMessagues.MessagueSender(), [Toi,Randy,Randy,Randy] ,"Devrait donner 1 utilisateur Annonyme et 3 utilisateur inscrit");

    }
}
