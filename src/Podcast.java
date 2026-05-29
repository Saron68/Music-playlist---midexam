//inheritance from media to podcast
public class Podcast extends Media{
    private String host;//only this class

    public Podcast(String title, int time, String host){//construactor
        super(title, time);
        this.host = host;//left object variable = right parameter
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }
    @Override
    public void playmusic(){
        System.out.println("Playing podcast: " + getTitle() + " Hosted by " + host);
    }

    @Override
    public void displayInfo() {
        System.out.println("Podcast Title: " + getTitle());
        System.out.println("Host: " + host);
        System.out.println("Time:" + getTime() + " minutes ");
    }
}
