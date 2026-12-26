package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zn1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bo1 f15725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bo1 f15726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ co1 f15728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f15729e;

    public zn1(co1 co1Var, int i4) {
        this.f15729e = i4;
        Objects.requireNonNull(co1Var);
        this.f15728d = co1Var;
        this.f15725a = co1Var.f6951d.f6638d;
        this.f15726b = null;
        this.f15727c = co1Var.f6950c;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bo1 a() {
        bo1 bo1Var = this.f15725a;
        co1 co1Var = this.f15728d;
        if (bo1Var == co1Var.f6951d) {
            throw new NoSuchElementException();
        }
        if (co1Var.f6950c != this.f15727c) {
            throw new ConcurrentModificationException();
        }
        this.f15725a = bo1Var.f6638d;
        this.f15726b = bo1Var;
        return bo1Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15725a != this.f15728d.f6951d;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.f15729e) {
            case 1:
                return a().f6640f;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        bo1 bo1Var = this.f15726b;
        if (bo1Var == null) {
            throw new IllegalStateException();
        }
        co1 co1Var = this.f15728d;
        co1Var.c(bo1Var, true);
        this.f15726b = null;
        this.f15727c = co1Var.f6950c;
    }
}
