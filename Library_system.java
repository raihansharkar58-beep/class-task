class Book{
    String title;
    String author="Not mentioned";
    Book(String title){
        this.title=title;

    }
    Book(String title,String author){
        this.title=title;
        this.author=author;

    }
    void display(){
        System.out.println("Title : "+this.title);
        System.out.println("Author : "+this.author);
    }

}

public class Library_system {
    public static void main(String[] args) {
        Book b1=new Book("Descrete Math");
        b1.display();

        Book b2=new Book("Descrete Math","Keneth H. Rosen");
        b2.display();
    }
    
}
