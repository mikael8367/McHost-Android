package lf;

import cf.u8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c1 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gf.l f26758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f26759c;

    public /* synthetic */ c1(gf.l lVar, l0.t0 t0Var, int i4) {
        this.f26757a = i4;
        this.f26758b = lVar;
        this.f26759c = t0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f26757a) {
            case 0:
                cf.d0 it = (cf.d0) obj;
                kotlin.jvm.internal.m.f(it, "it");
                l0.t0 t0Var = this.f26759c;
                gf.l.i(this.f26758b, cf.c0.a(((gf.j) t0Var.getValue()).f22489a, null, 0, it, null, null, false, 117), ((gf.j) t0Var.getValue()).f22490b);
                break;
            case 1:
                cf.c0 c0VarA = cf.c0.a(((gf.j) this.f26759c.getValue()).f22489a, null, 0, null, null, null, false, 125);
                gf.l.i(this.f26758b, c0VarA, (u8) obj);
                break;
            case 2:
                String str = (String) obj;
                l0.t0 t0Var2 = this.f26759c;
                gf.l.i(this.f26758b, cf.c0.a(((gf.j) t0Var2.getValue()).f22489a, null, 0, null, str, null, false, 109), ((gf.j) t0Var2.getValue()).f22490b);
                break;
            case 3:
                String str2 = (String) obj;
                l0.t0 t0Var3 = this.f26759c;
                gf.l.i(this.f26758b, cf.c0.a(((gf.j) t0Var3.getValue()).f22489a, null, 0, null, null, str2, false, 93), ((gf.j) t0Var3.getValue()).f22490b);
                break;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                l0.t0 t0Var4 = this.f26759c;
                gf.l.i(this.f26758b, cf.c0.a(((gf.j) t0Var4.getValue()).f22489a, null, iIntValue * ((gf.j) t0Var4.getValue()).f22489a.f3340c, null, null, null, false, 125), ((gf.j) t0Var4.getValue()).f22490b);
                break;
            default:
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                l0.t0 t0Var5 = this.f26759c;
                gf.l.i(this.f26758b, cf.c0.a(((gf.j) t0Var5.getValue()).f22489a, it2, 0, null, null, null, false, 124), ((gf.j) t0Var5.getValue()).f22490b);
                break;
        }
        return vf.r.f34459a;
    }
}
