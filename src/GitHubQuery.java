import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class GitHubQuery {

    public  UserGitHub userQuery(String user) {

        URI url = URI.create("https://api.github.com/users/" + user);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(url)
                .GET()
                .build();


        try {
            HttpResponse<String> response = HttpClient
                    .newHttpClient()
                    .send(request, HttpResponse.BodyHandlers.ofString());


            if(response.statusCode() == 404) {
                throw new GitUserError("O úsuario que você está tentando procurar não existe.");

            }
            return new Gson().fromJson(response.body(), UserGitHub.class);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }
}
