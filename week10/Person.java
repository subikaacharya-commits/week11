package week10;

public class Person
{
   private int id;
   private String name ;
   public Person (int id,String name)
   {
       this.id=id;
       this.name=name;
   }
   public void setId (int newId)
   { this . id =newId;
    }
   public int getId()
    {return this.id;
    }
   public void setName(String name)
   {
       this.name=name;
    }
   public String getName()
   { return this.name;
    }
    public double calculateSalary()
    {
        return 10000;
    }
    @Override 
    public  String toString()
    { return "Personal Details --> person ud:"+getId() +",person Name:"+ getName();
    }
   public void displayDetails()
    {System.out.println("Name:" +getName());
     System.out.println("Id:" +getId());
   }
   }
