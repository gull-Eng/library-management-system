public class Book {
    private String name;
    private String AuthorName;
    private int Edition;
    private long ReferenceNo;

    public Book(long referenceNo, String name, String authorName, int edition) {
        this.name = name.toUpperCase();
        AuthorName = authorName;
        Edition = edition;
        ReferenceNo = referenceNo;
    }

    public Book(long refNo) {
        this.ReferenceNo = refNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthorName() {
        return AuthorName;
    }

    public void setAuthorName(String authorName) {
        AuthorName = authorName;
    }

    public int getEdition() {
        return Edition;
    }

    public void setEdition(int edition) {
        Edition = edition;
    }

    public long getReferenceNo() {
        return ReferenceNo;
    }

    public void setReferenceNo(long referenceNo) {
        ReferenceNo = referenceNo;
    }


    @Override
    public String toString() {
        return "Book : " +
                "Name='" + name + '\'' +
                ", AuthorName='" + AuthorName + '\'' +
                ", Edition=" + Edition +
                ", ReferenceNo=" + ReferenceNo ;
    }

}
