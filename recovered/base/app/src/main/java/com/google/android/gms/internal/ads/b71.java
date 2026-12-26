package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b71 extends q61 implements Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f6498c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient v61 f6499b;

    public static b71 i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        int length = objArr.length;
        int i4 = length + 6;
        Object[] objArr2 = new Object[i4];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, length);
        return n(objArr2, i4);
    }

    public static int j(int i4) {
        int iMax = Math.max(i4, 2);
        if (iMax >= 751619276) {
            iz.u("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1);
        do {
            iHighestOneBit += iHighestOneBit;
        } while (((double) iHighestOneBit) * 0.7d < iMax);
        return iHighestOneBit;
    }

    public static b71 k(Set set) {
        if ((set instanceof b71) && !(set instanceof SortedSet)) {
            b71 b71Var = (b71) set;
            if (!b71Var.g()) {
                return b71Var;
            }
        }
        Object[] array = set.toArray();
        return n(array, array.length);
    }

    public static a71 m(int i4) {
        r41.w(i4, "expectedSize");
        a71 a71Var = new a71(i4);
        a71Var.f6164d = new Object[j(i4)];
        return a71Var;
    }

    public static b71 n(Object[] objArr, int i4) {
        if (i4 == 0) {
            return x71.F;
        }
        if (i4 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new c71(obj);
        }
        int iJ = j(i4);
        Object[] objArr2 = new Object[iJ];
        int i10 = iJ - 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < i4; i13++) {
            Object obj2 = objArr[i13];
            r41.v(i13, obj2);
            int iHashCode = obj2.hashCode();
            int iA = tt.a(iHashCode);
            while (true) {
                int i14 = iA & i10;
                Object obj3 = objArr2[i14];
                if (obj3 == null) {
                    objArr[i12] = obj2;
                    objArr2[i14] = obj2;
                    i11 += iHashCode;
                    i12++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i12, i4, (Object) null);
        if (i12 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new c71(obj4);
        }
        if (j(i12) < iJ / 2) {
            return n(objArr, i12);
        }
        int length = objArr.length;
        if (i12 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i12);
        }
        return new x71(i11, i10, i12, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof b71) && (this instanceof x71) && (((b71) obj) instanceof x71) && hashCode() != obj.hashCode()) {
            return false;
        }
        return bp1.N(this, obj);
    }

    @Override // com.google.android.gms.internal.ads.q61
    public v61 f() {
        v61 v61Var = this.f6499b;
        if (v61Var != null) {
            return v61Var;
        }
        v61 v61VarL = l();
        this.f6499b = v61VarL;
        return v61VarL;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return bp1.E(this);
    }

    public v61 l() {
        Object[] array = toArray(q61.f11944a);
        s61 s61Var = v61.f13811b;
        return v61.p(array, array.length);
    }
}
