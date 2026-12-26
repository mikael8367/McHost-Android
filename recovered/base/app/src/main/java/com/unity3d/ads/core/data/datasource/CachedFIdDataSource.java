package com.unity3d.ads.core.data.datasource;

import ag.c;
import cf.n5;
import cg.e;
import cg.i;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import ug.z;
import vf.r;
import zg.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CachedFIdDataSource implements FIdDataSource {
    private final FIdDataSource dataSource;
    private AtomicBoolean loaded;
    private c0 scope;
    private volatile String value;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.CachedFIdDataSource$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.CachedFIdDataSource$1", f = "CachedFIdDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        int label;

        public AnonymousClass1(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return CachedFIdDataSource.this.new AnonymousClass1(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            CachedFIdDataSource cachedFIdDataSource = CachedFIdDataSource.this;
            cachedFIdDataSource.value = cachedFIdDataSource.dataSource.invoke();
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public CachedFIdDataSource(y dispatcher, FIdDataSource dataSource) {
        m.f(dispatcher, "dispatcher");
        m.f(dataSource, "dataSource");
        this.dataSource = dataSource;
        this.loaded = new AtomicBoolean(false);
        d dVarF = e0.F(e0.b(dispatcher), new CachedFIdDataSource$special$$inlined$CoroutineExceptionHandler$1(z.f33624a));
        this.scope = dVarF;
        e0.D(dVarF, null, null, new AnonymousClass1(null), 3).invokeOnCompletion(new af.i(this, 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r _init_$lambda$1(CachedFIdDataSource cachedFIdDataSource, Throwable th2) {
        e0.j(cachedFIdDataSource.scope, null);
        cachedFIdDataSource.loaded.set(true);
        return r.f34459a;
    }

    @Override // com.unity3d.ads.core.data.datasource.FIdDataSource
    public String invoke() {
        if (this.loaded.get()) {
            return this.value;
        }
        return null;
    }
}
