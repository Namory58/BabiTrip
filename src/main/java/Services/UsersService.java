package Services;

import Entity.User;
import Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsersService  implements UserDetailsService  {
    @Autowired
    private UsersRepository usersRepository;

    public User getUserById(UUID id){
        return usersRepository.findById(id).orElse(null);
    }
    public boolean existsByEmail(String email) {
        return usersRepository.existsByEmailIgnoreCase(email);
    }
    public List<User> getAllUsers() {
        return usersRepository.findAll();
    }
    public  void deleteUser(UUID id ){
        usersRepository.deleteById(id);
    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = usersRepository.findByEmailIgnoreCase(email);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        return user;
    }
    public void save(User user) {
        usersRepository.save(user);
    }
}