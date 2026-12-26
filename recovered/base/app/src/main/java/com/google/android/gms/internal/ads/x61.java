package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x61 extends e81 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s61 f14467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e81 f14469d;

    public x61(d71 d71Var) {
        super(0);
        Objects.requireNonNull(d71Var);
        this.f14467b = d71Var.f7178d.entrySet().f().listIterator(0);
        this.f14468c = null;
        this.f14469d = f71.f7907e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f14469d.hasNext() || this.f14467b.hasNext();
    }

    @Override // com.google.android.gms.internal.ads.e81, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.f14469d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f14467b.next();
            this.f14468c = entry.getKey();
            this.f14469d = ((q61) entry.getValue()).a();
        }
        Object obj = this.f14468c;
        Objects.requireNonNull(obj);
        return new AbstractMap.SimpleImmutableEntry(obj, this.f14469d.next());
    }
}
