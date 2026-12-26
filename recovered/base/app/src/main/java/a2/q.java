package a2;

import com.unity3d.services.UnityAdsConstants;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l2.q f113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l2.g f115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l2.r f118i;

    public q(int i4, int i10, long j, l2.q qVar, s sVar, l2.g gVar, int i11, int i12, l2.r rVar) {
        this.f110a = i4;
        this.f111b = i10;
        this.f112c = j;
        this.f113d = qVar;
        this.f114e = sVar;
        this.f115f = gVar;
        this.f116g = i11;
        this.f117h = i12;
        this.f118i = rVar;
        if (m2.n.a(j, m2.n.f28123c) || m2.n.c(j) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + m2.n.c(j) + ')').toString());
    }

    public final q a(q qVar) {
        return qVar == null ? this : r.a(this, qVar.f110a, qVar.f111b, qVar.f112c, qVar.f113d, qVar.f114e, qVar.f115f, qVar.f116g, qVar.f117h, qVar.f118i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f110a == qVar.f110a && this.f111b == qVar.f111b && m2.n.a(this.f112c, qVar.f112c) && kotlin.jvm.internal.m.a(this.f113d, qVar.f113d) && kotlin.jvm.internal.m.a(this.f114e, qVar.f114e) && kotlin.jvm.internal.m.a(this.f115f, qVar.f115f) && this.f116g == qVar.f116g && this.f117h == qVar.f117h && kotlin.jvm.internal.m.a(this.f118i, qVar.f118i);
    }

    public final int hashCode() {
        int iU = com.google.android.recaptcha.internal.a.u(this.f111b, Integer.hashCode(this.f110a) * 31, 31);
        m2.o[] oVarArr = m2.n.f28122b;
        int iG = f0.g(iU, this.f112c, 31);
        l2.q qVar = this.f113d;
        int iHashCode = (iG + (qVar != null ? qVar.hashCode() : 0)) * 31;
        s sVar = this.f114e;
        int iHashCode2 = (iHashCode + (sVar != null ? sVar.hashCode() : 0)) * 31;
        l2.g gVar = this.f115f;
        int iU2 = com.google.android.recaptcha.internal.a.u(this.f117h, com.google.android.recaptcha.internal.a.u(this.f116g, (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31, 31), 31);
        l2.r rVar = this.f118i;
        return iU2 + (rVar != null ? rVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) l2.i.a(this.f110a)) + ", textDirection=" + ((Object) l2.k.a(this.f111b)) + ", lineHeight=" + ((Object) m2.n.d(this.f112c)) + ", textIndent=" + this.f113d + ", platformStyle=" + this.f114e + ", lineHeightStyle=" + this.f115f + ", lineBreak=" + ((Object) l2.e.a(this.f116g)) + ", hyphens=" + ((Object) l2.d.a(this.f117h)) + ", textMotion=" + this.f118i + ')';
    }
}
