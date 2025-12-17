public class Main {
    
    public static void main(String[] args) {
        // creating instances of classes [cite: 111]

        Artist artist1 = new Artist("The Weeknd");
        song song1 = new song("Starboy", 3.50);
        song song2 = new song("Blinding Lights", 3.20);
        song song3 = new song("Starboy", 3.50); // same as song1 for comparison [cite: 112]


        // create playlist and add songs
        Playlist mySongs = new Playlist("My Favorites");
        mySongs.addSong(song1);
        mySongs.addSong(song2);

        // output to console [cite: 112]
        System.out.println("Artist info: " + artist1.getName());
        mySongs.showAll();

        // compare multiple objects [cite: 112]
        System.out.println("\n--- Comparing Objects ---");
        if (song1.getTitle().equals(song3.getTitle())) {
            System.out.println("Result: song1 and song3 have the same title.");
        } else {
            System.out.println("Result: Songs are different.");
        }
    }

}
