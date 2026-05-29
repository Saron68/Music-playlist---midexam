public class Song extends Media{
    private String artist;
    public Song(String title, int time, String artist){
        super(title, time);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
    @Override
    public void playmusic(){//
        System.out.println("Playing Song: " + getTitle() + " by " + artist);
    }
    @Override
    public void displayInfo(){
        System.out.println("Song Title:-" + getTitle());
        System.out.println("Artist:-" + artist);
        System.out.println("Time:-" + getTime() + " minutes");
    }
}
