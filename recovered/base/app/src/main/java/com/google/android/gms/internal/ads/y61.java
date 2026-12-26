package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y61 extends e81 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s61 f14782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e81 f14783c;

    public y61(d71 d71Var) {
        super(0);
        Objects.requireNonNull(d71Var);
        w71 w71Var = d71Var.f7178d;
        this.f14782b = new v71(w71Var.f14131b, 1, w71Var.f14132c).listIterator(0);
        this.f14783c = f71.f7907e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14783c.hasNext() || this.f14782b.hasNext();
    }

    @Override // com.google.android.gms.internal.ads.e81, java.util.Iterator
    public final Object next() {
        if (!this.f14783c.hasNext()) {
            this.f14783c = ((q61) this.f14782b.next()).a();
        }
        return this.f14783c.next();
    }
}
