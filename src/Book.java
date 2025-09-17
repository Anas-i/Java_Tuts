class Book {
    static int totalNoOfBooks;
    static int totalBooksAvailable;
    static int totalBooksBorrowed;
    String title;
    String author;
    String isbn;
    boolean isBookBorrowed;

    //Static code block declaring the value of total books in the library as zero when the class is first loaded.
    static {
        totalNoOfBooks = 0;
    }
    //Initialization code block to keep count of the books in the library.
    {
        totalNoOfBooks++;
    }

    //Parameterized Constructor
    Book(String isbn, String title, String author  ){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    //Constructor chaining
    Book(String isbn){
        this (isbn , "Unknown" , "Unknown");
    }


    static int getTotalBooks() {
        return totalNoOfBooks;
    }


    void borrowBook() {
        if (isBookBorrowed){
            System.out.println("Book is not available to borrow at the moment.");
        }
        else {
            System.out.println("Enjoy, " + this.title);
            this.isBookBorrowed = true;
        }
    }


    void returnBook() {
        if (isBookBorrowed){
            System.out.println("Thank you! Hope you enjoyed the read.");
            this.isBookBorrowed = false;
        }
        else {
            System.out.println("The book is already in the library.");
        }
    }


    public static void main(String[] args) {
        Book book1 = new Book("0084XCBI02");
        Book book2 = new Book("0084XCOD74" , "UI Basics" , "John");
        book1.title = "System Design";
       // book2.title = "UX Basics";  //Value Overriding
      //  book1.returnBook();
        book1.borrowBook();
        System.out.println(book1.title);
        System.out.println(totalNoOfBooks);
    }
}

