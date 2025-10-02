package exercise_1.behavioural_patterns.iterator;

import java.util.ArrayList;
import java.util.List;

// --- Concrete Aggregate: Playlist.java ---
public class Playlist implements IPlaylist {
    private List<Song> songs = new ArrayList<>();

    public void addSong(Song song) {
        songs.add(song);
    }

    @Override
    public IIterator createIterator() {
        return new PlaylistIterator(this);
    }

    // Inner class for the iterator
    private class PlaylistIterator implements IIterator {
        private Playlist playlist;
        private int currentIndex = 0;

        public PlaylistIterator(Playlist playlist) {
            this.playlist = playlist;
        }

        @Override
        public boolean hasNext() {
            return currentIndex < playlist.songs.size();
        }

        @Override
        public Song next() {
            if (!hasNext()) {
                return null;
            }
            Song song = playlist.songs.get(currentIndex);
            currentIndex++;
            return song;
        }
    }
}