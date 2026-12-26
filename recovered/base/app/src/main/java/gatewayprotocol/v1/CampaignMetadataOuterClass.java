package gatewayprotocol.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CampaignMetadataOuterClass {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class CampaignAsset extends GeneratedMessageLite<CampaignAsset, Builder> implements CampaignAssetOrBuilder {
        private static final CampaignAsset DEFAULT_INSTANCE;
        private static volatile Parser<CampaignAsset> PARSER = null;
        public static final int PRIORITY_FIELD_NUMBER = 2;
        public static final int REQUIRED_FIELD_NUMBER = 3;
        public static final int URL_FIELD_NUMBER = 1;
        private int priority_;
        private boolean required_;
        private String url_ = "";

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Builder extends GeneratedMessageLite.Builder<CampaignAsset, Builder> implements CampaignAssetOrBuilder {
            public /* synthetic */ Builder(tf.m mVar) {
                this();
            }

            public Builder clearPriority() {
                copyOnWrite();
                ((CampaignAsset) this.instance).clearPriority();
                return this;
            }

            public Builder clearRequired() {
                copyOnWrite();
                ((CampaignAsset) this.instance).clearRequired();
                return this;
            }

            public Builder clearUrl() {
                copyOnWrite();
                ((CampaignAsset) this.instance).clearUrl();
                return this;
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public int getPriority() {
                return ((CampaignAsset) this.instance).getPriority();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public boolean getRequired() {
                return ((CampaignAsset) this.instance).getRequired();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public String getUrl() {
                return ((CampaignAsset) this.instance).getUrl();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
            public ByteString getUrlBytes() {
                return ((CampaignAsset) this.instance).getUrlBytes();
            }

            public Builder setPriority(int i4) {
                copyOnWrite();
                ((CampaignAsset) this.instance).setPriority(i4);
                return this;
            }

            public Builder setRequired(boolean z2) {
                copyOnWrite();
                ((CampaignAsset) this.instance).setRequired(z2);
                return this;
            }

            public Builder setUrl(String str) {
                copyOnWrite();
                ((CampaignAsset) this.instance).setUrl(str);
                return this;
            }

            public Builder setUrlBytes(ByteString byteString) {
                copyOnWrite();
                ((CampaignAsset) this.instance).setUrlBytes(byteString);
                return this;
            }

            private Builder() {
                super(CampaignAsset.DEFAULT_INSTANCE);
            }
        }

        static {
            CampaignAsset campaignAsset = new CampaignAsset();
            DEFAULT_INSTANCE = campaignAsset;
            GeneratedMessageLite.registerDefaultInstance(CampaignAsset.class, campaignAsset);
        }

        private CampaignAsset() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPriority() {
            this.priority_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRequired() {
            this.required_ = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUrl() {
            this.url_ = getDefaultInstance().getUrl();
        }

        public static CampaignAsset getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CampaignAsset parseDelimitedFrom(InputStream inputStream) {
            return (CampaignAsset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignAsset parseFrom(ByteBuffer byteBuffer) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CampaignAsset> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPriority(int i4) {
            this.priority_ = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequired(boolean z2) {
            this.required_ = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrl(String str) {
            str.getClass();
            this.url_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUrlBytes(ByteString byteString) {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.url_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            tf.m mVar = null;
            switch (tf.m.f32977a[methodToInvoke.ordinal()]) {
                case 1:
                    return new CampaignAsset();
                case 2:
                    return new Builder(mVar);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003\u0007", new Object[]{"url_", "priority_", "required_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CampaignAsset> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CampaignAsset.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public int getPriority() {
            return this.priority_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public boolean getRequired() {
            return this.required_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public String getUrl() {
            return this.url_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignAssetOrBuilder
        public ByteString getUrlBytes() {
            return ByteString.copyFromUtf8(this.url_);
        }

        public static Builder newBuilder(CampaignAsset campaignAsset) {
            return DEFAULT_INSTANCE.createBuilder(campaignAsset);
        }

        public static CampaignAsset parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignAsset) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(ByteString byteString) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static CampaignAsset parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(byte[] bArr) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CampaignAsset parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(InputStream inputStream) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignAsset parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignAsset parseFrom(CodedInputStream codedInputStream) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CampaignAsset parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignAsset) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface CampaignAssetOrBuilder extends MessageLiteOrBuilder {
        int getPriority();

        boolean getRequired();

        String getUrl();

        ByteString getUrlBytes();
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class CampaignMetadata extends GeneratedMessageLite<CampaignMetadata, Builder> implements CampaignMetadataOrBuilder {
        public static final int AD_DATA_REFRESH_DELAY_MS_FIELD_NUMBER = 4;
        public static final int ASSETS_TO_CACHE_FIELD_NUMBER = 3;
        public static final int CAMPAIGN_STATE_DATA_FIELD_NUMBER = 2;
        public static final int CAMPAIGN_STATE_DATA_VERSION_FIELD_NUMBER = 1;
        private static final CampaignMetadata DEFAULT_INSTANCE;
        private static volatile Parser<CampaignMetadata> PARSER = null;
        public static final int TTL_SECONDS_FIELD_NUMBER = 5;
        private int adDataRefreshDelayMs_;
        private int campaignStateDataVersion_;
        private int ttlSeconds_;
        private ByteString campaignStateData_ = ByteString.EMPTY;
        private Internal.ProtobufList<CampaignAsset> assetsToCache_ = GeneratedMessageLite.emptyProtobufList();

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Builder extends GeneratedMessageLite.Builder<CampaignMetadata, Builder> implements CampaignMetadataOrBuilder {
            public /* synthetic */ Builder(tf.m mVar) {
                this();
            }

            public Builder addAllAssetsToCache(Iterable<? extends CampaignAsset> iterable) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).addAllAssetsToCache(iterable);
                return this;
            }

            public Builder addAssetsToCache(CampaignAsset campaignAsset) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).addAssetsToCache(campaignAsset);
                return this;
            }

            public Builder clearAdDataRefreshDelayMs() {
                copyOnWrite();
                ((CampaignMetadata) this.instance).clearAdDataRefreshDelayMs();
                return this;
            }

            public Builder clearAssetsToCache() {
                copyOnWrite();
                ((CampaignMetadata) this.instance).clearAssetsToCache();
                return this;
            }

            public Builder clearCampaignStateData() {
                copyOnWrite();
                ((CampaignMetadata) this.instance).clearCampaignStateData();
                return this;
            }

            public Builder clearCampaignStateDataVersion() {
                copyOnWrite();
                ((CampaignMetadata) this.instance).clearCampaignStateDataVersion();
                return this;
            }

            public Builder clearTtlSeconds() {
                copyOnWrite();
                ((CampaignMetadata) this.instance).clearTtlSeconds();
                return this;
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getAdDataRefreshDelayMs() {
                return ((CampaignMetadata) this.instance).getAdDataRefreshDelayMs();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public CampaignAsset getAssetsToCache(int i4) {
                return ((CampaignMetadata) this.instance).getAssetsToCache(i4);
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getAssetsToCacheCount() {
                return ((CampaignMetadata) this.instance).getAssetsToCacheCount();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public List<CampaignAsset> getAssetsToCacheList() {
                return Collections.unmodifiableList(((CampaignMetadata) this.instance).getAssetsToCacheList());
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public ByteString getCampaignStateData() {
                return ((CampaignMetadata) this.instance).getCampaignStateData();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getCampaignStateDataVersion() {
                return ((CampaignMetadata) this.instance).getCampaignStateDataVersion();
            }

            @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
            public int getTtlSeconds() {
                return ((CampaignMetadata) this.instance).getTtlSeconds();
            }

            public Builder removeAssetsToCache(int i4) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).removeAssetsToCache(i4);
                return this;
            }

            public Builder setAdDataRefreshDelayMs(int i4) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).setAdDataRefreshDelayMs(i4);
                return this;
            }

            public Builder setAssetsToCache(int i4, CampaignAsset campaignAsset) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).setAssetsToCache(i4, campaignAsset);
                return this;
            }

            public Builder setCampaignStateData(ByteString byteString) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).setCampaignStateData(byteString);
                return this;
            }

            public Builder setCampaignStateDataVersion(int i4) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).setCampaignStateDataVersion(i4);
                return this;
            }

            public Builder setTtlSeconds(int i4) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).setTtlSeconds(i4);
                return this;
            }

            private Builder() {
                super(CampaignMetadata.DEFAULT_INSTANCE);
            }

            public Builder addAssetsToCache(int i4, CampaignAsset campaignAsset) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).addAssetsToCache(i4, campaignAsset);
                return this;
            }

            public Builder setAssetsToCache(int i4, CampaignAsset.Builder builder) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).setAssetsToCache(i4, builder.build());
                return this;
            }

            public Builder addAssetsToCache(CampaignAsset.Builder builder) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).addAssetsToCache(builder.build());
                return this;
            }

            public Builder addAssetsToCache(int i4, CampaignAsset.Builder builder) {
                copyOnWrite();
                ((CampaignMetadata) this.instance).addAssetsToCache(i4, builder.build());
                return this;
            }
        }

        static {
            CampaignMetadata campaignMetadata = new CampaignMetadata();
            DEFAULT_INSTANCE = campaignMetadata;
            GeneratedMessageLite.registerDefaultInstance(CampaignMetadata.class, campaignMetadata);
        }

        private CampaignMetadata() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAssetsToCache(Iterable<? extends CampaignAsset> iterable) {
            ensureAssetsToCacheIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.assetsToCache_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAssetsToCache(CampaignAsset campaignAsset) {
            campaignAsset.getClass();
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.add(campaignAsset);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAdDataRefreshDelayMs() {
            this.adDataRefreshDelayMs_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAssetsToCache() {
            this.assetsToCache_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCampaignStateData() {
            this.campaignStateData_ = getDefaultInstance().getCampaignStateData();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCampaignStateDataVersion() {
            this.campaignStateDataVersion_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtlSeconds() {
            this.ttlSeconds_ = 0;
        }

        private void ensureAssetsToCacheIsMutable() {
            Internal.ProtobufList<CampaignAsset> protobufList = this.assetsToCache_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.assetsToCache_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static CampaignMetadata getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static CampaignMetadata parseDelimitedFrom(InputStream inputStream) {
            return (CampaignMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignMetadata parseFrom(ByteBuffer byteBuffer) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<CampaignMetadata> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeAssetsToCache(int i4) {
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.remove(i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAdDataRefreshDelayMs(int i4) {
            this.adDataRefreshDelayMs_ = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAssetsToCache(int i4, CampaignAsset campaignAsset) {
            campaignAsset.getClass();
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.set(i4, campaignAsset);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCampaignStateData(ByteString byteString) {
            byteString.getClass();
            this.campaignStateData_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCampaignStateDataVersion(int i4) {
            this.campaignStateDataVersion_ = i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtlSeconds(int i4) {
            this.ttlSeconds_ = i4;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            tf.m mVar = null;
            switch (tf.m.f32977a[methodToInvoke.ordinal()]) {
                case 1:
                    return new CampaignMetadata();
                case 2:
                    return new Builder(mVar);
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u0004\u0002\n\u0003\u001b\u0004\u0004\u0005\u0004", new Object[]{"campaignStateDataVersion_", "campaignStateData_", "assetsToCache_", CampaignAsset.class, "adDataRefreshDelayMs_", "ttlSeconds_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CampaignMetadata> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (CampaignMetadata.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getAdDataRefreshDelayMs() {
            return this.adDataRefreshDelayMs_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public CampaignAsset getAssetsToCache(int i4) {
            return this.assetsToCache_.get(i4);
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getAssetsToCacheCount() {
            return this.assetsToCache_.size();
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public List<CampaignAsset> getAssetsToCacheList() {
            return this.assetsToCache_;
        }

        public CampaignAssetOrBuilder getAssetsToCacheOrBuilder(int i4) {
            return this.assetsToCache_.get(i4);
        }

        public List<? extends CampaignAssetOrBuilder> getAssetsToCacheOrBuilderList() {
            return this.assetsToCache_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public ByteString getCampaignStateData() {
            return this.campaignStateData_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getCampaignStateDataVersion() {
            return this.campaignStateDataVersion_;
        }

        @Override // gatewayprotocol.v1.CampaignMetadataOuterClass.CampaignMetadataOrBuilder
        public int getTtlSeconds() {
            return this.ttlSeconds_;
        }

        public static Builder newBuilder(CampaignMetadata campaignMetadata) {
            return DEFAULT_INSTANCE.createBuilder(campaignMetadata);
        }

        public static CampaignMetadata parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignMetadata) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(ByteString byteString) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAssetsToCache(int i4, CampaignAsset campaignAsset) {
            campaignAsset.getClass();
            ensureAssetsToCacheIsMutable();
            this.assetsToCache_.add(i4, campaignAsset);
        }

        public static CampaignMetadata parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(byte[] bArr) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static CampaignMetadata parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(InputStream inputStream) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static CampaignMetadata parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static CampaignMetadata parseFrom(CodedInputStream codedInputStream) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static CampaignMetadata parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) {
            return (CampaignMetadata) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface CampaignMetadataOrBuilder extends MessageLiteOrBuilder {
        int getAdDataRefreshDelayMs();

        CampaignAsset getAssetsToCache(int i4);

        int getAssetsToCacheCount();

        List<CampaignAsset> getAssetsToCacheList();

        ByteString getCampaignStateData();

        int getCampaignStateDataVersion();

        int getTtlSeconds();
    }

    private CampaignMetadataOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
