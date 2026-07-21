package com.example.CourseSearch.Security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {
    private  String secreatekey="fghdnjfhgruduhfbvhjcdhfuisdjkhjjgfhhijgfhhfufjhrfgyf";

    public String getToken(String name) {
        Map<String, Object> data=new HashMap<>();

        return Jwts.builder()
                .claims()
                .add(data)
                .subject(name)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*30))
                .and()
                .signWith(getkey())
                .compact();
    }

    private Key getkey() {
        byte[] keyBytes = Decoders.BASE64.decode(secreatekey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
