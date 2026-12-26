package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lq1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10307c;

    public /* synthetic */ lq1(mq1 mq1Var) {
        this.f10305a = 0;
        Objects.requireNonNull(mq1Var);
        this.f10307c = mq1Var;
        this.f10306b = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f10305a) {
            case 0:
                mq1 mq1Var = (mq1) this.f10307c;
                mq1Var.d();
                return this.f10306b + 1 < mq1Var.f10675b;
            default:
                return this.f10306b < ((com.google.android.gms.internal.measurement.j1) this.f10307c).h();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        switch (this.f10305a) {
            case 0:
                mq1 mq1Var = (mq1) this.f10307c;
                mq1Var.d();
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i4 = this.f10306b + 1;
                this.f10306b = i4;
                if (mq1Var.f10674a[i4] == null) {
                    return null;
                }
                throw new ClassCastException();
            default:
                com.google.android.gms.internal.measurement.j1 j1Var = (com.google.android.gms.internal.measurement.j1) this.f10307c;
                if (this.f10306b >= j1Var.h()) {
                    int i10 = this.f10306b;
                    throw new NoSuchElementException(s.f0.m(i10, "Out of bounds index: ", new StringBuilder(String.valueOf(i10).length() + 21)));
                }
                int i11 = this.f10306b;
                this.f10306b = i11 + 1;
                return j1Var.j(i11);
        }
    }

    public lq1(com.google.android.gms.internal.measurement.j1 j1Var) {
        this.f10305a = 1;
        this.f10307c = j1Var;
        this.f10306b = 0;
    }
}
