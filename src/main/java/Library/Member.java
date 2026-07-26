package Library;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private int maxAllowed = 3;
    private List<LibraryItem> borrowedItems;

    public Member(String memberId, String name, int maxAllowed) {
        setMemberId(memberId);
        setName(name);
        setMaxAllowed(maxAllowed);

        borrowedItems = new ArrayList<>();
    }

    public void setBorrowedItems(List<LibraryItem> borrowedItems) {
        this.borrowedItems = borrowedItems;
    }

    public List<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    public void setName(String name) {
        if(name == null){
            throw new IllegalArgumentException("Name cannot be empty ");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMemberId(String memberId) {
        if(memberId == null){
            throw new IllegalArgumentException("Member ID cannot be empty.");
        }
        this.memberId = memberId;
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMaxAllowed(int maxAllowed) {
        if(maxAllowed <= 0){
            throw new IllegalArgumentException("Max allowed must be positive.");
        }
        this.maxAllowed = maxAllowed;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public int getBorrowedCount(){
        return borrowedItems.size();
    }

    public boolean canBorrowMore(){
        return borrowedItems.size() < maxAllowed;
    }

    public void borrowItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public void returnItem(LibraryItem item) {
        borrowedItems.remove(item);
    }
}
