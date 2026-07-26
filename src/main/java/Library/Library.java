package Library;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {
    private Map<String, LibraryItem> catalog = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private Set<String> borrowedIds = new HashSet<>();


    public void addItem(LibraryItem item){
        catalog.put(item.getId(), item);
    }

    public void addMember(Member member){
        members.put(member.getMemberId(), member);
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {

        Member member = members.get(memberId);

        if (member == null) {
            throw new LibraryException("Member not found.");
        }

        LibraryItem item = catalog.get(itemId);

        if (item == null) {
            throw new LibraryException("Item not found.");
        }

        if (item.isBorrowed()) {
            throw new LibraryException("Item is already borrowed.");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Member reached borrowing limit.");
        }

        item.markBorrowed();

        member.borrowItem(item);

        borrowedIds.add(item.getId());

        System.out.println("Borrowed " + itemId + " to " + memberId);
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {

        Member member = members.get(memberId);

        if (member == null) {
            throw new LibraryException("Member not found.");
        }

        LibraryItem item = catalog.get(itemId);

        if (item == null) {
            throw new LibraryException("Item not found.");
        }

        if (!member.getBorrowedItems().contains(item)) {
            throw new LibraryException("This member did not borrow this item.");
        }

        item.markReturned();

        member.returnItem(item);

        borrowedIds.remove(item.getId());

        System.out.println("Returned " + itemId);
    }

    public void listCatalog() {

        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void printReport() {

        System.out.println("---------- REPORT ----------");

        System.out.println("Total items : " + catalog.size());

        System.out.println("Currently out : " + borrowedIds.size());

        System.out.println("Borrowed ids : " + borrowedIds);

        Map<String, Integer> itemsByType = new HashMap<>();

        for (LibraryItem item : catalog.values()) {

            String type = item.getType();

            itemsByType.put(type,
                    itemsByType.getOrDefault(type, 0) + 1);
        }

        System.out.println("Items by type : " + itemsByType);

        System.out.println("Total created : " + LibraryItem.getTotalItemsCreated());

        System.out.println("----------------------------");
    }

}
