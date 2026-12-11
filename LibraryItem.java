public abstract class LibraryItem {
    private final int id;
    private final String title;
    private final String typeName;
    private final double dailyLateFee;
    private int borrowerId = 0; // 0 means nobody has it

    public LibraryItem(int id, String title, String typeName, double dailyLateFee) {
        this.id = id;
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
    }

    // each child gives its own extra text (author, issue, duration)
    public abstract String getExtraDetail();

    // checks the common details, children add their own check on top of this
    public boolean isValid() {
        return id > 0 && title != null && !title.trim().isEmpty();
    }

    public boolean isAvailable() {
        return borrowerId == 0;
    }

    public boolean borrowBy(int memberId) {
        if (memberId > 0 && isAvailable()) {
            borrowerId = memberId;
            return true;
        }
        return false;
    }

    public boolean returnBy(int memberId) {
        if (!isAvailable() && borrowerId == memberId) {
            borrowerId = 0;
            return true;
        }
        return false;
    }

    public double calculateLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return dailyLateFee * daysLate;
    }

    public String getSummary() {
        String status;
        if (isAvailable()) {
            status = "Available";
        } else {
            status = "Borrowed by member " + borrowerId;
        }
        return typeName + " | ID: " + id + " | " + title + " | " + getExtraDetail() + " | " + status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowerId() {
        return borrowerId;
    }
}
