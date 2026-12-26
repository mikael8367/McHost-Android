package sh;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0[] f32298a;

    public v0(z0 z0Var, z0 z0Var2) {
        HashSet hashSet = new HashSet();
        if (z0Var instanceof v0) {
            hashSet.addAll(Arrays.asList(((v0) z0Var).f32298a));
        } else {
            hashSet.add(z0Var);
        }
        if (z0Var2 instanceof v0) {
            hashSet.addAll(Arrays.asList(((v0) z0Var2).f32298a));
        } else {
            hashSet.add(z0Var2);
        }
        List listA = z0.a(hashSet);
        if (!listA.isEmpty()) {
            hashSet.add((x0) Collections.max(listA));
        }
        this.f32298a = (z0[]) hashSet.toArray(new z0[0]);
    }

    @Override // sh.z0
    public final boolean c(ni.k kVar, rh.q qVar) {
        for (z0 z0Var : this.f32298a) {
            if (z0Var.c(kVar, qVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // sh.z0
    public final z0 d(ni.k kVar, rh.q qVar) {
        ArrayList arrayList = new ArrayList();
        z0[] z0VarArr = this.f32298a;
        int length = z0VarArr.length;
        int i4 = 0;
        boolean z2 = false;
        while (true) {
            u0 u0Var = u0.f32297a;
            if (i4 >= length) {
                if (!z2) {
                    return this;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                z0 z0Var = (z0) arrayList.get(0);
                for (int i10 = 1; i10 < arrayList.size(); i10++) {
                    z0 z0Var2 = (z0) arrayList.get(i10);
                    if (z0Var == null) {
                        z0Var = z0Var2;
                    } else if (z0Var2 != null) {
                        if (z0Var == u0Var || z0Var2 == u0Var) {
                            z0Var = u0Var;
                        } else {
                            v0 v0Var = new v0(z0Var, z0Var2);
                            z0[] z0VarArr2 = v0Var.f32298a;
                            z0Var = z0VarArr2.length == 1 ? z0VarArr2[0] : v0Var;
                        }
                    }
                }
                return z0Var;
            }
            z0 z0Var3 = z0VarArr[i4];
            z0 z0VarD = z0Var3.d(kVar, qVar);
            z2 |= z0VarD != z0Var3;
            if (z0VarD == u0Var) {
                return u0Var;
            }
            if (z0VarD != null) {
                arrayList.add(z0VarD);
            }
            i4++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            return Arrays.equals(this.f32298a, ((v0) obj).f32298a);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = v0.class.hashCode();
        z0[] z0VarArr = this.f32298a;
        for (z0 z0Var : z0VarArr) {
            iHashCode = cf.v.Q(iHashCode, z0Var);
        }
        return cf.v.y(iHashCode, z0VarArr.length);
    }

    public final String toString() {
        return cf.f0.p(Arrays.asList(this.f32298a).iterator(), "||");
    }
}
