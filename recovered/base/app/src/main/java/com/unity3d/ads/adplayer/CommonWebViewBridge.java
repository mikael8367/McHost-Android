package com.unity3d.ads.adplayer;

import cf.n5;
import cf.th;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.JSONArrayExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import org.json.JSONException;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.s;
import ug.t;
import ug.y;
import vf.r;
import wf.d0;
import wf.u;
import wf.v;
import wf.z;
import xg.h1;
import xg.p0;
import xg.q0;
import xg.r0;
import xg.t0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonWebViewBridge implements WebViewBridge {
    private final p0 _onInvocation;
    private final q0 callbacks;
    private Map<String, ? extends kg.a> exposedFunctions;
    private final Logger logger;
    private final t0 onInvocation;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final WebViewContainer webViewContainer;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$1", f = "CommonWebViewBridge.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        int label;

        public AnonymousClass1(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return CommonWebViewBridge.this.new AnonymousClass1(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                WebViewContainer webViewContainer = CommonWebViewBridge.this.webViewContainer;
                CommonWebViewBridge commonWebViewBridge = CommonWebViewBridge.this;
                this.label = 1;
                if (webViewContainer.addJavascriptInterface(commonWebViewBridge, "webviewbridge", this) == aVar) {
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

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7", f = "CommonWebViewBridge.kt", l = {133, 134}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends i implements kg.e {
        final /* synthetic */ String $callback;
        final /* synthetic */ String $location;
        final /* synthetic */ JSONArray $parameters;
        Object L$0;
        int label;
        final /* synthetic */ CommonWebViewBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(String str, JSONArray jSONArray, CommonWebViewBridge commonWebViewBridge, String str2, ag.c cVar) {
            super(2, cVar);
            this.$location = str;
            this.$parameters = jSONArray;
            this.this$0 = commonWebViewBridge;
            this.$callback = str2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass7(this.$location, this.$parameters, this.this$0, this.$callback, cVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (r6.handleInvocationResult(r1, r3, r5) == r0) goto L15;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                cf.n5.y(r6)
                goto L51
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L18:
                java.lang.Object r1 = r5.L$0
                com.unity3d.ads.adplayer.Invocation r1 = (com.unity3d.ads.adplayer.Invocation) r1
                cf.n5.y(r6)
                goto L41
            L20:
                cf.n5.y(r6)
                com.unity3d.ads.adplayer.Invocation r1 = new com.unity3d.ads.adplayer.Invocation
                java.lang.String r6 = r5.$location
                org.json.JSONArray r4 = r5.$parameters
                java.lang.Object[] r4 = com.unity3d.ads.core.extensions.JSONArrayExtensionsKt.toTypedArray(r4)
                r1.<init>(r6, r4)
                com.unity3d.ads.adplayer.CommonWebViewBridge r6 = r5.this$0
                xg.p0 r6 = com.unity3d.ads.adplayer.CommonWebViewBridge.access$get_onInvocation$p(r6)
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r6.emit(r1, r5)
                if (r6 != r0) goto L41
                goto L50
            L41:
                com.unity3d.ads.adplayer.CommonWebViewBridge r6 = r5.this$0
                java.lang.String r3 = r5.$callback
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r6 = com.unity3d.ads.adplayer.CommonWebViewBridge.access$handleInvocationResult(r6, r1, r3, r5)
                if (r6 != r0) goto L51
            L50:
                return r0
            L51:
                vf.r r6 = vf.r.f34459a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.AnonymousClass7.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass7) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", l = {150, 158, 160, 164, 166, 181, 186}, m = "handleInvocationResult")
    public static final class C00181 extends cg.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00181(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.handleInvocationResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass2 extends k implements kg.e {
        public AnonymousClass2(Object obj) {
            super(2, 0, CommonWebViewBridge.class, obj, "sendEvent", "sendEvent(Lcom/unity3d/ads/adplayer/model/WebViewEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }

        @Override // kg.e
        public final Object invoke(WebViewEvent webViewEvent, ag.c cVar) {
            return ((CommonWebViewBridge) this.receiver).sendEvent(webViewEvent, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocationResult$3", f = "CommonWebViewBridge.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements kg.f {
        final /* synthetic */ Invocation $invocation;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Invocation invocation, ag.c cVar) {
            super(3, cVar);
            this.$invocation = invocation;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            Throwable th2 = (Throwable) this.L$0;
            CommonWebViewBridge.this.logger.error("Error delivering flow event", th2);
            SendDiagnosticEvent sendDiagnosticEvent = CommonWebViewBridge.this.sendDiagnosticEvent;
            String message = th2.getMessage();
            if (message == null) {
                message = th2.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, z.p0(new vf.g("reason_debug", message), new vf.g("webview_invocation", this.$invocation.getLocation())), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return r.f34459a;
        }

        @Override // kg.f
        public final Object invoke(xg.h hVar, Throwable th2, ag.c cVar) {
            AnonymousClass3 anonymousClass3 = CommonWebViewBridge.this.new AnonymousClass3(this.$invocation, cVar);
            anonymousClass3.L$0 = th2;
            return anonymousClass3.invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.CommonWebViewBridge$request$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.CommonWebViewBridge", f = "CommonWebViewBridge.kt", l = {83, 85}, m = "request")
    public static final class C00191 extends cg.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00191(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonWebViewBridge.this.request(null, null, null, this);
        }
    }

    public CommonWebViewBridge(y dispatcher, WebViewContainer webViewContainer, c0 adPlayerScope, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        m.f(dispatcher, "dispatcher");
        m.f(webViewContainer, "webViewContainer");
        m.f(adPlayerScope, "adPlayerScope");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(logger, "logger");
        this.webViewContainer = webViewContainer;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        zg.d dVarF = e0.F(e0.F(adPlayerScope, dispatcher), new b0("CommonWebViewBridge"));
        this.scope = dVarF;
        this.callbacks = xg.k.c(v.f35062a);
        w0 w0VarB = xg.k.b(0, 64, 5);
        this._onInvocation = w0VarB;
        this.onInvocation = new r0(w0VarB);
        this.exposedFunctions = u.f35061a;
        e0.D(dVarF, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object execute(HandlerType handlerType, JSONArray jSONArray, ag.c cVar) {
        Object objEvaluateJavascript = this.webViewContainer.evaluateJavascript(handlerType, jSONArray, cVar);
        return objEvaluateJavascript == bg.a.f2840a ? objEvaluateJavascript : r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x00ae, PHI: r0 r2 r3
      0x0100: PHI (r0v27 java.lang.Object) = (r0v21 java.lang.Object), (r0v23 java.lang.Object), (r0v1 java.lang.Object) binds: [B:50:0x00fc, B:47:0x00e9, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r2v9 com.unity3d.ads.adplayer.Invocation) = 
      (r2v28 com.unity3d.ads.adplayer.Invocation)
      (r2v29 com.unity3d.ads.adplayer.Invocation)
      (r2v11 com.unity3d.ads.adplayer.Invocation)
     binds: [B:50:0x00fc, B:47:0x00e9, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0100: PHI (r3v9 java.lang.String) = (r3v20 java.lang.String), (r3v21 java.lang.String), (r3v11 java.lang.String) binds: [B:50:0x00fc, B:47:0x00e9, B:28:0x0076] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x00ae, blocks: (B:62:0x0133, B:64:0x013b, B:52:0x0100, B:54:0x0104, B:57:0x0115, B:59:0x0119, B:66:0x015d, B:33:0x008c, B:35:0x009c, B:40:0x00b1, B:42:0x00c1, B:44:0x00c9, B:46:0x00d7, B:49:0x00ed, B:69:0x016f, B:70:0x018d), top: B:90:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0104 A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:62:0x0133, B:64:0x013b, B:52:0x0100, B:54:0x0104, B:57:0x0115, B:59:0x0119, B:66:0x015d, B:33:0x008c, B:35:0x009c, B:40:0x00b1, B:42:0x00c1, B:44:0x00c9, B:46:0x00d7, B:49:0x00ed, B:69:0x016f, B:70:0x018d), top: B:90:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115 A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:62:0x0133, B:64:0x013b, B:52:0x0100, B:54:0x0104, B:57:0x0115, B:59:0x0119, B:66:0x015d, B:33:0x008c, B:35:0x009c, B:40:0x00b1, B:42:0x00c1, B:44:0x00c9, B:46:0x00d7, B:49:0x00ed, B:69:0x016f, B:70:0x018d), top: B:90:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0119 A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:62:0x0133, B:64:0x013b, B:52:0x0100, B:54:0x0104, B:57:0x0115, B:59:0x0119, B:66:0x015d, B:33:0x008c, B:35:0x009c, B:40:0x00b1, B:42:0x00c1, B:44:0x00c9, B:46:0x00d7, B:49:0x00ed, B:69:0x016f, B:70:0x018d), top: B:90:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:62:0x0133, B:64:0x013b, B:52:0x0100, B:54:0x0104, B:57:0x0115, B:59:0x0119, B:66:0x015d, B:33:0x008c, B:35:0x009c, B:40:0x00b1, B:42:0x00c1, B:44:0x00c9, B:46:0x00d7, B:49:0x00ed, B:69:0x016f, B:70:0x018d), top: B:90:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:66:0x015d A[Catch: all -> 0x00ae, TryCatch #3 {all -> 0x00ae, blocks: (B:62:0x0133, B:64:0x013b, B:52:0x0100, B:54:0x0104, B:57:0x0115, B:59:0x0119, B:66:0x015d, B:33:0x008c, B:35:0x009c, B:40:0x00b1, B:42:0x00c1, B:44:0x00c9, B:46:0x00d7, B:49:0x00ed, B:69:0x016f, B:70:0x018d), top: B:90:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0194  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01af, code lost:
    
        if (respond(r3, "ERROR", new java.lang.Object[]{r4}, r5) == r6) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleInvocationResult(com.unity3d.ads.adplayer.Invocation r22, java.lang.String r23, ag.c r24) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge.handleInvocationResult(com.unity3d.ads.adplayer.Invocation, java.lang.String, ag.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respond(String str, String str2, Object[] objArr, ag.c cVar) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONArray.put(str2);
        jSONArray.put(new JSONArray(objArr));
        Object objExecute = execute(HandlerType.CALLBACK, new JSONArray((Collection) th.E(jSONArray)), cVar);
        return objExecute == bg.a.f2840a ? objExecute : r.f34459a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Map<String, kg.a> getExposedFunctions() {
        return this.exposedFunctions;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public t0 getOnInvocation() {
        return this.onInvocation;
    }

    public final c0 getScope() {
        return this.scope;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void handleCallback(String callbackId, String callbackStatus, String rawParameters) {
        Object next;
        h1 h1Var;
        Object value;
        m.f(callbackId, "callbackId");
        m.f(callbackStatus, "callbackStatus");
        m.f(rawParameters, "rawParameters");
        Object[] typedArray = JSONArrayExtensionsKt.toTypedArray(new JSONArray(rawParameters));
        Iterator it = ((Iterable) ((h1) this.callbacks).getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m.a((String) ((vf.g) next).f34445a, callbackId));
        vf.g gVar = (vf.g) next;
        if (gVar == null) {
            return;
        }
        s sVar = (s) gVar.f34446b;
        int iHashCode = callbackStatus.hashCode();
        if (iHashCode != -1867169789) {
            if (iHashCode != 2524) {
                if (iHashCode == 66247144 ? callbackStatus.equals("ERROR") : iHashCode == 96784904 && callbackStatus.equals("error")) {
                    Object obj = typedArray[0];
                    m.d(obj, "null cannot be cast to non-null type kotlin.String");
                    ((t) sVar).U(new Exception((String) obj));
                }
            } else if (callbackStatus.equals("OK")) {
                ((t) sVar).G(typedArray);
            }
        } else if (callbackStatus.equals("success")) {
            ((t) sVar).G(typedArray);
        }
        q0 q0Var = this.callbacks;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
        } while (!h1Var.i(value, d0.F((Set) value, gVar)));
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void handleInvocation(String message) {
        m.f(message, "message");
        try {
            try {
                JSONArray jSONArray = new JSONArray(message);
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    Object obj = jSONArray.get(i4);
                    JSONArray jSONArray2 = obj instanceof JSONArray ? (JSONArray) obj : null;
                    if (jSONArray2 == null) {
                        throw new IllegalArgumentException(("Invalid invocation passed to CommonWebViewBridge: " + message).toString());
                    }
                    if (jSONArray2.length() != 4) {
                        throw new IllegalArgumentException(("Invocation must have 4 elements: " + jSONArray2).toString());
                    }
                    Object obj2 = jSONArray2.get(0);
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    if (str == null) {
                        throw new IllegalArgumentException(("Invalid class name passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj3 = jSONArray2.get(1);
                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                    if (str2 == null) {
                        throw new IllegalArgumentException(("Invalid method name passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj4 = jSONArray2.get(2);
                    JSONArray jSONArray3 = obj4 instanceof JSONArray ? (JSONArray) obj4 : null;
                    if (jSONArray3 == null) {
                        throw new IllegalArgumentException(("Invalid parameters passed to CommonWebViewBridge: " + message).toString());
                    }
                    Object obj5 = jSONArray2.get(3);
                    String str3 = obj5 instanceof String ? (String) obj5 : null;
                    if (str3 == null) {
                        throw new IllegalArgumentException(("Invalid callback id passed to CommonWebViewBridge: " + message).toString());
                    }
                    String str4 = str + '.' + str2;
                    this.logger.debug("Unity Ads WebView calling for: " + str4 + '(' + jSONArray3 + ')');
                    e0.D(this.scope, null, null, new AnonymousClass7(str4, jSONArray3, this, str3, null), 3);
                }
            } catch (JSONException e10) {
                throw new IllegalArgumentException("Invalid JSON array passed to CommonWebViewBridge: ".concat(message), e10);
            }
        } catch (Throwable th2) {
            this.logger.error("Error handling invocation from webview (" + message + ')', th2);
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            String message2 = th2.getMessage();
            if (message2 == null) {
                message2 = th2.getClass().getSimpleName();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "native_webview_invocation_error", (Double) null, z.p0(new vf.g("reason_debug", message2), new vf.g("webview_invocation", message)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            throw new IllegalArgumentException("Invalid message passed to CommonWebViewBridge: ".concat(message), th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Object request(String str, String str2, Object[] objArr, ag.c cVar) throws Throwable {
        C00191 c00191;
        h1 h1Var;
        Object value;
        s sVar;
        if (cVar instanceof C00191) {
            c00191 = (C00191) cVar;
            int i4 = c00191.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00191.label = i4 - Integer.MIN_VALUE;
            } else {
                c00191 = new C00191(cVar);
            }
        } else {
            c00191 = new C00191(cVar);
        }
        Object obj = c00191.result;
        Object obj2 = bg.a.f2840a;
        int i10 = c00191.label;
        if (i10 == 0) {
            n5.y(obj);
            t tVarA = e0.a();
            Object objValueOf = String.valueOf(tVarA.hashCode());
            q0 q0Var = this.callbacks;
            do {
                h1Var = (h1) q0Var;
                value = h1Var.getValue();
            } while (!h1Var.i(value, d0.I((Set) value, new vf.g(objValueOf, tVarA))));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(str);
            jSONArray.put(str2);
            jSONArray.put(objValueOf);
            for (Object obj3 : objArr) {
                jSONArray.put(obj3);
            }
            HandlerType handlerType = HandlerType.INVOCATION;
            c00191.L$0 = tVarA;
            c00191.label = 1;
            if (execute(handlerType, jSONArray, c00191) != obj2) {
                sVar = tVarA;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        sVar = (s) c00191.L$0;
        n5.y(obj);
        c00191.L$0 = null;
        c00191.label = 2;
        Object objM = ((t) sVar).m(c00191);
        bg.a aVar = bg.a.f2840a;
        return objM == obj2 ? obj2 : objM;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public Object sendEvent(WebViewEvent webViewEvent, ag.c cVar) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(webViewEvent.getCategory());
        jSONArray.put(webViewEvent.getName());
        for (Object obj : webViewEvent.getParameters()) {
            jSONArray.put(obj);
        }
        Object objExecute = execute(HandlerType.EVENT, jSONArray, cVar);
        return objExecute == bg.a.f2840a ? objExecute : r.f34459a;
    }

    @Override // com.unity3d.ads.adplayer.WebViewBridge
    public void setExposedFunctions(Map<String, ? extends kg.a> map) {
        m.f(map, "<set-?>");
        this.exposedFunctions = map;
    }
}
