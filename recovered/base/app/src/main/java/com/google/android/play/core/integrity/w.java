package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class w implements aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f18309a = this;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ia.i f18310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ia.i f18311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ia.i f18312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ia.i f18313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ia.i f18314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ia.i f18315g;

    public w(Context context, v vVar) {
        if (context == null) {
            throw new NullPointerException("instance cannot be null");
        }
        ia.h hVar = new ia.h(context);
        this.f18310b = hVar;
        ia.f fVarB = ia.f.b(bb.f18246a);
        this.f18311c = fVarB;
        au auVar = new au(hVar, n.f18300a);
        this.f18312d = auVar;
        ia.f fVarB2 = ia.f.b(new bp(hVar, fVarB, auVar, n.f18300a));
        this.f18313e = fVarB2;
        ia.f fVarB3 = ia.f.b(new bu(fVarB2));
        this.f18314f = fVarB3;
        this.f18315g = ia.f.b(new ba(fVarB2, fVarB3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f18315g.a();
    }
}
