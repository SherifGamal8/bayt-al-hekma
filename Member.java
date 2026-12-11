public class Member {
    private final int id;
    private final String name;
    private final String typeName;
    private final int borrowLimit;
    private int heldCount = 0;

    public Member(int id, String name, String typeName, int borrowLimit) {
        this.id = id;
        this.name = name;
        this.typeName = typeName;
        this.borrowLimit = borrowLimit;
    }

    // children override this, the parent has nothing extra
    public String getExtraDetail() {
        return "";
    }

    public boolean isValid() {
        return id > 0 && name != null && !name.trim().isEmpty();
    }

    public boolean canBorrow() {
        return heldCount < borrowLimit;
    }

    public void addBorrowed() {
        heldCount++;
    }

    public void removeBorrowed() {
        if (heldCount > 0) {
            heldCount--;
        }
    }

    public String getSummary() {
        return typeName + " | ID: " + id + " | " + name + " | " + getExtraDetail() + " | Holding " + heldCount + "/" + borrowLimit;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public int getHeldCount() {
        return heldCount;
    }
}
