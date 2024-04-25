package src.view;

import src.model.GameState;

import java.io.*;
import java.util.Scanner;

public class Economy {
    public static boolean shopAction(int ind, int cur){
        int count = 0;
        try{
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ShopData"));
            while (scanData.hasNextLine()) {
                count++;
                scanData.nextLine();
            }
            scanData.close();
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        int[] purchases = new int[count];
        try{
            Scanner scanData = new Scanner(new File(Window.BASE+"Data/ShopData"));
            for(int i=0;i<count;i++){
                purchases[i] = Integer.valueOf(scanData.nextLine().split(":")[1]);
            }
            scanData.close();
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
        boolean success = true;
        if(purchases[ind]==1 && ind>4){
            Economy.equip(ind,purchases);
        }
        else{success = Economy.buy(ind,cur,purchases);}
        return success;
    }
    private static boolean buy(int ind, int cur, int[] purchases) {
        switch(ind){
            case 6 : {
                if(cur >= 4000){GameState.updateCurrency(-4000);purchases[ind]++;equip(ind,purchases);}
                else{
                    //Erreur
                    return false;
                }
                break;
            }
            //Add cases for each buyable object
            default : { //Améliorations
                if(cur >= 1000*(purchases[ind]+1) && purchases[ind]<5){GameState.updateCurrency(-1000*(purchases[ind]+1));purchases[ind]++;}
                else{
                    //Erreur
                    return false;
                }
                break;
            }
        }
        try{
            (new File(Window.BASE+"Data/ShopData")).createNewFile();
            PrintWriter writerDataShop = new PrintWriter(Window.BASE+"Data/ShopData");
            writerDataShop.println("CURRENT1:"+purchases[0]);
            writerDataShop.println("CURRENT2:"+purchases[0]);
            writerDataShop.println("TARGETSIZE:"+purchases[2]);
            writerDataShop.println("KNIFESIZE:"+purchases[3]);
            writerDataShop.println("MONEYGAIN:"+purchases[4]);
            writerDataShop.println("FIRSTKNIFE:"+purchases[5]);
            writerDataShop.println("SPEEDYKNIFE:"+purchases[6]);
            writerDataShop.close();
        } catch (Exception error){
            System.out.println(error.getMessage());
        }
        return true;
    }

    private static void equip(int ind, int[] purchases){
        purchases[0] = ind;
        try{
            (new File(Window.BASE+"Data/ShopData")).createNewFile();
            PrintWriter writerDataShop = new PrintWriter(Window.BASE+"Data/ShopData");
            writerDataShop.println("CURRENT1:"+purchases[0]);
            writerDataShop.println("CURRENT2:"+purchases[0]);
            writerDataShop.println("TARGETSIZE:"+purchases[2]);
            writerDataShop.println("KNIFESIZE:"+purchases[3]);
            writerDataShop.println("MONEYGAIN:"+purchases[4]);
            writerDataShop.println("FIRSTKNIFE:"+purchases[5]);
            writerDataShop.println("SPEEDYKNIFE:"+purchases[6]);
            writerDataShop.close();
        } catch (Exception error){
            System.out.println(error.getMessage());
        }
    }
}