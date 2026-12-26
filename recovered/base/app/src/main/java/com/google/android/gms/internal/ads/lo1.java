package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lo1 extends e81 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo1 f10299d;

    public lo1(qo1 qo1Var) {
        super(1);
        this.f10299d = qo1Var;
        this.f10297b = 0;
        this.f10298c = qo1Var.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10297b < this.f10298c;
    }

    @Override // com.google.android.gms.internal.ads.e81
    public final byte zza() {
        int i4 = this.f10297b;
        if (i4 >= this.f10298c) {
            throw new NoSuchElementException();
        }
        this.f10297b = i4 + 1;
        return this.f10299d.e(i4);
    }
}
