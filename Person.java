public class Person {
    public String FirstName;
    public String LastName;
    public int Age;
    
    public Person(String F, String L,int A){
        this.FirstName=F;
        this.LastName=L;
        this.Age=A;
    }

    public void displayPerson(){
        System.out.println("FirstName: " +FirstName);
        System.out.println("LastName: " +LastName);
        System.out.println("Age: "+Age);
    }

    public String getlast(){
        return LastName;
    }
}
