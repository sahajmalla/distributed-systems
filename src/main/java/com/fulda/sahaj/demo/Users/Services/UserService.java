package com.fulda.sahaj.demo.Users.Services;

import com.fulda.sahaj.demo.Users.Models.Address;
import com.fulda.sahaj.demo.Users.Models.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final List<User> users = new ArrayList<>();

    public UserService() {
        // Create addresses for users
        List<Address> addresses1 = new ArrayList<>();
        addresses1.add(new Address("Main Street 123", "Berlin", "10115", "Germany", "shipping"));
        addresses1.add(new Address("Main Street 123", "Berlin", "10115", "Germany", "billing"));
        
        List<Address> addresses2 = new ArrayList<>();
        addresses2.add(new Address("Oak Avenue 456", "Munich", "80331", "Germany", "shipping"));
        addresses2.add(new Address("Pine Road 789", "Munich", "80331", "Germany", "home"));
        
        List<Address> addresses3 = new ArrayList<>();
        addresses3.add(new Address("Riverside Drive 321", "Hamburg", "20095", "Germany", "billing"));
        addresses3.add(new Address("Riverside Drive 321", "Hamburg", "20095", "Germany", "shipping"));
        addresses3.add(new Address("Park Lane 654", "Hamburg", "20095", "Germany", "home"));
        
        List<Address> addresses4 = new ArrayList<>();
        addresses4.add(new Address("Commerce Boulevard 987", "Frankfurt", "60311", "Germany", "shipping"));
        
        List<Address> addresses5 = new ArrayList<>();
        addresses5.add(new Address("University Street 246", "Cologne", "50667", "Germany", "home"));
        addresses5.add(new Address("University Street 246", "Cologne", "50667", "Germany", "billing"));

        // Create users with addresses
        users.add(new User(1, "John", "Doe", "john.doe@example.com", addresses1));
        users.add(new User(2, "Jane", "Smith", "jane.smith@example.com", addresses2));
        users.add(new User(3, "Michael", "Johnson", "michael.johnson@example.com", addresses3));
        users.add(new User(4, "Emily", "Williams", "emily.williams@example.com", addresses4));
        users.add(new User(5, "David", "Brown", "david.brown@example.com", addresses5));
    }

    public List<User> getAll() {
        return users;
    }

    public User findUserById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public User addUser(User user) {
        users.add(user);
        return user;
    }

    /**
     * Gets the current user ID.
     * For now, returns a hardcoded user ID.
     * 
     * @return the user ID as a String
     */
    public String getUserId() {
        return "1"; // Hardcoded user ID for now
    }

    // Circular dependency demonstration - COMMENTED OUT
    // @Autowired
    // private OrderService orderService;
    //
    // /**
    //  * Gets the most recent order for the current user.
    //  * 
    //  * This method creates a circular dependency with OrderService.
    //  * 
    //  * @return the most recent Order for the current user
    //  */
    // public Order getRecentOrderForUser() {
    //     String userId = getUserId();
    //     return orderService.getRecentOrderForUser(userId);
    // }
}
