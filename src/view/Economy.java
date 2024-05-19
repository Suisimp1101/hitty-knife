package src.view;

import src.model.GameState;
import src.model.Purchasable;

import java.io.*;

/**
 * The Economy class handles the purchasing and equipping of items in the shop.
 */
public class Economy {

    /**
     * Processes a shop action, either buying or equipping an item.
     * @param ind The index of the item in the shop.
     * @param cur The current currency of the player.
     * @param list The list of purchased items.
     * @param products The array of purchasable products.
     * @param choosingPlayer The player making the choice.
     * @return true if the action was successful, false otherwise.
     */
    public static boolean shopAction(int ind, int cur, int[] list, Purchasable[] products, int choosingPlayer) {
        boolean success = true;
        if (list[ind + 6] == 1) { // Check if the item is already purchased
            Economy.equip(ind, list, products, choosingPlayer); // Equip the item if already purchased
        } else {
            success = Economy.buy(ind, cur, list, products, choosingPlayer); // Try to buy the item if not already purchased
        }
        return success; // Return the success status
    }

    /**
     * Handles the purchasing of an item.
     * @param ind The index of the item in the shop.
     * @param cur The current currency of the player.
     * @param list The list of purchased items.
     * @param products The array of purchasable products.
     * @param choosingPlayer The player making the purchase.
     * @return true if the purchase was successful, false otherwise.
     */
    private static boolean buy(int ind, int cur, int[] list, Purchasable[] products, int choosingPlayer) {
        if (cur >= products[ind].getPrice()) { // Check if the player has enough currency
            GameState.updateCurrency(-products[ind].getPrice()); // Deduct the price from the player's currency
            list[ind + 6] = 1; // Mark the item as purchased
            equip(ind, list, products, choosingPlayer); // Equip the item
        } else {
            return false; // Return false if the player doesn't have enough currency
        }
        return true; // Return true if the purchase was successful
    }

    /**
     * Equips an item to the player.
     * @param ind The index of the item in the shop.
     * @param list The list of purchased items.
     * @param products The array of purchasable products.
     * @param choosingPlayer The player equipping the item.
     */
    private static void equip(int ind, int[] list, Purchasable[] products, int choosingPlayer) {
        if (ind <= 2) { // Check if the item is a particle effect
            list[2 + choosingPlayer] = ind + 6; // Equip particle effect
        } else if (ind <= 6) { // Check if the item is a color
            list[4 + choosingPlayer] = ind + 6; // Equip color
        } else { // Item is a knife
            list[choosingPlayer] = ind + 6; // Equip knife
        }
        saveShopData(list, products); // Save the updated shop data to a file
    }

    /**
     * Saves the shop data to a file.
     * @param list The list of purchased items.
     * @param products The array of purchasable products.
     */
    private static void saveShopData(int[] list, Purchasable[] products) {
        try {
            (new File(Window.BASE + "Data/ShopData")).createNewFile(); // Create the shop data file if it doesn't exist
            PrintWriter writerDataShop = new PrintWriter(Window.BASE + "Data/ShopData"); // Open the file for writing
            writerDataShop.println("CURRENTKNIFE1:" + list[0]); // Write current knife for player 1
            writerDataShop.println("CURRENTKNIFE2:" + list[1]); // Write current knife for player 2
            writerDataShop.println("CURRENTPARTICLE1:" + list[2]); // Write current particle effect for player 1
            writerDataShop.println("CURRENTPARTICLE2:" + list[3]); // Write current particle effect for player 2
            writerDataShop.println("CURRENTCOLOR1:" + list[4]); // Write current color for player 1
            writerDataShop.println("CURRENTCOLOR2:" + list[5]); // Write current color for player 2
            for (int i = 6; i < list.length; i++) { // Write purchased status for each item
                writerDataShop.println(products[i - 6].getName() + ":" + list[i]);
            }
            writerDataShop.close(); // Close the writer
        } catch (Exception error) {
            System.out.println(error.getMessage()); // Print any errors that occur during file writing
        }
    }
}