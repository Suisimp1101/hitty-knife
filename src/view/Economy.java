package src.view;

import src.model.GameState;
import src.model.Purchasable;

import java.io.*;
import java.util.Scanner;

public class Economy {
    public static boolean shopAction(int ind, int cur, int[] list, Purchasable[] products,int choosingPlayer){
        boolean success = true;
        if(list[ind+6]==1){
            Economy.equip(ind,list,products,choosingPlayer);
        }
        else{success = Economy.buy(ind,cur,list,products,choosingPlayer);}
        return success;
    }
    private static boolean buy(int ind, int cur,int[] list, Purchasable[] products,int choosingPlayer) {
        if(cur >= products[ind].getPrice()) {
            GameState.updateCurrency(-products[ind].getPrice());
            list[ind+6] = 1;
            equip(ind, list, products,choosingPlayer);
        }else{return false;}
        return true;
    }

    private static void equip(int ind, int[] list,Purchasable[] products,int choosingPlayer){
        if(ind<=2){list[2+choosingPlayer]=ind+6;}
        else{if(ind<=6){list[4+choosingPlayer]=ind+6;}
        else{list[choosingPlayer]=ind+6;}}
        try{
            (new File(Window.BASE+"Data/ShopData")).createNewFile();
            PrintWriter writerDataShop = new PrintWriter(Window.BASE+"Data/ShopData");
            writerDataShop.println("CURRENTKNIFE1:" + list[0]);
            writerDataShop.println("CURRENTKNIFE2:" + list[1]);
            writerDataShop.println("CURRENTPARTICLE1:" + list[2]);
            writerDataShop.println("CURRENTPARTICLE2:" + list[3]);
            writerDataShop.println("CURRENTCOLOR1:" + list[4]);
            writerDataShop.println("CURRENTCOLOR2:" + list[5]);
            for(int i = 6 ; i<list.length;i++){
                writerDataShop.println(products[i-6].getName()+":" + list[i]);
            }
            writerDataShop.close();
        } catch (Exception error){
            System.out.println(error.getMessage());
        }
    }
}