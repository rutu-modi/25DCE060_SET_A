package club.Model;

    
abstract class Membership {
    static int id = 0;
    String name;
    int months;
    int fee;
    int total;
    String type;
   public String type()
   {return "";};
   protected int monthlyFee()
   {return 0;};
   public int totalFee(int months){
    int total = 0;
    return total;
   }
   public String receipt()
   {return "";}
   public static int getCreated()
   {
    return id;}
   Membership()
   {}
   Membership(String name)
   {
   }
   Membership(String name,int months)
   {
    
   }
}
