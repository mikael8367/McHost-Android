package com.unity3d.services;

import ag.c;
import android.content.Context;
import bg.a;
import cf.j5;
import cf.n5;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.GetAdObject;
import com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetGameId;
import com.unity3d.ads.core.domain.GetHeaderBiddingToken;
import com.unity3d.ads.core.domain.GetInitializationState;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.ShouldAllowInitialization;
import com.unity3d.ads.core.domain.TokenNumberProvider;
import com.unity3d.ads.core.domain.ValidateExtrasSize;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.log.LogLevelKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.banners.UnityBannerSize;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.ServiceProvider;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import ug.b2;
import ug.c0;
import ug.e0;
import ug.i1;
import vf.d;
import vf.g;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UnityAdsSDK implements IServiceComponent {
    private i1 initializationJob;
    private final IServiceProvider serviceProvider;

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$finishOMIDSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.UnityAdsSDK$finishOMIDSession$1", f = "UnityAdsSDK.kt", l = {245}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ d $getAdObject$delegate;
        final /* synthetic */ d $omFinishSession$delegate;
        final /* synthetic */ c0 $omidScope;
        final /* synthetic */ String $opportunityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, c0 c0Var, d dVar, d dVar2, c cVar) {
            super(2, cVar);
            this.$opportunityId = str;
            this.$omidScope = c0Var;
            this.$getAdObject$delegate = dVar;
            this.$omFinishSession$delegate = dVar2;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new AnonymousClass1(this.$opportunityId, this.$omidScope, this.$getAdObject$delegate, this.$omFinishSession$delegate, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                AdObject adObjectInvoke = UnityAdsSDK.finishOMIDSession$lambda$21(this.$getAdObject$delegate).invoke(this.$opportunityId);
                if (adObjectInvoke != null) {
                    OmFinishSession omFinishSessionFinishOMIDSession$lambda$22 = UnityAdsSDK.finishOMIDSession$lambda$22(this.$omFinishSession$delegate);
                    this.label = 1;
                    if (omFinishSessionFinishOMIDSession$lambda$22.invoke(adObjectInvoke, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            e0.j(this.$omidScope, null);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$getToken$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.UnityAdsSDK$getToken$1", f = "UnityAdsSDK.kt", l = {166}, m = "invokeSuspend")
    public static final class C01311 extends i implements kg.e {
        int label;

        public C01311(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return UnityAdsSDK.this.new C01311(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            n5.y(obj);
            UnityAdsSDK unityAdsSDK = UnityAdsSDK.this;
            this.label = 1;
            Object objFetchToken = unityAdsSDK.fetchToken(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE, this);
            return objFetchToken == aVar ? aVar : objFetchToken;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((C01311) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$getToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.UnityAdsSDK$getToken$2", f = "UnityAdsSDK.kt", l = {182}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ d $getAsyncHeaderBiddingToken$delegate;
        final /* synthetic */ c0 $getTokenScope;
        final /* synthetic */ IUnityAdsTokenListener $listener;
        final /* synthetic */ TokenConfiguration $tokenConfiguration;
        final /* synthetic */ d $tokenNumberProvider$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener, c0 c0Var, d dVar, d dVar2, c cVar) {
            super(2, cVar);
            this.$tokenConfiguration = tokenConfiguration;
            this.$listener = iUnityAdsTokenListener;
            this.$getTokenScope = c0Var;
            this.$getAsyncHeaderBiddingToken$delegate = dVar;
            this.$tokenNumberProvider$delegate = dVar2;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new AnonymousClass2(this.$tokenConfiguration, this.$listener, this.$getTokenScope, this.$getAsyncHeaderBiddingToken$delegate, this.$tokenNumberProvider$delegate, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                GetAsyncHeaderBiddingToken token$lambda$12 = UnityAdsSDK.getToken$lambda$12(this.$getAsyncHeaderBiddingToken$delegate);
                int iInvoke = UnityAdsSDK.getToken$lambda$11(this.$tokenNumberProvider$delegate).invoke();
                TokenConfiguration tokenConfiguration = this.$tokenConfiguration;
                IUnityAdsTokenListener iUnityAdsTokenListener = this.$listener;
                this.label = 1;
                if (token$lambda$12.invoke(iInvoke, tokenConfiguration, iUnityAdsTokenListener, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            e0.j(this.$getTokenScope, null);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$load$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.UnityAdsSDK$load$1", f = "UnityAdsSDK.kt", l = {146}, m = "invokeSuspend")
    public static final class C01321 extends i implements kg.e {
        final /* synthetic */ UnityBannerSize $bannerSize;
        final /* synthetic */ d $context$delegate;
        final /* synthetic */ InternalLoadListener $listener;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ c0 $loadScope;
        final /* synthetic */ String $placementId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01321(String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, c0 c0Var, d dVar, c cVar) {
            super(2, cVar);
            this.$placementId = str;
            this.$loadOptions = unityAdsLoadOptions;
            this.$listener = internalLoadListener;
            this.$bannerSize = unityBannerSize;
            this.$loadScope = c0Var;
            this.$context$delegate = dVar;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return UnityAdsSDK.this.new C01321(this.$placementId, this.$loadOptions, this.$listener, this.$bannerSize, this.$loadScope, this.$context$delegate, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            C01321 c01321;
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                LegacyLoadUseCase legacyLoadUseCase = (LegacyLoadUseCase) UnityAdsSDK.this.getServiceProvider().getRegistry().getService("", d0.a(LegacyLoadUseCase.class));
                Context contextLoad$lambda$9 = UnityAdsSDK.load$lambda$9(this.$context$delegate);
                String str = this.$placementId;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                InternalLoadListener internalLoadListener = this.$listener;
                UnityBannerSize unityBannerSize = this.$bannerSize;
                this.label = 1;
                c01321 = this;
                if (legacyLoadUseCase.invoke(contextLoad$lambda$9, str, unityAdsLoadOptions, internalLoadListener, unityBannerSize, c01321) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                c01321 = this;
            }
            e0.j(c01321.$loadScope, null);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((C01321) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.UnityAdsSDK$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.UnityAdsSDK$show$1", f = "UnityAdsSDK.kt", l = {156}, m = "invokeSuspend")
    public static final class C01331 extends i implements kg.e {
        final /* synthetic */ Listeners $listener;
        final /* synthetic */ String $placementId;
        final /* synthetic */ LegacyShowUseCase $showBoldSDK;
        final /* synthetic */ UnityAdsShowOptions $showOptions;
        final /* synthetic */ c0 $showScope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01331(LegacyShowUseCase legacyShowUseCase, String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listeners, c0 c0Var, c cVar) {
            super(2, cVar);
            this.$showBoldSDK = legacyShowUseCase;
            this.$placementId = str;
            this.$showOptions = unityAdsShowOptions;
            this.$listener = listeners;
            this.$showScope = c0Var;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new C01331(this.$showBoldSDK, this.$placementId, this.$showOptions, this.$listener, this.$showScope, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                LegacyShowUseCase legacyShowUseCase = this.$showBoldSDK;
                String str = this.$placementId;
                UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                Listeners listeners = this.$listener;
                this.label = 1;
                if (legacyShowUseCase.invoke(str, unityAdsShowOptions, listeners, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            e0.j(this.$showScope, null);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((C01331) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UnityAdsSDK() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchToken(String str, c cVar) {
        String str2;
        String str3;
        String str4;
        vf.e eVar = vf.e.f34443b;
        final String str5 = "";
        d dVarY = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            @Override // kg.a
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, d0.a(TokenNumberProvider.class));
            }
        });
        d dVarY2 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetHeaderBiddingToken, java.lang.Object] */
            @Override // kg.a
            public final GetHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, d0.a(GetHeaderBiddingToken.class));
            }
        });
        d dVarY3 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetInitializationState, java.lang.Object] */
            @Override // kg.a
            public final GetInitializationState invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, d0.a(GetInitializationState.class));
            }
        });
        d dVarY4 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$4
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // kg.a
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, d0.a(SendDiagnosticEvent.class));
            }
        });
        d dVarY5 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$fetchToken$$inlined$inject$default$5
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
            @Override // kg.a
            public final Logger invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str5, d0.a(Logger.class));
            }
        });
        long jB = tg.d.b();
        SendDiagnosticEvent.DefaultImpls.invoke$default(fetchToken$lambda$16(dVarY4), DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_STARTED, (Double) null, z.p0(new g("sync", str), new g("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(dVarY3), false, 1, null).toString())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
        if (GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(dVarY3), false, 1, null) != InitializationState.INITIALIZED) {
            str2 = "not_initialized";
            str3 = null;
            str4 = null;
        } else {
            try {
                str4 = (String) e0.I(ag.i.f965a, new UnityAdsSDK$fetchToken$token$1(dVarY2, dVarY, null));
                str2 = null;
                str3 = null;
            } catch (Exception e10) {
                String shortenedStackTrace$default = ExceptionExtensionsKt.getShortenedStackTrace$default(e10, 0, 1, null);
                str2 = "uncaught_exception";
                str3 = shortenedStackTrace$default;
                str4 = null;
            }
        }
        SendDiagnosticEvent sendDiagnosticEventFetchToken$lambda$16 = fetchToken$lambda$16(dVarY4);
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = str4 == null ? DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_FAILURE_TIME : DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_GATEWAY_TOKEN_SUCCESS_TIME;
        Double d10 = new Double(com.google.android.recaptcha.internal.a.b(jB));
        xf.e eVar2 = new xf.e();
        eVar2.put("sync", str);
        eVar2.put("state", GetInitializationState.DefaultImpls.invoke$default(fetchToken$lambda$15(dVarY3), false, 1, null).toString());
        if (str2 != null) {
        }
        if (str3 != null) {
            eVar2.put("reason_debug", str3);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventFetchToken$lambda$16, diagnosticEventType, d10, eVar2.c(), (Map) null, (AdObject) null, new Integer(fetchToken$lambda$13(dVarY).invoke()), (ByteString) null, (MediationInfo) null, 216, (Object) null);
        if (str4 == null) {
            Logger.DefaultImpls.error$default(fetchToken$lambda$17(dVarY5), l.c.h("Returned nil token due to: ", str2), null, 2, null);
        } else {
            fetchToken$lambda$17(dVarY5).info("Generated a valid token.");
        }
        return str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider fetchToken$lambda$13(d dVar) {
        return (TokenNumberProvider) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetHeaderBiddingToken fetchToken$lambda$14(d dVar) {
        return (GetHeaderBiddingToken) dVar.getValue();
    }

    private static final GetInitializationState fetchToken$lambda$15(d dVar) {
        return (GetInitializationState) dVar.getValue();
    }

    private static final SendDiagnosticEvent fetchToken$lambda$16(d dVar) {
        return (SendDiagnosticEvent) dVar.getValue();
    }

    private static final Logger fetchToken$lambda$17(d dVar) {
        return (Logger) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAdObject finishOMIDSession$lambda$21(d dVar) {
        return (GetAdObject) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmFinishSession finishOMIDSession$lambda$22(d dVar) {
        return (OmFinishSession) dVar.getValue();
    }

    private static final GetGameId getToken$lambda$10(d dVar) {
        return (GetGameId) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TokenNumberProvider getToken$lambda$11(d dVar) {
        return (TokenNumberProvider) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GetAsyncHeaderBiddingToken getToken$lambda$12(d dVar) {
        return (GetAsyncHeaderBiddingToken) dVar.getValue();
    }

    public static /* synthetic */ i1 initialize$default(UnityAdsSDK unityAdsSDK, String str, String str2, InitializationConfiguration initializationConfiguration, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            str2 = "api";
        }
        if ((i4 & 4) != 0) {
            initializationConfiguration = null;
        }
        return unityAdsSDK.initialize(str, str2, initializationConfiguration);
    }

    private static final ShouldAllowInitialization initialize$lambda$7$lambda$0(d dVar) {
        return (ShouldAllowInitialization) dVar.getValue();
    }

    private static final SessionRepository initialize$lambda$7$lambda$4$lambda$1(d dVar) {
        return (SessionRepository) dVar.getValue();
    }

    private static final ValidateExtrasSize initialize$lambda$7$lambda$4$lambda$2(d dVar) {
        return (ValidateExtrasSize) dVar.getValue();
    }

    private static final Logger initialize$lambda$7$lambda$4$lambda$3(d dVar) {
        return (Logger) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InitializeBoldSDK initialize$lambda$7$lambda$5(d dVar) {
        return (InitializeBoldSDK) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SendDiagnosticEvent initialize$lambda$7$lambda$6(d dVar) {
        return (SendDiagnosticEvent) dVar.getValue();
    }

    public static /* synthetic */ i1 load$default(UnityAdsSDK unityAdsSDK, String str, UnityAdsLoadOptions unityAdsLoadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            unityBannerSize = null;
        }
        return unityAdsSDK.load(str, unityAdsLoadOptions, internalLoadListener, unityBannerSize);
    }

    private static final GetGameId load$lambda$8(d dVar) {
        return (GetGameId) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context load$lambda$9(d dVar) {
        return (Context) dVar.getValue();
    }

    private static final SendDiagnosticEvent sendBannerDestroyed$lambda$23(d dVar) {
        return (SendDiagnosticEvent) dVar.getValue();
    }

    public final i1 finishOMIDSession(String opportunityId) {
        m.f(opportunityId, "opportunityId");
        vf.e eVar = vf.e.f34443b;
        final String str = "";
        d dVarY = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAdObject, java.lang.Object] */
            @Override // kg.a
            public final GetAdObject invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(GetAdObject.class));
            }
        });
        d dVarY2 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$finishOMIDSession$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.om.OmFinishSession, java.lang.Object] */
            @Override // kg.a
            public final OmFinishSession invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(OmFinishSession.class));
            }
        });
        c0 c0Var = (c0) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_OMID_SCOPE, d0.a(c0.class));
        return e0.D(c0Var, null, null, new AnonymousClass1(opportunityId, c0Var, dVarY, dVarY2, null), 3);
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return this.serviceProvider;
    }

    public final String getToken() {
        return (String) e0.I(ag.i.f965a, new C01311(null));
    }

    public final i1 initialize(String str, String source, InitializationConfiguration initializationConfiguration) {
        m.f(source, "source");
        synchronized (this) {
            long jB = tg.d.b();
            i1 i1Var = this.initializationJob;
            if (i1Var != null && i1Var.isActive()) {
                return i1Var;
            }
            final String str2 = "";
            vf.e eVar = vf.e.f34443b;
            if (!initialize$lambda$7$lambda$0(j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.ShouldAllowInitialization, java.lang.Object] */
                @Override // kg.a
                public final ShouldAllowInitialization invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str2, d0.a(ShouldAllowInitialization.class));
                }
            })).invoke(str)) {
                return e0.c();
            }
            if (initializationConfiguration != null) {
                final String str3 = "";
                d dVarY = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$1
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.repository.SessionRepository, java.lang.Object] */
                    @Override // kg.a
                    public final SessionRepository invoke() {
                        IServiceComponent iServiceComponent = this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str3, d0.a(SessionRepository.class));
                    }
                });
                final String str4 = "";
                ValidateExtrasSize.invoke$default(initialize$lambda$7$lambda$4$lambda$2(j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$2
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.ValidateExtrasSize, java.lang.Object] */
                    @Override // kg.a
                    public final ValidateExtrasSize invoke() {
                        IServiceComponent iServiceComponent = this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str4, d0.a(ValidateExtrasSize.class));
                    }
                })), initializationConfiguration.getExtras(), "init", null, 4, null);
                initialize$lambda$7$lambda$4$lambda$1(dVarY).setInitializationConfiguration(new InitializationConfigurationInternal(initializationConfiguration.getGameId(), initializationConfiguration.isTestModeEnabled(), initializationConfiguration.getLogLevel(), initializationConfiguration.getExtras(), initializationConfiguration.getMediationInfo()));
                final String str5 = "";
                initialize$lambda$7$lambda$4$lambda$3(j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$lambda$4$$inlined$inject$default$3
                    /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.log.Logger, java.lang.Object] */
                    @Override // kg.a
                    public final Logger invoke() {
                        IServiceComponent iServiceComponent = this;
                        return iServiceComponent.getServiceProvider().getRegistry().getService(str5, d0.a(Logger.class));
                    }
                })).setLogLevel(LogLevelKt.toLogLevelInternal(initializationConfiguration.getLogLevel()));
            }
            final String str6 = "";
            d dVarY2 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$2
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.InitializeBoldSDK, java.lang.Object] */
                @Override // kg.a
                public final InitializeBoldSDK invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str6, d0.a(InitializeBoldSDK.class));
                }
            });
            final String str7 = "";
            d dVarY3 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$initialize$lambda$7$$inlined$inject$default$3
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
                @Override // kg.a
                public final SendDiagnosticEvent invoke() {
                    IServiceComponent iServiceComponent = this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str7, d0.a(SendDiagnosticEvent.class));
                }
            });
            c0 c0Var = (c0) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_INIT_SCOPE, d0.a(c0.class));
            b2 b2VarD = e0.D(c0Var, null, null, new UnityAdsSDK$initialize$1$newInitializationJob$1(source, jB, c0Var, dVarY3, dVarY2, null), 3);
            this.initializationJob = b2VarD;
            return b2VarD;
        }
    }

    public final i1 load(String str, UnityAdsLoadOptions loadOptions, InternalLoadListener internalLoadListener, UnityBannerSize unityBannerSize) {
        m.f(loadOptions, "loadOptions");
        vf.e eVar = vf.e.f34443b;
        final String str2 = "";
        initialize$default(this, load$lambda$8(j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            @Override // kg.a
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, d0.a(GetGameId.class));
            }
        })).invoke(), "load", null, 4, null);
        c0 c0Var = (c0) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_LOAD_SCOPE, d0.a(c0.class));
        return e0.D(c0Var, null, null, new C01321(str, loadOptions, internalLoadListener, unityBannerSize, c0Var, j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$load$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [android.content.Context, java.lang.Object] */
            @Override // kg.a
            public final Context invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str2, d0.a(Context.class));
            }
        }), null), 3);
    }

    public final void sendBannerDestroyed() {
        final String str = "";
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendBannerDestroyed$lambda$23(j5.y(vf.e.f34443b, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$sendBannerDestroyed$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // kg.a
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(SendDiagnosticEvent.class));
            }
        })), "native_banner_destroyed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
    }

    public final i1 show(String str, UnityAdsShowOptions unityAdsShowOptions, Listeners listener) {
        m.f(listener, "listener");
        c0 c0Var = (c0) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_SHOW_SCOPE, d0.a(c0.class));
        return e0.D(c0Var, null, null, new C01331((LegacyShowUseCase) getServiceProvider().getRegistry().getService("", d0.a(LegacyShowUseCase.class)), str, unityAdsShowOptions, listener, c0Var, null), 3);
    }

    public UnityAdsSDK(IServiceProvider serviceProvider) {
        m.f(serviceProvider, "serviceProvider");
        this.serviceProvider = serviceProvider;
    }

    public /* synthetic */ UnityAdsSDK(IServiceProvider iServiceProvider, int i4, kotlin.jvm.internal.g gVar) {
        this((i4 & 1) != 0 ? ServiceProvider.INSTANCE : iServiceProvider);
    }

    public final i1 getToken(IUnityAdsTokenListener iUnityAdsTokenListener) {
        return getToken(null, iUnityAdsTokenListener);
    }

    public final i1 getToken(TokenConfiguration tokenConfiguration, IUnityAdsTokenListener iUnityAdsTokenListener) {
        vf.e eVar = vf.e.f34443b;
        final String str = "";
        initialize$default(this, getToken$lambda$10(j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetGameId, java.lang.Object] */
            @Override // kg.a
            public final GetGameId invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(GetGameId.class));
            }
        })).invoke(), "get_token", null, 4, null);
        d dVarY = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.TokenNumberProvider, java.lang.Object] */
            @Override // kg.a
            public final TokenNumberProvider invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(TokenNumberProvider.class));
            }
        });
        d dVarY2 = j5.y(eVar, new kg.a() { // from class: com.unity3d.services.UnityAdsSDK$getToken$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.GetAsyncHeaderBiddingToken, java.lang.Object] */
            @Override // kg.a
            public final GetAsyncHeaderBiddingToken invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(GetAsyncHeaderBiddingToken.class));
            }
        });
        c0 c0Var = (c0) getServiceProvider().getRegistry().getService(ServiceProvider.NAMED_GET_TOKEN_SCOPE, d0.a(c0.class));
        return e0.D(c0Var, null, null, new AnonymousClass2(tokenConfiguration, iUnityAdsTokenListener, c0Var, dVarY2, dVarY, null), 3);
    }
}
