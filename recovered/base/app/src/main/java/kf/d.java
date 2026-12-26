package kf;

import cf.f7;
import gf.l2;
import l0.t0;
import qf.k1;
import qf.p2;
import ug.b2;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f25945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f25946c;

    public /* synthetic */ d(l2 l2Var, t0 t0Var, int i4) {
        this.f25944a = i4;
        this.f25945b = l2Var;
        this.f25946c = t0Var;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f25944a) {
            case 0:
                l2 l2Var = this.f25945b;
                t0 t0Var = this.f25946c;
                l2Var.W("offer_lock_tapped");
                t0Var.setValue(Boolean.TRUE);
                break;
            case 1:
                l2 l2Var2 = this.f25945b;
                t0 t0Var2 = this.f25946c;
                l2Var2.Y0.j(null);
                t0Var2.setValue(Boolean.TRUE);
                break;
            case 2:
                l2 l2Var3 = this.f25945b;
                t0 t0Var3 = this.f25946c;
                boolean zA = kotlin.jvm.internal.m.a((String) t0Var3.getValue(), "switch");
                t0Var3.setValue(null);
                b5.d dVar = new b5.d(1, l2Var3, zA);
                l2Var3.getClass();
                if (!((Boolean) l2Var3.J1.getValue()).booleanValue()) {
                    h1 h1Var = l2Var3.J1;
                    Boolean bool = Boolean.TRUE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                    l2Var3.f22568e.f34346b = true;
                    l2Var3.f22626y1 = null;
                    l2Var3.T0 = null;
                    l2Var3.U0 = null;
                    l2Var3.Q0.j(null);
                    l2Var3.W0.j(null);
                    p2 p2Var = l2Var3.f22576h;
                    p2Var.f30916p = null;
                    p2Var.f30917q = null;
                    p2Var.f30918r = null;
                    p2Var.f30919s = k1.f30764a;
                    qf.z.c(null, null);
                    p2Var.q();
                    b2 b2Var = l2Var3.L1;
                    if (b2Var != null) {
                        b2Var.cancel(null);
                    }
                    String str = (String) l2Var3.N.getValue();
                    if (str != null) {
                        l2Var3.f22589m.n(str);
                    }
                    ug.e0.D(androidx.lifecycle.t0.j(l2Var3), null, null, new e5.a(l2Var3, dVar, (ag.c) null, 13), 3);
                }
                return vf.r.f34459a;
            case 3:
                l2 l2Var4 = this.f25945b;
                String code = (String) this.f25946c.getValue();
                l2Var4.getClass();
                kotlin.jvm.internal.m.f(code, "code");
                h1 h1Var2 = l2Var4.f22607s;
                if (!((Boolean) h1Var2.getValue()).booleanValue()) {
                    h1Var2.k(null, Boolean.TRUE);
                    h1 h1Var3 = l2Var4.f22613u;
                    h1Var3.getClass();
                    h1Var3.k(null, "");
                    ug.e0.D(androidx.lifecycle.t0.j(l2Var4), null, null, new f7(l2Var4, code, null), 3);
                }
                return vf.r.f34459a;
            default:
                l2 l2Var5 = this.f25945b;
                t0 t0Var4 = this.f25946c;
                l2Var5.W("offer_lock_tapped");
                t0Var4.setValue(Boolean.TRUE);
                break;
        }
        return vf.r.f34459a;
    }
}
