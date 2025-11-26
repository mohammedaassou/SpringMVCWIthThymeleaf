package ma.mundiapolis.thymeleafMohamed;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import ma.mundiapolis.thymeleafMohamed.entities.Product;
import ma.mundiapolis.thymeleafMohamed.repository.ProductRepository;

@SpringBootApplication()
public class ThymeleafApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThymeleafApplication.class, args);
    }

    @Bean
    public CommandLineRunner start(ProductRepository productRepository) {
        return args -> {

            productRepository.save(Product.builder()
                    .name("Computer")
                    .price(5400)
                    .quantity(12)
                    .build());

            productRepository.save(Product.builder()
                    .name("Printer")
                    .price(1200)
                    .quantity(11)
                    .build());

            productRepository.save(Product.builder()
                    .name("Smart phone")
                    .price(12000)
                    .quantity(33)
                    .build());

            productRepository.findAll().forEach(p ->
                    System.out.println(p.toString()));
        };
    }
}
