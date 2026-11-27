package ma.enset.customersevice;

import ma.enset.customersevice.domain.Customer;
import ma.enset.customersevice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerSeviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerSeviceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            customerRepository.save(Customer.builder()
                    .name("mourad").email("mourad@gmail.com")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("imane").email("imane@gmail.com")
                    .build());
            customerRepository.save(Customer.builder()
                    .name("saad").email("saad@gmail.com")
                    .build());
        };
    }

}
