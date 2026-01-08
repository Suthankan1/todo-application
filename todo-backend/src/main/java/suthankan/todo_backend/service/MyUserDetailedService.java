package suthankan.todo_backend.service;

import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import suthankan.todo_backend.model.User;
import suthankan.todo_backend.model.UserPrincipal;
import suthankan.todo_backend.repository.UserRepository;

@Service
public class MyUserDetailedService implements UserDetailsService {

    @Autowired
    private UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        User user = repository.findByUsername(username);

        if(user == null){
            System.out.println("User is not found");
            throw new UsernameNotFoundException("User is not found");
        }

        return new UserPrincipal(user);
    }
}
