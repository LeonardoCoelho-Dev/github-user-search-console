import java.util.ArrayList;
import java.util.List;

public class UserStorage {

    private List<UserGitHub> userGitList = new ArrayList<>();

    public void addUser(UserGitHub user) {
        userGitList.add(user);
    }

    public List<UserGitHub> listUser() {
        return userGitList;
    }
}
