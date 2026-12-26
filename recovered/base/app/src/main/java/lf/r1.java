package lf;

import android.content.Context;
import android.net.Uri;
import cf.zk;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r1 implements kg.c {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27469a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27474f;

    public /* synthetic */ r1(e.h hVar, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5) {
        this.C = hVar;
        this.f27470b = t0Var;
        this.f27471c = t0Var2;
        this.f27472d = t0Var3;
        this.f27473e = t0Var4;
        this.f27474f = t0Var5;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws Exception {
        switch (this.f27469a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.f27472d;
                l0.t0 t0Var2 = (l0.t0) this.f27473e;
                l0.t0 t0Var3 = (l0.t0) this.f27474f;
                l0.t0 t0Var4 = (l0.t0) this.C;
                zk it = (zk) obj;
                kotlin.jvm.internal.m.f(it, "it");
                this.f27470b.setValue(it.name());
                if (it.a()) {
                    this.f27471c.setValue(Boolean.TRUE);
                    Boolean bool = Boolean.FALSE;
                    t0Var.setValue(bool);
                    u2.B(t0Var2, false);
                    t0Var3.setValue(bool);
                    t0Var4.setValue(bool);
                }
                return vf.r.f34459a;
            case 1:
                e.h hVar = (e.h) this.C;
                l0.t0 t0Var5 = (l0.t0) this.f27472d;
                l0.t0 t0Var6 = (l0.t0) this.f27473e;
                l0.t0 t0Var7 = (l0.t0) this.f27474f;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                u2.B(this.f27470b, false);
                Boolean bool2 = Boolean.FALSE;
                this.f27471c.setValue(bool2);
                t0Var5.setValue(bool2);
                vf.r rVar = vf.r.f34459a;
                if (zBooleanValue) {
                    t0Var6.setValue(Boolean.TRUE);
                    t0Var7.setValue(bool2);
                } else {
                    hVar.a(rVar);
                }
                return rVar;
            case 2:
                gf.z zVar = (gf.z) this.f27472d;
                String str = (String) this.f27473e;
                String str2 = (String) this.f27474f;
                kg.a aVar = (kg.a) this.C;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Boolean bool3 = Boolean.TRUE;
                l0.t0 t0Var8 = this.f27470b;
                t0Var8.setValue(bool3);
                l0.t0 t0Var9 = this.f27471c;
                t0Var9.setValue(null);
                zVar.t(str, str2, zBooleanValue2, new af.j3(aVar, t0Var8, 11), new hf.d(t0Var8, t0Var9, 6), false);
                return vf.r.f34459a;
            default:
                zg.d dVar = (zg.d) this.f27473e;
                v0.u uVar = (v0.u) this.f27474f;
                Context context = (Context) this.C;
                l0.t0 t0Var10 = (l0.t0) this.f27472d;
                Uri uri = (Uri) obj;
                l0.t0 t0Var11 = this.f27470b;
                File file = (File) t0Var11.getValue();
                t0Var11.setValue(null);
                if (uri != null && file != null) {
                    String name = file.getName();
                    l0.t0 t0Var12 = this.f27471c;
                    t0Var12.setValue(name);
                    ug.e0.D(dVar, null, null, new af.f1(uVar, file, context, uri, t0Var10, t0Var12, (ag.c) null), 3);
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ r1(gf.z zVar, String str, String str2, l0.t0 t0Var, l0.t0 t0Var2, kg.a aVar) {
        this.f27472d = zVar;
        this.f27473e = str;
        this.f27474f = str2;
        this.f27470b = t0Var;
        this.f27471c = t0Var2;
        this.C = aVar;
    }

    public /* synthetic */ r1(l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6) {
        this.f27470b = t0Var;
        this.f27471c = t0Var2;
        this.f27472d = t0Var3;
        this.f27473e = t0Var4;
        this.f27474f = t0Var5;
        this.C = t0Var6;
    }

    public /* synthetic */ r1(zg.d dVar, l0.t0 t0Var, l0.t0 t0Var2, v0.u uVar, Context context, l0.t0 t0Var3) {
        this.f27473e = dVar;
        this.f27470b = t0Var;
        this.f27471c = t0Var2;
        this.f27474f = uVar;
        this.C = context;
        this.f27472d = t0Var3;
    }
}
