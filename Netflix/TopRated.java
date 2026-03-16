package Netflix;
import java.util.*;

public class TopRated {

    PriorityQueue<Movie> pq = new PriorityQueue<>(
            (a,b) -> Double.compare(b.rating,a.rating)
    );

    public void addAllMovies(ArrayList<Movie> movies)
    {
        for(Movie m : movies)
        {
            pq.add(m);
        }
    }

    public void showTopRated()
    {
        PriorityQueue<Movie> temp = new PriorityQueue<>(pq);

        System.out.println("Top Rated Movies:");

        while(!temp.isEmpty())
        {
            System.out.println(temp.poll());
        }
    }
}