package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8850b;

    public i(jy1 jy1Var, int i4) {
        this.f8849a = 1 == (jy1Var.f9551e & 1);
        this.f8850b = yy1.H(i4, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        i iVar = (i) obj;
        return n61.f10794a.d(this.f8850b, iVar.f8850b).d(this.f8849a, iVar.f8849a).e();
    }
}
