package src.model;

import java.io.*;
import java.util.Scanner;

import src.view.Window;

/**
 * Class used for actions in the shop
 */
public class Economy {
    /**
    *Does the right action when clicked on an item in the shop : @return true if there was no probleme , false otherwise
    * @param ind : index of the item we clicked on
    * @param cur : money
    * @param list : ShopData infos
    * @param products : list of items we can buy
    * @param choosingPlayer : the player who clicked
    */
    public static boolean shopAction(int ind, int cur, int[] list, Purchasable[] products,int choosingPlayer){
        boolean success = true; //Returned boolean
        if(list[ind+6]==1){ //If the item is already bought
            Economy.equip(ind,list,products,choosingPlayer); //Equips the item
        }
        else{success = Economy.buy(ind,cur,list,products,choosingPlayer);} // Buys the item
        return success;
    }

    /**
    *Buys an item in the shop and @return true if it worked , false otherwise
     * @param ind : index of the item we clicked on
     * @param cur : money
     * @param list : ShopData infos
     * @param products : list of items we can buy
     * @param choosingPlayer : the player who clicked
    */
    private static boolean buy(int ind, int cur,int[] list, Purchasable[] products,int choosingPlayer) {
        if(cur >= products[ind].getPrice()) { //If we have enought money
            GameState.updateCurrency(-products[ind].getPrice());
            list[ind+6] = 1; //Indicate that the item is bought
            equip(ind, list, products,choosingPlayer);
        }else{return false;}
        return true;
    }

    /**
     *Equips the item and saves the shopdata in the ShopData file
     * @param ind : index of the item we clicked on
     * @param list : ShopData infos
     * @param products : list of items we can buy
     * @param choosingPlayer : the player who clicked
     */
    private static void equip(int ind, int[] list,Purchasable[] products,int choosingPlayer){
        if(ind<=2){list[2+choosingPlayer]=ind+6;} //Checks if the item is a particle
        else{if(ind<=6){list[4+choosingPlayer]=ind+6;} //Checks if the item is a color
        else{list[choosingPlayer]=ind+6;}} //Checks if the item is a knife
        try{ //Rewrites the new ShopData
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