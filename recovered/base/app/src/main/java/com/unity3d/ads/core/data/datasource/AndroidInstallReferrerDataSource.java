package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import cf.hj;
import cf.n5;
import cf.th;
import cg.c;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.Map;
import kotlin.jvm.internal.g;
import ug.c0;
import ug.e0;
import ug.f2;
import ug.l;
import ug.m;
import vf.h;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidInstallReferrerDataSource implements InstallReferrerDataSource {
    public static final Companion Companion = new Companion(null);
    private static final long TIME_OUT_MS = 500;
    private final Context appContext;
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

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource", f = "AndroidInstallReferrerDataSource.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE}, m = "invoke")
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
            return AndroidInstallReferrerDataSource.this.invoke(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2", f = "AndroidInstallReferrerDataSource.kt", l = {111}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        Object L$0;
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidInstallReferrerDataSource.this.new AnonymousClass2(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            n5.y(obj);
            final AndroidInstallReferrerDataSource androidInstallReferrerDataSource = AndroidInstallReferrerDataSource.this;
            this.L$0 = androidInstallReferrerDataSource;
            this.label = 1;
            final m mVar = new m(1, hj.l(this));
            mVar.s();
            try {
                Context context = androidInstallReferrerDataSource.appContext;
                if (context == null) {
                    throw new IllegalArgumentException("Please provide a valid Context.");
                }
                final w6.b bVar = new w6.b(context);
                bVar.c(new w6.c() { // from class: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$2$1$1
                    @Override // w6.c
                    public void onInstallReferrerServiceDisconnected() {
                        androidInstallReferrerDataSource.onError(mVar);
                    }

                    @Override // w6.c
                    public void onInstallReferrerSetupFinished(int i10) {
                        if (i10 != 0) {
                            try {
                                bVar.a();
                            } catch (Throwable unused) {
                            }
                            androidInstallReferrerDataSource.onError(mVar);
                        } else {
                            if (e0.D(androidInstallReferrerDataSource.scope, null, null, new AndroidInstallReferrerDataSource$invoke$2$1$1$onInstallReferrerSetupFinished$job$1(bVar, androidInstallReferrerDataSource, mVar, null), 3).isActive()) {
                                return;
                            }
                            try {
                                bVar.a();
                            } catch (Throwable unused2) {
                            }
                            androidInstallReferrerDataSource.onError(mVar);
                        }
                    }
                });
                Object objR = mVar.r();
                bg.a aVar2 = bg.a.f2840a;
                return objR == aVar ? aVar : objR;
            } catch (Throwable unused) {
                androidInstallReferrerDataSource.onError(mVar);
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidInstallReferrerDataSource(Context appContext, SendDiagnosticEvent sendDiagnosticEvent, c0 scope) {
        kotlin.jvm.internal.m.f(appContext, "appContext");
        kotlin.jvm.internal.m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        kotlin.jvm.internal.m.f(scope, "scope");
        this.appContext = appContext;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = scope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(l lVar) {
        Object objI;
        try {
            lVar.resumeWith(null);
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof h) {
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "install_referral_fetch_failed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.data.datasource.InstallReferrerDataSource
    public Object invoke(ag.c cVar) {
        AnonymousClass1 anonymousClass1;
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
        Object objQ = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                n5.y(objQ);
                tg.g gVar = tg.a.f33001b;
                long jP = th.P(500L, tg.c.MILLISECONDS);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                anonymousClass1.label = 1;
                objQ = e0.Q(e0.M(jP), anonymousClass2, anonymousClass1);
                if (objQ == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objQ);
            }
            return (InitializationRequestOuterClass.InstallReferrer) objQ;
        } catch (f2 unused) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "install_referral_fetch_timed_out", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            return null;
        }
    }
}
