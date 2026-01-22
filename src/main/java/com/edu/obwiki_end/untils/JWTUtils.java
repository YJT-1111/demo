/*
package com.edu.untils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.security.oauth2.resource.OAuth2ResourceServerProperties;

import java.io.UnsupportedEncodingException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;




@Slf4j
public class JWTUtils {
    private static final long expire_time = 1000 * 60 * 660 * 24;
    private static final String security_key = "1q2w3e4r5t";

    public static boolean verify(String token, String username) {
        // 使用HMAC256算法和密钥生成算法实例
        try {
            Algorithm algorithm = Algorithm.HMAC256(security_key);
            // 创建JWTVerifier实例，设置要验证的声明（这里是username）
            JWTVerifier jwtVerifier = JWT.require(algorithm)
                    .withClaim("username", username)
                    .build();
            // 调用 verify() 方法验证token是否正确
            jwtVerifier.verify(token);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return false; // 发生编码不支持异常，返回false表示验证失败
        } catch (JWTDecodeException e) {
            log.info("校验错误");
            return false; // JWT解码异常，返回false表示验证失败
        }
        return true; // token验证通过，返回true
    }


    public static String getTokenUserInfo(String token) {
        //初始值为空 获取到值再存储到该变量
        String userInfo = "";
        //解码
        DecodedJWT decodedJWT = JWT.decode(token);
        //根据用户标识（key）去获取数据 之前写的生成token的方法.withClaim("username", username)
        // 这个用户标识特别重要 不要暴露出来，增加安全性
        //token里面最好不要放用户的重要机密信息，一旦被decode后，很容易得到这个重要的机密信息，特别用户的登录密码，身份证之类的信息
        userInfo = decodedJWT.getClaim("username").asString();
        //返回 用户名信息
        return userInfo;
    }

    public static boolean isJwtExpired(String token) {
        try {
            // 解析JWT token
            DecodedJWT jwt = JWT.decode(token);
            // 获取token的过期时间
            Date expiration = jwt.getExpiresAt();
            // 如果过期时间不为null且在当前时间之前，则表示过期
            return expiration != null && expiration.before(new Date());
        } catch (JWTVerificationException exception) {
            // Token验证异常，可视为过期
            return true;
        }


    }

    public static String generateJwttoken() {
        LocalDateTime expirationDatetime = LocalDateTime.now().plusDays(7);
        Date expirationDate = Date.from(expirationDatetime.atZone(ZoneId.systemDefault()).toInstant());
        String security = "secret-key";
        String jwtToken=
    }

    public static void main(String[] args) {
        String token = JWTUtils.createToken("admin");
        //String token="eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJleHAiOjE2OTI4OTg4MTksImlzcyI6Im5hdGl2ZSIsInVzZXJuYW1lIjoiYWRtaW4ifQ.Kh3latmom03ZZUF08iQj83QbBLddqeicBjWYG_lbh40";
        System.out.println("生成token: " + token);
        System.out.println("校验token: " + JWTUtils.verify(token));
        System.out.println("校验admin用户的token是否正确: " + JWTUtils.verify(token, "admin"));
        System.out.println("得到用户信息:" + JWTUtils.getTokenUserInfo(token));
        System.out.println("得到过期时间:" + JWTUtils.getExpireTime(token));
    }

}

*/
