package androidx.room;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.ads.zu;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f1713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ug.c0 f1715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f1716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f1718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.w0 f1719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final zu f1720i;
    public final n j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final o f1721k;

    public p(Context context, String name, j jVar) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(name, "name");
        this.f1712a = name;
        this.f1713b = jVar;
        this.f1714c = context.getApplicationContext();
        this.f1715d = jVar.f1639a.getCoroutineScope();
        this.f1716e = new AtomicBoolean(true);
        this.f1719h = xg.k.a(0, 0, wg.a.f35065a);
        this.f1720i = new zu((Object) this, (Object) jVar.f1640b, false);
        this.j = new n(this);
        this.f1721k = new o(this, 0);
    }

    public final void a(Intent serviceIntent) {
        kotlin.jvm.internal.m.f(serviceIntent, "serviceIntent");
        if (this.f1716e.compareAndSet(true, false)) {
            this.f1714c.bindService(serviceIntent, this.f1721k, 1);
            zu observer = this.f1720i;
            kotlin.jvm.internal.m.f(observer, "observer");
            j jVar = this.f1713b;
            LinkedHashMap linkedHashMap = jVar.f1642d;
            m1 m1Var = jVar.f1641c;
            vf.g gVarG = m1Var.g((String[]) observer.f15778a);
            String[] strArr = (String[]) gVarG.f34445a;
            int[] iArr = (int[]) gVarG.f34446b;
            w wVar = new w(observer, iArr, strArr);
            ReentrantLock reentrantLock = jVar.f1643e;
            reentrantLock.lock();
            try {
                w wVar2 = linkedHashMap.containsKey(observer) ? (w) wf.z.m0(observer, linkedHashMap) : (w) linkedHashMap.put(observer, wVar);
                reentrantLock.unlock();
                if (wVar2 == null) {
                    m1Var.f1698h.a(iArr);
                }
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }
}
