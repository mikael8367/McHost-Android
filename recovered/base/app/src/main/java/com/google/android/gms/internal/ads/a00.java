package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a00 extends yz {
    @Override // com.google.android.gms.internal.ads.yz
    public final boolean h(String str) {
        String strD = a8.f.d(str, "MD5");
        u00 u00Var = (u00) this.f15471c.get();
        if (u00Var != null && strD != null) {
            u00Var.g0(strD, this);
        }
        int i4 = z7.z.f37050b;
        a8.m.f("VideoStreamNoopCache is doing nothing.");
        q(str, strD, "noop", "Noop cache is a noop.");
        return false;
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void p() {
    }
}
