package v0;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f33984a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33986c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public s5.l f33990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f33991h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f33985b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0.s f33987d = new d0.s(this, 17);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u.c f33988e = new u.c(this, 9);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n0.f f33989f = new n0.f(new v[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f33992i = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public w(kg.c cVar) {
        this.f33984a = (kotlin.jvm.internal.n) cVar;
    }

    public static final boolean a(w wVar) {
        boolean z2;
        Set set;
        Set set2;
        synchronized (wVar.f33989f) {
            z2 = wVar.f33986c;
        }
        if (z2) {
            return false;
        }
        boolean z8 = false;
        while (true) {
            AtomicReference atomicReference = wVar.f33985b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                objSubList = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        l0.p.z("Unexpected notification");
                        throw null;
                    }
                    List list = (List) obj;
                    set2 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                }
                Object obj2 = objSubList;
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z8;
            }
            synchronized (wVar.f33989f) {
                n0.f fVar = wVar.f33989f;
                int i4 = fVar.f28283c;
                if (i4 > 0) {
                    Object[] objArr = fVar.f28281a;
                    int i10 = 0;
                    do {
                        z8 = ((v) objArr[i10]).b(set) || z8;
                        i10++;
                    } while (i10 < i4);
                }
            }
        }
    }

    public final void b() {
        synchronized (this.f33989f) {
            n0.f fVar = this.f33989f;
            int i4 = fVar.f28283c;
            if (i4 > 0) {
                Object[] objArr = fVar.f28281a;
                int i10 = 0;
                do {
                    v vVar = (v) objArr[i10];
                    ((q.p) vVar.f33977e.f30337b).a();
                    vVar.f33978f.a();
                    ((q.p) vVar.f33982k.f30337b).a();
                    vVar.f33983l.clear();
                    i10++;
                } while (i10 < i4);
            }
        }
    }

    public final void c(Object obj, kg.c cVar, kg.a aVar) {
        Object obj2;
        v vVar;
        synchronized (this.f33989f) {
            n0.f fVar = this.f33989f;
            int i4 = fVar.f28283c;
            if (i4 <= 0) {
                obj2 = null;
                break;
            }
            Object[] objArr = fVar.f28281a;
            int i10 = 0;
            while (true) {
                obj2 = objArr[i10];
                if (((v) obj2).f33973a == cVar) {
                    break;
                }
                i10++;
                if (i10 >= i4) {
                    obj2 = null;
                    break;
                }
            }
            vVar = (v) obj2;
            if (vVar == null) {
                kotlin.jvm.internal.m.d(cVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                kotlin.jvm.internal.f0.c(1, cVar);
                vVar = new v(cVar);
                fVar.b(vVar);
            }
        }
        v vVar2 = this.f33991h;
        long j = this.f33992i;
        if (j == -1 || j == Thread.currentThread().getId()) {
            try {
                this.f33991h = vVar;
                this.f33992i = Thread.currentThread().getId();
                vVar.a(obj, this.f33988e, aVar);
                return;
            } finally {
                this.f33991h = vVar2;
                this.f33992i = j;
            }
        }
        throw new IllegalArgumentException(("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + Thread.currentThread().getId() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.").toString());
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Collection] */
    public final void d() {
        d0.s sVar = this.f33987d;
        ze.f fVar = m.f33946a;
        m.f(l.f33944c);
        synchronized (m.f33947b) {
            m.f33952g = wf.m.B0(m.f33952g, sVar);
        }
        this.f33990g = new s5.l(sVar);
    }
}
