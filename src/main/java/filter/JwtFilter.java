package filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

public class JwtFilter {
    // Tạo secret key có đủ 256 bits
    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256);

    // Lấy token từ cookie
    public static String getTokenFromCookies(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("jwt_token".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }

    // Xác thực token (Cập nhật theo JJWT 0.12.6)
//    public static Claims validateToken(String token) {
//        return Jwts.parserBuilder() // Sử dụng parserBuilder
//                .setSigningKey(SECRET_KEY) // Dùng setSigningKey thay vì verifyWith
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
    
}
