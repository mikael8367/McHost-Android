package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class qe1 implements yj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f12037b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public cm1 f12039d;

    public qe1(boolean z2) {
        this.f12036a = z2;
    }

    public final void b(cm1 cm1Var) {
        for (int i4 = 0; i4 < this.f12038c; i4++) {
            ((wt1) this.f12037b.get(i4)).getClass();
        }
    }

    public final void g(cm1 cm1Var) {
        this.f12039d = cm1Var;
        for (int i4 = 0; i4 < this.f12038c; i4++) {
            ((wt1) this.f12037b.get(i4)).f(this, cm1Var, this.f12036a);
        }
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void m(wt1 wt1Var) {
        wt1Var.getClass();
        ArrayList arrayList = this.f12037b;
        if (arrayList.contains(wt1Var)) {
            return;
        }
        arrayList.add(wt1Var);
        this.f12038c++;
    }

    public final void n(int i4) {
        cm1 cm1Var = this.f12039d;
        String str = zr0.f15760a;
        for (int i10 = 0; i10 < this.f12038c; i10++) {
            ((wt1) this.f12037b.get(i10)).i(cm1Var, this.f12036a, i4);
        }
    }

    public final void o() {
        cm1 cm1Var = this.f12039d;
        String str = zr0.f15760a;
        for (int i4 = 0; i4 < this.f12038c; i4++) {
            ((wt1) this.f12037b.get(i4)).g(cm1Var, this.f12036a);
        }
        this.f12039d = null;
    }
}
