package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zg {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f15654m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final x4 f15655n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15656a = f15654m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x4 f15657b = f15655n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v1 f15663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15664i;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15666l;

    static {
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        List list = Collections.EMPTY_LIST;
        r71 r71Var2 = r71.f12346e;
        k3 k3Var = k3.f9657a;
        Uri uri = Uri.EMPTY;
        f15655n = new x4("androidx.media3.common.Timeline", new z(), uri != null ? new i2(uri, r71Var2) : null, new v1(), t6.C);
        String str = zr0.f15760a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
    }

    public final void a(x4 x4Var, boolean z2, boolean z8, v1 v1Var, long j) {
        this.f15656a = f15654m;
        if (x4Var == null) {
            x4Var = f15655n;
        }
        this.f15657b = x4Var;
        this.f15658c = -9223372036854775807L;
        this.f15659d = -9223372036854775807L;
        this.f15660e = -9223372036854775807L;
        this.f15661f = z2;
        this.f15662g = z8;
        this.f15663h = v1Var;
        this.j = j;
        this.f15665k = 0;
        this.f15666l = 0;
        this.f15664i = false;
    }

    public final boolean b() {
        return this.f15663h != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !zg.class.equals(obj.getClass())) {
            return false;
        }
        zg zgVar = (zg) obj;
        return Objects.equals(this.f15656a, zgVar.f15656a) && Objects.equals(this.f15657b, zgVar.f15657b) && Objects.equals(this.f15663h, zgVar.f15663h) && this.f15658c == zgVar.f15658c && this.f15659d == zgVar.f15659d && this.f15660e == zgVar.f15660e && this.f15661f == zgVar.f15661f && this.f15662g == zgVar.f15662g && this.f15664i == zgVar.f15664i && this.j == zgVar.j && this.f15665k == zgVar.f15665k && this.f15666l == zgVar.f15666l;
    }

    public final int hashCode() {
        int iHashCode = ((this.f15656a.hashCode() + 217) * 31) + this.f15657b.hashCode();
        v1 v1Var = this.f15663h;
        int iHashCode2 = ((iHashCode * 961) + (v1Var == null ? 0 : v1Var.hashCode())) * 31;
        long j = this.f15658c;
        int i4 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j10 = this.f15659d;
        int i10 = (i4 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f15660e;
        int i11 = ((((((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f15661f ? 1 : 0)) * 31) + (this.f15662g ? 1 : 0)) * 31) + (this.f15664i ? 1 : 0);
        long j12 = this.j;
        return ((((((i11 * 961) + ((int) (j12 ^ (j12 >>> 32)))) * 31) + this.f15665k) * 31) + this.f15666l) * 31;
    }
}
