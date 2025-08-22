package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("TRAVEL AGENCY SYSTEM - COMPREHENSIVE TEST");

        testProductCalculations();
        testComplexDiscountScenarios();
        testUserTransactions();
        testBusinessLogic();
        testEdgeCases();
    }

    private static void testProductCalculations() {
        System.out.println("1. PRODUCT CALCULATIONS TEST:");
        
        System.out.println("Testing Hotel pricing (stars * 10000 * nights):");
        Hotel budget = new Hotel(0, "Budget Inn", "Barcelona", 2, 2, "Eco Stay");
        Hotel luxury = new Hotel(0, "Grand Resort", "Monaco", 4, 5, "Royal Palace");
        
        System.out.printf("Budget Hotel (2★, 2 nights): $%.0f%n", budget.getPrice());
        System.out.printf("Luxury Hotel (5★, 4 nights): $%.0f%n", luxury.getPrice());
        
        System.out.println("\nTesting House pricing by environments:");
        House studio = new House(0, "Studio Apt", "Berlin", 7, 1);
        House family = new House(0, "Family House", "Amsterdam", 10, 3);
        House mansion = new House(0, "Luxury Mansion", "Geneva", 5, 8);
        
        System.out.printf("Studio (1 env, 7 nights): $%.0f%n", studio.getPrice());
        System.out.printf("Family (3 env, 10 nights): $%.0f%n", family.getPrice());
        System.out.printf("Mansion (8 env, 5 nights): $%.0f%n", mansion.getPrice());
        System.out.println();
    }
    
    private static void testComplexDiscountScenarios() {
        System.out.println("2. COMPLEX DISCOUNT SCENARIOS:");
        
        List<House> smallComplex = createHouseList(3, "Small Complex");
        List<House> mediumComplex = createHouseList(5, "Medium Complex");
        List<House> largeComplex = createHouseList(8, "Large Complex");
        
        Complex small = new Complex(150000, "Small Residential", "Downtown", 7, smallComplex);
        Complex medium = new Complex(250000, "Medium Residential", "Midtown", 7, mediumComplex);
        Complex large = new Complex(400000, "Large Residential", "Uptown", 7, largeComplex);
        
        System.out.println("Small Complex (3 houses):");
        testComplexPricing(small, 3);
        
        System.out.println("Medium Complex (5 houses):");
        testComplexPricing(medium, 5);
        
        System.out.println("Large Complex (8 houses - max discount):");
        testComplexPricing(large, 8);
        System.out.println();
    }
    
    private static void testUserTransactions() {
        System.out.println("3. USER TRANSACTION SIMULATION:");
        
        Users richUser = new Users("Alexander", 500000, new ArrayList<>());
        Users middleUser = new Users("Maria", 200000, new ArrayList<>());
        Users budgetUser = new Users("Carlos", 75000, new ArrayList<>());
        
        Hotel expensiveHotel = new Hotel(0, "Ultra Luxury", "Dubai", 5, 5, "Burj Al Arab");
        House moderateHouse = new House(0, "City Apartment", "Madrid", 7, 2);
        Hotel budgetHotel = new Hotel(0, "Hostel", "Prague", 10, 1, "Backpacker Inn");
        
        System.out.println("Rich User Transactions:");
        simulateUserActivity(richUser, expensiveHotel, moderateHouse, budgetHotel);
        
        System.out.println("Middle Class User Transactions:");
        simulateUserActivity(middleUser, expensiveHotel, moderateHouse, budgetHotel);
        
        System.out.println("Budget User Transactions:");
        simulateUserActivity(budgetUser, expensiveHotel, moderateHouse, budgetHotel);
        System.out.println();
    }
    
    private static void testBusinessLogic() {
        System.out.println("4. BUSINESS LOGIC & COMPOSITE PATTERN:");
        
        Hotel flight = new Hotel(0, "Flight Component", "International", 1, 3, "Sky Airlines");
        House accommodation = new House(0, "Resort Stay", "Maldives", 7, 4);
        
        List<House> excursionHouses = createHouseList(2, "Excursion");
        Complex excursions = new Complex(80000, "Island Tours", "Maldives", 1, excursionHouses);
        
        List<Products> vacation = new ArrayList<>();
        vacation.add(flight);
        vacation.add(accommodation);
        vacation.add(excursions);
        
        Package dreamVacation = new Package(0, "Maldives Dream Package", vacation);
        
        System.out.printf("Flight cost: $%.0f%n", flight.getPrice());
        System.out.printf("Resort cost: $%.0f%n", accommodation.getPrice());
        System.out.printf("Excursions cost: $%.0f%n", excursions.calculatePrice(2));
        System.out.printf("TOTAL PACKAGE: $%.0f%n", dreamVacation.getPrice());
        
        Users customer = new Users("Premium Client", 1000000, new ArrayList<>());
        
        List<Products> available = new ArrayList<>();
        available.add(dreamVacation);
        available.add(flight);
        available.add(accommodation);
        
        UserManager.showAffordableProducts(customer, available);
        
        if (customer.hire(dreamVacation)) {
            System.out.printf("Purchase successful! Remaining balance: $%.0f%n", customer.getBalance());
        }
        System.out.println();
    }
    
    private static void testEdgeCases() {
        System.out.println("5. EDGE CASES & STRESS TESTS:");
        
        System.out.println("Testing null safety:");
        Hotel nullHotel = new Hotel(0, "Test Hotel", "Test", null, null, "Test");
        System.out.printf("Hotel with null values: $%.0f%n", nullHotel.getPrice());
        
        House nullHouse = new House(0, "Test House", "Test", null, null);
        System.out.printf("House with null values: $%.0f%n", nullHouse.getPrice());
        
        System.out.println("\nTesting user ranking system:");
        List<Users> competitors = new ArrayList<>();
        
        for (int i = 1; i <= 5; i++) {
            Users user = new Users("User" + i, 1000000, new ArrayList<>());
            for (int j = 0; j < i * 2; j++) {
                user.hire(new Hotel(0, "Purchase" + j, "City", 1, 1, "Hotel" + j));
            }
            competitors.add(user);
        }
        
        UserManager.displaySortedUsers(competitors);
        
        System.out.println("Testing complex with 0 units:");
        List<House> emptyComplex = new ArrayList<>();
        Complex empty = new Complex(100000, "Empty Complex", "Test Location", 1, emptyComplex);
        System.out.printf("Empty complex price: $%.0f%n", empty.calculatePrice(0));
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
    
    private static List<House> createHouseList(int count, String prefix) {
        List<House> houses = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            houses.add(new House(0, prefix + " House " + i, "Location " + i, 3, 2));
        }
        return houses;
    }
    
    private static void testComplexPricing(Complex complex, int totalUnits) {
        System.out.printf("  All %d units: $%.0f (%.0f%% discount)%n", 
            totalUnits, complex.calculatePrice(totalUnits),
            totalUnits > 5 ? 50.0 : totalUnits * 10.0);
        System.out.printf("  1 unit only: $%.0f (individual price)%n", 
            complex.calculatePrice(1));
        if (totalUnits > 2) {
            System.out.printf("  %d units: $%.0f (partial rental)%n", 
                totalUnits - 1, complex.calculatePrice(totalUnits - 1));
        }
        System.out.println();
    }
    
    private static void simulateUserActivity(Users user, Products expensive, Products moderate, Products budget) {
        System.out.printf("  %s (Balance: $%.0f)%n", user.getName(), user.getBalance());
        
        System.out.printf("    Trying expensive ($%.0f): ", expensive.getPrice());
        boolean success1 = user.hire(expensive);
        System.out.println(success1 ? "SUCCESS" : "FAILED");
        
        System.out.printf("    Trying moderate ($%.0f): ", moderate.getPrice());
        boolean success2 = user.hire(moderate);
        System.out.println(success2 ? "SUCCESS" : "FAILED");
        
        System.out.printf("    Trying budget ($%.0f): ", budget.getPrice());
        boolean success3 = user.hire(budget);
        System.out.println(success3 ? "SUCCESS" : "FAILED");
        
        System.out.printf("    Final: %d purchases, $%.0f remaining%n%n", 
            user.getPurchaseCount(), user.getBalance());
    }


}