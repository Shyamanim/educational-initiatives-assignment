package exercise_1.behavioural_patterns.iterator;

// Music Playlist
// Use Case: A music player application needs to play songs from a playlist. The playlist might be stored as an ArrayList, a LinkedList, or a custom data structure. The Iterator pattern provides a standard way to loop through the songs one by one, without exposing the internal storage details of the playlist to the client code.


// ---Main.java ---
public class Main {
    public static void main(String[] args) {
        Playlist myPlaylist = new Playlist();
        myPlaylist.addSong(new Song("Bohemian Rhapsody", "Queen"));
        myPlaylist.addSong(new Song("Stairway to Heaven", "Led Zeppelin"));
        myPlaylist.addSong(new Song("Hotel California", "Eagles"));

        System.out.println("Playing songs from playlist:");
        
        IIterator iterator = myPlaylist.createIterator();
        while (iterator.hasNext()) {
            Song currentSong = iterator.next();
            System.out.println("Now Playing: " + currentSong);
        }
    }
}