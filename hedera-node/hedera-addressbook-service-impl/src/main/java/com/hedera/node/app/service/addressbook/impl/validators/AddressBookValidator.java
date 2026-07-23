// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.addressbook.impl.validators;

import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_DELETED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.ACCOUNT_IS_LINKED_TO_A_NODE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.FQDN_SIZE_TOO_LARGE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.GOSSIP_ENDPOINTS_EXCEEDED_LIMIT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.GOSSIP_ENDPOINT_CANNOT_HAVE_FQDN;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ADMIN_KEY;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_ENDPOINT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_GOSSIP_CA_CERTIFICATE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_GOSSIP_ENDPOINT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_IPV4_ADDRESS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_NODE_ACCOUNT_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_NODE_DESCRIPTION;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_REGISTERED_ENDPOINT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_REGISTERED_ENDPOINT_ADDRESS;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_REGISTERED_ENDPOINT_TYPE;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_REGISTERED_NODE_ID;
import static com.hedera.hapi.node.base.ResponseCodeEnum.INVALID_SERVICE_ENDPOINT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.IP_FQDN_CANNOT_BE_SET_FOR_SAME_ENDPOINT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.KEY_REQUIRED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.MAX_REGISTERED_NODES_EXCEEDED;
import static com.hedera.hapi.node.base.ResponseCodeEnum.OK;
import static com.hedera.hapi.node.base.ResponseCodeEnum.REGISTERED_ENDPOINTS_EXCEEDED_LIMIT;
import static com.hedera.hapi.node.base.ResponseCodeEnum.SERVICE_ENDPOINTS_EXCEEDED_LIMIT;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isEmpty;
import static com.hedera.node.app.hapi.utils.keys.KeyUtils.isValid;
import static com.hedera.node.app.service.addressbook.AddressBookHelper.readCertificatePemFile;
import static com.hedera.node.app.service.addressbook.AddressBookHelper.writeCertificatePemFile;
import static com.hedera.node.app.spi.validation.Validations.validateAccountID;
import static com.hedera.node.app.spi.workflows.HandleException.validateFalse;
import static com.hedera.node.app.spi.workflows.HandleException.validateTrue;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateFalsePreCheck;
import static com.hedera.node.app.spi.workflows.PreCheckException.validateTruePreCheck;
import static java.util.Objects.requireNonNull;
import com.hedera.hapi.node.addressbook.RegisteredServiceEndpoint;
import com.hedera.hapi.node.base.AccountID;
import com.hedera.hapi.node.base.Key;
import com.hedera.hapi.node.base.ServiceEndpoint;
import com.hedera.hapi.node.state.token.Account;
import com.hedera.node.app.hapi.utils.EntityType;
import com.hedera.node.app.service.addressbook.ReadableAccountNodeRelStore;
import com.hedera.node.app.service.addressbook.ReadableRegisteredNodeStore;
import com.hedera.node.app.service.token.ReadableAccountStore;
import com.hedera.node.app.spi.validation.ExpiryValidator;
import com.hedera.node.app.spi.workflows.HandleException;
import com.hedera.node.app.spi.workflows.PreCheckException;
import com.hedera.node.config.data.NodesConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import edu.umd.cs.findbugs.annotations.NonNull;
import edu.umd.cs.findbugs.annotations.Nullable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class AddressBookValidator {

    /**
     * Default constructor for injection.
     */
    @Inject
    public AddressBookValidator() {
        // Dagger2
    }

    public void validateDescription(@Nullable final String description, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean containsZeroByte(@NonNull final byte[] bytes) {
        requireNonNull(bytes, "bytes must not be null");
        boolean ret = false;
        for (final byte b : bytes) {
            if (b == 0) {
                ret = true;
                break;
            }
        }
        return ret;
    }

    public void validateGossipEndpoint(@Nullable final List<ServiceEndpoint> endpointList, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateServiceEndpoint(@Nullable final List<ServiceEndpoint> endpointList, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateAdminKey(@Nullable Key key) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateAccountId(@Nullable AccountID accountId) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Account validateAccount(@NonNull final AccountID accountId, @NonNull final ReadableAccountStore accountStore, @NonNull final ReadableAccountNodeRelStore accountNodeRelStore, @NonNull final ExpiryValidator expiryValidator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateAssociatedRegisteredNodes(@NonNull final List<Long> associatedRegisteredNodeIds, @NonNull final ReadableRegisteredNodeStore registeredNodeStore, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateEndpoint(@NonNull final ServiceEndpoint endpoint, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateFqdnEndpoint(@NonNull final ServiceEndpoint endpoint, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateFqdnSize(@NonNull final ServiceEndpoint endpoint, @NonNull final NodesConfig nodesConfig) {
        validateFalse(endpoint.domainName().trim().length() > nodesConfig.maxFqdnSize(), FQDN_SIZE_TOO_LARGE);
    }

    public static X509Certificate parseX509Certificate(@NonNull final Bytes x509CertBytes) throws PreCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateX509Certificate(@NonNull final Bytes x509CertBytes, @NonNull final Instant validAt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static X509Certificate parseX509CertificateOrThrow(@NonNull final Bytes x509CertBytes) throws Exception {
        // Serialize the given bytes to a PEM file just as we would on a PREPARE_UPGRADE
        final var baos = new ByteArrayOutputStream();
        writeCertificatePemFile(x509CertBytes.toByteArray(), baos);
        // Deserialize an X509 certificate from the resulting PEM file
        final var bais = new ByteArrayInputStream(baos.toByteArray());
        return readCertificatePemFile(bais);
    }

    public void validateRegisteredServiceEndpoints(@NonNull final List<RegisteredServiceEndpoint> endpoints, @NonNull final NodesConfig nodesConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateRegisteredServiceEndpoint(@NonNull final RegisteredServiceEndpoint endpoint, @NonNull final NodesConfig nodesConfig) {
        requireNonNull(endpoint, "endpoint must not be null");
        final int port = endpoint.port();
        validateTrue(port >= 0 && port <= 65535, INVALID_REGISTERED_ENDPOINT);
        // oneof address is REQUIRED
        final var addressKind = endpoint.address().kind();
        switch(addressKind) {
            case IP_ADDRESS ->
                {
                    final Bytes ip = endpoint.ipAddressOrThrow();
                    final long len = ip.length();
                    validateTrue(len == 4L || len == 16L, INVALID_REGISTERED_ENDPOINT_ADDRESS);
                }
            case DOMAIN_NAME ->
                {
                    final String domain = endpoint.domainNameOrThrow();
                    validateTrue(isValidAsciiFqdn(domain, nodesConfig.maxRegisteredFqdnSize()), INVALID_REGISTERED_ENDPOINT_ADDRESS);
                }
            default ->
                throw new HandleException(INVALID_REGISTERED_ENDPOINT);
        }
        // oneof endpoint_type is REQUIRED
        final var endpointTypeKind = endpoint.endpointType().kind();
        validateTrue(endpointTypeKind != RegisteredServiceEndpoint.EndpointTypeOneOfType.UNSET, INVALID_REGISTERED_ENDPOINT_TYPE);
        // Type-specific validation
        if (endpointTypeKind == RegisteredServiceEndpoint.EndpointTypeOneOfType.BLOCK_NODE) {
            final var apis = endpoint.blockNodeOrThrow().endpointApi();
            validateFalse(apis.isEmpty(), INVALID_REGISTERED_ENDPOINT);
            validateFalse(apis.stream().distinct().count() != apis.size(), INVALID_REGISTERED_ENDPOINT);
        } else if (endpointTypeKind == RegisteredServiceEndpoint.EndpointTypeOneOfType.GENERAL_SERVICE) {
            final var desc = endpoint.generalServiceOrThrow().description();
            if (desc != null && !desc.isEmpty()) {
                final var raw = desc.getBytes(StandardCharsets.UTF_8);
                validateFalse(raw.length > nodesConfig.maxGeneralServiceDescriptionUtf8Bytes(), INVALID_REGISTERED_ENDPOINT);
                validateFalse(containsZeroByte(raw), INVALID_REGISTERED_ENDPOINT);
            }
        }
    }

    /**
     * Validates that the given domain is a valid DNS hostname. Accepts both fully qualified domain
     * names (e.g. "node0.example.com") and simple, non-FQDN hostnames (e.g. "localhost").
     */
    private boolean isValidAsciiFqdn(@Nullable final String domain, final int maxFqdnSize) {
        if (domain == null || domain.isEmpty()) {
            return false;
        }
        if (domain.length() > maxFqdnSize || domain.length() > 253) {
            return false;
        }
        // Strip optional trailing dot (absolute FQDN notation) before label validation
        final var toValidate = domain.endsWith(".") ? domain.substring(0, domain.length() - 1) : domain;
        if (toValidate.isEmpty()) {
            return false;
        }
        // DNS label rules: labels 1..63 chars, only [A-Za-z0-9-], no leading/trailing '-'
        final var labels = toValidate.split("\\.");
        if (labels.length == 0) {
            return false;
        }
        for (final var label : labels) {
            if (label.isEmpty() || label.length() > 63) {
                return false;
            }
            if (label.charAt(0) == '-' || label.charAt(label.length() - 1) == '-') {
                return false;
            }
            for (int i = 0; i < label.length(); i++) {
                final char c = label.charAt(i);
                final boolean ok = (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || c == '-';
                if (!ok) {
                    return false;
                }
            }
        }
        return true;
    }
}
