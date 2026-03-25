package com.irarrazabal.app_security.services;

import com.irarrazabal.app_security.repositories.CustomersRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;


@Service
@Transactional
@AllArgsConstructor

public class CustomerUserDetails implements UserDetailsService {

    private CustomersRepository customersRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.customersRepository.findByEmail(username)
                .map(customer ->{
                    var roles  = customer.getRoles();
                    var authorities = roles
                            .stream()
                            .map(role -> new SimpleGrantedAuthority(role.getName()))
                            .collect(Collectors.toList());
                    return  new User(customer.getEmail(), customer.getPassword(), authorities);
                }).orElseThrow(()->new UsernameNotFoundException("User not found"));
    }
}
