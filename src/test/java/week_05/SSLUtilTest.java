package week_05;

import static org.junit.jupiter.api.Assertions.*;

import java.security.cert.X509Certificate;
import java.security.interfaces.RSAPublicKey;
import org.junit.jupiter.api.Test;

class SSLUtilTest {

    @Test
    void generatesValidSelfSignedSha256WithRsa2048Certificate() throws Exception {
        X509Certificate cert = SSLUtil.generate("lab5.local", "Truong Dai hoc", "Khoa CNTT", "Ho Chi Minh", "Ho Chi Minh", "vn");
        cert.verify(cert.getPublicKey());
        assertEquals(cert.getSubjectX500Principal(), cert.getIssuerX500Principal());
        assertEquals("SHA256withRSA", cert.getSigAlgName());
        assertInstanceOf(RSAPublicKey.class, cert.getPublicKey());
        assertEquals(2048, ((RSAPublicKey) cert.getPublicKey()).getModulus().bitLength());
        assertTrue(cert.getSubjectX500Principal().getName().contains("CN=lab5.local"));
        assertTrue(cert.getSubjectX500Principal().getName().contains("C=VN"));

        String pem = SSLUtil.toPem(cert);
        assertTrue(pem.startsWith("-----BEGIN CERTIFICATE-----\n"));
        assertTrue(pem.endsWith("\n-----END CERTIFICATE-----\n"));

        String fp = SSLUtil.fingerprint(cert);
        assertEquals(64, fp.length());
        assertTrue(SSLUtil.describe(cert).contains("SHA-256 fingerprint: " + fp));
    }

    @Test
    void validatesCnAndCountryAndAllowsOptionalBlankFields() throws Exception {
        assertThrows(IllegalArgumentException.class, () -> SSLUtil.generate("   ", "", "", "", "", "VN"));
        assertThrows(IllegalArgumentException.class, () -> SSLUtil.generate("lab5.local", "", "", "", "", "VNM"));

        X509Certificate minimal = SSLUtil.generate("only-cn.local", "", null, " ", "", "");
        assertEquals("CN=only-cn.local", minimal.getSubjectX500Principal().getName());
    }
}
