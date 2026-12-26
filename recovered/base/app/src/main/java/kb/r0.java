package kb;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f25806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f25807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f25809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f25810i;

    public r0(int i4, String str, int i10, long j, long j10, boolean z2, int i11, String str2, String str3) {
        this.f25802a = i4;
        this.f25803b = str;
        this.f25804c = i10;
        this.f25805d = j;
        this.f25806e = j10;
        this.f25807f = z2;
        this.f25808g = i11;
        this.f25809h = str2;
        this.f25810i = str3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c2) {
            r0 r0Var = (r0) ((c2) obj);
            if (this.f25802a == r0Var.f25802a && this.f25803b.equals(r0Var.f25803b) && this.f25804c == r0Var.f25804c && this.f25805d == r0Var.f25805d && this.f25806e == r0Var.f25806e && this.f25807f == r0Var.f25807f && this.f25808g == r0Var.f25808g && this.f25809h.equals(r0Var.f25809h) && this.f25810i.equals(r0Var.f25810i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.f25802a ^ 1000003) * 1000003) ^ this.f25803b.hashCode()) * 1000003) ^ this.f25804c) * 1000003;
        long j = this.f25805d;
        int i4 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j10 = this.f25806e;
        return ((((((((i4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ (this.f25807f ? 1231 : 1237)) * 1000003) ^ this.f25808g) * 1000003) ^ this.f25809h.hashCode()) * 1000003) ^ this.f25810i.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f25802a);
        sb2.append(", model=");
        sb2.append(this.f25803b);
        sb2.append(", cores=");
        sb2.append(this.f25804c);
        sb2.append(", ram=");
        sb2.append(this.f25805d);
        sb2.append(", diskSpace=");
        sb2.append(this.f25806e);
        sb2.append(", simulator=");
        sb2.append(this.f25807f);
        sb2.append(", state=");
        sb2.append(this.f25808g);
        sb2.append(", manufacturer=");
        sb2.append(this.f25809h);
        sb2.append(", modelClass=");
        return l.c.n(sb2, this.f25810i, "}");
    }
}
