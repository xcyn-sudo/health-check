package com.guilin.healthc.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;
@Component
public class JwtUtil {

    // 密钥（自己改）
    public static final Key SECRET = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // 过期时间：15分钟
    private static final long EXPIRE = 1000 * 60 * 15;

    // ====================== 生成 Token ======================
    public static String createToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims)                // 存放用户信息
                .setIssuedAt(new Date())          // 签发时间
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRE)) // 过期时间
                .signWith(SignatureAlgorithm.HS256, SECRET) // 签名算法
                .compact();
    }

    // ====================== 校验 Token 是否正确 ======================
    public static boolean checkToken(String token) {
        try {
            Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // ====================== 从 Token 解析用户信息 ======================
    public static Map<String, Object> getClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token)
                .getBody();
    }
}
