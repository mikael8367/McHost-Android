package com.unity3d.ads.gatewayclient;

import bg.a;
import cf.n5;
import cf.th;
import cg.c;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import com.unity3d.services.core.network.model.RequestType;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorKt;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseKt;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import ng.d;
import tg.f;
import ug.c0;
import ug.e0;
import ug.f2;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonGatewayClient implements GatewayClient {
    public static final int CODE_400 = 400;
    public static final int CODE_599 = 599;
    public static final int CODE_TOO_MANY_REQUESTS = 429;
    public static final Companion Companion = new Companion(null);
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_PROTOBUF = "application/x-protobuf";
    public static final String HEADER_RETRY_AFTER = "Retry-After";
    public static final String HEADER_RETRY_ATTEMPT = "X-RETRY-ATTEMPT";
    private final HandleGatewayUniversalResponse handleGatewayUniversalResponse;
    private final HttpClientProvider httpClientProvider;
    private final Logger logger;
    private final RequestUrlFactory requestUrlFactory;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OperationType.values().length];
            try {
                iArr[OperationType.INITIALIZATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationType.LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationType.LOAD_HEADER_BIDDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$executeRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {121, 122}, m = "executeRequest")
    public static final class AnonymousClass1 extends c {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonGatewayClient.this.executeRequest(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$executeWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {78, 84, 108}, m = "executeWithRetry")
    public static final class C01291 extends c {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C01291(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonGatewayClient.this.executeWithRetry(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient", f = "CommonGatewayClient.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE}, m = "request")
    public static final class C01301 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01301(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonGatewayClient.this.request(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.gatewayclient.CommonGatewayClient$request$2", f = "CommonGatewayClient.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ OperationType $operationType;
        final /* synthetic */ UniversalRequestOuterClass.UniversalRequest $request;
        final /* synthetic */ RequestPolicy $requestPolicy;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OperationType operationType, String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, ag.c cVar) {
            super(2, cVar);
            this.$operationType = operationType;
            this.$url = str;
            this.$request = universalRequest;
            this.$requestPolicy = requestPolicy;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return CommonGatewayClient.this.new AnonymousClass2(this.$operationType, this.$url, this.$request, this.$requestPolicy, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws NetworkTimeoutException {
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
            CommonGatewayClient commonGatewayClient = CommonGatewayClient.this;
            String requestUrl = commonGatewayClient.requestUrlFactory.getRequestUrl(this.$operationType, this.$url);
            UniversalRequestOuterClass.UniversalRequest universalRequest = this.$request;
            RequestPolicy requestPolicy = this.$requestPolicy;
            OperationType operationType = this.$operationType;
            this.label = 1;
            Object objExecuteWithRetry = commonGatewayClient.executeWithRetry(requestUrl, universalRequest, requestPolicy, operationType, this);
            return objExecuteWithRetry == aVar ? aVar : objExecuteWithRetry;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public CommonGatewayClient(HttpClientProvider httpClientProvider, HandleGatewayUniversalResponse handleGatewayUniversalResponse, SendDiagnosticEvent sendDiagnosticEvent, SessionRepository sessionRepository, RequestUrlFactory requestUrlFactory, Logger logger) {
        m.f(httpClientProvider, "httpClientProvider");
        m.f(handleGatewayUniversalResponse, "handleGatewayUniversalResponse");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(sessionRepository, "sessionRepository");
        m.f(requestUrlFactory, "requestUrlFactory");
        m.f(logger, "logger");
        this.httpClientProvider = httpClientProvider;
        this.handleGatewayUniversalResponse = handleGatewayUniversalResponse;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sessionRepository = sessionRepository;
        this.requestUrlFactory = requestUrlFactory;
        this.logger = logger;
    }

    private final HttpRequest buildHttpRequest(String str, Map<String, ? extends List<String>> map, RequestPolicy requestPolicy, UniversalRequestOuterClass.UniversalRequest universalRequest) {
        return new HttpRequest(str, null, RequestType.POST, universalRequest.toByteArray(), map, null, null, null, null, null, requestPolicy.getConnectTimeout(), requestPolicy.getReadTimeout(), requestPolicy.getWriteTimeout(), requestPolicy.getOverallTimeout(), true, null, null, 0, 230370, null);
    }

    private final long calculateDelayTime(long j, RequestPolicy requestPolicy, int i4) {
        return Math.min(calculateExponentialBackoff(j, requestPolicy, i4) + calculateJitter(requestPolicy.getRetryWaitBase(), requestPolicy.getRetryJitterPct()), requestPolicy.getRetryMaxInterval());
    }

    private final long calculateExponentialBackoff(long j, RequestPolicy requestPolicy, int i4) {
        if (i4 == 0) {
            return j;
        }
        return (long) (requestPolicy.getRetryScalingFactor() * j);
    }

    private final long calculateJitter(int i4, float f10) {
        if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return 0L;
        }
        long j = (long) (i4 * f10);
        return d.f28468b.e(-j, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.unity3d.ads.gatewayclient.CommonGatewayClient] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.unity3d.services.core.network.model.HttpRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17, types: [long] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3, types: [long] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [long] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.unity3d.ads.core.data.model.OperationType, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v3, types: [com.unity3d.ads.core.data.model.OperationType] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [com.unity3d.ads.core.data.model.OperationType] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v4, types: [int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.unity3d.ads.core.data.model.OperationType] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.unity3d.services.core.network.model.HttpRequest] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    public final Object executeRequest(HttpRequest httpRequest, int i4, OperationType operationType, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        ?? r15;
        ?? r14;
        ?? r12;
        ?? r16;
        ?? r13;
        ?? r7;
        ?? r17;
        ?? r18;
        ?? r19;
        ?? r110;
        ?? r111;
        ?? r10;
        ?? r11;
        Object obj;
        int i10;
        long j;
        ?? r112;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i11 = anonymousClass1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i11 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj2 = anonymousClass2.result;
        a aVar = a.f2840a;
        ?? r20 = anonymousClass2.label;
        try {
            try {
                if (r20 == 0) {
                    n5.y(obj2);
                    long jB = tg.d.b();
                    try {
                        HttpClientProvider httpClientProvider = this.httpClientProvider;
                        anonymousClass2.L$0 = httpRequest;
                        anonymousClass2.L$1 = operationType;
                        anonymousClass2.I$0 = i4;
                        anonymousClass2.J$0 = jB;
                        anonymousClass2.label = 1;
                        Object objInvoke = httpClientProvider.invoke(anonymousClass2);
                        if (objInvoke != aVar) {
                            r11 = operationType;
                            obj = objInvoke;
                            i10 = i4;
                            j = jB;
                            r112 = httpRequest;
                        }
                        return aVar;
                    } catch (UnityAdsNetworkException e10) {
                        e = e10;
                        r17 = i4;
                        r19 = jB;
                        r18 = operationType;
                        sendNetworkErrorDiagnosticEvent(e, r17, r18, new f(r19));
                        return HttpResponseKt.toHttpResponse(e);
                    } catch (f2 e11) {
                        e = e11;
                        r15 = i4;
                        r12 = jB;
                        r14 = operationType;
                        sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), r15, r14, new f(r12));
                        throw e;
                    }
                }
                if (r20 == 1) {
                    long j10 = anonymousClass2.J$0;
                    int i12 = anonymousClass2.I$0;
                    OperationType operationType2 = (OperationType) anonymousClass2.L$1;
                    HttpRequest httpRequest2 = (HttpRequest) anonymousClass2.L$0;
                    n5.y(obj2);
                    r11 = operationType2;
                    obj = obj2;
                    i10 = i12;
                    j = j10;
                    r112 = httpRequest2;
                } else {
                    if (r20 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j11 = anonymousClass2.J$0;
                    int i13 = anonymousClass2.I$0;
                    OperationType operationType3 = (OperationType) anonymousClass2.L$0;
                    n5.y(obj2);
                    r20 = operationType3;
                    httpRequest = j11;
                    operationType = i13;
                }
                HttpResponse httpResponse = (HttpResponse) obj2;
                try {
                    sendNetworkSuccessDiagnosticEvent(httpResponse, operationType, r20, new f(httpRequest));
                    return httpResponse;
                } catch (UnityAdsNetworkException e12) {
                    e = e12;
                    r10 = r20;
                    r111 = httpRequest;
                    r110 = operationType;
                    r17 = r110;
                    r18 = r10;
                    r19 = r111;
                    sendNetworkErrorDiagnosticEvent(e, r17, r18, new f(r19));
                    return HttpResponseKt.toHttpResponse(e);
                } catch (f2 e13) {
                    e = e13;
                    r7 = r20;
                    r13 = httpRequest;
                    r16 = operationType;
                    r15 = r16;
                    r14 = r7;
                    r12 = r13;
                    sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), r15, r14, new f(r12));
                    throw e;
                }
                anonymousClass2.L$0 = r11;
                anonymousClass2.L$1 = null;
                anonymousClass2.I$0 = i10 == true ? 1 : 0;
                anonymousClass2.J$0 = j;
                anonymousClass2.label = 2;
                Object objExecute$default = HttpClient.DefaultImpls.execute$default((HttpClient) obj, r112, false, anonymousClass2, 2, null);
                if (objExecute$default != aVar) {
                    boolean z2 = i10 == true ? 1 : 0;
                    obj2 = objExecute$default;
                    httpRequest = j;
                    operationType = z2 ? 1 : 0;
                    r20 = r11;
                    HttpResponse httpResponse2 = (HttpResponse) obj2;
                    sendNetworkSuccessDiagnosticEvent(httpResponse2, operationType, r20, new f(httpRequest));
                    return httpResponse2;
                }
                return aVar;
            } catch (UnityAdsNetworkException e14) {
                e = e14;
                r19 = j;
                r18 = r11;
                r17 = i10;
                sendNetworkErrorDiagnosticEvent(e, r17, r18, new f(r19));
                return HttpResponseKt.toHttpResponse(e);
            } catch (f2 e15) {
                e = e15;
                r12 = j;
                r14 = r11;
                r15 = i10;
                sendNetworkErrorDiagnosticEvent(new NetworkTimeoutException("Gateway request was canceled due to exceeding timeout for operation", null, null, null, null, null, null, 126, null), r15, r14, new f(r12));
                throw e;
            }
        } catch (UnityAdsNetworkException e16) {
            e = e16;
            r10 = r20;
            r111 = httpRequest;
            r110 = operationType;
        } catch (f2 e17) {
            e = e17;
            r7 = r20;
            r13 = httpRequest;
            r16 = operationType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:40:0x011f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0122  */
    /* JADX WARN: Code duplicated, block: B:44:0x0128  */
    /* JADX WARN: Code duplicated, block: B:47:0x0144  */
    /* JADX WARN: Code duplicated, block: B:51:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0159, code lost:
    
        if (ug.e0.n(r8, r2) == r3) goto L49;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0167, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0159 -> B:14:0x0049). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeWithRetry(java.lang.String r30, gatewayprotocol.v1.UniversalRequestOuterClass.UniversalRequest r31, com.unity3d.ads.gatewayclient.RequestPolicy r32, com.unity3d.ads.core.data.model.OperationType r33, ag.c r34) throws com.unity3d.ads.core.data.model.exception.NetworkTimeoutException {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.gatewayclient.CommonGatewayClient.executeWithRetry(java.lang.String, gatewayprotocol.v1.UniversalRequestOuterClass$UniversalRequest, com.unity3d.ads.gatewayclient.RequestPolicy, com.unity3d.ads.core.data.model.OperationType, ag.c):java.lang.Object");
    }

    private final String getGatewayUrl(String str) {
        return !m.a(str, UnityAdsConstants.DefaultUrls.GATEWAY_URL) ? str : this.sessionRepository.getGatewayUrl();
    }

    private final Map<String, List<String>> getHeaders(int i4) {
        xf.e eVar = new xf.e();
        eVar.put("Content-Type", th.E(HEADER_PROTOBUF));
        if (i4 > 0) {
            eVar.put(HEADER_RETRY_ATTEMPT, th.E(String.valueOf(i4)));
        }
        return eVar.c();
    }

    private final UniversalResponseOuterClass.UniversalResponse getUniversalResponse(HttpResponse httpResponse, OperationType operationType) {
        try {
            Object body = httpResponse.getBody();
            if (body instanceof byte[]) {
                UniversalResponseOuterClass.UniversalResponse from = UniversalResponseOuterClass.UniversalResponse.parseFrom((byte[]) body);
                m.e(from, "parseFrom(...)");
                return from;
            }
            if (!(body instanceof String)) {
                throw new InvalidProtocolBufferException("Could not parse response from gateway service");
            }
            byte[] bytes = ((String) body).getBytes(sg.a.f32172a);
            m.e(bytes, "getBytes(...)");
            UniversalResponseOuterClass.UniversalResponse from2 = UniversalResponseOuterClass.UniversalResponse.parseFrom(bytes);
            m.e(from2, "parseFrom(...)");
            return from2;
        } catch (InvalidProtocolBufferException e10) {
            this.logger.debug("Failed to parse response from gateway service with exception: " + e10.getLocalizedMessage());
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_parse_failure", (Double) null, z.p0(new vf.g("operation", operationType.toString()), new vf.g("reason", "protobuf_parsing"), new vf.g("reason_debug", httpResponse.getBody().toString())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            UniversalResponseKt.Dsl.Companion companion = UniversalResponseKt.Dsl.Companion;
            UniversalResponseOuterClass.UniversalResponse.Builder builderNewBuilder = UniversalResponseOuterClass.UniversalResponse.newBuilder();
            m.e(builderNewBuilder, "newBuilder(...)");
            UniversalResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
            ErrorKt.Dsl.Companion companion2 = ErrorKt.Dsl.Companion;
            ErrorOuterClass.Error.Builder builderNewBuilder2 = ErrorOuterClass.Error.newBuilder();
            m.e(builderNewBuilder2, "newBuilder(...)");
            ErrorKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
            dsl_create2.setErrorText("ERROR: Could not parse response from gateway service");
            dsl_create.setError(dsl_create2._build());
            return dsl_create._build();
        }
    }

    private final void sendNetworkErrorDiagnosticEvent(UnityAdsNetworkException unityAdsNetworkException, int i4, OperationType operationType, tg.e eVar) {
        if (operationType == OperationType.DIAGNOSTIC_EVENT) {
            return;
        }
        LinkedHashMap linkedHashMapR0 = z.r0(new vf.g("operation", operationType.toString()), new vf.g("retries", String.valueOf(i4)), new vf.g("protocol", String.valueOf(unityAdsNetworkException.getProtocol())), new vf.g("network_client", String.valueOf(unityAdsNetworkException.getClient())), new vf.g("reason_code", String.valueOf(unityAdsNetworkException.getCode())), new vf.g("reason_debug", unityAdsNetworkException.getMessage()));
        int i10 = WhenMappings.$EnumSwitchMapping$0[operationType.ordinal()];
        if (i10 == 1) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INIT_REQUEST_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), linkedHashMapR0, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else if (i10 == 2 || i10 == 3) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_REQUEST_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), linkedHashMapR0, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_network_failure_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), linkedHashMapR0, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }

    private final void sendNetworkSuccessDiagnosticEvent(HttpResponse httpResponse, int i4, OperationType operationType, tg.e eVar) {
        if (operationType == OperationType.DIAGNOSTIC_EVENT) {
            return;
        }
        LinkedHashMap linkedHashMapR0 = z.r0(new vf.g("operation", operationType.toString()), new vf.g("retries", String.valueOf(i4)), new vf.g("protocol", httpResponse.getProtocol()), new vf.g("network_client", httpResponse.getClient()), new vf.g("reason_code", String.valueOf(httpResponse.getStatusCode())));
        int i10 = WhenMappings.$EnumSwitchMapping$0[operationType.ordinal()];
        if (i10 == 1) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_INIT_REQUEST_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), linkedHashMapR0, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else if (i10 == 2 || i10 == 3) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_REQUEST_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), linkedHashMapR0, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        } else {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK, Double.valueOf(TimeExtensionsKt.elapsedMillis(eVar)), linkedHashMapR0, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
        }
    }

    private final boolean shouldRetry(int i4, long j, int i10) {
        return 400 <= i4 && i4 < 600 && j < ((long) i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.unity3d.ads.gatewayclient.GatewayClient
    public Object request(String str, UniversalRequestOuterClass.UniversalRequest universalRequest, RequestPolicy requestPolicy, OperationType operationType, ag.c cVar) throws NetworkTimeoutException {
        C01301 c01301;
        RequestPolicy requestPolicy2;
        if (cVar instanceof C01301) {
            c01301 = (C01301) cVar;
            int i4 = c01301.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c01301.label = i4 - Integer.MIN_VALUE;
            } else {
                c01301 = new C01301(cVar);
            }
        } else {
            c01301 = new C01301(cVar);
        }
        Object objR = c01301.result;
        a aVar = a.f2840a;
        int i10 = c01301.label;
        if (i10 == 0) {
            n5.y(objR);
            tg.g gVar = tg.a.f33001b;
            long jO = th.O(requestPolicy.getMaxDuration(), tg.c.MILLISECONDS);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(operationType, str, universalRequest, requestPolicy, null);
            c01301.L$0 = requestPolicy;
            c01301.label = 1;
            objR = e0.R(e0.M(jO), anonymousClass2, c01301);
            if (objR == aVar) {
                return aVar;
            }
            requestPolicy2 = requestPolicy;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            requestPolicy2 = (RequestPolicy) c01301.L$0;
            n5.y(objR);
        }
        UniversalResponseOuterClass.UniversalResponse universalResponse = (UniversalResponseOuterClass.UniversalResponse) objR;
        if (universalResponse != null) {
            return universalResponse;
        }
        throw new NetworkTimeoutException("Gateway request timed out after " + requestPolicy2.getMaxDuration() + "ms", null, null, null, null, null, null, 126, null);
    }
}
