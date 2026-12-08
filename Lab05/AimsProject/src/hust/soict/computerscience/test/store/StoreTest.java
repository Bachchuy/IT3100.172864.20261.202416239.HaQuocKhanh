package hust.soict.computerscience.test.store;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        CompactDisc cd1 = new CompactDisc("Hybrid Theory", "Rock", "Linkin Park", 15.50f);
        cd1.addTrack(new Track("In the End", 4));
        Book book1 = new Book("Clean Code", "Programming", 29.99f);
        book1.addAuthor("Robert C. Martin");

        store.addMedia(dvd1);
        store.addMedia(cd1);
        store.addMedia(book1);
        store.print();

        store.removeMedia(cd1);
        store.print();
    }
}
