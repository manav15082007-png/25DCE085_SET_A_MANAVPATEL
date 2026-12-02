package Memberships.java;
public class RuntimeException extends Exception {
    public RuntimeException(String message) {
        super(message);
    }
}
abstract class Clubmodel
 {
    public String clubname;
    public String clubtype;
    public String clubmembers;
    public int membershipsprice;
    public int months;
    public Clubmodel(String clubname, String clubtype, String clubmembers, int membershipsprice) {
        this.clubname = clubname;
        this.clubtype = clubtype;
        this.clubmembers = clubmembers;
        this.membershipsprice = membershipsprice;
    }
    Clubmodel( int membershipsprice, int months) {
       
    
        this.membershipsprice = membershipsprice;
        this.months = months;
    }

    int getCreated() {
        return 0;
    }
    int getId() {
        return 0;
    }
    int getMonths() {
        return 0;
    }
    int totalfee(){
        try{
            if(months<0)
            {
                throw new RuntimeException("Months cannot be negative");
            }
        }
        catch(RuntimeException e)
        {
            System.out.println(e.getMessage());
        }
        if(months>0)
        {
            return membershipsprice*months;
        }
        else
        {
            return 0;
        }
       int total = membershipsprice * months;
       return total;
       

    }

}
class PREMIUMMEMBERSHIPS extends Clubmodel {
    public PREMIUMMEMBERSHIPS(String clubname, String clubtype, String clubmembers, int membershipsprice) {
        super(clubname, clubtype, clubmembers, membershipsprice);
    }
    PREMIUMMEMBERSHIPS(int membershipsprice, int months) {
        super(membershipsprice, months);
    }
    int setprice(int membershipsprice) {
        this.membershipsprice = membershipsprice;
        return membershipsprice;
    }
    int getprice() {
        return membershipsprice;
    }
      int type() {
       
    }
    int monthlyfee() {
        return 0;
    }
    int recipt() {
        return 0;
    }
    int getcreated() {
        return 0;
    }
     int freeze(int days) throws FreezeLimitException {
        if (days > 30) {
            throw new FreezeLimitException("Freeze limit exceeded. Maximum allowed is 30 days.");
        }
        System.out.println("Membership frozen for " + days + " days.");
        return days;
    }
    @Override
    int totalfee() {
        int total = super.totalfee();
        if (months >= 6) {
            total *= 0.90; // Apply 10% discount for 6 or more months
        }
        return total;
    }
}
class BASICMEMBERSHIPS extends Clubmodel {
    public BASICMEMBERSHIPS(String clubname, String clubtype, String clubmembers, int membershipsprice) {
        super(clubname, clubtype, clubmembers, membershipsprice);
    }
    BASICMEMBERSHIPS(int membershipsprice, int months) {
        super(membershipsprice, months);
    }
  int type() {
        return 0;
    }
    int monthlyfee() {
        return 0;
    }
    int recipt() {
        return 0;
    }
    int getcreated() {
        return 0;
    }

    @Override
    int totalfee() {
        return super.totalfee();
    }
}


