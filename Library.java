import java.util.Scanner;
import java.util.ArrayList; 
import java.util.List;  

class Library{
    List<Books> Boollist;
    List<Members> MemberList ;

    Library(){
        this.MemberList =  new ArrayList<>();
        this.Boollist =  new ArrayList<>();
    }
    public static void main(String [] args){
        Library valfi = new Library();
        Scanner scanner = new Scanner(System.in);
        Lib helper =  new Lib();

        int k=1;
        while (k==1){
            System.out.println("Enter the value");
            int j = scanner.nextInt();
            switch (j){
                case 1:
                    Books obj=helper.addbook();
                    valfi.Boollist.add(obj);
                    break;
                case 2:
                    Members objk=helper.addMember();
                    valfi.MemberList.add(objk);
                    break;
                case 3:
                    k=1;
                    break;
                case 4:
                    valfi.displayall();
                    break;
                case 5:
                    helper.borrow(valfi.Boollist,valfi.MemberList);
                    break;
                    
            }
        }
    }
    
    public void displayall(){
        System.out.println("Member List");
        for (Members k : MemberList){
            System.out.println(k.Name + k.isbcNumber);
            for (Books h : k.Memberborrow){
                System.out.println(h.bookName);
                System.out.println(h.Author);
                System.out.println(h.Available);
                System.out.println(h.isbcNumberbook);
            }
        }   
        System.out.println("Book List");
        for (Books k : Boollist){
            System.out.println(k.bookName + k.Author + k.Available + k.isbcNumberbook);
        }
    }
    
}
class Lib{
    
    public Members addMember(){  
        Scanner scanner = new Scanner(System.in);
        System.out.println("Name of the Member");
        String MemberName = scanner.nextLine();
        System.out.println("Member Number");
        int isbcNumberMember = scanner.nextInt();
        Members obj = new Members(MemberName ,isbcNumberMember);
        return obj;
    }

    public Books addbook(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Name of the Book");
        String bName = scanner.nextLine();
        System.out.println("Author");
        String Aut = scanner.nextLine();
        System.out.println("Available or not ");
        Boolean avai = scanner.nextBoolean();
        System.out.println("Unique Number");
        int num = scanner.nextInt();
        Books obj = new Books( bName, Aut, avai, num);
       return obj;
    }
    public void borrow (List<Books> Boollist,List<Members> MemberList){
                Scanner scanner = new Scanner(System.in);
                scanner.nextLine();
                System.out.println("Enter Book Title to Borrow:");
                String Title = scanner.nextLine();
                System.out.println("Enter Member Number:");
                int isbc =scanner.nextInt();
                Books obj1 = null;
                int a=1;
                for (Books  k: Boollist){
                if (k.bookName.equals(Title)){
                    k.Available = false;
                    obj1=k ;
                    a=0;
                    break;
                }
            }
            if (a==1){
                System.out.println("No Book Found");
            }
            for (Members m : MemberList){
                if (m.isbcNumber == isbc){
                    if (obj1!=null){
                        m.Memberborrow.add(obj1);
                        System.out.println("Book assigned to " + m.Name);
                    } 
                }
            }
        }
}

class Members{
        String Name ;
        int isbcNumber;
        List<Books> Memberborrow = new ArrayList<>();
        Members(String Mname,int MNum){
            this.Name = Mname;
            this.isbcNumber = MNum;
        }
        // public void displaymem(){
        //     System.out.println(Name);
        //     System.out.println(isbcNumber);
        //     for (Books l : Memberborrow){
        //         System.out.println(l.bookName);
        //         System.out.println(l.isbcNumber);
        //         System.out.println(l.Available);
        //         System.out.println(l.Author);
        //     }
            
        // }
        // public void borrow (String Title,int isbc){
        //         for (Books  k: Boollist){
        //         if (k.bookName == Title){
        //             k.Available = false;
        //             obj1=k ;
        //         }
        //     }
        //     for (Members m : MemberList){
        //         if (m.isbcNumber == isbc){
        //             m.Memberborrow.add(obj1);
        //         }
        //     }
        // }

}
class Books{
        String bookName;
        String Author;
        Boolean Available;
        int isbcNumberbook;
        Books(String bName,String Aut,Boolean avai,int num){
            this.bookName = bName;
            this.Author = Aut;
            this.Available = avai;
            this.isbcNumberbook = num;
        }
}
