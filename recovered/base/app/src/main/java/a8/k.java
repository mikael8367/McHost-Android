package a8;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f305c;

    public k(int i4, int i10, boolean z2) {
        this.f303a = i4;
        this.f304b = i10;
        this.f305c = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f303a == kVar.f303a && this.f304b == kVar.f304b && this.f305c == kVar.f305c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f305c ? 1237 : 1231) ^ ((((this.f303a ^ 1000003) * 1000003) ^ this.f304b) * 1000003);
    }

    public final String toString() {
        int i4 = this.f303a;
        int length = String.valueOf(i4).length();
        int i10 = this.f304b;
        int length2 = String.valueOf(i10).length();
        boolean z2 = this.f305c;
        StringBuilder sb2 = new StringBuilder(a4.a.b(length, 59, length2, 26, String.valueOf(z2).length()) + 1);
        a4.a.t(sb2, "OfflineAdConfig{impressionPrerequisite=", i4, ", clickPrerequisite=", i10);
        sb2.append(", notificationFlowEnabled=");
        sb2.append(z2);
        sb2.append("}");
        return sb2.toString();
    }
}
