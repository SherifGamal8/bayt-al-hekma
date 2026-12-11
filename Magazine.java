public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title, "Magazine", 0.25);
        this.issueNumber = issueNumber;
    }

    @Override
    public String getExtraDetail() {
        return "Issue: " + issueNumber;
    }

    @Override
    public boolean isValid() {
        return super.isValid() && issueNumber > 0;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
}
