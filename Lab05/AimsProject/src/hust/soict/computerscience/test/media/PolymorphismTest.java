package hust.soict.computerscience.test.media;

import java.util.ArrayList;
import java.util.List;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;

public class PolymorphismTest {
    public static void main(String[] args) {
        List<Media> mediae = new ArrayList<Media>();

        CompactDisc cd = new CompactDisc("Meteora", "Rock", "Linkin Park", "Don Gilmore", 16.50f);
        cd.addTrack(new Track("Numb", 3));
        cd.addTrack(new Track("Faint", 3));

        DigitalVideoDisc dvd = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        Book book = new Book("Effective Java", "Programming", 35.00f);
        book.addAuthor("Joshua Bloch");
        book.setContent("Best practices for Java programming");

        mediae.add(cd);
        mediae.add(dvd);
        mediae.add(book);

        for (Media m : mediae) {
            System.out.println(m.toString());
        }
    }
}
