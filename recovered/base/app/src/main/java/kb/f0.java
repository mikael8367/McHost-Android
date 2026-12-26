package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f25634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f25636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f25637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f25639i;

    public f0(int i4, String str, int i10, int i11, long j, long j10, long j11, String str2, List list) {
        this.f25631a = i4;
        this.f25632b = str;
        this.f25633c = i10;
        this.f25634d = i11;
        this.f25635e = j;
        this.f25636f = j10;
        this.f25637g = j11;
        this.f25638h = str2;
        this.f25639i = list;
    }

    public final boolean equals(Object obj) {
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof u1) {
            f0 f0Var = (f0) ((u1) obj);
            List list2 = f0Var.f25639i;
            String str2 = f0Var.f25638h;
            if (this.f25631a == f0Var.f25631a && this.f25632b.equals(f0Var.f25632b) && this.f25633c == f0Var.f25633c && this.f25634d == f0Var.f25634d && this.f25635e == f0Var.f25635e && this.f25636f == f0Var.f25636f && this.f25637g == f0Var.f25637g && ((str = this.f25638h) != null ? str.equals(str2) : str2 == null) && ((list = this.f25639i) != null ? list.equals(list2) : list2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f25631a ^ 1000003) * 1000003) ^ this.f25632b.hashCode()) * 1000003) ^ this.f25633c) * 1000003) ^ this.f25634d) * 1000003;
        long j = this.f25635e;
        int i4 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j10 = this.f25636f;
        int i10 = (i4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f25637g;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str = this.f25638h;
        int iHashCode2 = (i11 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f25639i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f25631a + ", processName=" + this.f25632b + ", reasonCode=" + this.f25633c + ", importance=" + this.f25634d + ", pss=" + this.f25635e + ", rss=" + this.f25636f + ", timestamp=" + this.f25637g + ", traceFile=" + this.f25638h + ", buildIdMappingForArch=" + this.f25639i + "}";
    }
}
