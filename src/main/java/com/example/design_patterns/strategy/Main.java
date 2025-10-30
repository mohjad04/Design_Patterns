package com.example.design_patterns.strategy;

import com.example.design_patterns.strategy.discountStrategies.CustomerTypeStartegy;
import com.example.design_patterns.strategy.discountStrategies.GoldCustomer;
import com.example.design_patterns.strategy.discountStrategies.SilverCustomer;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Mohammad" , Type.Gold);
        Customer c2 = new Customer("Mary" , Type.Silver);

        ArrayList<Customer> customers = new ArrayList<Customer>();
        customers.add(c1);
        customers.add(c2);

        for (Customer customer : customers) {
            System.out.println(customer.getId() + " " + customer.getName());
        }

        System.out.println("Please enter the customer id you wish to buy for him : ");


        Scanner sc = new Scanner(System.in);
        long id = sc.nextLong();

        Customer selectedCustomer = null;
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                selectedCustomer = customer;
            }
        }

        System.out.println("Please enter the price of the order ");
        double price = sc.nextDouble();


        CustomerTypeStartegy customerTypeStartegy =null;

        if (selectedCustomer.getType() == Type.Gold) {
            System.out.println("1");
            customerTypeStartegy = new GoldCustomer();
        }
        else if (selectedCustomer.getType() == Type.Silver) {
            System.out.println("2");
            customerTypeStartegy = new SilverCustomer();
        }

        OrderManager orderManager = new OrderManager();
        orderManager.setCustomerTypeStartegy(customerTypeStartegy);
        Order order = orderManager.createOrder(selectedCustomer,price);

        System.out.println("The final price is " + order.getFinalPrice() + " because you are a " + selectedCustomer.getType() + " customer ");
    }
}
