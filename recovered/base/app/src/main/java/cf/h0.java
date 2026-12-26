package cf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f3834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f3839i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Long f3840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f3841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f3842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f3843n;

    public h0(long j, long j10, String str, String str2, int i4, long j11, String str3, String str4, List list, ArrayList arrayList, Long l10, boolean z2, boolean z8, String str5) {
        this.f3831a = j;
        this.f3832b = j10;
        this.f3833c = str;
        this.f3834d = str2;
        this.f3835e = i4;
        this.f3836f = j11;
        this.f3837g = str3;
        this.f3838h = str4;
        this.f3839i = list;
        this.j = arrayList;
        this.f3840k = l10;
        this.f3841l = z2;
        this.f3842m = z8;
        this.f3843n = str5;
    }

    public final String a() {
        return this.f3833c;
    }

    public final String b() {
        return this.f3838h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f3831a == h0Var.f3831a && this.f3832b == h0Var.f3832b && this.f3833c.equals(h0Var.f3833c) && this.f3834d.equals(h0Var.f3834d) && this.f3835e == h0Var.f3835e && this.f3836f == h0Var.f3836f && kotlin.jvm.internal.m.a(this.f3837g, h0Var.f3837g) && kotlin.jvm.internal.m.a(this.f3838h, h0Var.f3838h) && this.f3839i.equals(h0Var.f3839i) && this.j.equals(h0Var.j) && kotlin.jvm.internal.m.a(this.f3840k, h0Var.f3840k) && this.f3841l == h0Var.f3841l && this.f3842m == h0Var.f3842m && this.f3843n.equals(h0Var.f3843n);
    }

    public final int hashCode() {
        int iG = s.f0.g(com.google.android.recaptcha.internal.a.u(this.f3835e, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(s.f0.g(Long.hashCode(this.f3831a) * 31, this.f3832b, 31), 31, this.f3833c), 31, this.f3834d), 31), this.f3836f, 31);
        String str = this.f3837g;
        int iHashCode = (iG + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3838h;
        int iHashCode2 = (this.j.hashCode() + ((this.f3839i.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        Long l10 = this.f3840k;
        return this.f3843n.hashCode() + s.f0.f(s.f0.f((iHashCode2 + (l10 != null ? l10.hashCode() : 0)) * 31, 31, this.f3841l), 31, this.f3842m);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CfFile(id=");
        sb2.append(this.f3831a);
        sb2.append(", modId=");
        sb2.append(this.f3832b);
        sb2.append(", displayName=");
        sb2.append(this.f3833c);
        sb2.append(", fileName=");
        sb2.append(this.f3834d);
        sb2.append(", releaseType=");
        sb2.append(this.f3835e);
        sb2.append(", length=");
        sb2.append(this.f3836f);
        sb2.append(", sha1=");
        sb2.append(this.f3837g);
        sb2.append(", downloadUrl=");
        sb2.append(this.f3838h);
        sb2.append(", gameVersions=");
        sb2.append(this.f3839i);
        sb2.append(", dependencies=");
        sb2.append(this.j);
        sb2.append(", serverPackFileId=");
        sb2.append(this.f3840k);
        sb2.append(", isServerPack=");
        sb2.append(this.f3841l);
        sb2.append(", available=");
        sb2.append(this.f3842m);
        sb2.append(", date=");
        return l.c.m(sb2, this.f3843n, ')');
    }
}
