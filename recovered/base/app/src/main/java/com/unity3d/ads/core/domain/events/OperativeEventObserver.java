package com.unity3d.ads.core.domain.events;

import ag.c;
import androidx.room.m;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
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
public final class OperativeEventObserver {
    private final BackgroundWorker backgroundWorker;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final q0 isRunning;
    private final OperativeEventRepository operativeEventRepository;
    private final GetRequestPolicy operativeRequestPolicy;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final UniversalRequestDataSource universalRequestDataSource;
    private final UniversalRequestEventSender universalRequestEventSender;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2", f = "OperativeEventObserver.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @e(c = "com.unity3d.ads.core.domain.events.OperativeEventObserver$invoke$2$2", f = "OperativeEventObserver.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE}, m = "invokeSuspend")
        public static final class C00042 extends i implements kg.e {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ OperativeEventObserver this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00042(OperativeEventObserver operativeEventObserver, c cVar) {
                super(2, cVar);
                this.this$0 = operativeEventObserver;
            }

            @Override // cg.a
            public final c create(Object obj, c cVar) {
                C00042 c00042 = new C00042(this.this$0, cVar);
                c00042.L$0 = obj;
                return c00042;
            }

            @Override // kg.e
            public final Object invoke(OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest, c cVar) {
                return ((C00042) create(operativeEventRequest, cVar)).invokeSuspend(r.f34459a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x00f3, code lost:
            
                if (r2.invoke(r4, r5, r17) == r1) goto L27;
             */
            @Override // cg.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instruction units count: 249
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.OperativeEventObserver.AnonymousClass2.C00042.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return OperativeEventObserver.this.new AnonymousClass2(cVar);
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
            q0 q0Var = OperativeEventObserver.this.isRunning;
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
            k.s(new m(6, OperativeEventObserver.this.operativeEventRepository.getOperativeEvents(), new C00042(OperativeEventObserver.this, null)), OperativeEventObserver.this.scope);
            return rVar;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public OperativeEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, y defaultDispatcher, OperativeEventRepository operativeEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker, UniversalRequestEventSender universalRequestEventSender, GetRequestPolicy operativeRequestPolicy, SendDiagnosticEvent sendDiagnosticEvent) {
        kotlin.jvm.internal.m.f(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        kotlin.jvm.internal.m.f(defaultDispatcher, "defaultDispatcher");
        kotlin.jvm.internal.m.f(operativeEventRepository, "operativeEventRepository");
        kotlin.jvm.internal.m.f(universalRequestDataSource, "universalRequestDataSource");
        kotlin.jvm.internal.m.f(backgroundWorker, "backgroundWorker");
        kotlin.jvm.internal.m.f(universalRequestEventSender, "universalRequestEventSender");
        kotlin.jvm.internal.m.f(operativeRequestPolicy, "operativeRequestPolicy");
        kotlin.jvm.internal.m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.operativeEventRepository = operativeEventRepository;
        this.universalRequestDataSource = universalRequestDataSource;
        this.backgroundWorker = backgroundWorker;
        this.universalRequestEventSender = universalRequestEventSender;
        this.operativeRequestPolicy = operativeRequestPolicy;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.isRunning = k.c(Boolean.FALSE);
        this.scope = e0.b(defaultDispatcher.plus(new OperativeEventObserver$special$$inlined$CoroutineExceptionHandler$1(z.f33624a)));
    }

    public final Object invoke(c cVar) throws Throwable {
        Object objP = e0.P(this.scope.getCoroutineContext(), new AnonymousClass2(null), cVar);
        return objP == a.f2840a ? objP : r.f34459a;
    }
}
