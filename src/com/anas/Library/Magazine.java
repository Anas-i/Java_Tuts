package com.anas.Library;

class Magazine extends LibraryItem{
    private long issueNumber;

    public Magazine(int itemID) {
        super(itemID);
    }

    public long getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(long issueNumber) {
        this.issueNumber = issueNumber;
    }
}
