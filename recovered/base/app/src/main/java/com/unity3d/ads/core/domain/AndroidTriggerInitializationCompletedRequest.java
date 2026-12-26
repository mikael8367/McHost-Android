package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.Map;
import kotlin.jvm.internal.m;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidTriggerInitializationCompletedRequest implements TriggerInitializationCompletedRequest {
    private final GatewayClient gatewayClient;
    private final GetInitializationCompletedRequest getInitializationCompletedRequest;
    private final GetRequestPolicy getRequestPolicy;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidTriggerInitializationCompletedRequest", f = "AndroidTriggerInitializationCompletedRequest.kt", l = {30, 32}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidTriggerInitializationCompletedRequest.this.invoke(this);
        }
    }

    public AndroidTriggerInitializationCompletedRequest(GetInitializationCompletedRequest getInitializationCompletedRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(getInitializationCompletedRequest, "getInitializationCompletedRequest");
        m.f(getRequestPolicy, "getRequestPolicy");
        m.f(gatewayClient, "gatewayClient");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getInitializationCompletedRequest = getInitializationCompletedRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[Catch: Exception -> 0x003a, TRY_LEAVE, TryCatch #3 {Exception -> 0x003a, blocks: (B:14:0x0036, B:35:0x00a0, B:37:0x00a8), top: B:52:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [long] */
    /* JADX WARN: Type inference failed for: r2v16, types: [long] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [long] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest
    public Object invoke(ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        ?? r7;
        ?? r10;
        long j;
        UniversalRequestOuterClass.UniversalRequest universalRequest;
        RequestPolicy requestPolicyInvoke;
        GatewayClient gatewayClient;
        OperationType operationType;
        UniversalResponseOuterClass.UniversalResponse universalResponse;
        int i4;
        if (!(cVar instanceof AnonymousClass1) || (r7 = (i4 = (anonymousClass1 = (AnonymousClass1) cVar).label) & Integer.MIN_VALUE) == 0) {
            anonymousClass1 = new AnonymousClass1(cVar);
        } else {
            anonymousClass1.label = i4 - Integer.MIN_VALUE;
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objInvoke = anonymousClass2.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass2.label;
        r rVar = r.f34459a;
        try {
            try {
                try {
                    if (i10 == 0) {
                        n5.y(objInvoke);
                        long jB = tg.d.b();
                        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_STARTED, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                        GetInitializationCompletedRequest getInitializationCompletedRequest = this.getInitializationCompletedRequest;
                        anonymousClass2.J$0 = jB;
                        anonymousClass2.label = 1;
                        objInvoke = getInitializationCompletedRequest.invoke(anonymousClass2);
                        r7 = jB;
                        if (objInvoke != aVar) {
                        }
                        return aVar;
                    }
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r10 = anonymousClass2.J$0;
                        try {
                            n5.y(objInvoke);
                            r10 = r10;
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                            if (universalResponse.hasError()) {
                                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, new Double(TimeExtensionsKt.elapsedMillis(new tg.f(r10))), z.p0(new vf.g("operation", OperationType.INITIALIZATION_COMPLETED.toString()), new vf.g("reason", "gateway"), new vf.g("reason_debug", universalResponse.getError().getErrorText())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                                return rVar;
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_SUCCESS_TIME, new Double(com.google.android.recaptcha.internal.a.b(r10)), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                            return rVar;
                        } catch (Exception e10) {
                            e = e10;
                            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, new Double(com.google.android.recaptcha.internal.a.b(r10)), z.p0(new vf.g("operation", OperationType.INITIALIZATION_COMPLETED.toString()), new vf.g("reason", "uncaught_exception"), new vf.g("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                            return rVar;
                        }
                    }
                    long j10 = anonymousClass2.J$0;
                    n5.y(objInvoke);
                    r7 = j10;
                    objInvoke = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, anonymousClass2, 1, null);
                    if (objInvoke != aVar) {
                        r10 = j;
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) objInvoke;
                        if (universalResponse.hasError()) {
                            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, new Double(TimeExtensionsKt.elapsedMillis(new tg.f(r10))), z.p0(new vf.g("operation", OperationType.INITIALIZATION_COMPLETED.toString()), new vf.g("reason", "gateway"), new vf.g("reason_debug", universalResponse.getError().getErrorText())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                            return rVar;
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_SUCCESS_TIME, new Double(com.google.android.recaptcha.internal.a.b(r10)), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                        return rVar;
                    }
                    return aVar;
                } catch (Exception e11) {
                    e = e11;
                    r10 = j;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INITIALIZATION_COMPLETED_EVENT_REQUEST_FAILURE_TIME, new Double(com.google.android.recaptcha.internal.a.b(r10)), z.p0(new vf.g("operation", OperationType.INITIALIZATION_COMPLETED.toString()), new vf.g("reason", "uncaught_exception"), new vf.g("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(e, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                    return rVar;
                }
                universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                requestPolicyInvoke = this.getRequestPolicy.invoke();
                gatewayClient = this.gatewayClient;
                operationType = OperationType.INITIALIZATION_COMPLETED;
                anonymousClass2.J$0 = r7 == true ? 1L : 0L;
                anonymousClass2.label = 2;
                j = r7 == true ? 1 : 0;
            } catch (Exception e12) {
                e = e12;
                j = r7 == true ? 1 : 0;
            }
        } catch (Exception e13) {
            e = e13;
            r10 = r7;
        }
    }
}
