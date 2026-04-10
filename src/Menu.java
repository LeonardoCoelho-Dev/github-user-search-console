import java.io.IOException;
import java.util.Scanner;

public class Menu {
    Scanner input = new Scanner(System.in);
    private GitHubQuery query = new GitHubQuery();
    private FileGenerator fileGenerator = new FileGenerator();
    private UserStorage storage = new UserStorage();

    public void initializeMenu() {

        while (true) {
            System.out.println("Escolha uma opção: ");
            System.out.println("1 - Buscar usuário.\n");
            System.out.println("2 - Listar usuários já buscados.\n");
            System.out.println("0 - Sair.\n");

           int option = input.nextInt();
           input.nextLine();

            switch (option) {
                case 1:
                    searchUser();
                    break;
                case 2:
                    listUsers();
                    break;
                case 0:
                    System.out.println("Saindo.");
                return;

                default:
                    System.out.println("Essa opção ainda não existe!");
            }
        }
    }

    public void searchUser(){
        System.out.println("Digite o nome do usuario do GitHub: ");
        String username = input.nextLine();

        try{
            UserGitHub user = query.userQuery(username);

            storage.addUser(user);
            fileGenerator.jsonGenerator(user);
            fileGenerator.txtGenerator(user);

            System.out.println(user.login() + " Foi adicionado!\n");
        }catch(GitUserError | IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void listUsers(){
        System.out.println("**Lista de usuarios**");
        for(UserGitHub user : storage.listUser()){
            System.out.println(user.login());
        }
    }
}


