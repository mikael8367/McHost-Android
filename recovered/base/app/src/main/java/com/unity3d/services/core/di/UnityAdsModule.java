package com.unity3d.services.core.di;

import android.content.Context;
import bf.s2;
import cf.th;
import com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.ByteStringSerializer;
import com.unity3d.ads.core.data.model.WebViewConfigurationStoreSerializer;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.SDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.properties.ClientProperties;
import gatewayprotocol.v1.AdOperationsConfigurationKt;
import gatewayprotocol.v1.DiagnosticEventsConfigurationKt;
import gatewayprotocol.v1.FeatureFlagsKt;
import gatewayprotocol.v1.NativeConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.RequestPolicyKt;
import gatewayprotocol.v1.RequestRetryPolicyKt;
import gatewayprotocol.v1.RequestTimeoutPolicyKt;
import java.io.File;
import kotlin.jvm.internal.m;
import ug.a0;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.i1;
import ug.k1;
import ug.p0;
import ug.y;
import vf.r;
import zg.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UnityAdsModule {
    private final NativeConfigurationOuterClass.AdOperationsConfiguration getDefaultAdOperations() {
        AdOperationsConfigurationKt.Dsl.Companion companion = AdOperationsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.AdOperationsConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AdOperationsConfiguration.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        AdOperationsConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setLoadTimeoutMs(30000);
        dsl_create.setShowTimeoutMs(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
        dsl_create.setGetTokenTimeoutMs(UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestPolicy getDefaultRequestPolicy() {
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestPolicy.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        RequestPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setRetryPolicy(getDefaultRequestRetryPolicy());
        dsl_create.setTimeoutPolicy(getDefaultRequestTimeoutPolicy());
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestRetryPolicy getDefaultRequestRetryPolicy() {
        RequestRetryPolicyKt.Dsl.Companion companion = RequestRetryPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestRetryPolicy.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        RequestRetryPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setMaxDuration(UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        dsl_create.setRetryWaitBase(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        dsl_create.setRetryJitterPct(0.1f);
        dsl_create.setShouldStoreLocally(false);
        dsl_create.setRetryMaxInterval(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
        dsl_create.setRetryScalingFactor(2.0f);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestTimeoutPolicy getDefaultRequestTimeoutPolicy() {
        RequestTimeoutPolicyKt.Dsl.Companion companion = RequestTimeoutPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestTimeoutPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestTimeoutPolicy.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        RequestTimeoutPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setConnectTimeoutMs(30000);
        dsl_create.setReadTimeoutMs(30000);
        dsl_create.setWriteTimeoutMs(30000);
        dsl_create.setOverallTimeoutMs(30000);
        return dsl_create._build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File glInfoDataStore$lambda$2(Context context) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, ServiceProvider.DATA_STORE_GL_INFO);
    }

    private final ByteStringDataSource provideByteStringDataSource(w3.g gVar) {
        return new AndroidByteStringDataSource(gVar);
    }

    private final w3.g provideByteStringDataStore(Context context, y yVar, String str) {
        return w3.h.c(new ByteStringSerializer(), null, null, e0.b(yVar.plus(e0.e())), new s2(1, context, str), 4);
    }

    private final JsonStorage provideJsonStorage(StorageManager.StorageType storageType) {
        if (!StorageManager.init(ClientProperties.getApplicationContext())) {
            throw new IllegalStateException("StorageManager failed to initialize");
        }
        Storage storage = StorageManager.getStorage(storageType);
        m.e(storage, "getStorage(...)");
        return storage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r publicApiJob$lambda$1$lambda$0(DiagnosticEventRepository diagnosticEventRepository, Throwable th2) {
        try {
            diagnosticEventRepository.flush();
        } catch (Throwable th3) {
            DeviceLog.error("Failed to flush diagnostic events", th3);
        }
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File webViewConfigurationDataStore$lambda$3(Context context) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, ServiceProvider.DATA_STORE_WEBVIEW_CONFIG);
    }

    public final Context androidContext() {
        Context applicationContext = ClientProperties.getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public final ByteStringDataSource auidDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final c0 coherenceCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getIo()).plus(new b0(ServiceProvider.NAMED_COHERENCE_SCOPE)).plus(errorHandler));
    }

    public final y defaultDispatcher() {
        return p0.f33590a;
    }

    public final NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration() {
        NativeConfigurationKt.Dsl.Companion companion = NativeConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.NativeConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.NativeConfiguration.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        NativeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setAdOperations(getDefaultAdOperations());
        dsl_create.setInitPolicy(getDefaultRequestPolicy());
        dsl_create.setAdPolicy(getDefaultRequestPolicy());
        dsl_create.setOtherPolicy(getDefaultRequestPolicy());
        dsl_create.setOperativeEventPolicy(getDefaultRequestPolicy());
        DiagnosticEventsConfigurationKt.Dsl.Companion companion2 = DiagnosticEventsConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration.Builder builderNewBuilder2 = NativeConfigurationOuterClass.DiagnosticEventsConfiguration.newBuilder();
        m.e(builderNewBuilder2, "newBuilder(...)");
        DiagnosticEventsConfigurationKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setEnabled(true);
        dsl_create2.setMaxBatchSize(10);
        dsl_create2.setMaxBatchIntervalMs(30000);
        dsl_create2.setTtmEnabled(false);
        dsl_create.setDiagnosticEvents(dsl_create2._build());
        FeatureFlagsKt.Dsl.Companion companion3 = FeatureFlagsKt.Dsl.Companion;
        NativeConfigurationOuterClass.FeatureFlags.Builder builderNewBuilder3 = NativeConfigurationOuterClass.FeatureFlags.newBuilder();
        m.e(builderNewBuilder3, "newBuilder(...)");
        FeatureFlagsKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setBoldSdkNextSessionEnabled(true);
        dsl_create.setFeatureFlags(dsl_create3._build());
        dsl_create.setMaxExtrasSizeKb(4);
        return dsl_create._build();
    }

    public final ByteStringDataSource gatewayCacheDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final w3.g gatewayDataStore(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_GATEWAY_CACHE);
    }

    public final c0 getTokenCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_GET_TOKEN_SCOPE)).plus(errorHandler));
    }

    public final w3.g glInfoDataStore(Context context, y dispatcher, w3.e fetchGLInfo) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        m.f(fetchGLInfo, "fetchGLInfo");
        return w3.h.c(new ByteStringSerializer(), null, th.E(fetchGLInfo), e0.b(dispatcher.plus(e0.e())), new l(context, 0), 2);
    }

    public final w3.g iapTransactionDataStore(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_IAP_TRANSACTION);
    }

    public final ByteStringDataSource idfiDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final c0 ilrdCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_ILRD_SCOPE)).plus(errorHandler));
    }

    public final c0 initCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_INIT_SCOPE)).plus(errorHandler));
    }

    public final y ioDispatcher() {
        bh.e eVar = p0.f33590a;
        return bh.d.f2868b;
    }

    public final c0 lifecycleCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_LIFECYCLE_SCOPE)).plus(errorHandler));
    }

    public final c0 loadCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_LOAD_SCOPE)).plus(errorHandler));
    }

    public final y mainDispatcher() {
        bh.e eVar = p0.f33590a;
        return n.f37547a;
    }

    public final JsonStorage memoryJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.MEMORY);
    }

    public final w3.g nativeConfigurationDataStore(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_NATIVE_CONFIG);
    }

    public final c0 offerwallSignalsCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_OFFERWALL_SCOPE)).plus(errorHandler));
    }

    public final c0 omidCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_OMID_SCOPE)).plus(errorHandler));
    }

    public final w3.g privacyDataStore(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_PRIVACY);
    }

    public final w3.g privacyFsmDataStore(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_PRIVACY_FSM);
    }

    public final JsonStorage privateJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PRIVATE);
    }

    public final i1 publicApiJob(DiagnosticEventRepository diagnosticEventRepository) {
        m.f(diagnosticEventRepository, "diagnosticEventRepository");
        k1 k1VarC = e0.c();
        k1VarC.invokeOnCompletion(new af.i(diagnosticEventRepository, 17));
        return k1VarC;
    }

    public final JsonStorage publicJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PUBLIC);
    }

    public final ISDKDispatchers sdkDispatchers() {
        return new SDKDispatchers();
    }

    public final c0 showCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_SHOW_SCOPE)).plus(errorHandler));
    }

    public final c0 transactionCoroutineScope(ISDKDispatchers dispatchers, a0 errorHandler, i1 parentJob) {
        m.f(dispatchers, "dispatchers");
        m.f(errorHandler, "errorHandler");
        m.f(parentJob, "parentJob");
        return e0.b(parentJob.plus(dispatchers.getDefault()).plus(new b0(ServiceProvider.NAMED_TRANSACTION_SCOPE)).plus(errorHandler));
    }

    public final w3.g webViewConfigurationDataStore(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        return w3.h.c(new WebViewConfigurationStoreSerializer(), null, null, e0.b(dispatcher.plus(e0.e())), new l(context, 1), 4);
    }

    public final ByteStringDataSource iapTransactionDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource nativeConfigurationDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource privacyDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource privacyFsmDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }

    public final ByteStringDataSource glInfoDataStore(w3.g dataStore) {
        m.f(dataStore, "dataStore");
        return provideByteStringDataSource(dataStore);
    }
}
