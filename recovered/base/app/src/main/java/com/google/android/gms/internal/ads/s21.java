package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s21 implements y41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t21 f12599b;

    public /* synthetic */ s21(t21 t21Var, int i4) {
        this.f12598a = i4;
        this.f12599b = t21Var;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final Object apply(Object obj) {
        byte[] bArr = (byte[]) obj;
        switch (this.f12598a) {
            case 0:
                t21 t21Var = this.f12599b;
                t21Var.getClass();
                t21Var.g(new ab.g(1), bArr, false);
                break;
            default:
                t21 t21Var2 = this.f12599b;
                t21Var2.getClass();
                t21Var2.g(new ab.g(1), bArr, true);
                break;
        }
        return null;
    }
}
