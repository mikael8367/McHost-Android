package com.unity3d.ads.core.data.datasource;

import af.w0;
import ag.c;
import cf.n5;
import cg.e;
import cg.i;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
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
public final class AppForegroundDurationObserver implements ForegroundDurationReader {
    private final AtomicLong accumulatedBackgroundMs;
    private final AtomicLong backgroundStartMs;
    private final y defaultDispatcher;
    private final kg.a elapsedRealtimeProvider;
    private final kg.a initTimeProvider;
    private final AtomicBoolean isInBackground;
    private final q0 isRunning;
    private final LifecycleDataSource lifecycleDataSource;
    private final c0 scope;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.AppForegroundDurationObserver$invoke$2", f = "AppForegroundDurationObserver.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            AnonymousClass2 anonymousClass2 = AppForegroundDurationObserver.this.new AnonymousClass2(cVar);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kg.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (c) obj2);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            if (this.Z$0) {
                AppForegroundDurationObserver.this.onForeground();
            } else {
                AppForegroundDurationObserver.this.onBackground();
            }
            return r.f34459a;
        }

        public final Object invoke(boolean z2, c cVar) {
            return ((AnonymousClass2) create(Boolean.valueOf(z2), cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, y defaultDispatcher, kg.a elapsedRealtimeProvider, kg.a initTimeProvider) {
        m.f(lifecycleDataSource, "lifecycleDataSource");
        m.f(defaultDispatcher, "defaultDispatcher");
        m.f(elapsedRealtimeProvider, "elapsedRealtimeProvider");
        m.f(initTimeProvider, "initTimeProvider");
        this.lifecycleDataSource = lifecycleDataSource;
        this.defaultDispatcher = defaultDispatcher;
        this.elapsedRealtimeProvider = elapsedRealtimeProvider;
        this.initTimeProvider = initTimeProvider;
        this.isRunning = k.c(Boolean.FALSE);
        this.accumulatedBackgroundMs = new AtomicLong(0L);
        this.backgroundStartMs = new AtomicLong(0L);
        this.isInBackground = new AtomicBoolean(false);
        this.scope = e0.b(defaultDispatcher.plus(new AppForegroundDurationObserver$special$$inlined$CoroutineExceptionHandler$1(z.f33624a)));
    }

    private final long currentAccumulatedBackgroundMs(long j, long j10) {
        long j11 = this.accumulatedBackgroundMs.get();
        return !this.isInBackground.get() ? j11 : Math.max(0L, j10 - Math.max(this.backgroundStartMs.get(), j)) + j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackground() {
        if (this.isInBackground.compareAndSet(false, true)) {
            this.backgroundStartMs.set(((Number) this.elapsedRealtimeProvider.invoke()).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onForeground() {
        if (this.isInBackground.compareAndSet(true, false)) {
            long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
            if (jLongValue == 0) {
                return;
            }
            long jMax = Math.max(this.backgroundStartMs.get(), jLongValue);
            this.accumulatedBackgroundMs.addAndGet(Math.max(0L, ((Number) this.elapsedRealtimeProvider.invoke()).longValue() - jMax));
        }
    }

    @Override // com.unity3d.ads.core.data.datasource.ForegroundDurationReader
    public long getSessionDurationInForegroundMs() {
        long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
        if (jLongValue == 0) {
            return 0L;
        }
        long jLongValue2 = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
        return Math.max(0L, (jLongValue2 - jLongValue) - currentAccumulatedBackgroundMs(jLongValue, jLongValue2));
    }

    public final void invoke() {
        h1 h1Var;
        Object value;
        Boolean bool;
        q0 q0Var = this.isRunning;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!h1Var.i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        if (!this.lifecycleDataSource.appIsForeground()) {
            this.isInBackground.set(true);
            long jLongValue = ((Number) this.initTimeProvider.invoke()).longValue();
            AtomicLong atomicLong = this.backgroundStartMs;
            if (jLongValue == 0) {
                jLongValue = ((Number) this.elapsedRealtimeProvider.invoke()).longValue();
            }
            atomicLong.set(jLongValue);
        }
        k.s(new androidx.room.m(6, this.lifecycleDataSource.getAppActive(), new AnonymousClass2(null)), this.scope);
    }

    public /* synthetic */ AppForegroundDurationObserver(LifecycleDataSource lifecycleDataSource, y yVar, kg.a aVar, kg.a aVar2, int i4, g gVar) {
        this(lifecycleDataSource, yVar, (i4 & 4) != 0 ? new w0(14) : aVar, (i4 & 8) != 0 ? new w0(15) : aVar2);
    }
}
