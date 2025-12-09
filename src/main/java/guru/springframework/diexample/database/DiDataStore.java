package guru.springframework.diexample.database;

public class DiDataStore implements DataStore{

    private String user;
    private String password;
    private String url;

    public  DiDataStore(String user, String password, String url){

        this.user = user;
        this.password = password;
        this.url = url;
    }

    public String queryDatabase() {
        return "Hello World!";
    }
}