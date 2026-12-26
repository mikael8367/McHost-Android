package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends pm {
    public static final k F = new k(new j());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final SparseArray D;
    public final SparseBooleanArray E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f9581w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f9582x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f9583y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f9584z;

    static {
        String str = zr0.f15760a;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(1012, 36);
        Integer.toString(1013, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    public k(j jVar) {
        super(jVar);
        this.f9581w = jVar.f9227w;
        this.f9582x = jVar.f9228x;
        this.f9583y = jVar.f9229y;
        this.f9584z = jVar.f9230z;
        this.A = jVar.A;
        this.B = jVar.B;
        this.C = jVar.C;
        this.D = jVar.D;
        this.E = jVar.E;
    }

    @Override // com.google.android.gms.internal.ads.pm
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (super.equals(kVar) && this.f9581w == kVar.f9581w && this.f9582x == kVar.f9582x && this.f9583y == kVar.f9583y && this.f9584z == kVar.f9584z && this.A == kVar.A && this.B == kVar.B && this.C == kVar.C) {
                SparseBooleanArray sparseBooleanArray = kVar.E;
                SparseBooleanArray sparseBooleanArray2 = this.E;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i4 = 0; i4 < size; i4++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i4)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = kVar.D;
                    SparseArray sparseArray2 = this.D;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i10 = 0; i10 < size2; i10++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i10));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i10);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        z02 z02Var = (z02) entry.getKey();
                                        if (!map2.containsKey(z02Var) || !Objects.equals(entry.getValue(), map2.get(z02Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.pm
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f9581w ? 1 : 0)) * 961) + (this.f9582x ? 1 : 0)) * 961) + (this.f9583y ? 1 : 0)) * 28629151) + (this.f9584z ? 1 : 0)) * 31) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 961) + (this.C ? 1 : 0)) * 31;
    }
}
