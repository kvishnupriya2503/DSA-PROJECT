package Netflix;
import java.util.*;

public class Main {

    public static void main(String[] args)
    {

        Catalog catalog = new Catalog();
        TopRated topRated = new TopRated();

        catalog.loadFromCSV("movies.csv");
        topRated.addAllMovies(catalog.getAllMovies());

        Scanner sc = new Scanner(System.in);

        System.out.println("1 Register");
        System.out.println("2 Login");

        int choice = sc.nextInt();
        sc.nextLine();

        int userId = -1;
        String username = null;

        if(choice == 1)
        {
            User.registerUser();
            System.out.println("Please login to continue");
            userId = User.loginUser();
        }
        else if(choice == 2)
        {
            userId = User.loginUser();
        }

        if(userId != -1)
        {
            User user = new User(userId);
            user.userMenu(catalog, topRated);
        }
    }
}