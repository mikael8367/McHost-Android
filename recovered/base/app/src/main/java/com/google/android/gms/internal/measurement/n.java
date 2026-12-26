package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f17468b = new n(s.f17621a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f17469a;

    public n(r rVar) {
        this.f17469a = new AtomicReference(rVar);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final void a(String str, Level level, boolean z2) {
        ((r) this.f17469a.get()).a(str, level, z2);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final w b() {
        return ((r) this.f17469a.get()).b();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final h c() {
        return ((r) this.f17469a.get()).c();
    }
}
