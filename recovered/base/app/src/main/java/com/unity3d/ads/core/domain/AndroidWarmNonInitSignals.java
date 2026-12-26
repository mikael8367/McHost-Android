package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.log.Logger;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidWarmNonInitSignals implements WarmNonInitSignals {
    private final y ioDispatcher;
    private final Logger logger;
    private final PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final AtomicBoolean started;
    private final c0 warmUpScope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1", f = "AndroidWarmNonInitSignals.kt", l = {36}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends cg.i implements kg.e {
        long J$0;
        int label;

        public AnonymousClass1(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidWarmNonInitSignals.this.new AnonymousClass1(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            long j;
            Object objI;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            r rVar = r.f34459a;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    long jB = tg.d.b();
                    AndroidWarmNonInitSignals androidWarmNonInitSignals = AndroidWarmNonInitSignals.this;
                    try {
                        y yVar = androidWarmNonInitSignals.ioDispatcher;
                        AndroidWarmNonInitSignals$invoke$1$result$1$1 androidWarmNonInitSignals$invoke$1$result$1$1 = new AndroidWarmNonInitSignals$invoke$1$result$1$1(androidWarmNonInitSignals, null);
                        this.J$0 = jB;
                        this.label = 1;
                        if (e0.P(yVar, androidWarmNonInitSignals$invoke$1$result$1$1, this) == aVar) {
                            return aVar;
                        }
                        j = jB;
                        objI = rVar;
                    } catch (Throwable th2) {
                        th = th2;
                        j = jB;
                        objI = n5.i(th);
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = this.J$0;
                    try {
                        n5.y(obj);
                        objI = rVar;
                    } catch (Throwable th3) {
                        th = th3;
                        objI = n5.i(th);
                    }
                }
                Throwable thB = vf.i.b(objI);
                if (thB != null) {
                    AndroidWarmNonInitSignals.this.logger.error("Failed to warm non-init signals: " + thB.getMessage(), thB);
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWarmNonInitSignals.this.sendDiagnosticEvent, !(objI instanceof vf.h) ? "native_warm_non_init_signals_success_time" : "native_warm_non_init_signals_failure_time", new Double(com.google.android.recaptcha.internal.a.b(j)), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                return rVar;
            } catch (CancellationException e10) {
                throw e10;
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidWarmNonInitSignals(c0 warmUpScope, y ioDispatcher, PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource, SendDiagnosticEvent sendDiagnosticEvent, Logger logger) {
        m.f(warmUpScope, "warmUpScope");
        m.f(ioDispatcher, "ioDispatcher");
        m.f(privacyDeviceInfoDataSource, "privacyDeviceInfoDataSource");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(logger, "logger");
        this.warmUpScope = warmUpScope;
        this.ioDispatcher = ioDispatcher;
        this.privacyDeviceInfoDataSource = privacyDeviceInfoDataSource;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.logger = logger;
        this.started = new AtomicBoolean(false);
    }

    @Override // com.unity3d.ads.core.domain.WarmNonInitSignals
    public void invoke() {
        if (this.started.compareAndSet(false, true)) {
            e0.D(this.warmUpScope, null, null, new AnonymousClass1(null), 3);
        }
    }
}
