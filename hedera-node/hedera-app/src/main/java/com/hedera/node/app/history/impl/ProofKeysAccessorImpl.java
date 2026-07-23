// SPDX-License-Identifier: Apache-2.0
package com.hedera.node.app.history.impl;

import static java.util.Objects.requireNonNull;
import static org.hiero.base.file.FileUtils.getAbsolutePath;
import com.hedera.cryptography.wraps.SchnorrKeys;
import com.hedera.node.app.history.HistoryLibrary;
import com.hedera.node.app.tss.SequentialContentManager;
import com.hedera.node.config.data.TssConfig;
import com.hedera.pbj.runtime.io.buffer.Bytes;
import com.swirlds.config.api.Configuration;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Supplier;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Provides stable access to Schnorr key pairs for use in history proofs.
 */
@Singleton
public class ProofKeysAccessorImpl implements ProofKeysAccessor, SequentialContentManager.ContentReader<ProofKeysAccessorImpl.SchnorrKeyPair>, SequentialContentManager.ContentWriter<ProofKeysAccessorImpl.SchnorrKeyPair> {

    private static final String SUB_DIRECTORY = "wraps";

    private static final String FILE_CONTENT = "Schnorr key pair";

    private static final String FILE_NAME = "schnorr.bin";

    private final HistoryLibrary library;

    private final Supplier<Configuration> config;

    // Volatile because lazy initialized and, in principle, could be accessed by multiple threads
    private volatile SequentialContentManager<SchnorrKeyPair> contentManager;

    @Inject
    public ProofKeysAccessorImpl(@NonNull final HistoryLibrary library, @NonNull final Supplier<Configuration> config) {
        this.config = requireNonNull(config);
        this.library = requireNonNull(library);
    }

    @Override
    public SchnorrKeyPair getOrCreateSchnorrKeyPair(final long constructionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    @Override
    public SchnorrKeyPair readContent(@NonNull final Path p) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeContent(@NonNull final SchnorrKeyPair content, @NonNull final Path p) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public record SchnorrKeyPair(Bytes privateKey, Bytes publicKey) {

        public static SchnorrKeyPair from(@NonNull final SchnorrKeys keys) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SchnorrKeyPair fromDelimited(@NonNull final byte[] bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public byte[] toDelimitedBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @NonNull
    private SequentialContentManager<SchnorrKeyPair> contentManager() {
        if (contentManager == null) {
            synchronized (this) {
                if (contentManager == null) {
                    final var pathToKeys = getAbsolutePath(config.get().getConfigData(TssConfig.class).tssKeysPath()).resolve(SUB_DIRECTORY);
                    contentManager = new SequentialContentManager<>(pathToKeys, FILE_CONTENT, FILE_NAME, () -> SchnorrKeyPair.from(library.newSchnorrKeyPair()), this, this);
                }
            }
        }
        return contentManager;
    }
}
