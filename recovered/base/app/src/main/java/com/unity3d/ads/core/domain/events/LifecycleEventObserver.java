package com.unity3d.ads.core.domain.events;

import ag.c;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.domain.GetByteStringId;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.ads.gatewayclient.GatewayClient;
import df.b3;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LifecycleEventObserver {
    private final DeviceInfoRepository deviceInfoRepository;
    private final GatewayClient gatewayClient;
    private final GetByteStringId getByteStringId;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final q0 isRunning;
    private final LifecycleDataSource lifecycleDataSource;
    private final Logger logger;
    private final c0 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.LifecycleEventObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.LifecycleEventObserver$invoke$2", f = "LifecycleEventObserver.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            AnonymousClass2 anonymousClass2 = LifecycleEventObserver.this.new AnonymousClass2(cVar);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kg.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (c) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00ec, code lost:
        
            if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r1, null, (gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest) r0, r3, r4, r12, 1, null) == r8) goto L30;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.LifecycleEventObserver.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(boolean z2, c cVar) {
            return ((AnonymousClass2) create(Boolean.valueOf(z2), cVar)).invokeSuspend(r.f34459a);
        }
    }

    public LifecycleEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, c0 scope, LifecycleDataSource lifecycleDataSource, DeviceInfoRepository deviceInfoRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, GetByteStringId getByteStringId, Logger logger) {
        m.f(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        m.f(scope, "scope");
        m.f(lifecycleDataSource, "lifecycleDataSource");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(gatewayClient, "gatewayClient");
        m.f(getRequestPolicy, "getRequestPolicy");
        m.f(getByteStringId, "getByteStringId");
        m.f(logger, "logger");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = scope;
        this.lifecycleDataSource = lifecycleDataSource;
        this.deviceInfoRepository = deviceInfoRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.getByteStringId = getByteStringId;
        this.logger = logger;
        this.isRunning = k.c(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r invoke$lambda$1(LifecycleEventObserver lifecycleEventObserver, Throwable th2) {
        q0 q0Var = lifecycleEventObserver.isRunning;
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
        k.s(new androidx.room.m(6, new b3(this.lifecycleDataSource.getAppActive(), 4), new AnonymousClass2(null)), this.scope).invokeOnCompletion(new af.i(this, 16));
    }
}
