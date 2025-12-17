import java.util.ArrayList;

public class Playlist {
    private String playlistName;
    private ArrayList<song> songList; // list to store songs

    public Playlist(String playlistName) {
        this.playlistName = playlistName;
        this.songList = new ArrayList<>();
    }

    // method to add song to the list [cite: 109]
    public void addSong(song s) {
        songList.add(s);
    }

    // display all songs in console [cite: 112]
    public void showAll() {
        System.out.println("Playlist: " + playlistName);
        for (song s : songList) {
            System.out.println(s.toString());
        }
    }
}