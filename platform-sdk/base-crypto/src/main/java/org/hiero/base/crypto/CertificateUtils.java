// SPDX-License-Identifier: Apache-2.0
package org.hiero.base.crypto;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.cert.X509v3CertificateBuilder;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

/**
 * Utility methods for generating X.509 certificates and distinguished names.
 */
public final class CertificateUtils {

    private static final int SERIAL_NUMBER_BITS = 64;

    private CertificateUtils() {
    }

    public static String distinguishedName(final String commonName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static X509Certificate generateCertificate(final String distinguishedName, final KeyPair pair, final String caDistinguishedName, final KeyPair caPair, final SecureRandom secureRandom, final String signatureAlgorithm) throws KeyGeneratingException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String rdn(final String[] commaSeparator, final String attributeType, String attributeValue) {
        if (attributeValue == null || attributeValue.isEmpty()) {
            return "";
        }
        attributeValue = attributeValue.replace("\\", "\\\\");
        attributeValue = attributeValue.replace("\"", "\\\"");
        attributeValue = attributeValue.replace(",", "\\,");
        attributeValue = attributeValue.replace(";", "\\;");
        attributeValue = attributeValue.replace("<", "\\<");
        attributeValue = attributeValue.replace(">", "\\>");
        attributeValue = attributeValue.replaceAll(" $", "\\ ");
        attributeValue = attributeValue.replaceAll("^ ", "\\ ");
        attributeValue = attributeValue.replaceAll("^#", "\\#");
        final String s = commaSeparator[0] + attributeType + "=" + attributeValue;
        commaSeparator[0] = ",";
        return s;
    }
}
