package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class UserManager {
    
    public static List<Users> sortUsersByPurchases(List<Users> users) {
        List<Users> sortedUsers = new ArrayList<>(users);
        Collections.sort(sortedUsers, new Comparator<Users>() {
            @Override
            public int compare(Users u1, Users u2) {
                return Integer.compare(u2.getPurchaseCount(), u1.getPurchaseCount());
            }
        });
        return sortedUsers;
    }
    
    public static void showAffordableProducts(Users user, List<Products> availableProducts) {
        List<Products> affordable = user.getAvailableOptions(availableProducts);
        
        System.out.println("Products " + getUserName(user) + " can afford:");
        System.out.println("Current balance: $" + getUserBalance(user));
        
        if (affordable.isEmpty()) {
            System.out.println("No products available within budget.");
        } else {
            for (Products product : affordable) {
                System.out.println("- " + product.getDescription() + 
                                 " ($" + product.getPrice() + ")");
            }
        }
        System.out.println();
    }
    
    public static void displaySortedUsers(List<Users> users) {
        List<Users> sorted = sortUsersByPurchases(users);
        
        System.out.println("Users sorted by purchase count (highest to lowest):");
        
        for (int i = 0; i < sorted.size(); i++) {
            Users user = sorted.get(i);
            System.out.println((i + 1) + ". " + getUserName(user) + 
                             " - " + user.getPurchaseCount() + " purchases");
        }
        System.out.println();
    }
    
    private static String getUserName(Users user) {
        return user.getName();
    }
    
    private static double getUserBalance(Users user) {
        return user.getBalance();
    }
}
