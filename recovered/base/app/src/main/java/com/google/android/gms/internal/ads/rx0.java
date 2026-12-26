package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rx0 extends sy0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f12552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f12553e;

    public rx0(int i4, long j) {
        super(i4, 0);
        this.f12551c = j;
        this.f12552d = new ArrayList();
        this.f12553e = new ArrayList();
    }

    public final by0 j(int i4) {
        ArrayList arrayList = this.f12552d;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            by0 by0Var = (by0) arrayList.get(i10);
            if (by0Var.f12996b == i4) {
                return by0Var;
            }
        }
        return null;
    }

    public final rx0 k(int i4) {
        ArrayList arrayList = this.f12553e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            rx0 rx0Var = (rx0) arrayList.get(i10);
            if (rx0Var.f12996b == i4) {
                return rx0Var;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final String toString() {
        String strH = sy0.h(this.f12996b);
        String string = Arrays.toString(this.f12552d.toArray());
        String string2 = Arrays.toString(this.f12553e.toArray());
        int length = strH.length();
        StringBuilder sb2 = new StringBuilder(length + 9 + String.valueOf(string).length() + 13 + String.valueOf(string2).length());
        a4.a.u(sb2, strH, " leaves: ", string, " containers: ");
        sb2.append(string2);
        return sb2.toString();
    }
}
