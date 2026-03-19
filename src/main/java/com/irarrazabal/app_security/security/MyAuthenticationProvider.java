package com.irarrazabal.app_security.security;

import com.irarrazabal.app_security.repositories.CustomersRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Objects;
import java.util.stream.Collectors;


@Component
@AllArgsConstructor
public class MyAuthenticationProvider implements AuthenticationProvider {



    private CustomersRepository customersRepository;
    private PasswordEncoder passwordEncoder;
    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {

        final var username = authentication.getName();

        final var credentials = authentication.getCredentials();

        if (credentials == null) {
            throw new BadCredentialsException("Invalid username or password");
        }

        final var pwd = credentials.toString();


        final var customerFromDb = customersRepository.findByEmail(username);
        final var customer = customerFromDb.orElseThrow(()->new BadCredentialsException("Invalid username or password"));
       final var customerPwd = customer.getPassword();

       if(passwordEncoder.matches(pwd,customerPwd)){
           final var roles = customer.getRoles();
           final var authorities = roles.stream()
                   .map(role -> new SimpleGrantedAuthority(role.getName()))
                   .collect(Collectors.toList());
           return new UsernamePasswordAuthenticationToken(customer,null,authorities);
       }else{
           throw new BadCredentialsException("Invalid username or password");
       }

    }

    @Override
    public boolean supports(Class<?> authentication) {
        return (UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication));
    }
}
