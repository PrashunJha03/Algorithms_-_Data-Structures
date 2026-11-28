package arraylist;
import java.util.Scanner;
import java.util.ArrayList;

class Book
{
	int bookId;
	String title;
	String author;
	int price;
	
	public Book(int bookId, String title, String author, int price) {
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	void displayBook()
	{
	
		System.out.println("book ID :"+ bookId);
		System.out.println("Title" + title);
		System.out.println("Author"+ author);
		System.out.println("price" + price);


	}
	
}

public class BookManagement {

	public static void main(String[] args) 
	{
		Scanner s = new Scanner(System.in);
	System.out.println("********BOOK DETAILS************");
	int opt;
	
	ArrayList<Book> Books =  new ArrayList<>();
	
		do
		{
			System.out.println("1. Add Book ");
			System.out.println("2. DiSplay Book ");
			System.out.println("3. Delete Book ");
			System.out.println("4. Update Book ");
			System.out.println("5.  Book ");
			System.out.println("Select an option :");
			opt  =  s.nextInt();
			
			switch(opt) {
				case 1:
					System.out.println("Add New Book ===");
					
					System.out.print("Enter Bid :");
					int bid = s.nextInt();
					
					System.out.print("Enter Title :");
					String title = s.next();
					
					System.out.print("Enter Author :");
					String au = s.next();
					
					System.out.print("Enter Price :");
					int p = s.nextInt();
					
					Book b = new Book( bid ,  title,  au,  p);
					
					Books.add(b);
					
					System.out.println("Book added Successfully !!!");
					break;
					
			case 2:
				System.out.println("***********All Books********");
				if(Books.size() == 0)
					
				{
					System.out.println("No Books");
				}
				else {
					for(int i=0;i<Books.size();i++)
					{
						Book book = Books.get(i);
						book.displayBook();
					}
					
				}
				
			case 3:
				System.out.println("**************DElete Book***************");
				
				System.out.print("Enter BookId :");
				int deleteId = s.nextInt();
				
				boolean isDeleted =false;
				
				for(int i=0; i<Books.size(); i++)
				{
					Book book = Books.get(i);
					if(book.bookId == deleteId)
						
							{
						        Books.remove(i);
						        System.out.println("Book deleted successfully !!!");
						        isDeleted = true;
						        break;
							}
					
				}
				if(!isDeleted)
				{
					System.out.println("No book ID");
					
				}
				
				break;
				
			case 4:
				System.out.println("--------------Update Book-------------");
				
				System.out.println("Enter Book Id : ");
				int updatedId = s.nextInt();
				int bId = s.nextInt();
				String tit = s.next();
				String auth = s.next();
				int pr = s.nextInt();
				for (Book ele : Books) {
					if (ele.bookId == updatedId) {
						ele.bookId = bId;
						
						ele.title = tit;
						ele.author = auth;
						ele.price = pr;
					}
					System.out.println("Updated Successfully");
					ele.displayBook();
					
				}
				
			case 5:
				System.out.println("Enter Book Id : ");
				int sId = s.nextInt();
				for (Book ele : Books)
				{
					if(ele.bookId == sId) {
						ele.displayBook();
					}
				}
				
				break;
				
			
			}
		}
		while(opt !=5);
			{
			System.out.println("Invalid Entry !!");
			}
		}
	}

		
	
		


