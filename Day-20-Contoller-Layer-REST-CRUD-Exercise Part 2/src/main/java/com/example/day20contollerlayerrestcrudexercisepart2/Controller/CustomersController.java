package com.example.day20contollerlayerrestcrudexercisepart2.Controller;

import com.example.day20contollerlayerrestcrudexercisepart2.Model.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomersController {

    ArrayList<Customers> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customers> getCustomers () {
        return customers;
    }

    @PostMapping("/add")
    public String addCustomers(@RequestBody Customers customers) {
        this.customers.add(customers);

        return "Customer added successfully";
    }

    @PutMapping("/update/{index}")
    public String updateCustomers (@PathVariable int index, @RequestBody Customers customers) {
        this.customers.set(index, customers);

        return "Customer updated successfully";
    }

    @DeleteMapping("/delete/{index}")
    public String deleteCustomers (@PathVariable int index) {
        this.customers.remove(index);

        return "Customer deleted successfully";
    }

    @PutMapping("/deposit/{index}")
    public String depositMoney (@PathVariable int index, @RequestBody int money) {

//    public String depositMoney (@PathVariable int index, @RequestBody int customers) {
        Customers customers1 = new Customers();
        for (Customers customers2 : this.customers) {

            if (customers1.getId() == index) {
                if (money > 0) {
                    customers2.setBalance(customers2.getBalance() + money);
//                    customers.add(customers2);
                } else {
                    return "Enter real money";
                }
            }
        }
        return null;
    }





}
