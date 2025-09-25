import java.io.File;

public class Server {
    private String name;

    public Server(String name) {
        this.name = name; // Server name (Primary or Backup)
    }

    // Save file on server, simulating random failure
    public void save(File file) throws Exception {
        if (Math.random() < 0.1) { // 10% chance of failure
            throw new Exception(name + " server failed to save the file!");
        }
        System.out.println("File saved to " + name + " server successfully.");
    }
}