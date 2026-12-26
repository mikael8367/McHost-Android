package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xa extends w8.h {
    @Override // w8.e, com.google.android.gms.common.api.c
    public final int a() {
        return 9410000;
    }

    @Override // w8.e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        return iInterfaceQueryLocalInterface instanceof wa ? (wa) iInterfaceQueryLocalInterface : new wa(iBinder, "com.google.android.gms.phenotype.internal.IPhenotypeService", 1);
    }

    @Override // w8.e
    public final v8.d[] h() {
        return h.f17264d;
    }

    @Override // w8.e
    public final String n() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }

    @Override // w8.e
    public final String o() {
        return "com.google.android.gms.phenotype.service.START";
    }
}
