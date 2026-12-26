package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ry implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ty f12564b;

    public /* synthetic */ ry(ty tyVar, int i4) {
        this.f12563a = i4;
        this.f12564b = tyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12563a) {
            case 0:
                yy yyVar = this.f12564b.M;
                if (yyVar != null) {
                    yyVar.h();
                }
                break;
            case 1:
                yy yyVar2 = this.f12564b.M;
                if (yyVar2 != null) {
                    xy xyVar = yyVar2.f15437e;
                    xyVar.f14664c = false;
                    z7.a0 a0Var = z7.d0.f36977l;
                    a0Var.removeCallbacks(xyVar);
                    a0Var.postDelayed(xyVar, 250L);
                    a0Var.post(new wy(yyVar2, 0));
                }
                break;
            case 2:
                ty tyVar = this.f12564b;
                yy yyVar3 = tyVar.M;
                if (yyVar3 != null) {
                    yyVar3.g();
                    tyVar.M.i();
                }
                break;
            case 3:
                ty tyVar2 = this.f12564b;
                yy yyVar4 = tyVar2.M;
                if (yyVar4 != null) {
                    if (!tyVar2.N) {
                        yyVar4.k();
                        tyVar2.N = true;
                    }
                    tyVar2.M.f();
                }
                break;
            default:
                yy yyVar5 = this.f12564b.M;
                if (yyVar5 != null) {
                    yyVar5.g();
                }
                break;
        }
    }
}
