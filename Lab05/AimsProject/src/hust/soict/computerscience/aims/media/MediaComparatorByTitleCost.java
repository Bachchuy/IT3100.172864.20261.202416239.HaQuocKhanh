package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media m1, Media m2) {
        String t1 = m1.getTitle() == null ? "" : m1.getTitle();
        String t2 = m2.getTitle() == null ? "" : m2.getTitle();
        int titleCmp = t1.compareToIgnoreCase(t2);
        if (titleCmp != 0) {
            return titleCmp;
        }
        return Float.compare(m2.getCost(), m1.getCost());
    }
}
