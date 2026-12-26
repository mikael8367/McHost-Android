package af;

import android.content.Context;
import cf.n5;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerService;
import j0.y5;
import java.io.File;
import java.util.List;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k0 implements kg.a {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f638a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f643f;

    public /* synthetic */ k0(n2 n2Var, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, xe.g gVar, zg.d dVar) {
        this.f642e = dVar;
        this.f639b = t0Var;
        this.f643f = n2Var;
        this.C = gVar;
        this.f640c = t0Var2;
        this.f641d = t0Var3;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    @Override // kg.a
    public final Object invoke() {
        String str;
        Object objI;
        switch (this.f638a) {
            case 0:
                p3 p3Var = (p3) this.f642e;
                ug.c0 c0Var = (ug.c0) this.f643f;
                l0.t0 t0Var = this.f639b;
                l0.t0 t0Var2 = (l0.t0) this.f640c;
                jf.i iVar = (jf.i) this.C;
                l0.t0 t0Var3 = (l0.t0) this.f641d;
                c.s(c0Var, t0Var, t0Var2, iVar, p3Var != null ? p3Var.f762g : 0.0d, p3Var != null ? p3Var.f763h : 0.0d);
                t0Var3.setValue(null);
                break;
            case 1:
                zg.d dVar = (zg.d) this.f642e;
                l0.t0 t0Var4 = this.f639b;
                n2 n2Var = (n2) this.f643f;
                xe.g gVar = (xe.g) this.C;
                l0.t0 t0Var5 = (l0.t0) this.f640c;
                l0.t0 t0Var6 = (l0.t0) this.f641d;
                t0Var4.setValue(Boolean.FALSE);
                ug.e0.D(dVar, null, null, new k2(n2Var, gVar, t0Var5, t0Var6, (ag.c) null), 3);
                break;
            case 2:
                zg.d dVar2 = (zg.d) this.f642e;
                l0.t0 t0Var7 = this.f639b;
                gf.i iVar2 = (gf.i) this.f643f;
                File file = (File) this.f641d;
                y5 y5Var = (y5) this.C;
                l0.t0 t0Var8 = (l0.t0) this.f640c;
                t0Var7.setValue(Boolean.TRUE);
                ug.e0.D(dVar2, null, null, new u1(iVar2, file, y5Var, t0Var8, t0Var7, (ag.c) null), 3);
                break;
            case 3:
                l0.t0 t0Var9 = this.f639b;
                l0.t0 t0Var10 = (l0.t0) this.f640c;
                l0.t0 t0Var11 = (l0.t0) this.f641d;
                l0.t0 t0Var12 = (l0.t0) this.f642e;
                l0.t0 t0Var13 = (l0.t0) this.f643f;
                l0.t0 t0Var14 = (l0.t0) this.C;
                lf.u2.B(t0Var9, false);
                Boolean bool = Boolean.FALSE;
                t0Var10.setValue(bool);
                t0Var11.setValue(bool);
                Boolean bool2 = Boolean.TRUE;
                t0Var12.setValue(bool2);
                t0Var13.setValue(bool2);
                t0Var14.setValue(null);
                break;
            case 4:
                Context c10 = (Context) this.f642e;
                xe.g gVar2 = (xe.g) this.f643f;
                l0.t0 t0Var15 = this.f639b;
                l0.t0 t0Var16 = (l0.t0) this.f640c;
                l0.t0 t0Var17 = (l0.t0) this.f641d;
                l0.t0 t0Var18 = (l0.t0) this.C;
                qf.n3 n3Var = qf.n3.f30844a;
                String id2 = gVar2.f35954a;
                String name = gVar2.f35955b;
                String startAt = (String) t0Var15.getValue();
                String stopAt = (String) t0Var16.getValue();
                String webhook = (String) t0Var17.getValue();
                kotlin.jvm.internal.m.f(startAt, "startAt");
                kotlin.jvm.internal.m.f(stopAt, "stopAt");
                kotlin.jvm.internal.m.f(webhook, "webhook");
                kotlin.jvm.internal.m.f(c10, "c");
                kotlin.jvm.internal.m.f(id2, "id");
                kotlin.jvm.internal.m.f(name, "name");
                c10.getSharedPreferences("premium_server_tools", 0).edit().putString(id2.concat(".start"), sg.k.V0(startAt).toString()).putString(id2.concat(".stop"), sg.k.V0(stopAt).toString()).putString(id2.concat(".hook"), sg.k.V0(webhook).toString()).putString(id2.concat(".name"), name).apply();
                qf.n3.c(c10, id2);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.pst_saved);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Saved.";
                    }
                } else {
                    str = "Saved.";
                }
                t0Var18.setValue(str);
                break;
            default:
                ze.t0 t0Var19 = (ze.t0) this.f642e;
                Context context2 = (Context) this.f643f;
                ze.k0 k0Var = (ze.k0) this.f640c;
                kg.a aVar = (kg.a) this.f641d;
                kg.a aVar2 = (kg.a) this.C;
                l0.t0 t0Var20 = this.f639b;
                int iOrdinal = t0Var19.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        x6.E(context2);
                    } else if (iOrdinal == 2) {
                        ze.m0.f37386a.c(context2, k0Var.f37341b);
                        List list = ServerService.f18777k0;
                        cf.f0.g(context2);
                        aVar.invoke();
                    } else if (iOrdinal == 3) {
                        aVar2.invoke();
                    } else {
                        if (iOrdinal != 4) {
                            throw new bb.m(false);
                        }
                        t0Var20.setValue(Boolean.TRUE);
                    }
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ k0(p3 p3Var, ug.c0 c0Var, l0.t0 t0Var, l0.t0 t0Var2, jf.i iVar, l0.t0 t0Var3) {
        this.f642e = p3Var;
        this.f643f = c0Var;
        this.f639b = t0Var;
        this.f640c = t0Var2;
        this.C = iVar;
        this.f641d = t0Var3;
    }

    public /* synthetic */ k0(Context context, xe.g gVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4) {
        this.f642e = context;
        this.f643f = gVar;
        this.f639b = t0Var;
        this.f640c = t0Var2;
        this.f641d = t0Var3;
        this.C = t0Var4;
    }

    public /* synthetic */ k0(gf.i iVar, y5 y5Var, File file, l0.t0 t0Var, l0.t0 t0Var2, zg.d dVar) {
        this.f642e = dVar;
        this.f639b = t0Var;
        this.f643f = iVar;
        this.f641d = file;
        this.C = y5Var;
        this.f640c = t0Var2;
    }

    public /* synthetic */ k0(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6) {
        this.f639b = t0Var;
        this.f640c = t0Var2;
        this.f641d = t0Var3;
        this.f642e = t0Var4;
        this.f643f = t0Var5;
        this.C = t0Var6;
    }

    public /* synthetic */ k0(ze.t0 t0Var, Context context, ze.k0 k0Var, kg.a aVar, kg.a aVar2, l0.t0 t0Var2) {
        this.f642e = t0Var;
        this.f643f = context;
        this.f640c = k0Var;
        this.f641d = aVar;
        this.C = aVar2;
        this.f639b = t0Var2;
    }
}
