package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z51 extends r51 implements ListIterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a61 f15556e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z51(a61 a61Var) {
        super(a61Var);
        this.f15556e = a61Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a61 a61Var = this.f15556e;
        boolean zIsEmpty = a61Var.isEmpty();
        a();
        ((ListIterator) this.f12322b).add(obj);
        a61Var.f6150f.f10798e++;
        if (zIsEmpty) {
            a61Var.b();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.f12322b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.f12322b).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.f12322b).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.f12322b).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.f12322b).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z51(a61 a61Var, int i4) {
        super(a61Var, ((List) a61Var.f6146b).listIterator(i4));
        this.f15556e = a61Var;
    }
}
