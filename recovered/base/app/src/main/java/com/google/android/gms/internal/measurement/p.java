package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends u2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Level f17533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f17534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vh f17535d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str) {
        super(str);
        Level level = Level.ALL;
        Set set = q.f17561f;
        this.f17533b = level;
        this.f17534c = q.f17561f;
        this.f17535d = q.f17562g;
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final boolean e(Level level) {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.u2
    public final void f(tg tgVar) {
        String strA = (String) tgVar.c().j(mh.f17467a);
        if (strA == null) {
            strA = (String) this.f17679a;
        }
        if (strA == null) {
            ah ahVar = tgVar.f17667d;
            if (ahVar == null) {
                throw new IllegalStateException("cannot request log site information prior to postProcess()");
            }
            strA = ahVar.a();
            int iIndexOf = strA.indexOf(36, strA.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strA = strA.substring(0, iIndexOf);
            }
        }
        q.m(tgVar, h.c(strA), this.f17533b, this.f17534c, this.f17535d);
    }
}
