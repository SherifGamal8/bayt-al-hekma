public class Library {
    private static final int MAX_SIZE = 10;

    private LibraryItem[] items = new LibraryItem[MAX_SIZE];
    private Member[] members = new Member[MAX_SIZE];
    private int itemCount = 0;
    private int memberCount = 0;

    public boolean addItem(LibraryItem item) {
        if (item == null || !item.isValid()) {
            System.out.println("Cannot add item: some of the details are invalid.");
            return false;
        }
        // no space left in the array
        if (itemCount >= MAX_SIZE) {
            System.out.println("Cannot add item: the catalogue is full.");
            return false;
        }
        if (findItem(item.getId()) != null) {
            System.out.println("Cannot add item: an item with ID " + item.getId() + " already exists.");
            return false;
        }
        items[itemCount] = item;
        itemCount++;
        return true;
    }

    public boolean registerMember(Member member) {
        if (member == null || !member.isValid()) {
            System.out.println("Cannot register member: some of the details are invalid.");
            return false;
        }
        if (memberCount >= MAX_SIZE) {
            System.out.println("Cannot register member: the member list is full.");
            return false;
        }
        if (findMember(member.getId()) != null) {
            System.out.println("Cannot register member: a member with ID " + member.getId() + " already exists.");
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getId() == id) {
                return items[i];
            }
        }
        return null;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberId, int itemId) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Cannot borrow: member " + memberId + " was not found.");
            return false;
        }
        if (item == null) {
            System.out.println("Cannot borrow: item " + itemId + " was not found.");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Cannot borrow: item " + itemId + " is already borrowed by member " + item.getBorrowerId() + ".");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println("Cannot borrow: member " + memberId + " reached the limit of " + member.getBorrowLimit() + " items.");
            return false;
        }

        // all checks passed, update both the item and the member
        item.borrowBy(memberId);
        member.addBorrowed();
        return true;
    }

    // returns the fee, or -1 if the return failed
    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        LibraryItem item = findItem(itemId);

        if (member == null) {
            System.out.println("Cannot return: member " + memberId + " was not found.");
            return -1;
        }
        if (item == null) {
            System.out.println("Cannot return: item " + itemId + " was not found.");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Cannot return: late days cannot be negative.");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("Cannot return: item " + itemId + " is not borrowed by anyone.");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("Cannot return: item " + itemId + " is held by a different member.");
            return -1;
        }

        double fee = item.calculateLateFee(daysLate);
        item.returnBy(memberId);
        member.removeBorrowed();
        return fee;
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("There are no items in the library yet.");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("There are no registered members yet.");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }
}
