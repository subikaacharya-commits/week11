package week10;


public class Nurse extends Person
{ 
     private String shift;
     private double extraAllowance;
     
   public Nurse(int id,String name, String shift, double extraAllowance)
   { super(id,name);
       this.shift = shift;
       this.extraAllowance = extraAllowance;
}  @Override
   public double calculateSalary()
   {
    double baseFee= super.calculateSalary();
    double normalPayment= baseFee +(this.extraAllowance *30);
    return normalPayment;
}
//method overloading
public double calculateSalary(int emergencyCase)
{ 
    double normalPay=this.calculateSalary();
    double perEmergencyCharge=1000;
    double emergencyBonus=emergencyCase* perEmergencyCharge;
    return normalPay+ emergencyBonus;
    
}
@Override 
    public  String toString()
    { return super.toString()+", shift:"+ this.shift;
    }
public void displayNurseDetails()
{
super.displayDetails();
System.out.println("shift:" +this.shift);
System.out.println("extraAllowance:" +this.extraAllowance);
System.out.println("Normal Payment of nurses:"+this.calculateSalary());
}
}
