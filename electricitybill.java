import java.util.*;
public class electricitybill {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int unit = sc.nextInt();
        int bill = 0;
        if(unit <= 100){
            bill = unit * 10;
        }else if( unit <= 200){
            bill = 1000+((unit -100)*15);
        }else if( unit<= 300  ){
            bill = 2500+((unit -200)*20);
        }else if(unit > 300){
            bill = 4500+((unit - 300)*25);

        }
        System.out.println(bill);
        
  }
}
