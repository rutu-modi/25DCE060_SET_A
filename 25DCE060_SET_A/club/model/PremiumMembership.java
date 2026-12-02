package club.model;

public class PremiumMembership extends membership /* implements Freezeable */{
    int fee = 2500;
    String type = "PREMIUM";
     @Override 
    public String type()
    {
        return type;
    }
    protected int monthlyFee()
    {
        return fee;
    }
    public int totalFee(int months)
    {
        int total = super.totalFee(months);
        if(months >= 6)
           return total -= total/10;
        return total;
    }
     public static int getCreated()
   {return id;}
    PremiumMembership(String name)
   {
        this(name, 1);
   }
   PremiumMembership(String name,int months)
   {
        this.name = name;
        this.months = months;
   }
   /*  int getFrozenDays(int frozenDays)
    {
        return frozenDays;
    }
     String freeze(int days, int frozenDays)
     {
        try {
           int x = days + frozenDays;
        } catch (FreezeLimitException ) {
            days = 30-frozenDays;
            return("Freeze limit exceeded: only " + days  + " left");
        }
        return "frozen " + days + "Day(s)";
     } 
     */
}