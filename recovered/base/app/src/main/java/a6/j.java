package a6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f196b;

    public j(String workSpecId, int i4) {
        kotlin.jvm.internal.m.f(workSpecId, "workSpecId");
        this.f195a = workSpecId;
        this.f196b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.m.a(this.f195a, jVar.f195a) && this.f196b == jVar.f196b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f196b) + (this.f195a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb2.append(this.f195a);
        sb2.append(", generation=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f196b, ')');
    }
}
