 class book {
     static int bookcount;

    String title;
    String author;
    String isbn;
    boolean isborrowed;

    static{
        bookcount=0;
    }
    {
        bookcount++;
    }
    
    book(String title,String author,String isbn){
        this.isbn=isbn;
        this.author=author;
        this.title=title;
    }

    book(String isbn){
        this(isbn,"unknow","unknow");
    }
    static int getbookcount(){
        return bookcount;
    }
    void borrowbook(){
        if(isborrowed){
            System.out.println("book is already borrowde");

        }else{
            isborrowed=true;
            System.out.println("you have borrowed the book ");
        }
    }
    void returnbook(){
        if(isborrowed){
            isborrowed=false;
            System.out.println("you have returned");
        }else{
            System.out.println("book is already in lib");
        }
    }
    public static void main(String[] args) {
        book designofthing=new book("1","design","munshi premchand");
        book mybook=new book("1","java","unkno");
        System.out.println(book.getbookcount());
        mybook.returnbook();
    }

}
