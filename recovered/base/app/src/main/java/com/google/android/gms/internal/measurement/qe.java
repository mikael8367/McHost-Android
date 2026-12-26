package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qe extends l4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ua f17587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe(ua uaVar, boolean z2, boolean z8) {
        super("log");
        this.f17587e = uaVar;
        this.f17585c = z2;
        this.f17586d = z8;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1 A[LOOP:0: B:23:0x0097->B:25:0x00a1, LOOP_END] */
    @Override // com.google.android.gms.internal.measurement.l4
    public final x5 c(w7 w7Var, List list) {
        int i4;
        int i10;
        String strZzc;
        ArrayList arrayList;
        qg.f("log", 1, list);
        int size = list.size();
        b6 b6Var = x5.f17787p;
        ua uaVar = this.f17587e;
        if (size == 1) {
            ((n6.a) uaVar.f17686d).v(3, ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(0)).zzc(), Collections.EMPTY_LIST, this.f17585c, this.f17586d);
            return b6Var;
        }
        x5 x5Var = (x5) list.get(0);
        d6 d6Var = (d6) w7Var.f17752c;
        d6 d6Var2 = (d6) w7Var.f17752c;
        int iK = qg.k(d6Var.e(w7Var, x5Var).zzd().doubleValue());
        if (iK != 2) {
            i4 = 3;
            if (iK == 3) {
                i10 = 1;
            } else if (iK == 5) {
                i10 = 5;
            } else if (iK == 6) {
                i10 = 2;
            }
            strZzc = d6Var2.e(w7Var, (x5) list.get(1)).zzc();
            if (list.size() == 2) {
                ((n6.a) uaVar.f17686d).v(i10, strZzc, Collections.EMPTY_LIST, this.f17585c, this.f17586d);
                return b6Var;
            }
            arrayList = new ArrayList();
            for (int i11 = 2; i11 < Math.min(list.size(), 5); i11++) {
                arrayList.add(d6Var2.e(w7Var, (x5) list.get(i11)).zzc());
            }
            ((n6.a) uaVar.f17686d).v(i10, strZzc, arrayList, this.f17585c, this.f17586d);
            return b6Var;
        }
        i4 = 4;
        i10 = i4;
        strZzc = d6Var2.e(w7Var, (x5) list.get(1)).zzc();
        if (list.size() == 2) {
            ((n6.a) uaVar.f17686d).v(i10, strZzc, Collections.EMPTY_LIST, this.f17585c, this.f17586d);
            return b6Var;
        }
        arrayList = new ArrayList();
        while (i11 < Math.min(list.size(), 5)) {
            arrayList.add(d6Var2.e(w7Var, (x5) list.get(i11)).zzc());
        }
        ((n6.a) uaVar.f17686d).v(i10, strZzc, arrayList, this.f17585c, this.f17586d);
        return b6Var;
    }
}
