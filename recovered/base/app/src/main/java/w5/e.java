package w5;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34725d;

    public e(boolean z2, boolean z8, boolean z10, boolean z11) {
        this.f34722a = z2;
        this.f34723b = z8;
        this.f34724c = z10;
        this.f34725d = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f34722a == eVar.f34722a && this.f34723b == eVar.f34723b && this.f34724c == eVar.f34724c && this.f34725d == eVar.f34725d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f34725d) + f0.f(f0.f(Boolean.hashCode(this.f34722a) * 31, 31, this.f34723b), 31, this.f34724c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f34722a);
        sb2.append(", isValidated=");
        sb2.append(this.f34723b);
        sb2.append(", isMetered=");
        sb2.append(this.f34724c);
        sb2.append(", isNotRoaming=");
        return l.c.o(sb2, this.f34725d, ')');
    }
}
