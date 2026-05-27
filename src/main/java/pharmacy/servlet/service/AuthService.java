package pharmacy.servlet.service;

import lombok.Getter;
import pharmacy.servlet.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List <Customer> customers;
    @Getter
    private static AuthService data = new AuthService();

    public AuthService (){
        customers = new ArrayList<Customer>();
        Customer customer1 = new Customer("John", "1234");
        Customer customer2 = new Customer("Jane", "4321");

        customers.add(customer1);
        customers.add(customer2);
    }

    public boolean identify (String login, String password){
        if (login.isEmpty() || password.isEmpty()){
            return false;
        }

        for (Customer customer : customers){
            if (customer.getLogin().equals(login) && customer.getPassword().equals(password)){
                return true;
            }
        }
        return false;
    }

    public void save (Customer customer){
        customers.add(customer);
    }
}
