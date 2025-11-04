package com.user_service.user_service.security;

import com.user_service.user_service.exception.TransactionsAPIException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {
    @Value("${app.jwt-secret}")
    private String jwtSecret;

    @Value("${app-jwt-expiration-milliseconds}")
    private long jwtExpirationDate;

    // Generate Token
    public String generateToken(Authentication authentication){
        String username = authentication.getName();
        Date currentDate = new Date();
        Date expirateDate = new Date(currentDate.getTime() + jwtExpirationDate);

        String token = Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(expirateDate)
                .signWith(key())
                .compact();
        return token;
    }

    private Key key(){
        return Keys.hmacShaKeyFor(Decoders.BASE64URL.decode(jwtSecret));
    }

    // Get username from jwt token
    public String getUsername(String token){
        return Jwts.parser()
                .verifyWith((SecretKey) key())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    // Validate jwt  token
    public boolean validateToken(String token){
        try{
            Jwts.parser()
                    .verifyWith((SecretKey) key())
                    .build()
                    .parse(token);
            return true;
        }catch (MalformedJwtException malformedJwtException){
            throw new TransactionsAPIException(HttpStatus.BAD_REQUEST, "JWT TOKEN IS INVALID");
        }catch (ExpiredJwtException expiredJwtException){
            throw new TransactionsAPIException(HttpStatus.BAD_REQUEST, "JWT TOKEN IS EXPIRED");
        }catch (UnsupportedJwtException unsupportedJwtException){
            throw new TransactionsAPIException(HttpStatus.BAD_REQUEST, "JWT TOKEN IS UNSUPPORTED");
        }catch (IllegalArgumentException illegalArgumentException){
            throw new TransactionsAPIException(HttpStatus.BAD_REQUEST, "JWT CLAIMS STRING IS NULL OR EMPTY");
        }
    }
}
