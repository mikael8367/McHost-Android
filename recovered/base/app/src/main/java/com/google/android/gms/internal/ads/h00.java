package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h00 implements yj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8470a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f8472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f8474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Parcelable f8475f;

    public h00(long j, long j10, Bundle bundle, String str, String str2) {
        this.f8473d = str;
        this.f8474e = str2;
        this.f8475f = bundle;
        this.f8471b = j;
        this.f8472c = j10;
    }

    public static h00 b(x9.u uVar) {
        String str = uVar.f35758a;
        String str2 = uVar.f35760c;
        return new h00(uVar.f35761d, uVar.f35762e, uVar.f35759b.h(), str, str2);
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public long a(cm1 cm1Var) {
        cm1 cm1Var2;
        cm1 cm1Var3;
        Uri uri = cm1Var.f6921a;
        long j = cm1Var.f6924d;
        this.f8475f = uri;
        long j10 = cm1Var.f6923c;
        long j11 = this.f8471b;
        if (j10 >= j11) {
            cm1Var2 = null;
        } else {
            long jMin = j11 - j10;
            if (j != -1) {
                jMin = Math.min(j, jMin);
            }
            cm1Var2 = new cm1(uri, j10, jMin);
        }
        if (j == -1 || j10 + j > j11) {
            cm1Var3 = new cm1(uri, Math.max(j11, j10), j != -1 ? Math.min(j, (j10 + j) - j11) : -1L);
        } else {
            cm1Var3 = null;
        }
        long jA = cm1Var2 != 0 ? ((jg1) this.f8473d).a(cm1Var2) : 0L;
        long jA2 = cm1Var3 != null ? ((yj1) this.f8474e).a(cm1Var3) : 0L;
        this.f8472c = j10;
        if (jA == -1 || jA2 == -1) {
            return -1L;
        }
        return jA + jA2;
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public int f(byte[] bArr, int i4, int i10) {
        int i11;
        long j = this.f8472c;
        long j10 = this.f8471b;
        if (j < j10) {
            int iF = ((jg1) this.f8473d).f(bArr, i4, (int) Math.min(i10, j10 - j));
            long j11 = this.f8472c + ((long) iF);
            this.f8472c = j11;
            i11 = iF;
            j = j11;
        } else {
            i11 = 0;
        }
        if (j < j10) {
            return i11;
        }
        int iF2 = ((yj1) this.f8474e).f(bArr, i4 + i11, i10 - i11);
        int i12 = i11 + iF2;
        this.f8472c += (long) iF2;
        return i12;
    }

    public x9.u g() {
        x9.t tVar = new x9.t(new Bundle((Bundle) this.f8475f));
        String str = (String) this.f8474e;
        return new x9.u((String) this.f8473d, tVar, str, this.f8471b, this.f8472c);
    }

    public String toString() {
        switch (this.f8470a) {
            case 1:
                String str = (String) this.f8474e;
                String string = ((Bundle) this.f8475f).toString();
                int length = String.valueOf(str).length();
                String str2 = (String) this.f8473d;
                StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
                a4.a.u(sb2, "origin=", str, ",name=", str2);
                return l.c.n(sb2, ",params=", string);
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public Uri zzc() {
        return (Uri) this.f8475f;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public void zzd() {
        ((jg1) this.f8473d).zzd();
        ((yj1) this.f8474e).zzd();
    }

    @Override // com.google.android.gms.internal.ads.yj1, com.google.android.gms.internal.ads.kt1
    public Map zzj() {
        return w71.f14129d;
    }

    public h00(jg1 jg1Var, int i4, yj1 yj1Var) {
        this.f8473d = jg1Var;
        this.f8471b = i4;
        this.f8474e = yj1Var;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public void m(wt1 wt1Var) {
    }
}
