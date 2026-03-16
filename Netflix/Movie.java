package Netflix;
public class Movie {

    String title;
    String hero;
    String heroine;
    String genre;
    String language;
    double rating;

    public Movie(String title,String hero,String heroine,String genre,String language,double rating)
    {
        this.title = title;
        this.hero = hero;
        this.heroine = heroine;
        this.genre = genre;
        this.language = language;
        this.rating = rating;
    }

    public String toString()
    {
        return title + " | Hero: " + hero + " | Heroine: " + heroine +
                " | Genre: " + genre + " | Language: " + language +
                " | Rating: " + rating;
    }
}