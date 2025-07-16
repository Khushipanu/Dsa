import java.util.*;
public class FractionalKnapsack {
    public static void main(String args[]){
        //value jada weight km
        int weight[]={10,20,30};
        int val[]={60,100,120};
        int W=50;
        double ratio[][]=new double[val.length][2];
        //0th -> idx  1 col-> items ratio
        for(int i=0;i<val.length;i++){
            ratio[i][0]=i;
            double r=val[i]/weight[i];
            ratio[i][1]=r;
            System.out.println(r);
        }
        //ascending order sorting
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));
        int finalval=0;
        for(int i=ratio.length-1;i>=0;i--){
            int idx=(int)ratio[i][0];
            if(W>=weight[idx]){  //include full item
                finalval+=val[idx];
                W-=weight[idx];
            }else{  //poora nhi kr skte include pr aadha kr skte ho
                finalval+=(ratio[i][1]*W); //ye W bacha hua weight hai
                W=0;
                break;

            }
        }
        System.out.println(finalval);
    }

    
}
