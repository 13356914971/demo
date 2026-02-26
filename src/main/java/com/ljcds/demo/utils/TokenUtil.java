package com.ljcds.demo.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.ljcds.demo.entity.SysUser;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class TokenUtil {

    //    private static final long EXPIRE_TIME= 15*60*1000;
    private static final String TOKEN_SECRET = "token123";  //密钥盐


    /**
     * 签名生成
     *
     * @param user
     * @return
     */
    public static String sign(SysUser user) {

        String token = null;
        try {
            Calendar canlendar = Calendar.getInstance();
            canlendar.add(Calendar.DATE, 3);// 3天token过期
            token = JWT.create()
                    .withIssuer("auth0")
                    .withClaim("username", user.getUsername())
                    .withExpiresAt(canlendar.getTime())
                    // 使用了HMAC256加密算法。
                    .sign(Algorithm.HMAC256(TOKEN_SECRET));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return token;

    }


    /**
     * 签名验证
     *
     * @param token
     * @return
     */
    public static boolean verify(String token) {


        try {
            JWTVerifier verifier = JWT.require(Algorithm.HMAC256(TOKEN_SECRET)).withIssuer("auth0").build();
            DecodedJWT jwt = verifier.verify(token);
            System.out.println("认证通过：");
            System.out.println("header:" + jwt.getHeader());
            System.out.println("payload:" + jwt.getPayload());
            System.out.println("issuer: " + jwt.getIssuer());
            System.out.println("username: " + jwt.getClaim("username").asString());
            System.out.println("签名: " + jwt.getSignature());

            SimpleDateFormat sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.US);
            Date date = new Date();
            try {
                date = sdf.parse(String.valueOf(jwt.getExpiresAt()));
            } catch (Exception e) {
                e.printStackTrace();
            }
            String formatStr = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date);
            System.out.println("过期时间：" + formatStr);
            return true;
        } catch (Exception e) {
            return false;
        }

    }


}