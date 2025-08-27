package com.example.Inventory_service;

import com.example.Inventory_service.Repository.InventoryRepository;
import com.example.Inventory_service.model.Inventory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);}

        @Bean
                public CommandLineRunner loadData(InventoryRepository inventoryRepository)
        {
            return args->{
                Inventory inventory=new Inventory();
                inventory.setQuantity(120);
                inventory.setSkuCode("iphone_13");
                inventoryRepository.save(inventory);
                Inventory inventory1=new Inventory();
                inventory1.setQuantity(120);
                inventory1.setSkuCode("iphone_13_red");
                inventoryRepository.save(inventory1);
            };
        }
	}


