package com.swift.server.config;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class CertificateUserDetails implements UserDetails {

    private final String username;
    private final Set<GrantedAuthority> authorities;

    public CertificateUserDetails(String username) {
        this.username = username;
        this.authorities = new HashSet<>();

        // Assign roles based on certificate subject (Common Name)
        if ("client-app".equals(username)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
            authorities.add(new SimpleGrantedAuthority("ROLE_CLIENT"));
        } else if ("admin-app".equals(username)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_ADMIN"));
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        } else if ("service-account".equals(username)) {
            authorities.add(new SimpleGrantedAuthority("ROLE_SERVICE"));
            authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
        } else {
            // Default role for unknown certificates
            authorities.add(new SimpleGrantedAuthority("ROLE_GUEST"));
        }
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return null; // Certificate authentication doesn't use passwords
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public String toString() {
        return "CertificateUserDetails{username='" + username + "', authorities=" + authorities + "}";
    }
}