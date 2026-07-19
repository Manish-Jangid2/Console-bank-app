package Repository;

import domain.Customer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerRepo {
    public static final Map<String, Customer> customerById = new HashMap<>();

    public static List<Customer> findAll() {
        return new ArrayList<>(customerById.values());
    }

    public void save(Customer c) {
        customerById.put(c.getId(), c);
    }
}
