package kb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2 f25865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f25866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f25867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f25868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j2 f25869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f25870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25871g;

    public v0(i2 i2Var, List list, List list2, Boolean bool, j2 j2Var, List list3, int i4) {
        this.f25865a = i2Var;
        this.f25866b = list;
        this.f25867c = list2;
        this.f25868d = bool;
        this.f25869e = j2Var;
        this.f25870f = list3;
        this.f25871g = i4;
    }

    @Override // kb.k2
    public final u0 a() {
        u0 u0Var = new u0();
        u0Var.f25849a = this.f25865a;
        u0Var.f25850b = this.f25866b;
        u0Var.f25851c = this.f25867c;
        u0Var.f25852d = this.f25868d;
        u0Var.f25853e = this.f25869e;
        u0Var.f25854f = this.f25870f;
        u0Var.f25855g = this.f25871g;
        u0Var.f25856h = (byte) 1;
        return u0Var;
    }

    public final boolean equals(Object obj) {
        List list;
        List list2;
        Boolean bool;
        j2 j2Var;
        List list3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof k2) {
            v0 v0Var = (v0) ((k2) obj);
            List list4 = v0Var.f25870f;
            j2 j2Var2 = v0Var.f25869e;
            Boolean bool2 = v0Var.f25868d;
            List list5 = v0Var.f25867c;
            List list6 = v0Var.f25866b;
            if (this.f25865a.equals(v0Var.f25865a) && ((list = this.f25866b) != null ? list.equals(list6) : list6 == null) && ((list2 = this.f25867c) != null ? list2.equals(list5) : list5 == null) && ((bool = this.f25868d) != null ? bool.equals(bool2) : bool2 == null) && ((j2Var = this.f25869e) != null ? j2Var.equals(j2Var2) : j2Var2 == null) && ((list3 = this.f25870f) != null ? list3.equals(list4) : list4 == null) && this.f25871g == v0Var.f25871g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f25865a.hashCode() ^ 1000003) * 1000003;
        List list = this.f25866b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.f25867c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.f25868d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        j2 j2Var = this.f25869e;
        int iHashCode5 = (iHashCode4 ^ (j2Var == null ? 0 : j2Var.hashCode())) * 1000003;
        List list3 = this.f25870f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003) ^ this.f25871g;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Application{execution=");
        sb2.append(this.f25865a);
        sb2.append(", customAttributes=");
        sb2.append(this.f25866b);
        sb2.append(", internalKeys=");
        sb2.append(this.f25867c);
        sb2.append(", background=");
        sb2.append(this.f25868d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f25869e);
        sb2.append(", appProcessDetails=");
        sb2.append(this.f25870f);
        sb2.append(", uiOrientation=");
        return l.c.f(this.f25871g, "}", sb2);
    }
}
