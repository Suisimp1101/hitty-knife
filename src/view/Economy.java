package src.view;

import src.model.GameState;
import src.model.Purchasable;

import java.io.*;
import java.util.Scanner;

public class Economy {
    public static boolean shopAction(int ind, int cur, int[] availableList, Purchasable[] products,int choosingPlayer){
        boolean success = true;
        if(availableList[ind+6]==1){
            Economy.equip(ind,availableList,products,choosingPlayer);
        }
        else{success = Economy.buy(ind,cur,availableList,products,choosingPlayer);}
        return success;
    }
    private static boolean buy(int ind, int cur,int[] availableList, Purchasable[] products,int choosingPlayer) {
        if(cur >= products[ind].getPrice()) {
            GameState.updateCurrency(-products[ind].getPrice());
            availableList[ind] = 1;
            equip(ind, availableList, products,choosingPlayer);
        }else{return false;}
        return true;
    }

    private static void equip(int ind, int[] availableList,Purchasable[] products,int choosingPlayer){
        if(ind<=2){availableList[2+choosingPlayer]=ind;}
        else{if(ind<=6){availableList[4+choosingPlayer]=ind;}
        else{availableList[choosingPlayer]=ind;}}
        try{
            (new File(Window.BASE+"Data/ShopData")).createNewFile();
            PrintWriter writerDataShop = new PrintWriter(Window.BASE+"Data/ShopData");
            writerDataShop.println("CURRENTKNIFE1:" + availableList[0]);
            writerDataShop.println("CURRENTKNIFE2:" + availableList[1]);
            writerDataShop.println("CURRENTPARTICLE1:" + availableList[2]);
            writerDataShop.println("CURRENTPARTICLE2:" + availableList[3]);
            writerDataShop.println("CURRENTCOLOR1:" + availableList[4]);
            writerDataShop.println("CURRENTCOLOR2:" + availableList[5]);
            for(int i = 6 ; i<availableList.length;i++){
                writerDataShop.println(products[i-6].getName()+":" + availableList[i]);
            }
            writerDataShop.close();
        } catch (Exception error){
            System.out.println(error.getMessage());
        }
    }
}