import java.util.Scanner; 

 

public class FavoriteMoviesArrayBasic { 

 public static void main(String[] args) { 

 Scanner sc = new Scanner(System.in); 

 

 String[] titles = new String[10]; 

 String[] directors = new String[10]; 

 int[] years = new int[10]; 

 String[] genres = new String[10]; 

 

 int count = 0; 

 int choice; 

 

 do { 

 System.out.println("\n--- Favorite Movies Organizer ---"); 

 System.out.println("1. Add Movie"); 

 System.out.println("2. View All Movies"); 

 System.out.println("3. Search Movie by Title"); 

 System.out.println("4. Exit"); 

 System.out.print("Enter choice: "); 

 choice = sc.nextInt(); 

 sc.nextLine(); 

 

 switch (choice) { 

 case 1: 
if (count < 10) { 

 System.out.print("Enter Title: "); 

 titles[count] = sc.nextLine(); 

 System.out.print("Enter Director: "); 

 directors[count] = sc.nextLine(); 

 System.out.print("Enter Year: "); 

 years[count] = sc.nextInt(); 

 sc.nextLine(); 

 System.out.print("Enter Genre: "); 

 genres[count] = sc.nextLine(); 

 count++; 

 System.out.println("Movie Added!"); 

 } 

 break; 

 

 case 2: 

 for (int i = 0; i < count; i++) { 

 System.out.println(titles[i] + " | " + directors[i] + 

 " | " + years[i] + " | " + genres[i]); 

 } 

 break; 

 

 case 3: 

 System.out.print("Enter title to search: "); 

 String search = sc.nextLine(); 

 for (int i = 0; i < count; i++) { 

 if (titles[i].equalsIgnoreCase(search)) { 

 System.out.println("Found: " + titles[i]); 

 } 

 } 

 break; 

 

 case 4: 

 System.out.println("Exit"); 

 } 

 } while (choice != 4); 

 } 

}
Output Sample :- 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 1 

Enter Title: Kantara: Chapter 1 

Enter Director: Rishab Shetty 

Enter Year: 2025 

Enter Genre: Action/Drama 

Movie Added! 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 1 

Enter Title: Saiyaara 

Enter Director: Ahaan Panday 

Enter Year: 2025 

Enter Genre: Romance/Drama 

Movie Added! 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 1 

Enter Title: Lokah Chapter 1: Chandra 

Enter Director: Vinay Govind 

Enter Year: 2025 

Enter Genre: Mystery/Adventure 

Movie Added! 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 1 

Enter Title: Mahavatar Narsimha 

Enter Director: Animated Feature 

Enter Year: 2025 

Enter Genre: Mythology/Animation 

Movie Added! 

 

--- Favorite Movies Organizer --- 
  1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 1 

Enter Title: Empuraan (L2) 

Enter Director: Prithviraj Sukumaran 

Enter Year: 2025 

Enter Genre: Thriller/Action 

Movie Added! 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 1 

Enter Title: Coolie 

Enter Director: Lokesh Kanagaraj 

Enter Year: 2025 

Enter Genre: Action 

Movie Added! 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 2 

Kantara: Chapter 1 | Rishab Shetty | 2025 | Action/Drama 

Saiyaara | Ahaan Panday | 2025 | Romance/Drama 

Lokah Chapter 1: Chandra | Vinay Govind | 2025 | 

Mystery/Adventure 

Mahavatar Narsimha | Animated Feature | 2025 | 

Mythology/Animation 

Empuraan (L2) | Prithviraj Sukumaran | 2025 | Thriller/Action 

Coolie | Lokesh Kanagaraj | 2025 | Action 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title 

4. Exit 

Enter choice: 3 

Enter title to search: Saiyaara 

Found: Saiyaara 

 

--- Favorite Movies Organizer --- 

1. Add Movie 

2. View All Movies 

3. Search Movie by Title
  4. Exit 

Enter choice: 4 

Exit 
