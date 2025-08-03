package com.exercise.config;

import java.time.Instant;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.exercise.entities.Category;
import com.exercise.entities.Order;
import com.exercise.entities.OrderItem;
import com.exercise.entities.Payment;
import com.exercise.entities.Product;
import com.exercise.entities.User;
import com.exercise.entities.enums.OrderStatus;
import com.exercise.repositories.CategoryRepository;
import com.exercise.repositories.OrderItemRepository;
import com.exercise.repositories.OrderRepository;
import com.exercise.repositories.ProductRepository;
import com.exercise.repositories.UserRepository;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private OrderItemRepository orderItemRepository;

	@Override
	public void run(String... args) throws Exception {
		User user = new User(null, "Maria Brown", "maria@gmail.com", "999999999", "123456");
		User user2 = new User(null, "Alex Green", "alex@gmail.com", "888888888", "777777");

		Order o1 = new Order(null, Instant.parse("2022-11-20T19:53:07Z"), OrderStatus.PAID, user);
		
		Category c1 = new Category(null,"Eletronics");
		Category c2 = new Category(null,"Books");
		Product p1 = new Product(null, "xxxxxxxxx","bbbbbbbbbb",90.5,"");

		userRepository.saveAll(Arrays.asList(user, user2));
		orderRepository.saveAll(Arrays.asList(o1));
		categoryRepository.saveAll(Arrays.asList(c1,c2));
		productRepository.saveAll(Arrays.asList(p1));
		
		p1.getCategories().add(c2);
		productRepository.saveAll(Arrays.asList(p1));
		
		OrderItem oi1 = new OrderItem(o1,p1,2,p1.getPrice());
		
		orderItemRepository.saveAll(Arrays.asList(oi1));
		
		Payment pay1 = new Payment(null,Instant.parse("2022-11-20T19:53:07Z"),o1);
		o1.setPayment(pay1);
		
		orderRepository.save(o1);
				
	}

}
