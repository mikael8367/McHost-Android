package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends am {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final SparseArray D;
    public final SparseBooleanArray E;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f9227w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f9228x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f9229y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f9230z;

    public j() {
        this.D = new SparseArray();
        this.E = new SparseBooleanArray();
        this.f9227w = true;
        this.f9228x = true;
        this.f9229y = true;
        this.f9230z = true;
        this.A = true;
        this.B = true;
        this.C = true;
    }

    public j(k kVar) {
        a(kVar);
        this.f9227w = kVar.f9581w;
        this.f9228x = kVar.f9582x;
        this.f9229y = kVar.f9583y;
        this.f9230z = kVar.f9584z;
        this.A = kVar.A;
        this.B = kVar.B;
        this.C = kVar.C;
        SparseArray sparseArray = kVar.D;
        SparseArray sparseArray2 = new SparseArray();
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            sparseArray2.put(sparseArray.keyAt(i4), new HashMap((Map) sparseArray.valueAt(i4)));
        }
        this.D = sparseArray2;
        this.E = kVar.E.clone();
    }
}
