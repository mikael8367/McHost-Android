package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yv1 extends oh {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f15411k = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u02 f15413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f15416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f15417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oh[] f15418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object[] f15419i;
    public final HashMap j;

    public yv1(oh[] ohVarArr, Object[] objArr, u02 u02Var) {
        this.f15413c = u02Var;
        this.f15412b = u02Var.f13402b.length;
        this.f15418h = ohVarArr;
        int length = ohVarArr.length;
        this.f15416f = new int[length];
        this.f15417g = new int[length];
        this.f15419i = objArr;
        this.j = new HashMap();
        int i4 = 0;
        int iA = 0;
        int iC = 0;
        int i10 = 0;
        while (i4 < ohVarArr.length) {
            oh ohVar = ohVarArr[i4];
            this.f15418h[i10] = ohVar;
            this.f15417g[i10] = iA;
            this.f15416f[i10] = iC;
            iA += ohVar.a();
            iC += this.f15418h[i10].c();
            this.j.put(objArr[i10], Integer.valueOf(i10));
            i4++;
            i10++;
        }
        this.f15414d = iA;
        this.f15415e = iC;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int a() {
        return this.f15414d;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final zg b(int i4, zg zgVar, long j) {
        int[] iArr = this.f15417g;
        int iR = zr0.r(iArr, i4 + 1, false, false);
        int i10 = iArr[iR];
        int i11 = this.f15416f[iR];
        this.f15418h[iR].b(i4 - i10, zgVar, j);
        Object objCreate = this.f15419i[iR];
        if (!zg.f15654m.equals(zgVar.f15656a)) {
            objCreate = Pair.create(objCreate, zgVar.f15656a);
        }
        zgVar.f15656a = objCreate;
        zgVar.f15665k += i11;
        zgVar.f15666l += i11;
        return zgVar;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int c() {
        return this.f15415e;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final og d(int i4, og ogVar, boolean z2) {
        int[] iArr = this.f15416f;
        int iR = zr0.r(iArr, i4 + 1, false, false);
        int i10 = this.f15417g[iR];
        this.f15418h[iR].d(i4 - iArr[iR], ogVar, z2);
        ogVar.f11311c += i10;
        if (z2) {
            Object obj = this.f15419i[iR];
            Object obj2 = ogVar.f11310b;
            obj2.getClass();
            ogVar.f11310b = Pair.create(obj, obj2);
        }
        return ogVar;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int e(Object obj) {
        int iE;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.j.get(obj2);
            int iIntValue = num == null ? -1 : num.intValue();
            if (iIntValue != -1 && (iE = this.f15418h[iIntValue].e(obj3)) != -1) {
                return this.f15416f[iIntValue] + iE;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final Object f(int i4) {
        int[] iArr = this.f15416f;
        int iR = zr0.r(iArr, i4 + 1, false, false);
        return Pair.create(this.f15419i[iR], this.f15418h[iR].f(i4 - iArr[iR]));
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int h(int i4, int i10, boolean z2) {
        int[] iArr = this.f15417g;
        int iR = zr0.r(iArr, i4 + 1, false, false);
        int i11 = iArr[iR];
        oh[] ohVarArr = this.f15418h;
        int iH = ohVarArr[iR].h(i4 - i11, i10 != 2 ? i10 : 0, z2);
        if (iH != -1) {
            return i11 + iH;
        }
        int iP = p(iR, z2);
        while (iP != -1 && ohVarArr[iP].g()) {
            iP = p(iP, z2);
        }
        if (iP != -1) {
            return ohVarArr[iP].k(z2) + iArr[iP];
        }
        if (i10 == 2) {
            return k(z2);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int i(int i4) {
        int[] iArr = this.f15417g;
        int iR = zr0.r(iArr, i4 + 1, false, false);
        int i10 = iArr[iR];
        oh[] ohVarArr = this.f15418h;
        int i11 = ohVarArr[iR].i(i4 - i10);
        if (i11 != -1) {
            return i10 + i11;
        }
        int iQ = q(iR, false);
        while (iQ != -1 && ohVarArr[iQ].g()) {
            iQ = q(iQ, false);
        }
        if (iQ == -1) {
            return -1;
        }
        return ohVarArr[iQ].j(false) + iArr[iQ];
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int j(boolean z2) {
        int iQ;
        int i4 = this.f15412b;
        if (i4 != 0) {
            if (z2) {
                int[] iArr = this.f15413c.f13402b;
                int length = iArr.length;
                iQ = length > 0 ? iArr[length - 1] : -1;
            } else {
                iQ = i4 - 1;
            }
            do {
                oh[] ohVarArr = this.f15418h;
                if (!ohVarArr[iQ].g()) {
                    return ohVarArr[iQ].j(z2) + this.f15417g[iQ];
                }
                iQ = q(iQ, z2);
            } while (iQ != -1);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final int k(boolean z2) {
        if (this.f15412b != 0) {
            int iP = 0;
            if (z2) {
                int[] iArr = this.f15413c.f13402b;
                iP = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                oh[] ohVarArr = this.f15418h;
                if (!ohVarArr[iP].g()) {
                    return ohVarArr[iP].k(z2) + this.f15417g[iP];
                }
                iP = p(iP, z2);
            } while (iP != -1);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.oh
    public final og o(Object obj, og ogVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.j.get(obj2);
        int iIntValue = num == null ? -1 : num.intValue();
        int i4 = this.f15417g[iIntValue];
        this.f15418h[iIntValue].o(obj3, ogVar);
        ogVar.f11311c += i4;
        ogVar.f11310b = obj;
        return ogVar;
    }

    public final int p(int i4, boolean z2) {
        if (!z2) {
            if (i4 >= this.f15412b - 1) {
                return -1;
            }
            return i4 + 1;
        }
        u02 u02Var = this.f15413c;
        int i10 = u02Var.f13403c[i4] + 1;
        int[] iArr = u02Var.f13402b;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    public final int q(int i4, boolean z2) {
        if (!z2) {
            if (i4 <= 0) {
                return -1;
            }
            return i4 - 1;
        }
        u02 u02Var = this.f15413c;
        int i10 = u02Var.f13403c[i4] - 1;
        if (i10 >= 0) {
            return u02Var.f13402b[i10];
        }
        return -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public yv1(List list, u02 u02Var) {
        oh[] ohVarArr = new oh[list.size()];
        Iterator it = list.iterator();
        int i4 = 0;
        int i10 = 0;
        while (it.hasNext()) {
            ohVarArr[i10] = ((mv1) it.next()).zzb();
            i10++;
        }
        Object[] objArr = new Object[list.size()];
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            objArr[i4] = ((mv1) it2.next()).zza();
            i4++;
        }
        this(ohVarArr, objArr, u02Var);
    }
}
