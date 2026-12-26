package com.unity3d.services;

import ag.c;
import ag.f;
import ag.h;
import bg.a;
import cf.n5;
import cf.sj;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CoroutineOpportunity;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.log.DeviceLog;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import ug.a0;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import zg.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class SDKErrorHandler implements a0 {
    public static final Companion Companion = new Companion(null);
    public static final String UNITY_PACKAGE = "com.unity3d";
    public static final String UNKNOWN_FILE = "unknown";
    private final z key;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.SDKErrorHandler$handleException$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.SDKErrorHandler$handleException$1", f = "SDKErrorHandler.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ h $context;
        final /* synthetic */ Throwable $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(h hVar, Throwable th2, c cVar) {
            super(2, cVar);
            this.$context = hVar;
            this.$exception = th2;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return SDKErrorHandler.this.new AnonymousClass1(this.$context, this.$exception, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            String str;
            a aVar = a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            String strRetrieveCoroutineName = SDKErrorHandler.this.retrieveCoroutineName(this.$context);
            ByteString byteStringRetrieveOpportunityId = SDKErrorHandler.this.retrieveOpportunityId(this.$context);
            Throwable th2 = this.$exception;
            if (th2 instanceof NullPointerException) {
                str = "native_exception_npe";
            } else if (th2 instanceof OutOfMemoryError) {
                str = "native_exception_oom";
            } else if (th2 instanceof IllegalStateException) {
                str = "native_exception_ise";
            } else if (th2 instanceof SecurityException) {
                str = "native_exception_se";
            } else {
                str = th2 instanceof RuntimeException ? "native_exception_re" : "native_exception";
            }
            String str2 = str;
            String strRetrieveUnityCrashValue = ExceptionExtensionsKt.retrieveUnityCrashValue(th2);
            DeviceLog.error("Unity Ads SDK encountered an exception: " + strRetrieveUnityCrashValue);
            SDKErrorHandler.this.sendDiagnostic(str2, strRetrieveUnityCrashValue, strRetrieveCoroutineName, ExceptionExtensionsKt.getShortenedStackTrace(this.$exception, 15), byteStringRetrieveOpportunityId);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public SDKErrorHandler(y defaultDispatcher, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        d dVarF = e0.F(e0.b(defaultDispatcher), new b0("SDKErrorHandler"));
        z zVar = z.f33624a;
        this.scope = e0.F(dVarF, new SDKErrorHandler$special$$inlined$CoroutineExceptionHandler$1(zVar));
        this.key = zVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String retrieveCoroutineName(h hVar) {
        String str;
        b0 b0Var = (b0) hVar.get(b0.f33515b);
        return (b0Var == null || (str = b0Var.f33516a) == null) ? "unknown" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ByteString retrieveOpportunityId(h hVar) {
        CoroutineOpportunity coroutineOpportunity = (CoroutineOpportunity) hVar.get(CoroutineOpportunity.Key);
        if (coroutineOpportunity != null) {
            return coroutineOpportunity.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendDiagnostic(String str, String str2, String str3, String str4, ByteString byteString) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        xf.e eVar = new xf.e();
        eVar.put("reason", str2);
        eVar.put("reason_debug", str4);
        eVar.put("coroutine_name", str3);
        if (byteString != null) {
            String string = ProtobufExtensionsKt.toUUID(byteString).toString();
            m.e(string, "toString(...)");
            eVar.put("impressionOpportunityId", string);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, (Double) null, eVar.c(), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
    }

    @Override // ag.h
    public <R> R fold(R r7, kg.e eVar) {
        return (R) sj.g(this, r7, eVar);
    }

    @Override // ag.h
    public <E extends f> E get(ag.g gVar) {
        return (E) sj.h(this, gVar);
    }

    @Override // ug.a0
    public void handleException(h context, Throwable exception) {
        m.f(context, "context");
        m.f(exception, "exception");
        e0.D(this.scope, null, null, new AnonymousClass1(context, exception, null), 3);
    }

    @Override // ag.h
    public h minusKey(ag.g gVar) {
        return sj.m(this, gVar);
    }

    @Override // ag.h
    public h plus(h hVar) {
        return sj.q(this, hVar);
    }

    @Override // ag.f
    public z getKey() {
        return this.key;
    }
}
