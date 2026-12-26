package com.unity3d.ads.core.data.manager;

import ag.c;
import cf.n5;
import cf.th;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.preferences.AndroidPreferences;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import s.f0;
import ug.c0;
import ug.e0;
import ug.i1;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidOptimisticInitializationManager implements OptimisticInitializationManager {
    public static final Companion Companion = new Companion(null);
    private static final String DIAGNOSTIC_EVENT = "native_initialize_success_optimistically";
    private static final String KEY_LAST_SUCCESS = "last_init_success";
    private static final String PREFERENCES_FILE = "unityads-optimistic-init";
    private final y ioDispatcher;
    private final Logger logger;
    private final c0 optimisticScope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final StaticDeviceInfoDataSource staticDeviceInfoDataSource;
    private final AtomicBoolean terminal;
    private volatile i1 timerJob;
    private final TriggerInitializeListener triggerInitializeListener;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$onInitializationFinished$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$onInitializationFinished$1", f = "AndroidOptimisticInitializationManager.kt", l = {91}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        int label;

        public AnonymousClass1(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return AndroidOptimisticInitializationManager.this.new AnonymousClass1(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                AndroidOptimisticInitializationManager androidOptimisticInitializationManager = AndroidOptimisticInitializationManager.this;
                this.label = 1;
                if (androidOptimisticInitializationManager.storeKey(this) == aVar) {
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
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager", f = "AndroidOptimisticInitializationManager.kt", l = {108}, m = "storeKey")
    public static final class C00461 extends cg.c {
        int label;
        /* synthetic */ Object result;

        public C00461(c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOptimisticInitializationManager.this.storeKey(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$storeKey$2", f = "AndroidOptimisticInitializationManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, c cVar) {
            super(2, cVar);
            this.$key = str;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new AnonymousClass2(this.$key, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            AndroidPreferences.setString(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS, this.$key);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager", f = "AndroidOptimisticInitializationManager.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_DISCOVERY_COMPLETED_TIME_VALUE}, m = "tryOptimisticCompletion")
    public static final class C00471 extends cg.c {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00471(c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOptimisticInitializationManager.this.tryOptimisticCompletion(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$2", f = "AndroidOptimisticInitializationManager.kt", l = {}, m = "invokeSuspend")
    public static final class C00482 extends i implements kg.e {
        int label;

        public C00482(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new C00482(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return AndroidPreferences.getString(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS);
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((C00482) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$3", f = "AndroidOptimisticInitializationManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements kg.e {
        int label;

        public AnonymousClass3(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new AnonymousClass3(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            AndroidPreferences.removeKey(AndroidOptimisticInitializationManager.PREFERENCES_FILE, AndroidOptimisticInitializationManager.KEY_LAST_SUCCESS);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass3) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.manager.AndroidOptimisticInitializationManager$tryOptimisticCompletion$4", f = "AndroidOptimisticInitializationManager.kt", l = {80}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends i implements kg.e {
        final /* synthetic */ int $delayMs;
        int label;
        final /* synthetic */ AndroidOptimisticInitializationManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i4, AndroidOptimisticInitializationManager androidOptimisticInitializationManager, c cVar) {
            super(2, cVar);
            this.$delayMs = i4;
            this.this$0 = androidOptimisticInitializationManager;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new AnonymousClass4(this.$delayMs, this.this$0, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                long j = this.$delayMs;
                this.label = 1;
                if (e0.n(j, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            this.this$0.sendOptimistic();
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass4) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidOptimisticInitializationManager(SessionRepository sessionRepository, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, c0 optimisticScope, StaticDeviceInfoDataSource staticDeviceInfoDataSource, Logger logger, y ioDispatcher) {
        m.f(sessionRepository, "sessionRepository");
        m.f(triggerInitializeListener, "triggerInitializeListener");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(optimisticScope, "optimisticScope");
        m.f(staticDeviceInfoDataSource, "staticDeviceInfoDataSource");
        m.f(logger, "logger");
        m.f(ioDispatcher, "ioDispatcher");
        this.sessionRepository = sessionRepository;
        this.triggerInitializeListener = triggerInitializeListener;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.optimisticScope = optimisticScope;
        this.staticDeviceInfoDataSource = staticDeviceInfoDataSource;
        this.logger = logger;
        this.ioDispatcher = ioDispatcher;
        this.terminal = new AtomicBoolean(false);
    }

    private final String computeKey() {
        String gameId = this.sessionRepository.getGameId();
        if (gameId == null) {
            gameId = "";
        }
        return wf.m.s0(th.F(gameId, "4.21.0", this.staticDeviceInfoDataSource.getBundleVersion()), "|", null, null, null, 62);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendOptimistic() {
        if (this.terminal.compareAndSet(false, true)) {
            try {
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: timer fired, sending success callback", null, 2, null);
                this.triggerInitializeListener.success();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DIAGNOSTIC_EVENT, (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            } catch (Throwable th2) {
                this.logger.trace("Optimistic init: failed to send success callback: " + th2.getMessage(), th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object storeKey(c cVar) {
        C00461 c00461;
        if (cVar instanceof C00461) {
            c00461 = (C00461) cVar;
            int i4 = c00461.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00461.label = i4 - Integer.MIN_VALUE;
            } else {
                c00461 = new C00461(cVar);
            }
        } else {
            c00461 = new C00461(cVar);
        }
        Object obj = c00461.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00461.label;
        try {
            if (i10 == 0) {
                n5.y(obj);
                String strComputeKey = computeKey();
                y yVar = this.ioDispatcher;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(strComputeKey, null);
                c00461.label = 1;
                if (e0.P(yVar, anonymousClass2, c00461) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
        } catch (Exception e10) {
            Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to store key: " + e10.getMessage(), null, 2, null);
        }
        return r.f34459a;
    }

    @Override // com.unity3d.ads.core.data.manager.OptimisticInitializationManager
    public void onInitializationFinished(boolean z2) {
        this.terminal.set(true);
        i1 i1Var = this.timerJob;
        if (i1Var != null) {
            i1Var.cancel(null);
        }
        if (z2) {
            e0.D(this.optimisticScope, null, null, new AnonymousClass1(null), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.manager.OptimisticInitializationManager
    public Object tryOptimisticCompletion(c cVar) throws Throwable {
        C00471 c00471;
        int i4;
        String str;
        int i10;
        if (cVar instanceof C00471) {
            c00471 = (C00471) cVar;
            int i11 = c00471.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c00471.label = i11 - Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(cVar);
            }
        } else {
            c00471 = new C00471(cVar);
        }
        Object obj = c00471.result;
        bg.a aVar = bg.a.f2840a;
        int i12 = c00471.label;
        try {
            if (i12 != 0) {
                if (i12 == 1) {
                    i4 = c00471.I$0;
                    str = (String) c00471.L$0;
                    n5.y(obj);
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c00471.I$0;
                    try {
                        n5.y(obj);
                    } catch (Exception e10) {
                        e = e10;
                        Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to delete key: " + e.getMessage(), null, 2, null);
                    }
                }
                this.timerJob = e0.D(this.optimisticScope, null, null, new AnonymousClass4(i10, this, null), 3);
                Logger.DefaultImpls.trace$default(this.logger, f0.n("Optimistic init: timer armed for ", i10, "ms"), null, 2, null);
                return Boolean.TRUE;
            }
            n5.y(obj);
            i1 i1Var = this.timerJob;
            if (i1Var != null) {
                i1Var.cancel(null);
            }
            this.timerJob = null;
            this.terminal.set(false);
            int optimisticInitDelayMs = this.sessionRepository.getNativeConfiguration().getOptimisticInitDelayMs();
            if (optimisticInitDelayMs <= 0) {
                return Boolean.FALSE;
            }
            String strComputeKey = computeKey();
            y yVar = this.ioDispatcher;
            C00482 c00482 = new C00482(null);
            c00471.L$0 = strComputeKey;
            c00471.I$0 = optimisticInitDelayMs;
            c00471.label = 1;
            Object objP = e0.P(yVar, c00482, c00471);
            if (objP != aVar) {
                i4 = optimisticInitDelayMs;
                obj = objP;
                str = strComputeKey;
            }
            return aVar;
            if (!m.a((String) obj, str)) {
                return Boolean.FALSE;
            }
            try {
                y yVar2 = this.ioDispatcher;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
                c00471.L$0 = null;
                c00471.I$0 = i4;
                c00471.label = 2;
                if (e0.P(yVar2, anonymousClass3, c00471) != aVar) {
                    i10 = i4;
                    this.timerJob = e0.D(this.optimisticScope, null, null, new AnonymousClass4(i10, this, null), 3);
                    Logger.DefaultImpls.trace$default(this.logger, f0.n("Optimistic init: timer armed for ", i10, "ms"), null, 2, null);
                    return Boolean.TRUE;
                }
                return aVar;
            } catch (Exception e11) {
                e = e11;
                i10 = i4;
                Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to delete key: " + e.getMessage(), null, 2, null);
            }
        } catch (Exception e12) {
            Logger.DefaultImpls.trace$default(this.logger, "Optimistic init: failed to read key: " + e12.getMessage(), null, 2, null);
            return Boolean.FALSE;
        }
    }
}
