package week10;

public class Doctor extends Person
 { 
     private String specialization;
     private double consultationFee;
     
   public Doctor(int id,String name, String specialization, double consultationFee)
   { super(id,name);
       this.specialization = specialization;
       this.consultationFee = consultationFee;
} 
   @Override
   public double calculateSalary()
   {
    double baseFee= super.calculateSalary();
    double normalPayment= baseFee +(this.consultationFee *30);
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
    { return super.toString()+", specialization:"+ this.specialization;
    }
public void displayDoctorDetails()
{
super.displayDetails();
System.out.println("Specialization:" +this.specialization);
System.out.println("ConsultationFee:" +this.consultationFee);
System.out.println("Normal Payment of doctors:"+this.calculateSalary());
}
}
