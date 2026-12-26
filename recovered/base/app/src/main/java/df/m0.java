package df;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f20037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f20038b;

    public m0(String str, ArrayList arrayList) {
        this.f20037a = arrayList;
        this.f20038b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f20037a.equals(m0Var.f20037a) && this.f20038b.equals(m0Var.f20038b);
    }

    public final int hashCode() {
        return this.f20038b.hashCode() + (this.f20037a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Direct(classPath=");
        sb2.append(this.f20037a);
        sb2.append(", mainClass=");
        return l.c.m(sb2, this.f20038b, ')');
    }
}
