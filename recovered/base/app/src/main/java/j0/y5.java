package j0;

import cf.hj;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.b f24771a = new dh.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f24772b = l0.p.M(null, l0.o0.f26392e);

    public static Object b(y5 y5Var, String str, af.u1 u1Var) {
        y5Var.getClass();
        return y5Var.a(new w5(str, 1), u1Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(w5 w5Var, cg.c cVar) {
        x5 x5Var;
        Mutex mutex;
        y5 y5Var;
        w5 w5Var2;
        Throwable th2;
        y5 y5Var2;
        Mutex mutex2;
        if (cVar instanceof x5) {
            x5Var = (x5) cVar;
            int i4 = x5Var.f24734f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                x5Var.f24734f = i4 - Integer.MIN_VALUE;
            } else {
                x5Var = new x5(this, cVar);
            }
        } else {
            x5Var = new x5(this, cVar);
        }
        Object obj = x5Var.f24732d;
        bg.a aVar = bg.a.f2840a;
        int i10 = x5Var.f24734f;
        try {
            try {
                if (i10 == 0) {
                    cf.n5.y(obj);
                    x5Var.f24729a = this;
                    x5Var.f24730b = w5Var;
                    mutex = this.f24771a;
                    x5Var.f24731c = mutex;
                    x5Var.f24734f = 1;
                    if (mutex.I(x5Var) != aVar) {
                        y5Var = this;
                        w5Var2 = w5Var;
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = x5Var.f24731c;
                    y5Var2 = x5Var.f24729a;
                    try {
                        cf.n5.y(obj);
                        y5Var2.f24772b.setValue(null);
                        mutex2.Q(null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        y5Var2.f24772b.setValue(null);
                        throw th2;
                    }
                }
                Mutex mutex3 = x5Var.f24731c;
                w5 w5Var3 = x5Var.f24730b;
                y5Var = x5Var.f24729a;
                cf.n5.y(obj);
                mutex = mutex3;
                w5Var2 = w5Var3;
                x5Var.f24729a = y5Var;
                x5Var.f24730b = w5Var2;
                x5Var.f24731c = mutex;
                x5Var.f24734f = 2;
                ug.m mVar = new ug.m(1, hj.l(x5Var));
                mVar.s();
                y5Var.f24772b.setValue(new v5(w5Var2, mVar));
                Object objR = mVar.r();
                if (objR != aVar) {
                    Mutex mutex4 = mutex;
                    obj = objR;
                    mutex2 = mutex4;
                    y5Var2 = y5Var;
                    y5Var2.f24772b.setValue(null);
                    mutex2.Q(null);
                    return obj;
                }
                return aVar;
            } catch (Throwable th4) {
                th2 = th4;
                y5Var2 = y5Var;
                y5Var2.f24772b.setValue(null);
                throw th2;
            }
        } catch (Throwable th5) {
            w5Var.Q(null);
            throw th5;
        }
    }
}
