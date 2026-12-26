package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.p20;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w7 implements pa.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f17753d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17754e;

    public /* synthetic */ w7(Object obj, ListenableFuture listenableFuture, td tdVar, Executor executor, int i4) {
        this.f17750a = i4;
        this.f17752c = obj;
        this.f17751b = listenableFuture;
        this.f17753d = tdVar;
        this.f17754e = executor;
    }

    public x5 a(x5 x5Var) {
        return ((d6) this.f17752c).e(this, x5Var);
    }

    public x5 b(w7 w7Var, ja... jaVarArr) {
        x5 x5VarG = x5.f17787p;
        for (ja jaVar : jaVarArr) {
            x5VarG = h.g(jaVar);
            qg.o((w7) this.f17753d);
            if ((x5VarG instanceof y5) || (x5VarG instanceof w5)) {
                x5VarG = ((d6) this.f17752c).e(w7Var, x5VarG);
            }
        }
        return x5VarG;
    }

    public x5 c(j1 j1Var) {
        x5 x5VarE = x5.f17787p;
        Iterator itG = j1Var.g();
        while (itG.hasNext()) {
            x5VarE = ((d6) this.f17752c).e(this, j1Var.j(((Integer) itG.next()).intValue()));
            if (x5VarE instanceof p2) {
                break;
            }
        }
        return x5VarE;
    }

    @Override // pa.y
    public ListenableFuture call() {
        int i4 = this.f17750a;
        Object obj = this.f17751b;
        pa.d0 d0Var = pa.d0.f29830a;
        int i10 = 4;
        Object obj2 = this.f17754e;
        Object obj3 = this.f17753d;
        Object obj4 = this.f17752c;
        switch (i4) {
            case 2:
                final p20 p20Var = (p20) obj4;
                final int i11 = 0;
                final pa.s sVarG = pa.m0.g((ListenableFuture) obj, new hf(p20Var, i11), d0Var);
                final pa.s sVarG2 = pa.m0.g(sVarG, (td) obj3, (Executor) obj2);
                pa.z zVar = new pa.z() { // from class: com.google.android.gms.internal.measurement.kf
                    @Override // pa.z
                    public final ListenableFuture apply(Object obj5) {
                        switch (i11) {
                            case 0:
                                p20 p20Var2 = (p20) p20Var;
                                pa.s sVar = (pa.s) sVarG;
                                pa.s sVar2 = (pa.s) sVarG2;
                                if (pa.m0.b(sVar).equals(pa.m0.b(sVar2))) {
                                    return pa.m0.d(obj5);
                                }
                                td tdVar = new td(2, p20Var2, sVar2);
                                int i12 = lg.f17431a;
                                pa.s sVarG3 = pa.m0.g(sVar2, new td(4, wf.a(), tdVar), (pa.w0) p20Var2.f11497d);
                                synchronized (p20Var2.f11501h) {
                                    break;
                                }
                                return sVarG3;
                            default:
                                ff ffVar = (ff) p20Var;
                                return ffVar.f17193c.c((td) sVarG, (Executor) sVarG2);
                        }
                    }
                };
                int i12 = lg.f17431a;
                return pa.m0.g(sVarG2, new td(i10, wf.a(), zVar), d0Var);
            default:
                final ff ffVar = (ff) obj4;
                final td tdVar = (td) obj3;
                final Executor executor = (Executor) obj2;
                final int i13 = 1;
                pa.z zVar2 = new pa.z() { // from class: com.google.android.gms.internal.measurement.kf
                    @Override // pa.z
                    public final ListenableFuture apply(Object obj5) {
                        switch (i13) {
                            case 0:
                                p20 p20Var2 = (p20) ffVar;
                                pa.s sVar = (pa.s) tdVar;
                                pa.s sVar2 = (pa.s) executor;
                                if (pa.m0.b(sVar).equals(pa.m0.b(sVar2))) {
                                    return pa.m0.d(obj5);
                                }
                                td tdVar2 = new td(2, p20Var2, sVar2);
                                int i14 = lg.f17431a;
                                pa.s sVarG3 = pa.m0.g(sVar2, new td(4, wf.a(), tdVar2), (pa.w0) p20Var2.f11497d);
                                synchronized (p20Var2.f11501h) {
                                    break;
                                }
                                return sVarG3;
                            default:
                                ff ffVar2 = (ff) ffVar;
                                return ffVar2.f17193c.c((td) tdVar, (Executor) executor);
                        }
                    }
                };
                int i14 = lg.f17431a;
                return pa.m0.g((pa.r) obj, new td(i10, wf.a(), zVar2), d0Var);
        }
    }

    public w7 d() {
        return new w7(this, (d6) this.f17752c);
    }

    public boolean e(String str) {
        if (((HashMap) this.f17753d).containsKey(str)) {
            return true;
        }
        w7 w7Var = (w7) this.f17751b;
        if (w7Var != null) {
            return w7Var.e(str);
        }
        return false;
    }

    public void f(String str, x5 x5Var) {
        w7 w7Var;
        HashMap map = (HashMap) this.f17753d;
        if (!map.containsKey(str) && (w7Var = (w7) this.f17751b) != null && w7Var.e(str)) {
            w7Var.f(str, x5Var);
        } else {
            if (((HashMap) this.f17754e).containsKey(str)) {
                return;
            }
            if (x5Var == null) {
                map.remove(str);
            } else {
                map.put(str, x5Var);
            }
        }
    }

    public void g(String str, x5 x5Var) {
        HashMap map = (HashMap) this.f17753d;
        if (((HashMap) this.f17754e).containsKey(str)) {
            return;
        }
        if (x5Var == null) {
            map.remove(str);
        } else {
            map.put(str, x5Var);
        }
    }

    public x5 h(String str) {
        HashMap map = (HashMap) this.f17753d;
        if (map.containsKey(str)) {
            return (x5) map.get(str);
        }
        w7 w7Var = (w7) this.f17751b;
        if (w7Var != null) {
            return w7Var.h(str);
        }
        throw new IllegalArgumentException(l.c.y(str, " is not defined"));
    }

    public w7() {
        this.f17750a = 0;
        d6 d6Var = new d6(0);
        this.f17752c = d6Var;
        w7 w7Var = new w7(null, d6Var);
        this.f17753d = w7Var;
        this.f17751b = w7Var.d();
        m6 m6Var = new m6(5);
        this.f17754e = m6Var;
        w7Var.f("require", new yf(m6Var));
        ((HashMap) m6Var.f17458b).put("internal.platform", p7.f17543b);
        w7Var.f("runtime.counter", new k3(Double.valueOf(0.0d)));
    }

    public w7(w7 w7Var, d6 d6Var) {
        this.f17750a = 1;
        this.f17753d = new HashMap();
        this.f17754e = new HashMap();
        this.f17751b = w7Var;
        this.f17752c = d6Var;
    }
}
