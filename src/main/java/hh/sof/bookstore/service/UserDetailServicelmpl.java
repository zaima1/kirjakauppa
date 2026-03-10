package hh.sof.bookstore.service;

import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import hh.sof.bookstore.domain.AppUserRepository;
import hh.sof.bookstore.domain.Appuser;

@Service
public class UserDetailServicelmpl implements UserDetailsService {
    
    private final AppUserRepository repository;

	
	public UserDetailServicelmpl(AppUserRepository userRepository) {
		this.repository = userRepository;
	}

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {   
    	Appuser curruser = repository.findAllByUsername(username);
    	UserDetails user = new  org.springframework.security.core.userdetails.User(username, curruser.getPasswordHash(), 
		AuthorityUtils.createAuthorityList(curruser.getRole()));
    
        return user;
    }   
}
