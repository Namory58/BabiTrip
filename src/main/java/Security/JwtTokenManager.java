package Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.UUID;

public class JwtTokenManager  {



    // Token à envoyer au users
    private static final long ACCESS_TOKEN_EXPIRATION = 15 * 60 * 1000;
    //token enregistrer dans la DB
    private static final long REFRESH_TOKEN_EXPIRATION = 30L * 24 * 60 * 60 * 1000; //


   // Génération d'un token
    public static String generateAccessToken(UUID idUser) {
        return Jwts.builder()
                .subject(idUser.toString())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + ACCESS_TOKEN_EXPIRATION))
                .signWith(secretKey(), Jwts.SIG.HS256)
                .compact();
    }

    // Génère le Refresh Token (durée longue)
    public static String generateRefreshToken(UUID idUser) {
        return Jwts.builder()
                .subject(idUser.toString())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + REFRESH_TOKEN_EXPIRATION))
                .signWith(secretKey(), Jwts.SIG.HS256)
                .compact();
    }
    //Return un user en passant son token
    public static UUID getUser(String token) throws Exception {
        Claims claims = Jwts.parser()
                .verifyWith(secretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return UUID.fromString(claims.getSubject());
    }
    // Clé secrète (Assure-toi qu'elle fait bien 256 bits minimum en Base64)
    private static SecretKey secretKey(){
        String cleCryptage = "wzUpGa9k4LTV3SHuY8qVrt6wOENkfdes5vLHVc1ex6581Iiq";
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(cleCryptage));
    }

}
