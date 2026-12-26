package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f18302a = this;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ia.i f18303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ia.i f18304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ia.i f18305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ia.i f18306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ia.i f18307f;

    public s(Context context, r rVar) {
        if (context == null) {
            throw new NullPointerException("instance cannot be null");
        }
        ia.h hVar = new ia.h(context);
        this.f18303b = hVar;
        ia.f fVarB = ia.f.b(ac.f18193a);
        this.f18304c = fVarB;
        au auVar = new au(hVar, l.f18295a);
        this.f18305d = auVar;
        ia.f fVarB2 = ia.f.b(new al(hVar, fVarB, auVar, l.f18295a));
        this.f18306e = fVarB2;
        this.f18307f = ia.f.b(new ab(fVarB2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.f18307f.a();
    }
}
