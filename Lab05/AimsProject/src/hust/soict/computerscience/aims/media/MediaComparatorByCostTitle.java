package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        int costCmp = Float.compare(m2.getCost(), m1.getCost());
        if (costCmp != 0) {
            return costCmp;
        }
        String t1 = m1.getTitle() == null ? "" : m1.getTitle();
        String t2 = m2.getTitle() == null ? "" : m2.getTitle();
        return t1.compareToIgnoreCase(t2);
    }
}
