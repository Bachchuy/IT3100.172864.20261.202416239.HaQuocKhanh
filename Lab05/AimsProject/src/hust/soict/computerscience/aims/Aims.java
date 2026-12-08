package hust.soict.computerscience.aims;

import java.util.Scanner;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class Aims {

    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private static int readChoice(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    private static float readFloat(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Float.parseFloat(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter a valid cost: ");
            }
        }
    }

    private static void initStore(Store store) {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Animation", "Aladin", 18.99f);

        CompactDisc cd = new CompactDisc("Hybrid Theory", "Rock", "Linkin Park", "Don Gilmore", 15.50f);
        cd.addTrack(new Track("Papercut", 3));
        cd.addTrack(new Track("In the End", 4));

        Book book = new Book("Clean Code", "Programming", 29.99f);
        book.addAuthor("Robert C. Martin");
        book.setContent("Clean code is simple and direct");

        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(dvd3);
        store.addMedia(cd);
        store.addMedia(book);
    }

    private static void handleStoreMenu(Scanner scanner, Store store, Cart cart) {
        int choice;
        do {
            store.print();
            storeMenu();
            choice = readChoice(scanner);
            switch (choice) {
                case 1: {
                    System.out.print("Enter the title of the media: ");
                    String title = scanner.nextLine().trim();
                    Media media = store.findByTitle(title);
                    if (media == null) {
                        System.out.println("Media with title \"" + title + "\" was not found in the store.");
                    } else {
                        System.out.println(media.toString());
                        handleMediaDetailsMenu(scanner, media, cart);
                    }
                    break;
                }
                case 2: {
                    System.out.print("Enter the title of the media to add to cart: ");
                    String title = scanner.nextLine().trim();
                    Media media = store.findByTitle(title);
                    if (media == null) {
                        System.out.println("Media with title \"" + title + "\" was not found in the store.");
                    } else {
                        cart.addMedia(media);
                        if (media instanceof DigitalVideoDisc) {
                            System.out.println("Number of DVDs in current cart: " + cart.countDVDs());
                        }
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter the title of the media to play: ");
                    String title = scanner.nextLine().trim();
                    Media media = store.findByTitle(title);
                    if (media == null) {
                        System.out.println("Media with title \"" + title + "\" was not found in the store.");
                    } else if (media instanceof Playable) {
                        ((Playable) media).play();
                    } else {
                        System.out.println("This media type cannot be played.");
                    }
                    break;
                }
                case 4:
                    handleCartMenu(scanner, cart);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void handleMediaDetailsMenu(Scanner scanner, Media media, Cart cart) {
        int choice;
        do {
            mediaDetailsMenu();
            choice = readChoice(scanner);
            switch (choice) {
                case 1:
                    cart.addMedia(media);
                    if (media instanceof DigitalVideoDisc) {
                        System.out.println("Number of DVDs in current cart: " + cart.countDVDs());
                    }
                    break;
                case 2:
                    if (media instanceof Playable) {
                        ((Playable) media).play();
                    } else {
                        System.out.println("Play option is only available for CD and DVD.");
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void handleUpdateStore(Scanner scanner, Store store) {
        System.out.println("Update Store: 1. Add media | 2. Remove media | 0. Back");
        int choice = readChoice(scanner);
        if (choice == 1) {
            System.out.println("Select media type: 1. DVD | 2. CD | 3. Book");
            int type = readChoice(scanner);
            System.out.print("Title: ");
            String title = scanner.nextLine().trim();
            System.out.print("Category: ");
            String category = scanner.nextLine().trim();
            System.out.print("Cost: ");
            float cost = readFloat(scanner);

            if (type == 1) {
                System.out.print("Director: ");
                String director = scanner.nextLine().trim();
                System.out.print("Length: ");
                int length = readChoice(scanner);
                store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
            } else if (type == 2) {
                System.out.print("Artist: ");
                String artist = scanner.nextLine().trim();
                System.out.print("Director: ");
                String director = scanner.nextLine().trim();
                CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
                System.out.print("Number of tracks: ");
                int n = readChoice(scanner);
                for (int i = 0; i < n; i++) {
                    System.out.print("Track " + (i + 1) + " title: ");
                    String tTitle = scanner.nextLine().trim();
                    System.out.print("Track " + (i + 1) + " length: ");
                    int tLen = readChoice(scanner);
                    cd.addTrack(new Track(tTitle, tLen));
                }
                store.addMedia(cd);
            } else if (type == 3) {
                Book book = new Book(title, category, cost);
                System.out.print("Number of authors: ");
                int n = readChoice(scanner);
                for (int i = 0; i < n; i++) {
                    System.out.print("Author " + (i + 1) + ": ");
                    book.addAuthor(scanner.nextLine().trim());
                }
                store.addMedia(book);
            } else {
                System.out.println("Invalid media type.");
            }
        } else if (choice == 2) {
            System.out.print("Enter the title of the media to remove: ");
            String title = scanner.nextLine().trim();
            Media media = store.findByTitle(title);
            if (media == null) {
                System.out.println("Media with title \"" + title + "\" was not found in the store.");
            } else {
                store.removeMedia(media);
            }
        }
    }

    private static void handleCartMenu(Scanner scanner, Cart cart) {
        int choice;
        do {
            cart.print();
            cartMenu();
            choice = readChoice(scanner);
            switch (choice) {
                case 1: {
                    System.out.println("Filter by: 1. ID | 2. Title");
                    int filterType = readChoice(scanner);
                    if (filterType == 1) {
                        System.out.print("Enter ID: ");
                        int id = readChoice(scanner);
                        cart.searchById(id);
                    } else if (filterType == 2) {
                        System.out.print("Enter title: ");
                        String title = scanner.nextLine().trim();
                        cart.searchByTitle(title);
                    } else {
                        System.out.println("Invalid filter option.");
                    }
                    break;
                }
                case 2: {
                    System.out.println("Sort by: 1. Title | 2. Cost");
                    int sortType = readChoice(scanner);
                    if (sortType == 1) {
                        cart.sortByTitleCost();
                    } else if (sortType == 2) {
                        cart.sortByCostTitle();
                    } else {
                        System.out.println("Invalid sort option.");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter the title of the media to remove: ");
                    String title = scanner.nextLine().trim();
                    Media media = cart.findByTitle(title);
                    if (media == null) {
                        System.out.println("Media with title \"" + title + "\" was not found in the cart.");
                    } else {
                        cart.removeMedia(media);
                    }
                    break;
                }
                case 4: {
                    System.out.print("Enter the title of the media to play: ");
                    String title = scanner.nextLine().trim();
                    Media media = cart.findByTitle(title);
                    if (media == null) {
                        System.out.println("Media with title \"" + title + "\" was not found in the cart.");
                    } else if (media instanceof Playable) {
                        ((Playable) media).play();
                    } else {
                        System.out.println("This media type cannot be played.");
                    }
                    break;
                }
                case 5:
                    System.out.println("An order has been created. Thank you for shopping!");
                    cart.clear();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        Store store = new Store();
        Cart cart = new Cart();
        initStore(store);

        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            showMenu();
            choice = readChoice(scanner);
            switch (choice) {
                case 1:
                    handleStoreMenu(scanner, store, cart);
                    break;
                case 2:
                    handleUpdateStore(scanner, store);
                    break;
                case 3:
                    handleCartMenu(scanner, cart);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } while (choice != 0);
        scanner.close();
    }
}
