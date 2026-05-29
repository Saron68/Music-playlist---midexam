public class Media {
    private String title;
    private int time;

    public Media(String title, int time){
        this.title = title;
        this.time = time;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        if (time > 0){
            this.time = time;
        }

    }
    public void playmusic(){
        System.out.println("Playing...");
    }
    public void displayInfo(){
        System.out.println("Title:-" + title);
        System.out.println("Time:" + time);
    }
    public void displayInfo(boolean detailed) {
        if (detailed) {
            System.out.println("Detailed Media Information");
            System.out.println("Title: " + title);
            System.out.println("Time: " + time + " minutes");
        } else {
            displayInfo();
        }
    }
}
