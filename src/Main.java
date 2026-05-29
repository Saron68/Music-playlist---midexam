public class Main {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();

        Song Song1 = new Song("Washed " ,4," Elevetion Worships");
        Song Song2 = new Song("Holy Forever ",5, " Chris Tomlin");

        Podcast podcast1 = new Podcast("Wechew Good ",60," Beki,Yoni,Mahi");
        Podcast podcast2 = new Podcast("Coffee on Ice ",35," Sadie Robertson");

        library.addMedia(Song1);
        library.addMedia(Song2);
        library.addMedia(podcast1);
        library.addMedia(podcast2);

        library.showAllMedia();
         //method overloading
        Song1.displayInfo(true);

    }
}