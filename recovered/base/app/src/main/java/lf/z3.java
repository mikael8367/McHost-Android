package lf;

import android.content.Context;
import com.fatfrog.mchost.R;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z3 implements kg.a {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27816a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zg.d f27817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27821f;

    public /* synthetic */ z3(l0.t0 t0Var, gf.z zVar, String str, File file, zg.d dVar, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5) {
        this.f27818c = t0Var;
        this.F = zVar;
        this.D = str;
        this.E = file;
        this.f27817b = dVar;
        this.f27819d = t0Var2;
        this.f27820e = t0Var3;
        this.f27821f = t0Var4;
        this.C = t0Var5;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008a  */
    @Override // kg.a
    public final Object invoke() {
        String str;
        Object objI;
        switch (this.f27816a) {
            case 0:
                zg.d dVar = this.f27817b;
                l0.t0 t0Var = this.f27818c;
                l0.t0 t0Var2 = this.f27819d;
                l0.t0 t0Var3 = this.f27820e;
                l0.t0 t0Var4 = this.f27821f;
                Context context = (Context) this.D;
                cf.q3 q3Var = (cf.q3) this.E;
                gf.z zVar = (gf.z) this.F;
                xe.g gVar = (xe.g) this.C;
                String str2 = (String) t0Var.getValue();
                if (str2 != null) {
                    t0Var2.setValue(null);
                    t0Var3.setValue(Boolean.TRUE);
                    t0Var4.setValue(null);
                    ug.e0.D(dVar, null, null, new cf.k5(context, str2, q3Var, zVar, gVar, t0Var3, t0Var4, null), 3);
                }
                break;
            case 1:
                zg.d dVar2 = this.f27817b;
                l0.t0 t0Var5 = this.f27818c;
                l0.t0 t0Var6 = this.f27819d;
                l0.t0 t0Var7 = this.f27820e;
                l0.t0 t0Var8 = this.f27821f;
                gf.h3 h3Var = (gf.h3) this.D;
                xe.g gVar2 = (xe.g) this.C;
                kg.a aVar = (kg.a) this.E;
                l0.t0 t0Var9 = (l0.t0) this.F;
                if (!((Boolean) t0Var5.getValue()).booleanValue() || sg.k.s0((String) t0Var6.getValue())) {
                    t0Var8.setValue(Boolean.TRUE);
                    t0Var7.setValue(null);
                    ug.e0.D(dVar2, null, null, new af.t1(h3Var, gVar2, aVar, t0Var5, t0Var9, t0Var7, t0Var8, (ag.c) null, 9), 3);
                } else {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_7d31d1e1c0);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Add the entered player or clear the name before saving.";
                        }
                    } else {
                        str = "Add the entered player or clear the name before saving.";
                    }
                    t0Var7.setValue(str);
                }
                break;
            default:
                l0.t0 t0Var10 = this.f27818c;
                gf.z zVar2 = (gf.z) this.F;
                String str3 = (String) this.D;
                File file = (File) this.E;
                zg.d dVar3 = this.f27817b;
                l0.t0 t0Var11 = this.f27819d;
                l0.t0 t0Var12 = this.f27820e;
                l0.t0 t0Var13 = this.f27821f;
                l0.t0 t0Var14 = (l0.t0) this.C;
                t0Var10.setValue(null);
                x6.f(dVar3, t0Var11, t0Var12, zVar2, str3, t0Var13, t0Var14, new b5.q(zVar2, str3, file, null, 14));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ z3(zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, Context context, cf.q3 q3Var, gf.z zVar, xe.g gVar) {
        this.f27817b = dVar;
        this.f27818c = t0Var;
        this.f27819d = t0Var2;
        this.f27820e = t0Var3;
        this.f27821f = t0Var4;
        this.D = context;
        this.E = q3Var;
        this.F = zVar;
        this.C = gVar;
    }

    public /* synthetic */ z3(zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, gf.h3 h3Var, xe.g gVar, kg.a aVar, l0.t0 t0Var5) {
        this.f27817b = dVar;
        this.f27818c = t0Var;
        this.f27819d = t0Var2;
        this.f27820e = t0Var3;
        this.f27821f = t0Var4;
        this.D = h3Var;
        this.C = gVar;
        this.E = aVar;
        this.F = t0Var5;
    }
}
