package edu.mlm.ecommercestore;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:ecommerce;MODE=MySQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "app.seed.demo-users-enabled=false"
})
class ECommerceStoreApplicationTests {

    private static Path privateKeyPath;
    private static Path publicKeyPath;

    @DynamicPropertySource
    static void registerEphemeralRsaKeys(DynamicPropertyRegistry registry) throws Exception {
        if (privateKeyPath == null || publicKeyPath == null) {
            createEphemeralRsaKeyPair();
        }
        registry.add("rsa.private-key", () -> "file:" + privateKeyPath);
        registry.add("rsa.public-key", () -> "file:" + publicKeyPath);
    }

    private static void createEphemeralRsaKeyPair() throws Exception {
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        KeyPair keyPair = generator.generateKeyPair();

        Path keyDirectory = Files.createTempDirectory("ecommerce-test-jwt-");
        privateKeyPath = keyDirectory.resolve("private.pem");
        publicKeyPath = keyDirectory.resolve("public.pem");

        Files.writeString(privateKeyPath, toPem("PRIVATE KEY", keyPair.getPrivate().getEncoded()));
        Files.writeString(publicKeyPath, toPem("PUBLIC KEY", keyPair.getPublic().getEncoded()));

        privateKeyPath.toFile().deleteOnExit();
        publicKeyPath.toFile().deleteOnExit();
        keyDirectory.toFile().deleteOnExit();
    }

    private static String toPem(String type, byte[] encodedKey) {
        String encoded = Base64.getMimeEncoder(64, new byte[]{'\n'}).encodeToString(encodedKey);
        return "-----BEGIN " + type + "-----\n" + encoded + "\n-----END " + type + "-----\n";
    }

    @Test
    void contextLoads() {
    }

}
