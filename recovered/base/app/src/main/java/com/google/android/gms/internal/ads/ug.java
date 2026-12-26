package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ug extends bh {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f13584h;

    public ug(hg hgVar, zd zdVar, long j, int i4) {
        super(hgVar, "GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", zdVar, i4, 25);
        this.f13584h = j;
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        long jLongValue = ((Long) this.f6570e.invoke(null, null)).longValue();
        zd zdVar = this.f6569d;
        synchronized (zdVar) {
            zdVar.c();
            ((ne) zdVar.f6964b).v0(jLongValue);
            long j = this.f13584h;
            if (j != 0) {
                zdVar.c();
                ((ne) zdVar.f6964b).T0(jLongValue - j);
                zdVar.c();
                ((ne) zdVar.f6964b).z(j);
            }
        }
    }
}
