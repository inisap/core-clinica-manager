package br.com.clinica.core.config;

import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtDecoders;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.util.StreamUtils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
@Setter
public class SecurityConfig {

//    @Bean
//    public JwtDecoder jwtDecoder() {
//        // URL do issuer do Cognito (substitua com sua URL de pool Cognito)
//        String issuerUri = "https://cognito-idp.us-east-1.amazonaws.com/us-east-1_4rDsoOzuF";
//        return JwtDecoders.fromIssuerLocation(issuerUri);
//    }

    @Value("${app.security.keys.public-pem}")
    private org.springframework.core.io.Resource publicPem;

    @Bean
    public JwtDecoder jwtDecoder() throws Exception {
        // Recupera a chave pública do Secrets Manager
        String publicKeyPem = readPemAsString(publicPem);
        RSAPublicKey publicKey = convertToPublicKey(publicKeyPem);
        return NimbusJwtDecoder.withPublicKey(publicKey).build();
    }

    private String readPemAsString(org.springframework.core.io.Resource res) throws Exception {
        try (InputStream is = res.getInputStream()) {
            return StreamUtils.copyToString(is, StandardCharsets.US_ASCII);
        }
    }

    private RSAPublicKey convertToPublicKey(String key) throws Exception {
        var keyclean = key.replaceAll("(\r\n|\n|\r)", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replaceAll("\\s","").trim();
        byte[] keyBytes = Base64.getDecoder().decode(keyclean);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return (RSAPublicKey) keyFactory.generatePublic(new X509EncodedKeySpec(keyBytes));
    }

}
