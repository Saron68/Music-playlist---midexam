import java.util.ArrayList;//to store many songs and podcasts in one place

public class MusicLibrary {
    private ArrayList<Media> mediaList = new ArrayList<>();//encapsulation

    public void addMedia(Media media){
        mediaList.add(media);
    }
    public void showAllMedia(){//play and display all media
        for (Media media : mediaList){
            media.displayInfo();
            media.playmusic();

            System.out.println("----------");
            // check the first media display it then run it
        }
    }
}
