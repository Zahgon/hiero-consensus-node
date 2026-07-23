// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.service.contract.impl.exec.utils;

import static java.util.Objects.requireNonNull;
import com.esaulpaugh.headlong.abi.Function;
import com.esaulpaugh.headlong.abi.Tuple;
import com.esaulpaugh.headlong.abi.TupleType;
import com.hedera.hapi.node.base.ContractID;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.apache.tuweni.bytes.Bytes;

/**
 * Represents a system contract method: It's signature + outputs, and other information about how it is declared
 * @param function A headlong description of this method: signature + outputs, selector
 * @param systemContract Which system contract this method is part of (HAS, HSS, HTS, PRNG, EXCHANGE)
 * @param via Whether called directly or via redirect (aka proxy)
 * @param categories Set of category flags possibly empty
 * @param modifier An optional Solidity function modifier (e.g., pure or view)
 * @param variants Set of method variants (e.g., version number, or FT vs NFT), possibly empty
 * @param supportedAddresses Set of supported contract addresses, cannot be empty.  Default is ALL and is denoted by ContractID.Default.
 *                           Unlike the other fields on set like with[Contract,Via,Modifier], when setting the new value with `withSupportedAddress` method,
 *                           the existing supported addresses are replaced.
 */
public record SystemContractMethod(@NonNull Function function, @NonNull Optional<SystemContract> systemContract, @NonNull CallVia via, @NonNull EnumSet<Category> categories, @NonNull Optional<Modifier> modifier, @NonNull EnumSet<Variant> variants, @NonNull Set<ContractID> supportedAddresses) {

    // Denote all supported addresses by ContractID.DEFAULT
    public static final ContractID ALL_CONTRACT_ID = ContractID.DEFAULT;

    public SystemContractMethod {
        requireNonNull(function);
        requireNonNull(systemContract);
        requireNonNull(via);
        requireNonNull(categories);
        requireNonNull(modifier);
        requireNonNull(variants);
        requireNonNull(supportedAddresses);
    }

    public static SystemContractMethod declare(@NonNull final String signature, @NonNull final String outputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SystemContractMethod declare(@NonNull final String signature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void verifyComplete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The system contract "kind" for this SystemContractMethod
     */
    public enum SystemContract {

        HTS, HAS, HSS, PNRG, EXCHANGE
    }

    public interface AsSuffix {

        @NonNull
        String asSuffix();
    }

    /**
     * Says that this SystemContractMethod is called directly or via redirect/proxy
     */
    public enum CallVia implements AsSuffix {

        DIRECT(""), PROXY("[PROXY]");

        private final String asSuffix;

        CallVia(@NonNull final String viaSuffix) {
            asSuffix = viaSuffix;
        }

        @NonNull
        public String asSuffix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Says that this SystemContractMethod is a view function or a pure function (as in Solidity).
     *
     * If neither is specified then it is a normal (state-changing) function.
     */
    public enum Modifier implements AsSuffix {

        VIEW("VIEW"), PURE("PURE");

        private final String asSuffix;

        Modifier(String modifierSuffix) {
            this.asSuffix = modifierSuffix;
        }

        @NonNull
        public String asSuffix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Categorizes the SystemContractMethod.  None, one, or more of these categories can be specified.
     *
     * Useful for grouping methods together.
     */
    public enum Category implements AsSuffix {

        ERC20("ERC20", "(can overlap with ERC721)"),
        ERC721("ERC721", "(can overlap with ERC20)"),
        SCHEDULE("SCHEDULE"),
        TOKEN_QUERY("TOKEN_QUERY", "(any token field query)"),
        ALIASES("ALIASES"),
        IS_AUTHORIZED("IS_AUTHORIZED", "(IsAuthorized, IsAuthorizedRaw)"),
        AIRDROP("AIRDROP"),
        ALLOWANCE("ALLOWANCE", "(Allowance related)"),
        APPROVAL("APPROVAL", "(Approval related)"),
        ASSOCIATION("ASSOCIATION"),
        CREATE_DELETE_TOKEN("CREATE_OR_DELETE_TOKEN", "(Create or Delete Token)"),
        FREEZE_UNFREEZE("FREEZE_UNFREEZE", "(Freeze or Unfreeze Token)"),
        KYC("KYC"),
        MINT_BURN("MINT_OR_BURN", "(Mint or Burn Token)"),
        PAUSE_UNPAUSE("PAUSE_UNPAUSE", "(Pause or Unpause Token)"),
        REJECT("REJECT_TOKEN"),
        TRANSFER("TRANSFER_TOKEN", "(any token transfer transaction"),
        UPDATE("UPDATE_TOKEN", "(any token field update)"),
        WIPE("WIPE_TOKEN");

        private final String asSuffix;

        private final String clarification;

        Category(@NonNull final String categorySuffix) {
            this.asSuffix = requireNonNull(categorySuffix);
            this.clarification = "(%s)".formatted(this.asSuffix);
        }

        Category(@NonNull final String categorySuffix, @NonNull final String clarification) {
            this.asSuffix = requireNonNull(categorySuffix);
            this.clarification = requireNonNull(clarification);
        }

        @NonNull
        public String asSuffix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @NonNull
        public String clarification() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Distinguishes overloads of SystemContractMethods that have the same simple name.
     */
    public enum Variant implements AsSuffix {

        FT,
        NFT,
        V1,
        V2,
        V3,
        WITH_METADATA,
        WITH_CUSTOM_FEES;

        @NonNull
        public String asSuffix() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Fluent builders
    @NonNull
    public SystemContractMethod withContract(@NonNull final SystemContract systemContract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withVia(@NonNull final CallVia via) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withCategories(@NonNull final Category... categories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withCategory(@NonNull final Category category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withModifier(@NonNull final Modifier modifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withVariants(@NonNull final Variant... variants) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withVariant(@NonNull final Variant variant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withSupportedAddresses(@NonNull final ContractID... supportedAddresses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public SystemContractMethod withSupportedAddress(@NonNull final ContractID supportedAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Forwarding to com.esaulpaugh.headlong.abi.Function
    public Tuple decodeCall(byte[] call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteBuffer encodeCall(Tuple tuple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ByteBuffer encodeCallWithArgs(Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Tuple> TupleType<T> getOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String signature() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String signatureWithReturn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public byte[] selector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long selectorLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String selectorHex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasVariant(@NonNull final Variant variant) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCategory(@NonNull final Category category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCategory(@NonNull final Set<Category> categories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSupportedAddress(@NonNull final ContractID supportedAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String methodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String variatedMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String fullyDecoratedMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String qualifiedMethodName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String variantsSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String categoriesSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public String modifiersSuffix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
