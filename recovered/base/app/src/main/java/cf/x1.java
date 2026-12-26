package cf;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f5231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5232b;

    public x1(String str, ArrayList arrayList) {
        this.f5231a = arrayList;
        this.f5232b = str;
    }

    public final List a() {
        return this.f5231a;
    }

    public final String b() {
        return this.f5232b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return this.f5231a.equals(x1Var.f5231a) && this.f5232b.equals(x1Var.f5232b);
    }

    public final int hashCode() {
        return this.f5232b.hashCode() + (this.f5231a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Contents(entries=");
        sb2.append(this.f5231a);
        sb2.append(", overrides=");
        return l.c.m(sb2, this.f5232b, ')');
    }
}
