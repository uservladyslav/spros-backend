package pl.spros.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import pl.spros.entity.Role;
import pl.spros.entity.User;
import pl.spros.repository.UserRepository;

@Component
public class ManagerSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public ManagerSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository= userRepository;
        this.passwordEncoder= passwordEncoder;
    }
    @Override
    public void run(String... args){
        if (userRepository.findByUsername("manager").isEmpty()){
            User manager = new User();
            manager.setUsername("manager");
            manager.setPasswordHash(passwordEncoder.encode("manager123"));
            manager.setRole(Role.MANAGER);
            userRepository.save(manager);
        }
    }
}
