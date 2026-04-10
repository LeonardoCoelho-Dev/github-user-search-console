import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;

public class FileGenerator {
    public void jsonGenerator(UserGitHub userGit) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writing = new FileWriter( userGit.login()+".json")){
            gson.toJson(userGit,writing);
        }

    }

    public void txtGenerator(UserGitHub userGit) throws IOException {
        try (FileWriter writing = new FileWriter( userGit.login()+".txt")){
            writing.write(userGit.toString());
        }
    }

}
