package com.unity3d.ads.core.data.repository;

import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import com.unity3d.ads.core.utils.CoroutineTimer;
import com.unity3d.services.core.log.DeviceLog;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import hg.n;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.m;
import rg.h;
import rg.l;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import wf.t;
import xg.h1;
import xg.k;
import xg.p0;
import xg.q0;
import xg.r0;
import xg.t0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidDiagnosticEventRepository implements DiagnosticEventRepository {
    private final p0 _diagnosticEvents;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEvents;
    private final q0 batch;
    private final Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEvents;
    private final q0 configured;
    private final c0 coroutineScope;
    private final t0 diagnosticEvents;
    private final q0 enabled;
    private final CoroutineTimer flushTimer;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private int maxBatchSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository$flush$2", f = "AndroidDiagnosticEventRepository.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ List<DiagnosticEventRequestOuterClass.DiagnosticEvent> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list, ag.c cVar) {
            super(2, cVar);
            this.$events = list;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidDiagnosticEventRepository.this.new AnonymousClass2(this.$events, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 p0Var = AndroidDiagnosticEventRepository.this._diagnosticEvents;
                List<DiagnosticEventRequestOuterClass.DiagnosticEvent> list = this.$events;
                this.label = 1;
                if (p0Var.emit(list, this) == aVar) {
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
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidDiagnosticEventRepository(CoroutineTimer flushTimer, GetDiagnosticEventRequest getDiagnosticEventRequest, y dispatcher) {
        m.f(flushTimer, "flushTimer");
        m.f(getDiagnosticEventRequest, "getDiagnosticEventRequest");
        m.f(dispatcher, "dispatcher");
        this.flushTimer = flushTimer;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.coroutineScope = e0.F(e0.F(e0.b(dispatcher), new b0("DiagnosticEventRepository")), new AndroidDiagnosticEventRepository$special$$inlined$CoroutineExceptionHandler$1(z.f33624a));
        this.batch = k.c(t.f35060a);
        this.maxBatchSize = Integer.MAX_VALUE;
        this.allowedEvents = Collections.synchronizedSet(new LinkedHashSet());
        this.blockedEvents = Collections.synchronizedSet(new LinkedHashSet());
        Boolean bool = Boolean.FALSE;
        this.enabled = k.c(bool);
        this.configured = k.c(bool);
        w0 w0VarB = k.b(100, 0, 6);
        this._diagnosticEvents = w0VarB;
        this.diagnosticEvents = new r0(w0VarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r configure$lambda$9(AndroidDiagnosticEventRepository androidDiagnosticEventRepository) {
        androidDiagnosticEventRepository.flush();
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DiagnosticEventRequestOuterClass.DiagnosticEvent flush$lambda$4(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        return diagnosticEvent == null ? androidDiagnosticEventRepository.getDiagnosticEventRequest.invoke(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_CUSTOM, "null_diagnostic_event", null, null, null, null, null, null, null, null, (1024 & 1024) != 0 ? null : null) : diagnosticEvent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flush$lambda$5(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent it) {
        m.f(it, "it");
        return androidDiagnosticEventRepository.allowedEvents.isEmpty() || androidDiagnosticEventRepository.allowedEvents.contains(it.getEventType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean flush$lambda$6(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, DiagnosticEventRequestOuterClass.DiagnosticEvent it) {
        m.f(it, "it");
        return !androidDiagnosticEventRepository.blockedEvents.contains(it.getEventType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String flush$lambda$7(AndroidDiagnosticEventRepository androidDiagnosticEventRepository, List list) {
        return "Unity Ads Sending diagnostic batch enabled: " + ((Boolean) ((h1) androidDiagnosticEventRepository.enabled).getValue()).booleanValue() + " size: " + list.size() + " :: " + list;
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void addDiagnosticEvent(DiagnosticEventRequestOuterClass.DiagnosticEvent diagnosticEvent) {
        h1 h1Var;
        Object value;
        h1 h1Var2;
        Object value2;
        m.f(diagnosticEvent, "diagnosticEvent");
        if (!((Boolean) ((h1) this.configured).getValue()).booleanValue()) {
            q0 q0Var = this.batch;
            do {
                h1Var2 = (h1) q0Var;
                value2 = h1Var2.getValue();
            } while (!h1Var2.i(value2, wf.m.B0((List) value2, diagnosticEvent)));
            return;
        }
        if (((Boolean) ((h1) this.enabled).getValue()).booleanValue()) {
            q0 q0Var2 = this.batch;
            do {
                h1Var = (h1) q0Var2;
                value = h1Var.getValue();
            } while (!h1Var.i(value, wf.m.B0((List) value, diagnosticEvent)));
            if (((List) ((h1) this.batch).getValue()).size() >= this.maxBatchSize) {
                flush();
            }
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void clear() {
        h1 h1Var;
        Object value;
        q0 q0Var = this.batch;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
        } while (!h1Var.i(value, t.f35060a));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void configure(NativeConfigurationOuterClass.DiagnosticEventsConfiguration diagnosticsEventsConfiguration) {
        m.f(diagnosticsEventsConfiguration, "diagnosticsEventsConfiguration");
        q0 q0Var = this.configured;
        Boolean bool = Boolean.TRUE;
        h1 h1Var = (h1) q0Var;
        h1Var.getClass();
        h1Var.k(null, bool);
        q0 q0Var2 = this.enabled;
        Boolean boolValueOf = Boolean.valueOf(diagnosticsEventsConfiguration.getEnabled());
        h1 h1Var2 = (h1) q0Var2;
        h1Var2.getClass();
        h1Var2.k(null, boolValueOf);
        if (!((Boolean) ((h1) this.enabled).getValue()).booleanValue()) {
            clear();
            return;
        }
        this.maxBatchSize = diagnosticsEventsConfiguration.getMaxBatchSize();
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set = this.allowedEvents;
        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> allowedEventsList = diagnosticsEventsConfiguration.getAllowedEventsList();
        m.e(allowedEventsList, "getAllowedEventsList(...)");
        set.addAll(allowedEventsList);
        Set<DiagnosticEventRequestOuterClass.DiagnosticEventType> set2 = this.blockedEvents;
        List<DiagnosticEventRequestOuterClass.DiagnosticEventType> blockedEventsList = diagnosticsEventsConfiguration.getBlockedEventsList();
        m.e(blockedEventsList, "getBlockedEventsList(...)");
        set2.addAll(blockedEventsList);
        this.flushTimer.start(0L, diagnosticsEventsConfiguration.getMaxBatchIntervalMs(), new af.y(this, 16));
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public void flush() {
        h1 h1Var;
        Object value;
        if (((Boolean) ((h1) this.enabled).getValue()).booleanValue()) {
            q0 q0Var = this.batch;
            do {
                h1Var = (h1) q0Var;
                value = h1Var.getValue();
            } while (!h1Var.i(value, t.f35060a));
            n nVarC0 = wf.m.c0((Iterable) value);
            final int i4 = 0;
            rg.r rVarG = l.G(nVarC0, new kg.c(this) { // from class: com.unity3d.ads.core.data.repository.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ AndroidDiagnosticEventRepository f18825b;

                {
                    this.f18825b = this;
                }

                @Override // kg.c
                public final Object invoke(Object obj) {
                    switch (i4) {
                        case 0:
                            return AndroidDiagnosticEventRepository.flush$lambda$4(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj);
                        case 1:
                            return Boolean.valueOf(AndroidDiagnosticEventRepository.flush$lambda$5(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                        default:
                            return Boolean.valueOf(AndroidDiagnosticEventRepository.flush$lambda$6(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                    }
                }
            });
            final int i10 = 1;
            h hVarC = l.C(rVarG, new kg.c(this) { // from class: com.unity3d.ads.core.data.repository.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ AndroidDiagnosticEventRepository f18825b;

                {
                    this.f18825b = this;
                }

                @Override // kg.c
                public final Object invoke(Object obj) {
                    switch (i10) {
                        case 0:
                            return AndroidDiagnosticEventRepository.flush$lambda$4(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj);
                        case 1:
                            return Boolean.valueOf(AndroidDiagnosticEventRepository.flush$lambda$5(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                        default:
                            return Boolean.valueOf(AndroidDiagnosticEventRepository.flush$lambda$6(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                    }
                }
            });
            final int i11 = 2;
            List listK = l.K(l.C(hVarC, new kg.c(this) { // from class: com.unity3d.ads.core.data.repository.b

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ AndroidDiagnosticEventRepository f18825b;

                {
                    this.f18825b = this;
                }

                @Override // kg.c
                public final Object invoke(Object obj) {
                    switch (i11) {
                        case 0:
                            return AndroidDiagnosticEventRepository.flush$lambda$4(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj);
                        case 1:
                            return Boolean.valueOf(AndroidDiagnosticEventRepository.flush$lambda$5(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                        default:
                            return Boolean.valueOf(AndroidDiagnosticEventRepository.flush$lambda$6(this.f18825b, (DiagnosticEventRequestOuterClass.DiagnosticEvent) obj));
                    }
                }
            }));
            if (listK.isEmpty()) {
                return;
            }
            DeviceLog.debug(new c(0, this, listK));
            e0.D(this.coroutineScope, null, null, new AnonymousClass2(listK, null), 3);
        }
    }

    @Override // com.unity3d.ads.core.data.repository.DiagnosticEventRepository
    public t0 getDiagnosticEvents() {
        return this.diagnosticEvents;
    }
}
