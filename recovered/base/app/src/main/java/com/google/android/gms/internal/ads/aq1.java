package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class aq1 implements jq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ho1 f6315a;

    public aq1(ho1 ho1Var) {
        this.f6315a = ho1Var;
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final void a(Object obj) {
        qq1 qq1Var = ((fp1) obj).zzt;
        if (qq1Var.f12153e) {
            qq1Var.f12153e = false;
        }
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final void b(Object obj, Object obj2) {
        s80.e(obj, obj2);
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final void c(Object obj, androidx.datastore.preferences.protobuf.k kVar, yo1 yo1Var) {
        bc1.t(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final void d(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        fp1 fp1Var = (fp1) obj;
        if (fp1Var.zzt == qq1.f12148f) {
            fp1Var.zzt = qq1.a();
        }
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final void e(Object obj, fl0 fl0Var) {
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final int f(fp1 fp1Var) {
        qq1 qq1Var = fp1Var.zzt;
        int i4 = qq1Var.f12152d;
        if (i4 != -1) {
            return i4;
        }
        int iB = 0;
        for (int i10 = 0; i10 < qq1Var.f12149a; i10++) {
            int i11 = qq1Var.f12150b[i10] >>> 3;
            qo1 qo1Var = (qo1) qq1Var.f12151c[i10];
            int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
            int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
            int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i11) * 9;
            int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
            int iF = qo1Var.f();
            int i12 = (352 - iNumberOfLeadingZeros) >>> 6;
            iB = l.c.b((352 - iNumberOfLeadingZeros4) >>> 6, (a4.a.a(iF, 9, 352) >>> 6) + iF, ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + i12 + i12, iB);
        }
        qq1Var.f12152d = iB;
        return iB;
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final boolean g(fp1 fp1Var, fp1 fp1Var2) {
        return fp1Var.zzt.equals(fp1Var2.zzt);
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final int h(fp1 fp1Var) {
        return fp1Var.zzt.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final fp1 zza() {
        ho1 ho1Var = this.f6315a;
        return ho1Var instanceof fp1 ? ((fp1) ho1Var).o() : ((cp1) ((fp1) ho1Var).v(5, null)).d();
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final boolean zzl(Object obj) {
        throw s.f0.k(obj);
    }
}
