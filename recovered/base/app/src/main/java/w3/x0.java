package w3;

import cf.b7;
import cf.n5;
import com.google.android.gms.internal.ads.fy0;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.b f34705a = new dh.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n6.d f34706b = new n6.d(13);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d6.f f34707c = new d6.f(new fy0(2, null, 5));

    public x0(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // w3.i0
    public final Object a(kg.e eVar, cg.c cVar) throws Throwable {
        w0 w0Var;
        dh.b bVar;
        Throwable th2;
        boolean z2;
        if (cVar instanceof w0) {
            w0Var = (w0) cVar;
            int i4 = w0Var.f34693e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w0Var.f34693e = i4 - Integer.MIN_VALUE;
            } else {
                w0Var = new w0(this, cVar);
            }
        } else {
            w0Var = new w0(this, cVar);
        }
        Object obj = w0Var.f34691c;
        Object obj2 = bg.a.f2840a;
        int i10 = w0Var.f34693e;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = w0Var.f34690b;
            bVar = w0Var.f34689a;
            try {
                n5.y(obj);
                if (z2) {
                    bVar.Q(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z2) {
                    bVar.Q(null);
                }
                throw th2;
            }
        }
        n5.y(obj);
        dh.b bVar2 = this.f34705a;
        boolean zTryLock = bVar2.tryLock();
        try {
            Object objValueOf = Boolean.valueOf(zTryLock);
            w0Var.f34689a = bVar2;
            w0Var.f34690b = zTryLock;
            w0Var.f34693e = 1;
            Object objInvoke = eVar.invoke(objValueOf, w0Var);
            if (objInvoke == obj2) {
                return obj2;
            }
            bVar = bVar2;
            obj = objInvoke;
            z2 = zTryLock;
            if (z2) {
                bVar.Q(null);
            }
            return obj;
        } catch (Throwable th4) {
            bVar = bVar2;
            th2 = th4;
            z2 = zTryLock;
            if (z2) {
                bVar.Q(null);
            }
            throw th2;
        }
    }

    @Override // w3.i0
    public final Object b(b7 b7Var) {
        return new Integer(((AtomicInteger) this.f34706b.f28400a).incrementAndGet());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // w3.i0
    public final Object c(kg.c cVar, cg.c cVar2) throws Throwable {
        v0 v0Var;
        dh.b bVar;
        Throwable th2;
        Mutex mutex;
        if (cVar2 instanceof v0) {
            v0Var = (v0) cVar2;
            int i4 = v0Var.f34684e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                v0Var.f34684e = i4 - Integer.MIN_VALUE;
            } else {
                v0Var = new v0(this, cVar2);
            }
        } else {
            v0Var = new v0(this, cVar2);
        }
        Object obj = v0Var.f34682c;
        bg.a aVar = bg.a.f2840a;
        int i10 = v0Var.f34684e;
        try {
            if (i10 == 0) {
                n5.y(obj);
                v0Var.f34680a = cVar;
                bVar = this.f34705a;
                v0Var.f34681b = bVar;
                v0Var.f34684e = 1;
                if (bVar.I(v0Var) != aVar) {
                }
                return aVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) v0Var.f34680a;
                try {
                    n5.y(obj);
                    mutex.Q(null);
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex.Q(null);
                    throw th2;
                }
            }
            dh.b bVar2 = v0Var.f34681b;
            kg.c cVar3 = (kg.c) v0Var.f34680a;
            n5.y(obj);
            bVar = bVar2;
            cVar = cVar3;
            v0Var.f34680a = bVar;
            v0Var.f34681b = null;
            v0Var.f34684e = 2;
            Object objInvoke = cVar.invoke(v0Var);
            if (objInvoke != aVar) {
                dh.b bVar3 = bVar;
                obj = objInvoke;
                mutex = bVar3;
                mutex.Q(null);
                return obj;
            }
            return aVar;
        } catch (Throwable th4) {
            dh.b bVar4 = bVar;
            th2 = th4;
            mutex = bVar4;
            mutex.Q(null);
            throw th2;
        }
    }

    @Override // w3.i0
    public final Object d(cg.c cVar) {
        return new Integer(((AtomicInteger) this.f34706b.f28400a).get());
    }

    @Override // w3.i0
    public final xg.g e() {
        return this.f34707c;
    }
}
