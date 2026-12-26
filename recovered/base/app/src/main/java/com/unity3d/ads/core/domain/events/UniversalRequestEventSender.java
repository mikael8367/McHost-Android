package com.unity3d.ads.core.domain.events;

import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import vf.i;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UniversalRequestEventSender {
    private final GatewayClient gatewayClient;
    private final HandleGatewayEventResponse handleGatewayEventResponse;
    private final OperationType operationType;
    private final UniversalRequestTtlValidator universalRequestTtlValidator;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.UniversalRequestEventSender", f = "UniversalRequestEventSender.kt", l = {23, 37}, m = "invoke")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UniversalRequestEventSender.this.invoke(null, null, this);
        }
    }

    public UniversalRequestEventSender(GatewayClient gatewayClient, HandleGatewayEventResponse handleGatewayEventResponse, UniversalRequestTtlValidator universalRequestTtlValidator, OperationType operationType) {
        m.f(gatewayClient, "gatewayClient");
        m.f(handleGatewayEventResponse, "handleGatewayEventResponse");
        m.f(universalRequestTtlValidator, "universalRequestTtlValidator");
        m.f(operationType, "operationType");
        this.gatewayClient = gatewayClient;
        this.handleGatewayEventResponse = handleGatewayEventResponse;
        this.universalRequestTtlValidator = universalRequestTtlValidator;
        this.operationType = operationType;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object invoke(UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        Object objI;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objRequest$default = anonymousClass2.result;
        a aVar = a.f2840a;
        int i10 = anonymousClass2.label;
        r rVar = r.f34459a;
        try {
            if (i10 == 0) {
                n5.y(objRequest$default);
                if (this.universalRequestTtlValidator.invoke(universalRequest, requestPolicy)) {
                    GatewayClient gatewayClient = this.gatewayClient;
                    OperationType operationType = this.operationType;
                    anonymousClass2.label = 1;
                    objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicy, operationType, anonymousClass2, 1, null);
                    if (objRequest$default == aVar) {
                    }
                    return aVar;
                }
                return rVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objRequest$default);
                return rVar;
            }
            n5.y(objRequest$default);
            objI = (UniversalResponseOuterClass.UniversalResponse) objRequest$default;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (!(i.b(objI) instanceof GatewayException)) {
            HandleGatewayEventResponse handleGatewayEventResponse = this.handleGatewayEventResponse;
            n5.y(objI);
            anonymousClass2.label = 2;
            if (handleGatewayEventResponse.invoke((UniversalResponseOuterClass.UniversalResponse) objI, anonymousClass2) == aVar) {
                return aVar;
            }
        }
        return rVar;
    }

    public /* synthetic */ UniversalRequestEventSender(GatewayClient gatewayClient, HandleGatewayEventResponse handleGatewayEventResponse, UniversalRequestTtlValidator universalRequestTtlValidator, OperationType operationType, int i4, g gVar) {
        this(gatewayClient, handleGatewayEventResponse, universalRequestTtlValidator, (i4 & 8) != 0 ? OperationType.UNIVERSAL_EVENT : operationType);
    }
}
