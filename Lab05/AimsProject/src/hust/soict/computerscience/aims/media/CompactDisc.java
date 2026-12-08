package hust.soict.computerscience.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<Track>();

    public CompactDisc(String title, String category, String artist, float cost) {
        super(category, title, cost);
        this.artist = artist;
    }

    public CompactDisc(String title, String category, String artist, String director, float cost) {
        super(director, category, title, cost);
        this.artist = artist;
    }

    public CompactDisc(int id, String title, String category, String artist, String director, float cost) {
        super(id, title, category, director, 0, cost);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (track == null) {
            return;
        }
        if (tracks.contains(track)) {
            System.out.println("Track \"" + track.getTitle() + "\" is already in the CD.");
            return;
        }
        tracks.add(track);
        System.out.println("Track \"" + track.getTitle() + "\" has been added to CD \"" + getTitle() + "\".");
    }

    public void removeTrack(Track track) {
        if (track == null) {
            return;
        }
        if (!tracks.contains(track)) {
            System.out.println("Track \"" + track.getTitle() + "\" does not exist in the CD.");
            return;
        }
        tracks.remove(track);
        System.out.println("Track \"" + track.getTitle() + "\" has been removed from CD \"" + getTitle() + "\".");
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    @Override
    public void play() {
        if (tracks.isEmpty() || this.getLength() <= 0) {
            System.out.println("The CD \"" + this.getTitle() + "\" cannot be played.");
            return;
        }
        System.out.println("Playing CD: " + this.getTitle() + " - Artist: " + this.artist);
        System.out.println("CD total length: " + this.getLength());
        for (Track track : tracks) {
            track.play();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("CD - ").append(getTitle())
          .append(" - ").append(getCategory())
          .append(" - ").append(artist)
          .append(" - ").append(getDirector())
          .append(" - ").append(getLength())
          .append(": ").append(getCost()).append(" $");
        if (!tracks.isEmpty()) {
            sb.append(" | Tracks: ");
            for (int i = 0; i < tracks.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(tracks.get(i).toString());
            }
        }
        return sb.toString();
    }
}
