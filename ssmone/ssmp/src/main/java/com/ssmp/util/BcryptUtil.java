package com.ssmp.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 <!-- Spring Security Crypto，专门提供 BCryptPasswordEncoder -->
 <dependency>
 <groupId>org.springframework.security</groupId>
 <artifactId>spring-security-crypto</artifactId>
 <version>6.3.0</version>
 </dependency>
 */

//针对密码加密用
@Component
public class BcryptUtil {

    @Autowired
    private BCryptPasswordEncoder  passwordEncoder ;

    //加密 : 参数是明文
    public String bcrypt(String password) {
        String newHash = passwordEncoder.encode(password);
        return newHash;
    }

    /**
     * @param password 明文
     * @param newPassword  密文
     * @return
     */
    public boolean matchPassword(String password,String newPassword) {
        return passwordEncoder.matches(password,newPassword);
    }

    public static void main(String[] args) {
//        String password = bcrypt("11");
//        System.out.println(password);
//
//        System.out.println(passwordEncoder.matches("123456",password));
    }
}
