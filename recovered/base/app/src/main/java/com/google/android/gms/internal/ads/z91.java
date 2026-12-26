package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z91 extends t91 {
    public List L;

    public z91(v61 v61Var, boolean z2) {
        List arrayList;
        super(v61Var, z2, true);
        if (v61Var.isEmpty()) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            int size = v61Var.size();
            r41.w(size, "initialArraySize");
            arrayList = new ArrayList(size);
        }
        for (int i4 = 0; i4 < v61Var.size(); i4++) {
            arrayList.add(null);
        }
        this.L = arrayList;
        w();
    }

    @Override // com.google.android.gms.internal.ads.t91
    public final void s(int i4) {
        this.H = null;
        this.L = null;
    }

    @Override // com.google.android.gms.internal.ads.t91
    public final void x(int i4, Object obj) {
        List list = this.L;
        if (list != null) {
            list.set(i4, new aa1(obj));
        }
    }

    @Override // com.google.android.gms.internal.ads.t91
    public final void y() {
        List<aa1> list = this.L;
        if (list != null) {
            int size = list.size();
            r41.w(size, "initialArraySize");
            ArrayList arrayList = new ArrayList(size);
            for (aa1 aa1Var : list) {
                arrayList.add(aa1Var != null ? aa1Var.f6192a : null);
            }
            d(Collections.unmodifiableList(arrayList));
        }
    }
}
