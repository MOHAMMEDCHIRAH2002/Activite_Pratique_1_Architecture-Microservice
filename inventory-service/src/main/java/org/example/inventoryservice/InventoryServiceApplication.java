package org.example.inventoryservice;

import org.example.inventoryservice.entities.Product;
import org.example.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder()
							.name("Product 1")
							.price(100.0)
							.quantity(5)
					.build());
			productRepository.save(Product.builder()
							.name("Product 2")
							.price(150.0)
							.quantity(2)
					.build());
			productRepository.save(Product.builder()
							.name("Product 3")
							.price(200.0)
							.quantity(3)
					.build());
		};
	}
}
