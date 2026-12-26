package gd;

import android.util.Log;
import cf.n5;
import dd.k1;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f22266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w3.g f22267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f22268c;

    public m(ag.h backgroundDispatcher, k1 timeProvider, w3.g sessionConfigsDataStore) {
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.f22266a = timeProvider;
        this.f22267b = sessionConfigsDataStore;
        this.f22268c = new AtomicReference();
        e0.D(e0.b(backgroundDispatcher), null, null, new k(this, null, 0), 3);
    }

    public final g a() throws Throwable {
        AtomicReference atomicReference = this.f22268c;
        if (atomicReference.get() == null) {
            Object objI = e0.I(ag.i.f965a, new k(this, null, 1));
            while (!atomicReference.compareAndSet(null, objI) && atomicReference.get() == null) {
            }
        }
        Object obj = atomicReference.get();
        kotlin.jvm.internal.m.e(obj, "get(...)");
        return (g) obj;
    }

    public final boolean b() {
        Long l10 = a().f22252e;
        Integer num = a().f22251d;
        return l10 == null || num == null || this.f22266a.a().f19639c - l10.longValue() >= ((long) num.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(g gVar, cg.c cVar) {
        l lVar;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i4 = lVar.f22265c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lVar.f22265c = i4 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object obj = lVar.f22263a;
        bg.a aVar = bg.a.f2840a;
        int i10 = lVar.f22265c;
        try {
            if (i10 == 0) {
                n5.y(obj);
                w3.g gVar2 = this.f22267b;
                d6.h hVar = new d6.h(gVar, null, 4);
                lVar.f22265c = 1;
                if (gVar2.a(hVar, lVar) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
        } catch (IOException e10) {
            Log.w("FirebaseSessions", "Failed to update config values: " + e10);
        }
        return r.f34459a;
    }
}
