package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fr f9486b;

    public /* synthetic */ jr(fr frVar, int i4) {
        this.f9485a = i4;
        this.f9486b = frVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9485a) {
            case 0:
                fr frVar = this.f9486b;
                u00 u00Var = frVar.f8076a;
                if (u00Var != null) {
                    u00Var.destroy();
                    frVar.f8076a = null;
                }
                break;
            case 1:
                fr frVar2 = this.f9486b;
                u00 u00Var2 = frVar2.f8076a;
                if (u00Var2 != null) {
                    u00Var2.destroy();
                    frVar2.f8076a = null;
                }
                break;
            default:
                z7.z.k("maybeDestroy > Destroying engine.");
                qp qpVar = sp.j;
                fr frVar3 = this.f9486b;
                frVar3.f("/result", qpVar);
                u00 u00Var3 = frVar3.f8076a;
                if (u00Var3 != null) {
                    u00Var3.destroy();
                    frVar3.f8076a = null;
                }
                break;
        }
    }
}
