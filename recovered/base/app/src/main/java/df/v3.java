package df;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f20243b;

    public v3(String serverId, ArrayList arrayList) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        this.f20242a = serverId;
        this.f20243b = arrayList;
    }

    public final List a() {
        return this.f20243b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3)) {
            return false;
        }
        v3 v3Var = (v3) obj;
        return kotlin.jvm.internal.m.a(this.f20242a, v3Var.f20242a) && this.f20243b.equals(v3Var.f20243b);
    }

    public final int hashCode() {
        return this.f20243b.hashCode() + (this.f20242a.hashCode() * 31);
    }

    public final String toString() {
        return "DirectBedrock(serverId=" + this.f20242a + ", mappings=" + this.f20243b + ')';
    }
}
