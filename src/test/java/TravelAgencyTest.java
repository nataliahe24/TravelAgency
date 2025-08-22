import org.example.Package;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.List;

import org.example.*;

public class TravelAgencyTest {
    
    private Hotel hotel;
    private House house;
    private Complex complex;
    private Users user;
    private Package travelPackage;
    
    @BeforeEach
    void setUp() {
        hotel = new Hotel(0, "Test Hotel", "Madrid", 3, 4, "Plaza Hotel");
        house = new House(0, "Test House", "Barcelona", 5, 2);
        
        List<House> houses = new ArrayList<>();
        houses.add(new House(0, "House1", "Location1", 3, 2));
        houses.add(new House(0, "House2", "Location2", 3, 2));
        houses.add(new House(0, "House3", "Location3", 3, 2));
        
        complex = new Complex(150000, "Test Complex", "Madrid", 7, houses);
        user = new Users("TestUser", 200000, new ArrayList<>());
        
        List<Products> products = new ArrayList<>();
        products.add(hotel);
        products.add(house);
        travelPackage = new Package(0, "Test Package", products);
    }

    @Test
    void testHotelPricing() {
        assertEquals(120000.0, hotel.getPrice(), "Hotel price calculation incorrect");
    }

    @Test
    void testHousePricing() {
        assertEquals(150000.0, house.getPrice(), "House price calculation incorrect");
    }

    @Test
    void testHousePricingByEnvironments() {
        House studio = new House(0, "Studio", "City", 4, 1);
        House family = new House(0, "Family", "City", 4, 3);
        House mansion = new House(0, "Mansion", "City", 4, 6);
        
        assertEquals(60000.0, studio.getPrice());
        assertEquals(120000.0, family.getPrice());
        assertEquals(200000.0, mansion.getPrice());
    }

    @Test
    void testComplexDiscountAllUnits() {
        assertEquals(105000.0, complex.calculatePrice(3), "Complex discount for all units incorrect");
    }

    @Test
    void testComplexSingleUnit() {
        assertEquals(90000.0, complex.calculatePrice(1), "Complex single unit pricing incorrect");
    }

    @Test
    void testComplexPartialUnits() {
        double expected = 180000.0;
        assertEquals(expected, complex.calculatePrice(2), "Complex partial units pricing incorrect");
    }

    @Test
    void testComplexLargeDiscount() {
        List<House> largeHouses = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            largeHouses.add(new House(0, "House" + i, "Location", 3, 2));
        }
        Complex largeComplex = new Complex(400000, "Large Complex", "City", 7, largeHouses);
        
        assertEquals(200000.0, largeComplex.calculatePrice(7), "Large complex max discount incorrect");
    }

    @Test
    void testPackageComposition() {
        double expectedPrice = hotel.getPrice() + house.getPrice();
        assertEquals(expectedPrice, travelPackage.getPrice(), "Package composition pricing incorrect");
    }

    @Test
    void testUserSuccessfulPurchase() {
        double initialBalance = user.getBalance();
        boolean result = user.hire(hotel);
        
        assertTrue(result, "Purchase should be successful");
        assertEquals(1, user.getPurchaseCount(), "Purchase count incorrect");
        assertEquals(initialBalance - hotel.getPrice(), user.getBalance(), "Balance not updated correctly");
    }

    @Test
    void testUserInsufficientFunds() {
        Users poorUser = new Users("PoorUser", 50000, new ArrayList<>());
        boolean result = poorUser.hire(hotel);
        
        assertFalse(result, "Purchase should fail with insufficient funds");
        assertEquals(0, poorUser.getPurchaseCount(), "Purchase count should remain 0");
        assertEquals(50000, poorUser.getBalance(), "Balance should remain unchanged");
    }

    @Test
    void testUserAffordableOptions() {
        List<Products> availableProducts = new ArrayList<>();
        availableProducts.add(hotel);
        availableProducts.add(house);
        
        Hotel expensiveHotel = new Hotel(0, "Expensive", "Dubai", 10, 5, "Luxury");
        availableProducts.add(expensiveHotel);
        
        List<Products> affordable = user.getAvailableOptions(availableProducts);
        
        assertEquals(2, affordable.size(), "Should have 2 affordable products");
        assertTrue(affordable.contains(hotel), "Should include hotel");
        assertTrue(affordable.contains(house), "Should include house");
        assertFalse(affordable.contains(expensiveHotel), "Should not include expensive hotel");
    }

    @Test
    void testUserManagerSorting() {
        Users user1 = new Users("User1", 1000000, new ArrayList<>());
        Users user2 = new Users("User2", 1000000, new ArrayList<>());
        Users user3 = new Users("User3", 1000000, new ArrayList<>());
        
        user1.hire(hotel);
        user1.hire(house);
        user1.hire(hotel);
        
        user2.hire(hotel);
        user2.hire(house);
        
        user3.hire(hotel);
        
        List<Users> users = new ArrayList<>();
        users.add(user2);
        users.add(user3);
        users.add(user1);
        
        List<Users> sorted = UserManager.sortUsersByPurchases(users);
        
        assertEquals(user1, sorted.get(0), "User1 should be first with most purchases");
        assertEquals(user2, sorted.get(1), "User2 should be second");
        assertEquals(user3, sorted.get(2), "User3 should be last");
    }

    @Test
    void testNullSafety() {
        Hotel nullHotel = new Hotel(0, "Null Hotel", "City", null, null, "Test");
        House nullHouse = new House(0, "Null House", "City", null, null);
        
        assertEquals(0.0, nullHotel.getPrice(), "Null hotel should return 0");
        assertEquals(0.0, nullHouse.getPrice(), "Null house should return 0");
    }

    @Test
    void testComplexEmptyUnits() {
        List<House> emptyList = new ArrayList<>();
        Complex emptyComplex = new Complex(100000, "Empty", "City", 1, emptyList);
        
        assertEquals(0.0, emptyComplex.calculatePrice(0), "Empty complex should return 0");
    }

    @Test
    void testNestedPackages() {
        List<Products> innerProducts = new ArrayList<>();
        innerProducts.add(hotel);
        Package innerPackage = new Package(0, "Inner Package", innerProducts);
        
        List<Products> outerProducts = new ArrayList<>();
        outerProducts.add(house);
        outerProducts.add(innerPackage);
        Package outerPackage = new Package(0, "Outer Package", outerProducts);
        
        double expected = house.getPrice() + hotel.getPrice();
        assertEquals(expected, outerPackage.getPrice(), "Nested packages should work correctly");
    }
}
