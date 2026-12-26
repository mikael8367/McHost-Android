package sh;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0[] f32290a;

    public t0(z0 z0Var, z0 z0Var2) {
        HashSet hashSet = new HashSet();
        if (z0Var instanceof t0) {
            hashSet.addAll(Arrays.asList(((t0) z0Var).f32290a));
        } else {
            hashSet.add(z0Var);
        }
        if (z0Var2 instanceof t0) {
            hashSet.addAll(Arrays.asList(((t0) z0Var2).f32290a));
        } else {
            hashSet.add(z0Var2);
        }
        List listA = z0.a(hashSet);
        if (!listA.isEmpty()) {
            hashSet.add((x0) Collections.min(listA));
        }
        this.f32290a = (z0[]) hashSet.toArray(new z0[0]);
    }

    @Override // sh.z0
    public final boolean c(ni.k kVar, rh.q qVar) {
        for (z0 z0Var : this.f32290a) {
            if (!z0Var.c(kVar, qVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // sh.z0
    public final z0 d(ni.k kVar, rh.q qVar) {
        ArrayList arrayList = new ArrayList();
        z0[] z0VarArr = this.f32290a;
        int length = z0VarArr.length;
        int i4 = 0;
        int i10 = 0;
        while (true) {
            u0 u0Var = u0.f32297a;
            if (i4 >= length) {
                if (i10 == 0) {
                    return this;
                }
                if (arrayList.isEmpty()) {
                    return u0Var;
                }
                z0 z0VarB = (z0) arrayList.get(0);
                for (int i11 = 1; i11 < arrayList.size(); i11++) {
                    z0VarB = z0.b(z0VarB, (z0) arrayList.get(i11));
                }
                return z0VarB;
            }
            z0 z0Var = z0VarArr[i4];
            z0 z0VarD = z0Var.d(kVar, qVar);
            i10 |= z0VarD == z0Var ? 0 : 1;
            if (z0VarD == null) {
                return null;
            }
            if (z0VarD != u0Var) {
                arrayList.add(z0VarD);
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t0) {
            return Arrays.equals(this.f32290a, ((t0) obj).f32290a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = t0.class.hashCode();
        z0[] z0VarArr = this.f32290a;
        for (z0 z0Var : z0VarArr) {
            iHashCode = cf.v.Q(iHashCode, z0Var);
        }
        return cf.v.y(iHashCode, z0VarArr.length);
    }

    public final String toString() {
        return cf.f0.p(Arrays.asList(this.f32290a).iterator(), "&&");
    }
}
