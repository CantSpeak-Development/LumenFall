package mazegame.entity;

import mazegame.LocalLanguage;

public class Money {
	 private int total;

     public Money() {
         total = 0;
     }

     public Money(int total) {
         this.total = total;
     }

     public void Add(int amount) {
         total += amount;
     }

     public boolean Subtract(int amount) {
         if (amount > total)
             return false;
         total -= amount;
         return true;
     }

     public double GetWeight() {
         return (double)total/100;
     }
     
     public int getTotal() {
    	 return total;
     }

     public String toString() {
         if (total < 1)
             return LocalLanguage.instance.call("noMoney");
         if (total == 1)
             return LocalLanguage.instance.call("oneMoney");;
         return String.format(LocalLanguage.instance.call("money"), total);
     }
 }
