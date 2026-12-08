package hust.soict.computerscience.test.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        cart.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        cart.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Animation", "Aladin", 18.99f);
        cart.addMedia(dvd3);

        cart.print();

        System.out.println("--- Search by ID ---");
        cart.searchById(dvd2.getId());
        cart.searchById(999);

        System.out.println("--- Search by Title ---");
        cart.searchByTitle("Lion");
        cart.searchByTitle("Avatar");

        System.out.println("--- Sort by Title then Cost ---");
        cart.sortByTitleCost();
        cart.print();

        System.out.println("--- Sort by Cost then Title ---");
        cart.sortByCostTitle();
        cart.print();
    }
}
