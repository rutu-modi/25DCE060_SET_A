package club.app;

import club.model.BasicMembership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
      Membership Array[] =  { new BasicMembership("Asha",3),
          new BasicMembership("Ravi"),
          new PremiumMembership("Meera",6),
          new PremiumMembership("karan",12),
        };
    }
}
