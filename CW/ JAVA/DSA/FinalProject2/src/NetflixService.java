import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Stack;

public class NetflixService {

    private ArrayList<Content> catalog;
    private Stack<Content> recentlyWatched;
    private PriorityQueue<Content> topRated;

    public NetflixService() {
        catalog = new ArrayList<>();
        recentlyWatched = new Stack<>();
        topRated = new PriorityQueue<>(); // uses compareTo in Content
    }

    // ADD_CONTENT Movie Inception 9.1
    public void addContent(String typeStr, String title, double rating) {
        Content.Type type = Content.Type.valueOf(typeStr.toUpperCase());
        // id and genre can be improved later; for now simple
        String id = "C" + (catalog.size() + 1);
        Content content = new Content(id, title, type, rating, "General");
        catalog.add(content);

        // keep catalog sorted by title for binary search
        sortCatalogByTitle();
        // also maintain topRated heap
        topRated.offer(content);

        System.out.println("Content added successfully");
    }

    private void sortCatalogByTitle() {
        Collections.sort(catalog, (c1, c2) -> c1.getTitle().compareToIgnoreCase(c2.getTitle()));
    }

    // Binary search on sorted catalog by title
    private int binarySearchByTitle(String title) {
        int low = 0;
        int high = catalog.size() - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            Content midContent = catalog.get(mid);
            int cmp = midContent.getTitle().compareToIgnoreCase(title);
            if (cmp == 0) {
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // not found
    }

    // WATCH Inception
    public void watch(String title) {
        int index = binarySearchByTitle(title);
        if (index == -1) {
            System.out.println("Content not found");
            return;
        }
        Content content = catalog.get(index);
        recentlyWatched.push(content);
        System.out.println("Now Watching: " + content.getTitle());
    }

    // RECENTLY_WATCHED
    public void showRecentlyWatched() {
        if (recentlyWatched.isEmpty()) {
            System.out.println("No recently watched content");
            return;
        }
        System.out.println("Recently Watched:");
        // print without destroying the stack
        for (int i = recentlyWatched.size() - 1; i >= 0; i--) {
            System.out.println(recentlyWatched.get(i).getTitle());
        }
    }

    // RECOMMEND n
    public void recommendTopN(int n) {
        if (topRated.isEmpty()) {
            System.out.println("No content available for recommendation");
            return;
        }
        System.out.println("Recommended Content:");
        // copy heap so original is not destroyed
        PriorityQueue<Content> temp = new PriorityQueue<>(topRated);
        int count = 0;
        while (!temp.isEmpty() && count < n) {
            Content c = temp.poll();
            System.out.println(c.getTitle() + " (" + c.getRating() + ")");
            count++;
        }
    }

    // Optional: display catalog sorted by rating using custom sort
    public void showCatalogSortedByRating() {
        if (catalog.isEmpty()) {
            System.out.println("Catalog is empty");
            return;
        }
        ArrayList<Content> copy = new ArrayList<>(catalog);
        // simple sort; you can replace with your own merge/quick sort
        copy.sort((c1, c2) -> Double.compare(c2.getRating(), c1.getRating()));
        System.out.println("Catalog (Sorted by Rating):");
        for (Content c : copy) {
            System.out.println(c.getTitle() + " (" + c.getRating() + ")");
        }
    }
}
