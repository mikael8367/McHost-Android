package com.unity3d.ads.core.domain;

import cf.n5;
import cf.th;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.adplayer.probe.WebViewProbe;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.manager.OptimisticInitializationManager;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.manager.StorageManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.om.InitializeOMSDK;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.services.UnityAdsConstants;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;
import wf.a0;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidInitializeBoldSDK implements InitializeBoldSDK {
    public static final Companion Companion = new Companion(null);
    public static final String MSG_GATEWAY_DENIED = "Gateway communication failure";
    public static final String MSG_NETWORK = "Network";
    public static final String MSG_TIMEOUT = "Timeout";
    public static final String MSG_UNKNOWN = "Initialization failure";
    private final CleanAssets cleanAssets;
    private final y defaultDispatcher;
    private final DeliverModuleConfigs deliverModuleConfigs;
    private final c0 deviceInfoScope;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final EventObservers eventObservers;
    private final GatewayClient gatewayClient;
    private final GetGameId getGameId;
    private final GetInitializationRequest getInitializeRequest;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final GetRequestPolicy getRequestPolicy;
    private final AndroidHandleFocusCounters handleFocusCounters;
    private final HandleGatewayInitializationResponse handleGatewayInitializationResponse;
    private final InitializeOMSDK initializeOM;
    private final Logger logger;
    private final OptimisticInitializationManager optimisticInitializationManager;
    private final SDKPropertiesManager sdkPropertiesManager;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final ShouldUseFastInit shouldUseFastInit;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final StorageManager storageManager;
    private final TriggerInitializeListener triggerInitializeListener;
    private final WarmNonInitSignals warmNonInitSignals;
    private final AtomicBoolean warmStarted;
    private final WebViewProbe webViewProbe;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK", f = "AndroidInitializeBoldSDK.kt", l = {191, 192, 193, 194}, m = "initializationSuccess")
    public static final class AnonymousClass1 extends cg.c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidInitializeBoldSDK.this.initializationSuccess(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$2", f = "AndroidInitializeBoldSDK.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.c {
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(1, cVar);
        }

        @Override // cg.a
        public final ag.c create(ag.c cVar) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass2(cVar);
        }

        @Override // kg.c
        public final Object invoke(ag.c cVar) {
            return ((AnonymousClass2) create(cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            AndroidInitializeBoldSDK.this.storageManager.hasInitialized();
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$3", f = "AndroidInitializeBoldSDK.kt", l = {193}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends cg.i implements kg.c {
        int label;

        public AnonymousClass3(ag.c cVar) {
            super(1, cVar);
        }

        @Override // cg.a
        public final ag.c create(ag.c cVar) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass3(cVar);
        }

        @Override // kg.c
        public final Object invoke(ag.c cVar) {
            return ((AnonymousClass3) create(cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                SessionRepository sessionRepository = AndroidInitializeBoldSDK.this.sessionRepository;
                this.label = 1;
                if (sessionRepository.persistNativeConfiguration(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$initializationSuccess$4", f = "AndroidInitializeBoldSDK.kt", l = {194}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends cg.i implements kg.c {
        int label;

        public AnonymousClass4(ag.c cVar) {
            super(1, cVar);
        }

        @Override // cg.a
        public final ag.c create(ag.c cVar) {
            return AndroidInitializeBoldSDK.this.new AnonymousClass4(cVar);
        }

        @Override // kg.c
        public final Object invoke(ag.c cVar) {
            return ((AnonymousClass4) create(cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                CleanAssets cleanAssets = AndroidInitializeBoldSDK.this.cleanAssets;
                this.label = 1;
                if (cleanAssets.invoke(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2", f = "AndroidInitializeBoldSDK.kt", l = {82, 85, 111}, m = "invokeSuspend")
    public static final class C00652 extends cg.i implements kg.e {
        final /* synthetic */ tg.e $publicApiEntry;
        final /* synthetic */ String $source;
        int I$0;
        long J$0;
        Object L$0;
        int label;
        final /* synthetic */ AndroidInitializeBoldSDK this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$invoke$2$1", f = "AndroidInitializeBoldSDK.kt", l = {86, 93, 99, 100}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends cg.i implements kg.e {
            final /* synthetic */ boolean $isRetry;
            final /* synthetic */ String $source;
            long J$0;
            int label;
            final /* synthetic */ AndroidInitializeBoldSDK this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, boolean z2, ag.c cVar) {
                super(2, cVar);
                this.this$0 = androidInitializeBoldSDK;
                this.$source = str;
                this.$isRetry = z2;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new AnonymousClass1(this.this$0, this.$source, this.$isRetry, cVar);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00c2 A[PHI: r0
              0x00c2: PHI (r0v17 java.lang.Object) = (r0v16 java.lang.Object), (r0v22 java.lang.Object) binds: [B:25:0x00bf, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x00d0, code lost:
            
                if (r1.invoke((gatewayprotocol.v1.UniversalResponseOuterClass.UniversalResponse) r0, r22) == r8) goto L29;
             */
            @Override // cg.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r23) throws com.unity3d.ads.core.data.model.exception.InitializationException {
                /*
                    Method dump skipped, instruction units count: 214
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.C00652.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kg.e
            public final Object invoke(c0 c0Var, ag.c cVar) {
                return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00652(tg.e eVar, AndroidInitializeBoldSDK androidInitializeBoldSDK, String str, ag.c cVar) {
            super(2, cVar);
            this.$publicApiEntry = eVar;
            this.this$0 = androidInitializeBoldSDK;
            this.$source = str;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00652(this.$publicApiEntry, this.this$0, this.$source, cVar);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:39:0x00b7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v12 */
        /* JADX WARN: Type inference failed for: r11v5 */
        /* JADX WARN: Type inference failed for: r11v6 */
        /* JADX WARN: Type inference failed for: r11v7, types: [tg.e] */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r1v3, types: [tg.e] */
        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            long jB;
            int i4;
            Object obj2;
            int i10;
            ?? r11;
            ?? r12;
            boolean z2;
            AndroidInitializeBoldSDK androidInitializeBoldSDK;
            tg.f fVar;
            int i11;
            String str;
            boolean z8;
            bg.a aVar = bg.a.f2840a;
            int i12 = this.label;
            r rVar = r.f34459a;
            try {
                if (i12 == 0) {
                    n5.y(obj);
                    jB = tg.d.b();
                    Object fVar2 = this.$publicApiEntry;
                    if (fVar2 == null) {
                        fVar2 = new tg.f(jB);
                    }
                    i4 = !this.this$0.sessionRepository.isFirstInitAttempt() ? 1 : 0;
                    OptimisticInitializationManager optimisticInitializationManager = this.this$0.optimisticInitializationManager;
                    this.L$0 = fVar2;
                    this.J$0 = jB;
                    this.I$0 = i4;
                    this.label = 1;
                    if (optimisticInitializationManager.tryOptimisticCompletion(this) != aVar) {
                        obj2 = fVar2;
                    }
                    return aVar;
                }
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                        return rVar;
                    }
                    i10 = this.I$0;
                    jB = this.J$0;
                    r11 = this.L$0;
                    try {
                        n5.y(obj);
                        r12 = r11;
                        androidInitializeBoldSDK = this.this$0;
                        fVar = new tg.f(jB);
                        i11 = i10;
                        str = this.$source;
                        if (i11 != 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        this.L$0 = null;
                        this.label = 3;
                        if (androidInitializeBoldSDK.initializationSuccess(r12, fVar, str, z8, this) != aVar) {
                            return aVar;
                        }
                        return rVar;
                    } catch (Exception e10) {
                        e = e10;
                        InitializationException from = InitializationException.Companion.parseFrom(e);
                        if (e instanceof GatewayException) {
                            z2 = false;
                            this.this$0.sessionRepository.setShouldInitialize(false);
                        } else {
                            z2 = false;
                        }
                        AndroidInitializeBoldSDK androidInitializeBoldSDK2 = this.this$0;
                        String str2 = this.$source;
                        if (i10 != 0) {
                            z2 = true;
                        }
                        androidInitializeBoldSDK2.initializationFailure(r11, from, str2, z2);
                        return rVar;
                    }
                }
                int i13 = this.I$0;
                jB = this.J$0;
                Object obj3 = this.L$0;
                n5.y(obj);
                obj2 = obj3;
                i4 = i13;
                tg.g gVar = tg.a.f33001b;
                long jP = th.P(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, tg.c.MILLISECONDS);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$source, i4 != 0, null);
                this.L$0 = obj2;
                this.J$0 = jB;
                this.I$0 = i4;
                this.label = 2;
                if (e0.Q(e0.M(jP), anonymousClass1, this) != aVar) {
                    i10 = i4;
                    r12 = obj2;
                    androidInitializeBoldSDK = this.this$0;
                    fVar = new tg.f(jB);
                    i11 = i10;
                    str = this.$source;
                    if (i11 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.L$0 = null;
                    this.label = 3;
                    if (androidInitializeBoldSDK.initializationSuccess(r12, fVar, str, z8, this) != aVar) {
                        return rVar;
                    }
                }
                return aVar;
            } catch (Exception e11) {
                e = e11;
                i10 = i4;
                r11 = obj2;
                InitializationException from2 = InitializationException.Companion.parseFrom(e);
                if (e instanceof GatewayException) {
                    z2 = false;
                    this.this$0.sessionRepository.setShouldInitialize(false);
                } else {
                    z2 = false;
                }
                AndroidInitializeBoldSDK androidInitializeBoldSDK3 = this.this$0;
                String str3 = this.$source;
                if (i10 != 0) {
                    z2 = true;
                }
                androidInitializeBoldSDK3.initializationFailure(r11, from2, str3, z2);
                return rVar;
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00652) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$tailStep$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK", f = "AndroidInitializeBoldSDK.kt", l = {213}, m = "tailStep")
    public static final class C00661 extends cg.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00661(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidInitializeBoldSDK.this.tailStep(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$warmStaticDeviceInfo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$warmStaticDeviceInfo$1", f = "AndroidInitializeBoldSDK.kt", l = {123}, m = "invokeSuspend")
    public static final class C00671 extends cg.i implements kg.e {
        long J$0;
        int label;

        public C00671(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidInitializeBoldSDK.this.new C00671(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            long j;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    long jB = tg.d.b();
                    AndroidInitializeBoldSDK androidInitializeBoldSDK = AndroidInitializeBoldSDK.this;
                    try {
                        StaticDeviceInfoDataSource staticDeviceInfoDataSource = androidInitializeBoldSDK.staticDeviceInfoDataSource;
                        List<String> additionalStorePackagesList = androidInitializeBoldSDK.sessionRepository.getNativeConfiguration().getAdditionalStorePackagesList();
                        m.e(additionalStorePackagesList, "getAdditionalStorePackagesList(...)");
                        this.J$0 = jB;
                        this.label = 1;
                        obj = staticDeviceInfoDataSource.fetch(additionalStorePackagesList, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                        j = jB;
                    } catch (Throwable th3) {
                        th2 = th3;
                        j = jB;
                        obj = n5.i(th2);
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$0;
                    try {
                        n5.y(obj);
                    } catch (Throwable th4) {
                        th2 = th4;
                        obj = n5.i(th2);
                    }
                }
                boolean z2 = obj instanceof vf.h;
                r rVar = r.f34459a;
                if (z2) {
                    AndroidInitializeBoldSDK.this.warmStarted.set(false);
                    return rVar;
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidInitializeBoldSDK.this.sendDiagnosticEvent, "native_static_device_info_build_time", new Double(com.google.android.recaptcha.internal.a.b(j)), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                return rVar;
            } catch (CancellationException e10) {
                throw e10;
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00671) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidInitializeBoldSDK(y defaultDispatcher, InitializeOMSDK initializeOM, GetInitializationRequest getInitializeRequest, GetRequestPolicy getRequestPolicy, CleanAssets cleanAssets, HandleGatewayInitializationResponse handleGatewayInitializationResponse, DeliverModuleConfigs deliverModuleConfigs, GatewayClient gatewayClient, SessionRepository sessionRepository, EventObservers eventObservers, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, DiagnosticEventRepository diagnosticEventRepository, StorageManager storageManager, SDKPropertiesManager sdkPropertiesManager, GetGameId getGameId, Logger logger, AndroidHandleFocusCounters handleFocusCounters, OptimisticInitializationManager optimisticInitializationManager, GetIsModulesInitEnabled getIsModulesInitEnabled, WebViewProbe webViewProbe, StaticDeviceInfoDataSource staticDeviceInfoDataSource, c0 deviceInfoScope, WarmNonInitSignals warmNonInitSignals, ShouldUseFastInit shouldUseFastInit) {
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(initializeOM, "initializeOM");
        m.f(getInitializeRequest, "getInitializeRequest");
        m.f(getRequestPolicy, "getRequestPolicy");
        m.f(cleanAssets, "cleanAssets");
        m.f(handleGatewayInitializationResponse, "handleGatewayInitializationResponse");
        m.f(deliverModuleConfigs, "deliverModuleConfigs");
        m.f(gatewayClient, "gatewayClient");
        m.f(sessionRepository, "sessionRepository");
        m.f(eventObservers, "eventObservers");
        m.f(triggerInitializeListener, "triggerInitializeListener");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(diagnosticEventRepository, "diagnosticEventRepository");
        m.f(storageManager, "storageManager");
        m.f(sdkPropertiesManager, "sdkPropertiesManager");
        m.f(getGameId, "getGameId");
        m.f(logger, "logger");
        m.f(handleFocusCounters, "handleFocusCounters");
        m.f(optimisticInitializationManager, "optimisticInitializationManager");
        m.f(getIsModulesInitEnabled, "getIsModulesInitEnabled");
        m.f(webViewProbe, "webViewProbe");
        m.f(staticDeviceInfoDataSource, "staticDeviceInfoDataSource");
        m.f(deviceInfoScope, "deviceInfoScope");
        m.f(warmNonInitSignals, "warmNonInitSignals");
        m.f(shouldUseFastInit, "shouldUseFastInit");
        this.defaultDispatcher = defaultDispatcher;
        this.initializeOM = initializeOM;
        this.getInitializeRequest = getInitializeRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.cleanAssets = cleanAssets;
        this.handleGatewayInitializationResponse = handleGatewayInitializationResponse;
        this.deliverModuleConfigs = deliverModuleConfigs;
        this.gatewayClient = gatewayClient;
        this.sessionRepository = sessionRepository;
        this.eventObservers = eventObservers;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.storageManager = storageManager;
        this.sdkPropertiesManager = sdkPropertiesManager;
        this.getGameId = getGameId;
        this.logger = logger;
        this.handleFocusCounters = handleFocusCounters;
        this.optimisticInitializationManager = optimisticInitializationManager;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.webViewProbe = webViewProbe;
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.deviceInfoScope = deviceInfoScope;
        this.warmNonInitSignals = warmNonInitSignals;
        this.shouldUseFastInit = shouldUseFastInit;
        this.warmStarted = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanInitialize() throws InitializationException {
        if (this.sessionRepository.getShouldInitialize()) {
            if (this.getGameId.invoke() == null) {
                throw new InitializationException("gameId is null.", null, "invalid_game_id", "null", null, null, 50, null);
            }
        } else {
            InitializationException initializationError = this.sessionRepository.getInitializationError();
            if (initializationError == null) {
                throw new InitializationException(MSG_GATEWAY_DENIED, null, "gateway", "!sessionRepository.shouldInitialize", null, null, 50, null);
            }
        }
    }

    private final String getInitLog() {
        StringBuilder sb2 = new StringBuilder("Initializing SDK 4.21.0 42100 with game id ");
        sb2.append(this.getGameId.invoke());
        sb2.append(" in ");
        sb2.append(this.sessionRepository.isTestModeEnabled() ? "test" : "production");
        sb2.append(" mode, session ");
        sb2.append(ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()));
        return sb2.toString();
    }

    private final Map<String, String> getTags(InitializationException initializationException, String str, boolean z2) {
        xf.e eVar = new xf.e();
        eVar.put("operation", OperationType.INITIALIZATION.toString());
        if (initializationException != null) {
        }
        eVar.put("source", str);
        eVar.put("is_retry", String.valueOf(z2));
        eVar.put("new_api", String.valueOf(this.sessionRepository.getInitializationConfiguration() != null));
        eVar.put("modules_init_enabled", String.valueOf(this.getIsModulesInitEnabled.invoke()));
        if (initializationException != null && initializationException.getReasonDebug() != null) {
            eVar.put("reason_debug", initializationException.getReasonDebug());
        }
        return eVar.c();
    }

    public static /* synthetic */ Map getTags$default(AndroidInitializeBoldSDK androidInitializeBoldSDK, InitializationException initializationException, String str, boolean z2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            initializationException = null;
        }
        return androidInitializeBoldSDK.getTags(initializationException, str, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializationFailure(tg.e eVar, InitializationException initializationException, String str, boolean z2) {
        this.logger.error("Initialization failed: " + initializationException.getMessage(), initializationException);
        this.sessionRepository.setInitializationState(InitializationState.FAILED);
        this.sessionRepository.setInitializationError(initializationException);
        this.optimisticInitializationManager.onInitializationFinished(false);
        double dElapsedMillis = TimeExtensionsKt.elapsedMillis(eVar);
        this.triggerInitializeListener.error(initializationException);
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_FAILURE_TIME, Double.valueOf(dElapsedMillis), getTags(initializationException, str, z2), (Map) null, (AdObject) null, (Integer) null, initializationException.getErrorToken(), (MediationInfo) null, 184, (Object) null);
        this.deliverModuleConfigs.notifyFailure(initializationException.getMessage());
        setupDiagnosticEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initializationStart(String str, boolean z2, ag.c cVar) {
        this.logger.info(getInitLog());
        logNewPrivacyWasNotUsedIfNeeded();
        this.sdkPropertiesManager.setInitializationTime();
        this.sdkPropertiesManager.setInitializationTimeSinceEpoch();
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_STARTED;
        Map tags$default = getTags$default(this, null, str, z2, 1, null);
        vf.c.f34440b.getClass();
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, (Double) null, z.t0(tags$default, a0.k0(new vf.g("kotlin_version", "2.3.21"))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
        this.sessionRepository.setInitializationState(InitializationState.INITIALIZING);
        Object objInvoke = this.eventObservers.invoke(cVar);
        return objInvoke == bg.a.f2840a ? objInvoke : r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:44:0x0113 A[Catch: all -> 0x0158, PHI: r3 r4 r5
      0x0113: PHI (r3v16 ??) = (r3v5 ??), (r3v27 ??) binds: [B:27:0x0079, B:42:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0113: PHI (r4v16 ??) = (r4v29 ??), (r4v30 ??) binds: [B:27:0x0079, B:42:0x0110] A[DONT_GENERATE, DONT_INLINE]
      0x0113: PHI (r5v21 ??) = (r5v8 ??), (r5v32 ??) binds: [B:27:0x0079, B:42:0x0110] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0158, blocks: (B:50:0x013f, B:52:0x0152, B:47:0x0129, B:44:0x0113, B:41:0x00fd, B:38:0x00f2), top: B:72:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129 A[Catch: all -> 0x0158, PHI: r3 r4 r5
      0x0129: PHI (r3v15 ??) = (r3v7 ??), (r3v28 ??) binds: [B:24:0x0065, B:45:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r4v15 ??) = (r4v31 ??), (r4v32 ??) binds: [B:24:0x0065, B:45:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r5v20 ??) = (r5v11 ??), (r5v33 ??) binds: [B:24:0x0065, B:45:0x0126] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0158, blocks: (B:50:0x013f, B:52:0x0152, B:47:0x0129, B:44:0x0113, B:41:0x00fd, B:38:0x00f2), top: B:72:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x013c, code lost:
    
        if (tailStep("clean_assets", r6, r0) == r7) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.unity3d.ads.core.domain.AndroidInitializeBoldSDK] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [tg.e] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [tg.e] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initializationSuccess(tg.e r26, tg.e r27, java.lang.String r28, boolean r29, ag.c r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.initializationSuccess(tg.e, tg.e, java.lang.String, boolean, ag.c):java.lang.Object");
    }

    private final void logNewPrivacyWasNotUsedIfNeeded() {
        if (this.sessionRepository.getInitializationConfiguration() != null && UnityAds.getUserConsent() == null && UnityAds.getUserOptOut() == null && UnityAds.getNonBehavioral() == null) {
            this.logger.info("The new UnityAds SDK initialization was used without the new privacy APIs. Use the new privacy APIs to update privacy consent handling.");
        }
    }

    private final void setupDiagnosticEvents() {
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticEvents = this.sessionRepository.getNativeConfiguration().getDiagnosticEvents();
        DiagnosticEventRepository diagnosticEventRepository = this.diagnosticEventRepository;
        m.c(diagnosticEvents);
        diagnosticEventRepository.configure(diagnosticEvents);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object tailStep(String str, kg.c cVar, ag.c cVar2) {
        C00661 c00661;
        Object objI;
        if (cVar2 instanceof C00661) {
            c00661 = (C00661) cVar2;
            int i4 = c00661.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00661.label = i4 - Integer.MIN_VALUE;
            } else {
                c00661 = new C00661(cVar2);
            }
        } else {
            c00661 = new C00661(cVar2);
        }
        Object obj = c00661.result;
        Object obj2 = bg.a.f2840a;
        int i10 = c00661.label;
        r rVar = r.f34459a;
        try {
            if (i10 == 0) {
                n5.y(obj);
                c00661.L$0 = str;
                c00661.label = 1;
                if (cVar.invoke(c00661) == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c00661.L$0;
                n5.y(obj);
            }
            objI = rVar;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB != null) {
            this.logger.error("Initialization tail step " + str + " failed", thB);
        }
        return rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void warmStaticDeviceInfo() {
        if (this.warmStarted.compareAndSet(false, true)) {
            e0.D(this.deviceInfoScope, null, null, new C00671(null), 3);
        }
    }

    @Override // com.unity3d.ads.core.domain.InitializeBoldSDK
    public Object invoke(String str, tg.e eVar, ag.c cVar) throws Throwable {
        Object objP = e0.P(this.defaultDispatcher, new C00652(eVar, this, str, null), cVar);
        return objP == bg.a.f2840a ? objP : r.f34459a;
    }
}
