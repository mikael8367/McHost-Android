package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n00 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o00 f10729b;

    public /* synthetic */ n00(o00 o00Var, int i4) {
        this.f10728a = i4;
        this.f10729b = o00Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f10728a) {
            case 0:
                o00 o00Var = this.f10729b;
                yy yyVar = o00Var.f11073e;
                if (yyVar != null) {
                    if (!o00Var.f11074f) {
                        yyVar.k();
                        o00Var.f11074f = true;
                    }
                    o00Var.f11073e.f();
                }
                break;
            case 1:
                yy yyVar2 = this.f10729b.f11073e;
                if (yyVar2 != null) {
                    yyVar2.g();
                }
                break;
            default:
                yy yyVar3 = this.f10729b.f11073e;
                if (yyVar3 != null) {
                    yyVar3.e();
                }
                break;
        }
    }
}
