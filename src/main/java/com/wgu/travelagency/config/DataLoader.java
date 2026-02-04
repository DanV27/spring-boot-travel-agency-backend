package com.wgu.travelagency.config;

import com.wgu.travelagency.dao.CustomerRepository;
import com.wgu.travelagency.dao.DivisionRepository;
import com.wgu.travelagency.entities.Customer;
import com.wgu.travelagency.entities.Division;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final DivisionRepository divisionRepository;

    public DataLoader(CustomerRepository customerRepository,
                      DivisionRepository divisionRepository) {
        this.customerRepository = customerRepository;
        this.divisionRepository = divisionRepository;
    }

    @Override
    public void run(String... args) {

        // Requirement I: Do not overwrite/reseed customers every time the app runs.
        if (customerRepository.count() >= 5) {
            return;
        }

        List<Division> divisions = divisionRepository.findAll();
        if (divisions.isEmpty()) {
            return; // Cannot assign required division if none exist.
        }

        // Seed 5 sample customers with non-null postal codes and divisions.
        seed("Daniel", "Valenzuela", "123 Main St", "60601", "3125550101", divisions.get(0));
        seed("Maria", "Mendoza", "55 Lake Shore Dr", "60611", "3125550102", divisions.get(1 % divisions.size()));
        seed("Chris", "NG", "900 W Addison", "60613", "3125550103", divisions.get(2 % divisions.size()));
        seed("Ava", "Johnson", "14 W Oak St", "60610", "3125550104", divisions.get(3 % divisions.size()));
        seed("Sam", "Manson", "777 State St", "60602", "3125550105", divisions.get(4 % divisions.size()));
    }

    private void seed(String firstName,
                      String lastName,
                      String address,
                      String postalCode,
                      String phone,
                      Division division) {

        Customer customer = new Customer();
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        customer.setAddress(address);
        customer.setPostalCode(postalCode);
        customer.setPhone(phone);
        customer.setDivision(division);

        customerRepository.save(customer);
    }
}

