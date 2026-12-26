package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pv1 implements zz1, hy1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rv1 f11754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uk0 f11755b;

    public pv1(uk0 uk0Var, rv1 rv1Var) {
        this.f11755b = uk0Var;
        this.f11754a = rv1Var;
    }

    public final Pair a(vz1 vz1Var) {
        vz1 vz1VarA;
        rv1 rv1Var = this.f11754a;
        vz1 vz1Var2 = null;
        if (vz1Var != null) {
            int i4 = 0;
            while (true) {
                ArrayList arrayList = rv1Var.f12544c;
                if (i4 >= arrayList.size()) {
                    vz1VarA = null;
                    break;
                }
                if (((vz1) arrayList.get(i4)).f14021d == vz1Var.f14021d) {
                    Object obj = vz1Var.f14018a;
                    Object obj2 = rv1Var.f12543b;
                    int i10 = yv1.f15411k;
                    vz1VarA = vz1Var.a(Pair.create(obj2, obj));
                    break;
                }
                i4++;
            }
            if (vz1VarA == null) {
                return null;
            }
            vz1Var2 = vz1VarA;
        }
        return Pair.create(Integer.valueOf(rv1Var.f12545d), vz1Var2);
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void b(int i4, vz1 vz1Var, final nz1 nz1Var, final sz1 sz1Var, final int i10) {
        final Pair pairA = a(vz1Var);
        if (pairA != null) {
            ((aq0) this.f11755b.G).g(new Runnable() { // from class: com.google.android.gms.internal.ads.ov1
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Pair pair = pairA;
                    int iIntValue = ((Integer) pair.first).intValue();
                    vz1 vz1Var2 = (vz1) pair.second;
                    ((jw1) this.f11410a.f11755b.F).b(iIntValue, vz1Var2, nz1Var, sz1Var, i10);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void c(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var) {
        Pair pairA = a(vz1Var);
        if (pairA != null) {
            ((aq0) this.f11755b.G).g(new nv1(this, pairA, nz1Var, sz1Var, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void d(int i4, vz1 vz1Var, sz1 sz1Var) {
        Pair pairA = a(vz1Var);
        if (pairA != null) {
            ((aq0) this.f11755b.G).g(new s1(15, this, pairA, sz1Var));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void e(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var) {
        Pair pairA = a(vz1Var);
        if (pairA != null) {
            ((aq0) this.f11755b.G).g(new nv1(this, pairA, nz1Var, sz1Var, 1));
        }
    }

    @Override // com.google.android.gms.internal.ads.zz1
    public final void f(int i4, vz1 vz1Var, nz1 nz1Var, sz1 sz1Var, IOException iOException, boolean z2) {
        Pair pairA = a(vz1Var);
        if (pairA != null) {
            ((aq0) this.f11755b.G).g(new lz0(this, pairA, nz1Var, sz1Var, iOException, z2));
        }
    }
}
