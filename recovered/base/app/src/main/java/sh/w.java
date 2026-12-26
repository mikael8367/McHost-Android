package sh;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v[] f32299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32300b;

    public w(v[] vVarArr) {
        this.f32299a = vVarArr;
        int iQ = 0;
        for (v vVar : vVarArr) {
            iQ = cf.v.Q(iQ, vVar);
        }
        this.f32300b = cf.v.y(iQ, vVarArr.length);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f32300b == wVar.f32300b && Arrays.equals(this.f32299a, wVar.f32299a);
    }

    public final int hashCode() {
        return this.f32300b;
    }
}
