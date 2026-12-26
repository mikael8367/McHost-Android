package bf;

import android.content.Context;
import android.content.Intent;
import cf.hj;
import cf.n5;
import cf.th;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c0 implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2362f;

    public /* synthetic */ c0(int i4, Object obj, Object obj2, Object obj3, Object obj4, boolean z2) {
        this.f2357a = i4;
        this.f2361e = obj;
        this.f2362f = obj2;
        this.f2358b = z2;
        this.f2359c = obj3;
        this.f2360d = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    @Override // kg.a
    public final Object invoke() {
        String str;
        Object objI;
        switch (this.f2357a) {
            case 0:
                l0 l0Var = (l0) this.f2361e;
                xe.g gVar = (xe.g) this.f2362f;
                boolean z2 = this.f2358b;
                l0.t0 t0Var = (l0.t0) this.f2359c;
                l0.t0 t0Var2 = (l0.t0) this.f2360d;
                xf.g gVar2 = new xf.g();
                if (((Boolean) t0Var.getValue()).booleanValue() && z2) {
                    gVar2.addAll(i.f2480a);
                }
                if (((Boolean) t0Var2.getValue()).booleanValue()) {
                    gVar2.add(g2.f2452d);
                }
                xf.g permissions = hj.c(gVar2);
                kotlin.jvm.internal.m.f(permissions, "permissions");
                l0Var.a(new b5.q(permissions, l0Var, gVar, null, 1));
                break;
            case 1:
                boolean z8 = this.f2358b;
                kg.a aVar = (kg.a) this.f2361e;
                l0.t0 t0Var3 = (l0.t0) this.f2359c;
                l0.t0 t0Var4 = (l0.t0) this.f2360d;
                l0.x0 x0Var = (l0.x0) this.f2362f;
                t0Var3.setValue(null);
                t0Var4.setValue(Boolean.valueOf(z8));
                x0Var.i(1);
                aVar.invoke();
                break;
            case 2:
                boolean z10 = this.f2358b;
                kg.a aVar2 = (kg.a) this.f2361e;
                v0.r rVar = (v0.r) this.f2362f;
                kg.c cVar = (kg.c) this.f2360d;
                l0.t0 t0Var5 = (l0.t0) this.f2359c;
                String string = sg.k.V0((String) t0Var5.getValue()).toString();
                if (string.length() != 0 && z10) {
                    aVar2.invoke();
                    rVar.remove(string);
                    rVar.add(0, string);
                    if (rVar.size() > 20) {
                        rVar.remove(th.B(rVar));
                    }
                    cVar.invoke(string);
                    t0Var5.setValue("");
                }
                return vf.r.f34459a;
            case 3:
                Context context = (Context) this.f2361e;
                String str2 = (String) this.f2362f;
                boolean z11 = this.f2358b;
                Integer num = (Integer) this.f2359c;
                df.b bVar = (df.b) this.f2360d;
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", lf.x.S0(str2, z11, num, bVar != null ? bVar.f19756b : null, bVar != null ? Integer.valueOf(bVar.f19757c) : null));
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.t_b124338d82);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Share server address";
                    }
                } else {
                    str = "Share server address";
                }
                context.startActivity(Intent.createChooser(intent, str));
                break;
            default:
                boolean z12 = this.f2358b;
                jf.i iVar = (jf.i) this.f2361e;
                zg.d dVar = (zg.d) this.f2362f;
                kg.a aVar3 = (kg.a) this.f2359c;
                t.b bVar2 = (t.b) this.f2360d;
                if (z12 && !iVar.f25035b) {
                    ug.e0.D(dVar, null, null, new d0.i1(bVar2, null, 2), 3);
                }
                aVar3.invoke();
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ c0(kg.a aVar, l0.t0 t0Var, l0.t0 t0Var2, l0.x0 x0Var, boolean z2) {
        this.f2357a = 1;
        this.f2358b = z2;
        this.f2361e = aVar;
        this.f2359c = t0Var;
        this.f2360d = t0Var2;
        this.f2362f = x0Var;
    }

    public /* synthetic */ c0(boolean z2, jf.i iVar, zg.d dVar, kg.a aVar, t.b bVar) {
        this.f2357a = 4;
        this.f2358b = z2;
        this.f2361e = iVar;
        this.f2362f = dVar;
        this.f2359c = aVar;
        this.f2360d = bVar;
    }

    public /* synthetic */ c0(boolean z2, kg.a aVar, v0.r rVar, kg.c cVar, l0.t0 t0Var) {
        this.f2357a = 2;
        this.f2358b = z2;
        this.f2361e = aVar;
        this.f2362f = rVar;
        this.f2360d = cVar;
        this.f2359c = t0Var;
    }
}
