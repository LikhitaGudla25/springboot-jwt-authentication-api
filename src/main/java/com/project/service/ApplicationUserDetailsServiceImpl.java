package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.entity.ApplicationUser;
import com.project.repository.ApplicationUserRepository;


@Service
public class ApplicationUserDetailsServiceImpl implements UserDetailsService {

	@Autowired
	private ApplicationUserRepository repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		ApplicationUser user=repo.findByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
		
		return new User(user.getUsername(),
				user.getPassword(),List.of(new SimpleGrantedAuthority(user.getRole())));
	}

}
