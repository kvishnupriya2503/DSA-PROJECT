package Netflix;
import java.util.*;
import java.io.*;

public class Catalog {

    ArrayList<Movie> movies = new ArrayList<>();

    public void loadFromCSV(String file)
    {
        try
        {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            br.readLine(); // skip header

            while((line = br.readLine()) != null)
            {
                String[] data = line.split(",");

                String title = data[0];
                String hero = data[1];
                String heroine = data[2];
                String genre = data[3];
                String language = data[4];
                double rating = Double.parseDouble(data[5]);

                movies.add(new Movie(title,hero,heroine,genre,language,rating));
            }

            br.close();
        }
        catch(Exception e)
        {
            System.out.println("Error reading CSV file");
        }
    }

    public ArrayList<Movie> getAllMovies()
    {
        return movies;
    }

    public void searchByHero(String hero)
    {
        boolean found = false;

        for(Movie m : movies)
        {
            if(m.hero.equalsIgnoreCase(hero))
            {
                System.out.println(m);
                found = true;
            }
        }

        if(!found)
        {
            System.out.println("No movies found");
        }
    }

    public void searchByHeroine(String heroine)
    {
        boolean found = false;

        for(Movie m : movies)
        {
            if(m.heroine.equalsIgnoreCase(heroine))
            {
                System.out.println(m);
                found = true;
            }
        }

        if(!found)
        {
            System.out.println("No movies found");
        }
    }

    public void searchByGenre(String genre)
    {
        boolean found = false;

        for(Movie m : movies)
        {
            if(m.genre.equalsIgnoreCase(genre))
            {
                System.out.println(m);
                found = true;
            }
        }

        if(!found)
        {
            System.out.println("No movies found");
        }
    }

    public void searchByLanguage(String language)
    {
        boolean found = false;

        for(Movie m : movies)
        {
            if(m.language.equalsIgnoreCase(language))
            {
                System.out.println(m);
                found = true;
            }
        }

        if(!found)
        {
            System.out.println("No movies found");
        }
    }
}