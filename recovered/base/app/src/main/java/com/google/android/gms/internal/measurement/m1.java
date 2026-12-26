package com.google.android.gms.internal.measurement;

import java.util.AbstractList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f17443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f17444b;

    public m1(k1 k1Var, l1 l1Var) {
        this.f17443a = k1Var;
        this.f17444b = l1Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i4) {
        int iD = ((g1) this.f17443a).d(i4);
        ((c1) this.f17444b).getClass();
        j0 j0VarA = j0.a(iD);
        return j0VarA == null ? j0.UNKNOWN : j0VarA;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((g1) this.f17443a).f17213c;
    }
}
