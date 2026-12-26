package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f25745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f25746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b2 f25747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s2 f25748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final r2 f25749i;
    public final c2 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f25750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f25751l;

    public n0(String str, String str2, String str3, long j, Long l10, boolean z2, b2 b2Var, s2 s2Var, r2 r2Var, c2 c2Var, List list, int i4) {
        this.f25741a = str;
        this.f25742b = str2;
        this.f25743c = str3;
        this.f25744d = j;
        this.f25745e = l10;
        this.f25746f = z2;
        this.f25747g = b2Var;
        this.f25748h = s2Var;
        this.f25749i = r2Var;
        this.j = c2Var;
        this.f25750k = list;
        this.f25751l = i4;
    }

    @Override // kb.t2
    public final m0 a() {
        m0 m0Var = new m0();
        m0Var.f25719a = this.f25741a;
        m0Var.f25720b = this.f25742b;
        m0Var.f25721c = this.f25743c;
        m0Var.f25722d = this.f25744d;
        m0Var.f25723e = this.f25745e;
        m0Var.f25724f = this.f25746f;
        m0Var.f25725g = this.f25747g;
        m0Var.f25726h = this.f25748h;
        m0Var.f25727i = this.f25749i;
        m0Var.j = this.j;
        m0Var.f25728k = this.f25750k;
        m0Var.f25729l = this.f25751l;
        m0Var.f25730m = (byte) 7;
        return m0Var;
    }

    public final boolean equals(Object obj) {
        String str;
        Long l10;
        s2 s2Var;
        r2 r2Var;
        c2 c2Var;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t2) {
            n0 n0Var = (n0) ((t2) obj);
            List list2 = n0Var.f25750k;
            c2 c2Var2 = n0Var.j;
            r2 r2Var2 = n0Var.f25749i;
            s2 s2Var2 = n0Var.f25748h;
            Long l11 = n0Var.f25745e;
            String str2 = n0Var.f25743c;
            if (this.f25741a.equals(n0Var.f25741a) && this.f25742b.equals(n0Var.f25742b) && ((str = this.f25743c) != null ? str.equals(str2) : str2 == null) && this.f25744d == n0Var.f25744d && ((l10 = this.f25745e) != null ? l10.equals(l11) : l11 == null) && this.f25746f == n0Var.f25746f && this.f25747g.equals(n0Var.f25747g) && ((s2Var = this.f25748h) != null ? s2Var.equals(s2Var2) : s2Var2 == null) && ((r2Var = this.f25749i) != null ? r2Var.equals(r2Var2) : r2Var2 == null) && ((c2Var = this.j) != null ? c2Var.equals(c2Var2) : c2Var2 == null) && ((list = this.f25750k) != null ? list.equals(list2) : list2 == null) && this.f25751l == n0Var.f25751l) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.f25741a.hashCode() ^ 1000003) * 1000003) ^ this.f25742b.hashCode()) * 1000003;
        String str = this.f25743c;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.f25744d;
        int i4 = (((iHashCode ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l10 = this.f25745e;
        int iHashCode3 = (((((i4 ^ (l10 == null ? 0 : l10.hashCode())) * 1000003) ^ (this.f25746f ? 1231 : 1237)) * 1000003) ^ this.f25747g.hashCode()) * 1000003;
        s2 s2Var = this.f25748h;
        int iHashCode4 = (iHashCode3 ^ (s2Var == null ? 0 : s2Var.hashCode())) * 1000003;
        r2 r2Var = this.f25749i;
        int iHashCode5 = (iHashCode4 ^ (r2Var == null ? 0 : r2Var.hashCode())) * 1000003;
        c2 c2Var = this.j;
        int iHashCode6 = (iHashCode5 ^ (c2Var == null ? 0 : c2Var.hashCode())) * 1000003;
        List list = this.f25750k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003) ^ this.f25751l;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f25741a);
        sb2.append(", identifier=");
        sb2.append(this.f25742b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f25743c);
        sb2.append(", startedAt=");
        sb2.append(this.f25744d);
        sb2.append(", endedAt=");
        sb2.append(this.f25745e);
        sb2.append(", crashed=");
        sb2.append(this.f25746f);
        sb2.append(", app=");
        sb2.append(this.f25747g);
        sb2.append(", user=");
        sb2.append(this.f25748h);
        sb2.append(", os=");
        sb2.append(this.f25749i);
        sb2.append(", device=");
        sb2.append(this.j);
        sb2.append(", events=");
        sb2.append(this.f25750k);
        sb2.append(", generatorType=");
        return l.c.f(this.f25751l, "}", sb2);
    }
}
