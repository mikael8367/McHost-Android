package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s61 extends o51 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v61 f12697d;

    public s61(v61 v61Var, int i4) {
        super(v61Var.size(), i4);
        this.f12697d = v61Var;
    }

    @Override // com.google.android.gms.internal.ads.o51
    public final Object a(int i4) {
        return this.f12697d.get(i4);
    }
}
