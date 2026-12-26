package com.unity3d.ads.core.domain.events;

import ag.c;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.repository.TransactionEventRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.gatewayclient.GatewayClient;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;
import kotlin.jvm.internal.m;
import ug.c0;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TransactionEventObserver {
    private final GatewayClient gatewayClient;
    private final GetRequestPolicy getRequestPolicy;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final ByteStringDataSource iapTransactionStore;
    private final q0 isRunning;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final TransactionEventRepository transactionEventRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.TransactionEventObserver$invoke$2", f = "TransactionEventObserver.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        long J$0;
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            AnonymousClass2 anonymousClass2 = TransactionEventObserver.this.new AnonymousClass2(cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kg.e
        public final Object invoke(TransactionEventRequestOuterClass.TransactionEventRequest transactionEventRequest, c cVar) {
            return ((AnonymousClass2) create(transactionEventRequest, cVar)).invokeSuspend(r.f34459a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0097  */
        /* JADX WARN: Code duplicated, block: B:30:0x0098 A[Catch: UnityAdsNetworkException -> 0x00c9, PHI: r0 r2 r10
          0x0098: PHI (r0v17 java.lang.Object) = (r0v15 java.lang.Object), (r0v29 java.lang.Object) binds: [B:28:0x0095, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
          0x0098: PHI (r2v4 gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest) = 
          (r2v3 gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest)
          (r2v8 gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest)
         binds: [B:28:0x0095, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE]
          0x0098: PHI (r10v5 long) = (r10v3 long), (r10v8 long) binds: [B:28:0x0095, B:16:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {UnityAdsNetworkException -> 0x00c9, blocks: (B:30:0x0098, B:32:0x00a0, B:27:0x0073), top: B:54:0x0073 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: UnityAdsNetworkException -> 0x00c9, TRY_LEAVE, TryCatch #3 {UnityAdsNetworkException -> 0x00c9, blocks: (B:30:0x0098, B:32:0x00a0, B:27:0x0073), top: B:54:0x0073 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0119  */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c6, code lost:
        
            if (r0.set(r1, r17) == r8) goto L34;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v17, types: [long] */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v2, types: [long] */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 319
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.TransactionEventObserver.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public TransactionEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, c0 scope, TransactionEventRepository transactionEventRepository, GatewayClient gatewayClient, GetRequestPolicy getRequestPolicy, ByteStringDataSource iapTransactionStore, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        m.f(scope, "scope");
        m.f(transactionEventRepository, "transactionEventRepository");
        m.f(gatewayClient, "gatewayClient");
        m.f(getRequestPolicy, "getRequestPolicy");
        m.f(iapTransactionStore, "iapTransactionStore");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.scope = scope;
        this.transactionEventRepository = transactionEventRepository;
        this.gatewayClient = gatewayClient;
        this.getRequestPolicy = getRequestPolicy;
        this.iapTransactionStore = iapTransactionStore;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.isRunning = k.c(Boolean.FALSE);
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
        k.s(new androidx.room.m(6, this.transactionEventRepository.getTransactionEvents(), new AnonymousClass2(null)), this.scope);
    }
}
