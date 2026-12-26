package com.unity3d.ads.core.domain.events;

import ag.c;
import androidx.room.m;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.List;
import ug.c0;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DiagnosticEventObserver {
    private final BackgroundWorker backgroundWorker;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetRequestPolicy diagnosticRequestPolicy;
    private final GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final q0 isRunning;
    private final c0 scope;
    private final UniversalRequestDataSource universalRequestDataSource;
    private final UniversalRequestEventSender universalRequestEventSender;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2", f = "DiagnosticEventObserver.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @e(c = "com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke$2$2", f = "DiagnosticEventObserver.kt", l = {45, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE}, m = "invokeSuspend")
        public static final class C00032 extends i implements kg.e {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ DiagnosticEventObserver this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00032(DiagnosticEventObserver diagnosticEventObserver, c cVar) {
                super(2, cVar);
                this.this$0 = diagnosticEventObserver;
            }

            @Override // cg.a
            public final c create(Object obj, c cVar) {
                C00032 c00032 = new C00032(this.this$0, cVar);
                c00032.L$0 = obj;
                return c00032;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x00e2, code lost:
            
                if (r9.invoke(r3, r1, r8) == r0) goto L27;
             */
            @Override // cg.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 232
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.DiagnosticEventObserver.AnonymousClass2.C00032.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kg.e
            public final Object invoke(List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list, c cVar) {
                return ((C00032) create(list, cVar)).invokeSuspend(r.f34459a);
            }
        }

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return DiagnosticEventObserver.this.new AnonymousClass2(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            h1 h1Var;
            Object value;
            Boolean bool;
            a aVar = a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            q0 q0Var = DiagnosticEventObserver.this.isRunning;
            do {
                h1Var = (h1) q0Var;
                value = h1Var.getValue();
                bool = (Boolean) value;
                bool.getClass();
            } while (!h1Var.i(value, Boolean.TRUE));
            boolean zBooleanValue = bool.booleanValue();
            r rVar = r.f34459a;
            if (zBooleanValue) {
                return rVar;
            }
            k.s(new m(6, DiagnosticEventObserver.this.diagnosticEventRepository.getDiagnosticEvents(), new C00032(DiagnosticEventObserver.this, null)), DiagnosticEventObserver.this.scope);
            return rVar;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public DiagnosticEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest, y defaultDispatcher, DiagnosticEventRepository diagnosticEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker, UniversalRequestEventSender universalRequestEventSender, GetRequestPolicy diagnosticRequestPolicy) {
        kotlin.jvm.internal.m.f(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        kotlin.jvm.internal.m.f(getDiagnosticEventBatchRequest, "getDiagnosticEventBatchRequest");
        kotlin.jvm.internal.m.f(defaultDispatcher, "defaultDispatcher");
        kotlin.jvm.internal.m.f(diagnosticEventRepository, "diagnosticEventRepository");
        kotlin.jvm.internal.m.f(universalRequestDataSource, "universalRequestDataSource");
        kotlin.jvm.internal.m.f(backgroundWorker, "backgroundWorker");
        kotlin.jvm.internal.m.f(universalRequestEventSender, "universalRequestEventSender");
        kotlin.jvm.internal.m.f(diagnosticRequestPolicy, "diagnosticRequestPolicy");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.getDiagnosticEventBatchRequest = getDiagnosticEventBatchRequest;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.universalRequestDataSource = universalRequestDataSource;
        this.backgroundWorker = backgroundWorker;
        this.universalRequestEventSender = universalRequestEventSender;
        this.diagnosticRequestPolicy = diagnosticRequestPolicy;
        this.isRunning = k.c(Boolean.FALSE);
        this.scope = e0.b(defaultDispatcher.plus(new DiagnosticEventObserver$special$$inlined$CoroutineExceptionHandler$1(z.f33624a)));
    }

    public final Object invoke(c cVar) throws Throwable {
        Object objP = e0.P(this.scope.getCoroutineContext(), new AnonymousClass2(null), cVar);
        return objP == a.f2840a ? objP : r.f34459a;
    }
}
