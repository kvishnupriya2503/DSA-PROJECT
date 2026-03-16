package Netflix;

import java.util.*;
import java.io.*;

public class User {

    int userId;
    WatchHistory history = new WatchHistory();

    static String FILE = "users.csv";

    public User(int id)
    {
        this.userId = id;
    }

    public static void registerUser()
    {
        Scanner sc = new Scanner(System.in);

        try
        {
            Random r = new Random();
            int id;

            while(true)
            {
                id = 1000 + r.nextInt(9000);
                boolean exists = false;

                File file = new File(FILE);

                if(file.exists())
                {
                    BufferedReader br = new BufferedReader(new FileReader(FILE));
                    String line;

                    while((line = br.readLine()) != null)
                    {
                        String data[] = line.split(",");

                        if(Integer.parseInt(data[0]) == id)
                        {
                            exists = true;
                            break;
                        }
                    }

                    br.close();
                }

                if(!exists)
                {
                    break;
                }
            }

            System.out.println("Enter Username:");
            String username = sc.nextLine();

            System.out.println("Enter Password:");
            String password = sc.nextLine();

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE,true));

            bw.write(id + "," + username + "," + password);
            bw.newLine();

            bw.close();

            System.out.println("Registration Successful");
            System.out.println("Your User ID: " + id);

        }
        catch(IOException e)
        {
            System.out.println("Error saving user");
        }
    }

    public static int loginUser()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Username:");
        String username = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        try
        {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            while((line = br.readLine()) != null)
            {
                String data[] = line.split(",");

                if(data[1].equals(username) && data[2].equals(password))
                {
                    br.close();
                    System.out.println("Login Successful");
                    System.out.println("Your ID: " + data[0]);
                    return Integer.parseInt(data[0]);
                }
            }

            br.close();
        }
        catch(IOException e)
        {
            System.out.println("Error reading file");
        }

        System.out.println("Invalid login");
        return -1;
    }

    public void userMenu(Catalog catalog, TopRated topRated)
    {
        Scanner sc = new Scanner(System.in);

        while(true)
        {
            System.out.println("\n1 Search by Hero");
            System.out.println("2 Search by Heroine");
            System.out.println("3 Search by Genre");
            System.out.println("4 Search by Language");
            System.out.println("5 Watch Movie");
            System.out.println("6 Show Watch History by ID");
            System.out.println("7 Show Top Rated Movies");
            System.out.println("8 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                    System.out.println("Enter hero name");
                    catalog.searchByHero(sc.nextLine());
                    break;

                case 2:
                    System.out.println("Enter heroine name");
                    catalog.searchByHeroine(sc.nextLine());
                    break;

                case 3:
                    System.out.println("Enter genre");
                    catalog.searchByGenre(sc.nextLine());
                    break;

                case 4:
                    System.out.println("Enter language");
                    catalog.searchByLanguage(sc.nextLine());
                    break;

                case 5:
                    System.out.println("Enter movie title:");
                    String movie = sc.nextLine();
                    history.addHistory(userId, movie);
                    System.out.println("Watching " + movie);
                    break;

                case 6:
                    System.out.println("Enter User ID:");
                    int id = sc.nextInt();
                    history.showHistoryById(id);
                    break;

                case 7:
                    topRated.showTopRated();
                    break;

                case 8:
                    return;
            }
        }
    }
}