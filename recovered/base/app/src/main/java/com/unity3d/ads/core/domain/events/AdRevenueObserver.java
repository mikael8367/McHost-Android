package com.unity3d.ads.core.domain.events;

import ag.c;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import gatewayprotocol.v1.AdRevenueEventRequestOuterClass;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdRevenueObserver {
    private final AdRevenueRepository adRevenueRepository;
    private final GatewayClient gatewayClient;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final q0 isRunning;
    private final Logger logger;
    private final c0 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2", f = "AdRevenueObserver.kt", l = {36, 37}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            AnonymousClass2 anonymousClass2 = AdRevenueObserver.this.new AnonymousClass2(cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kg.e
        public final Object invoke(AdRevenueEventRequestOuterClass.AdRevenueEventRequest adRevenueEventRequest, c cVar) {
            return ((AnonymousClass2) create(adRevenueEventRequest, cVar)).invokeSuspend(r.f34459a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0070, code lost:
        
            if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, null, r5, r6, r7, r8, 1, null) == r0) goto L22;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                cf.n5.y(r12)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L12
            Lf:
                r8 = r11
                goto L84
            L12:
                r0 = move-exception
                r12 = r0
                r8 = r11
                goto L79
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1e:
                cf.n5.y(r12)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L12
                goto L51
            L22:
                cf.n5.y(r12)
                java.lang.Object r12 = r11.L$0
                gatewayprotocol.v1.AdRevenueEventRequestOuterClass$AdRevenueEventRequest r12 = (gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequest) r12
                gatewayprotocol.v1.UniversalRequestKt r1 = gatewayprotocol.v1.UniversalRequestKt.INSTANCE     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                gatewayprotocol.v1.UniversalRequestKt$PayloadKt$Dsl$Companion r1 = gatewayprotocol.v1.UniversalRequestKt.PayloadKt.Dsl.Companion     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest$Payload$Builder r4 = gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder()     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                java.lang.String r5 = "newBuilder(...)"
                kotlin.jvm.internal.m.e(r4, r5)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                gatewayprotocol.v1.UniversalRequestKt$PayloadKt$Dsl r1 = r1._create(r4)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                r1.setAdRevenueEventRequest(r12)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest$Payload r12 = r1._build()     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.core.domain.events.AdRevenueObserver r1 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad r1 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGetUniversalRequestForPayLoad$p(r1)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                r11.label = r3     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                java.lang.Object r12 = r1.invoke(r12, r11)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                if (r12 != r0) goto L51
                r8 = r11
                goto L72
            L51:
                r5 = r12
                gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest r5 = (gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest) r5     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.core.domain.events.AdRevenueObserver r12 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.gatewayclient.GatewayClient r3 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGatewayClient$p(r12)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.core.domain.events.AdRevenueObserver r12 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.core.domain.GetRequestPolicy r12 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGetRequestPolicy$p(r12)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.gatewayclient.RequestPolicy r6 = r12.invoke()     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                com.unity3d.ads.core.data.model.OperationType r7 = com.unity3d.ads.core.data.model.OperationType.AD_REVENUE_EVENT     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                r11.label = r2     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L76
                r4 = 0
                r9 = 1
                r10 = 0
                r8 = r11
                java.lang.Object r12 = com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L73 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L84
                if (r12 != r0) goto L84
            L72:
                return r0
            L73:
                r0 = move-exception
            L74:
                r12 = r0
                goto L79
            L76:
                r0 = move-exception
                r8 = r11
                goto L74
            L79:
                com.unity3d.ads.core.domain.events.AdRevenueObserver r0 = com.unity3d.ads.core.domain.events.AdRevenueObserver.this
                com.unity3d.ads.core.log.Logger r0 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getLogger$p(r0)
                java.lang.String r1 = "Unexpected error processing ad revenue event"
                r0.trace(r1, r12)
            L84:
                vf.r r12 = vf.r.f34459a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.AdRevenueObserver.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AdRevenueObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, c0 scope, AdRevenueRepository adRevenueRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, Logger logger) {
        m.f(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        m.f(scope, "scope");
        m.f(adRevenueRepository, "adRevenueRepository");
        m.f(gatewayClient, "gatewayClient");
        m.f(getRequestPolicy, "getRequestPolicy");
        m.f(logger, "logger");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = scope;
        this.adRevenueRepository = adRevenueRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.logger = logger;
        this.isRunning = k.c(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r invoke$lambda$1(AdRevenueObserver adRevenueObserver, Throwable th2) {
        q0 q0Var = adRevenueObserver.isRunning;
        Boolean bool = Boolean.FALSE;
        h1 h1Var = (h1) q0Var;
        h1Var.getClass();
        h1Var.k(null, bool);
        return r.f34459a;
    }

    public final void invoke() {
        h1 h1Var;
        Object value;
        Boolean bool;
        q0 q0Var = this.isRunning;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!h1Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        k.s(new androidx.room.m(6, this.adRevenueRepository.getAdRevenueEvents(), new AnonymousClass2(null)), this.scope).invokeOnCompletion(new af.i(this, 15));
    }
}
