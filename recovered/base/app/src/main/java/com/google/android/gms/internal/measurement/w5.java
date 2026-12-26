package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w5 extends l4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f17748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w7 f17749e;

    public w5(w5 w5Var) {
        super(w5Var.f17404a);
        ArrayList arrayList = new ArrayList(w5Var.f17747c.size());
        this.f17747c = arrayList;
        arrayList.addAll(w5Var.f17747c);
        ArrayList arrayList2 = new ArrayList(w5Var.f17748d.size());
        this.f17748d = arrayList2;
        arrayList2.addAll(w5Var.f17748d);
        this.f17749e = w5Var.f17749e;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final x5 c(w7 w7Var, List list) {
        b6 b6Var;
        w7 w7VarD = this.f17749e.d();
        d6 d6Var = (d6) w7VarD.f17752c;
        int i4 = 0;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f17747c;
            int size = arrayList.size();
            b6Var = x5.f17787p;
            if (i10 >= size) {
                break;
            }
            if (i10 < list.size()) {
                w7VarD.g((String) arrayList.get(i10), ((d6) w7Var.f17752c).e(w7Var, (x5) list.get(i10)));
            } else {
                w7VarD.g((String) arrayList.get(i10), b6Var);
            }
            i10++;
        }
        ArrayList arrayList2 = this.f17748d;
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj = arrayList2.get(i4);
            i4++;
            x5 x5Var = (x5) obj;
            x5 x5VarE = d6Var.e(w7VarD, x5Var);
            if (x5VarE instanceof y5) {
                x5VarE = d6Var.e(w7VarD, x5Var);
            }
            if (x5VarE instanceof p2) {
                return ((p2) x5VarE).f17536a;
            }
        }
        return b6Var;
    }

    @Override // com.google.android.gms.internal.measurement.l4, com.google.android.gms.internal.measurement.x5
    public final x5 i() {
        return new w5(this);
    }

    public w5(String str, ArrayList arrayList, List list, w7 w7Var) {
        super(str);
        this.f17747c = new ArrayList();
        this.f17749e = w7Var;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                this.f17747c.add(((x5) obj).zzc());
            }
        }
        this.f17748d = new ArrayList(list);
    }
}
