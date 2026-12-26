package bf;

import android.app.Activity;
import cf.cc;
import cf.dc;
import cf.ge;
import cf.i4;
import cf.n5;
import cf.wd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v2 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2770c;

    public /* synthetic */ v2(int i4, Object obj, Object obj2) {
        this.f2768a = i4;
        this.f2769b = obj;
        this.f2770c = obj2;
    }

    @Override // kg.a
    public final Object invoke() {
        Object value;
        switch (this.f2768a) {
            case 0:
                p3 p3Var = (p3) this.f2769b;
                xe.g config = (xe.g) this.f2770c;
                kotlin.jvm.internal.m.f(config, "config");
                p3Var.b(new k0(p3Var, config, true, null, 1));
                break;
            case 1:
                ((l0.t0) this.f2770c).setValue((c1) this.f2769b);
                break;
            case 2:
                ((kg.c) this.f2769b).invoke((String) this.f2770c);
                break;
            case 3:
                ((l0.t0) this.f2770c).setValue(((i4) this.f2769b).f3963a);
                break;
            case 4:
                ((kg.e) this.f2769b).invoke((dc) this.f2770c, Boolean.FALSE);
                break;
            case 5:
                ((gf.l) this.f2769b).h((cc) this.f2770c);
                break;
            case 6:
                ((l0.t0) this.f2770c).setValue((String) this.f2769b);
                break;
            case 7:
                ((gf.u) this.f2769b).d((ge) this.f2770c);
                break;
            case 8:
                gf.u uVar = (gf.u) this.f2769b;
                cf.k0 mod = (cf.k0) this.f2770c;
                xg.h1 h1Var = uVar.f22773c;
                kotlin.jvm.internal.m.f(mod, "mod");
                ug.b2 b2Var = uVar.f22778h;
                if (b2Var != null) {
                    b2Var.cancel(null);
                }
                do {
                    value = h1Var.getValue();
                } while (!h1Var.i(value, gf.m.a((gf.m) value, null, null, 0, 0, 0, false, null, null, true, false, null, null, 0L, null, null, false, false, false, null, null, null, null, null, null, 65011071)));
                uVar.f22778h = ug.e0.D(androidx.lifecycle.t0.j(uVar), null, null, new af.k2(uVar, ((gf.m) h1Var.getValue()).f22630a, mod, (ag.c) null, 26), 3);
                break;
            case 9:
                gf.u uVar2 = (gf.u) this.f2769b;
                we.b bVar = (we.b) this.f2770c;
                String str = bVar.f34972b;
                uVar2.d(new ge(str, str, bVar.f34974d, "", "", null, 0L, "unknown", wd.f5201d, null));
                break;
            case 10:
                try {
                    ((t1.r0) this.f2769b).a(((cf.i0) this.f2770c).f3952g);
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                break;
            case 11:
                ((l0.t0) this.f2770c).setValue((cf.i0) this.f2769b);
                break;
            case 12:
                Activity activity = (Activity) this.f2769b;
                if (activity != null) {
                    gf.l2 l2Var = (gf.l2) this.f2770c;
                    l2Var.getClass();
                    gf.l2.o0(l2Var, activity, null, new gf.x0(l2Var, 0), 2);
                }
                break;
            case 13:
                String strS = cf.g1.s((String) ((l0.h2) this.f2769b).getValue());
                if (strS != null) {
                    ((t1.h) ((t1.y0) this.f2770c)).a(new a2.g(6, strS, null));
                }
                break;
            default:
                ((l0.t0) this.f2770c).setValue(((ze.l) this.f2769b).f37347a);
                break;
        }
        return vf.r.f34459a;
    }
}
