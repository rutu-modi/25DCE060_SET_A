package club.model;

public class BasicMembership extends membership{
    static int id = 0;
    String name;
    int months;
    int fee = 1000;
    int total;
    String type = "BASIC";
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
        total = months*fee;
        return total;
    }
    public String receipt()
    {return id + name + type + months + "Rs. " + String.format("%.2f", total);}
    public static int getCreated()
    {return id;}
    BasicMembership(String name)
    {
        this(name, 1);
    }
    BasicMembership(String name,int months)
    {
        this.name = name;
        this.months = months;
    }
}
