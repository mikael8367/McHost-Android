package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.repository.CacheRepository;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import wf.a0;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonCacheFile implements CacheFile {
    private final CacheRepository cacheRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CommonCacheFile$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.CommonCacheFile", f = "CommonCacheFile.kt", l = {33}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonCacheFile.this.invoke(null, null, null, 0, 0, null, this);
        }
    }

    public CommonCacheFile(CacheRepository cacheRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(cacheRepository, "cacheRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.cacheRepository = cacheRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.unity3d.ads.core.domain.CacheFile
    public Object invoke(String str, AdObject adObject, JSONArray jSONArray, int i4, int i10, kg.f fVar, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        AdObject adObject2;
        long j;
        String message;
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
        Object obj = anonymousClass2.result;
        bg.a aVar = bg.a.f2840a;
        int i12 = anonymousClass2.label;
        if (i12 == 0) {
            n5.y(obj);
            long jB = tg.d.b();
            CacheRepository cacheRepository = this.cacheRepository;
            anonymousClass2.L$0 = adObject;
            anonymousClass2.J$0 = jB;
            anonymousClass2.label = 1;
            Object file = cacheRepository.getFile(str, jSONArray, i4, i10, fVar, anonymousClass2);
            if (file == aVar) {
                return aVar;
            }
            adObject2 = adObject;
            obj = file;
            j = jB;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass2.J$0;
            AdObject adObject3 = (AdObject) anonymousClass2.L$0;
            n5.y(obj);
            adObject2 = adObject3;
        }
        CacheResult cacheResult = (CacheResult) obj;
        if (cacheResult instanceof CacheResult.Success) {
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_CACHE_SUCCESS_TIME;
            Double d10 = new Double(com.google.android.recaptcha.internal.a.b(j));
            CacheResult.Success success = (CacheResult.Success) cacheResult;
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, d10, z.p0(new vf.g("cache_source", success.getSource().toString()), new vf.g("protocol", success.getCachedFile().getProtocol())), a0.k0(new vf.g("size_kb", new Integer((int) (success.getCachedFile().getContentLength() / ((long) 1024))))), adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 224, (Object) null);
            return cacheResult;
        }
        if (!(cacheResult instanceof CacheResult.Failure)) {
            throw new bb.m(false);
        }
        SendDiagnosticEvent sendDiagnosticEvent2 = this.sendDiagnosticEvent;
        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_LOAD_CACHE_FAILURE_TIME;
        Double d11 = new Double(com.google.android.recaptcha.internal.a.b(j));
        CacheResult.Failure failure = (CacheResult.Failure) cacheResult;
        vf.g gVar = new vf.g("cache_source", failure.getSource().toString());
        vf.g gVar2 = new vf.g("reason", failure.getError().toString());
        Throwable reason = failure.getReason();
        if (reason == null || (message = reason.getMessage()) == null) {
            message = "";
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, diagnosticEventType2, d11, z.p0(gVar, gVar2, new vf.g("reason_debug", message)), (Map) null, adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 232, (Object) null);
        return cacheResult;
    }
}
