package Netflix;

import java.io.*;

public class WatchHistory {

    static String FILE = "watch_history.csv";

    // Save movie to watch history
    public void addHistory(int userId, String movie)
    {
        try
        {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true));

            bw.write(userId + "," + movie);
            bw.newLine();

            bw.close();
        }
        catch(IOException e)
        {
            System.out.println("Error saving watch history.");
        }
    }

    // Display watch history using User ID
    public void showHistoryById(int id)
    {
        boolean found = false;

        try
        {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            System.out.println("Watch History for User ID: " + id);

            while((line = br.readLine()) != null)
            {
                String data[] = line.split(",");

                if(Integer.parseInt(data[0]) == id)
                {
                    System.out.println(data[1]);
                    found = true;
                }
            }

            br.close();

            if(!found)
            {
                System.out.println("No watch history found for this ID.");
            }
        }
        catch(IOException e)
        {
            System.out.println("Watch history file not found.");
        }
    }
}