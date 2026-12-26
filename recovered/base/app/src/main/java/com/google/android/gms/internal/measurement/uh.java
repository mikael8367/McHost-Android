package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17689a;

    public /* synthetic */ uh(int i4) {
        this.f17689a = i4;
    }

    public final void a(eh ehVar, Iterator it, qh qhVar) {
        switch (this.f17689a) {
            case 0:
                return;
            default:
                if (!ehVar.f17160c) {
                    throw new IllegalStateException("non repeating key");
                }
                if (!ehVar.f17161d || ((e0) e0.f17136b.get()).f17137a <= 20) {
                    ehVar.a(it, qhVar);
                    return;
                }
                while (it.hasNext()) {
                    qhVar.a(it.next(), ehVar.f17158a);
                }
                return;
        }
    }

    private final void b(eh ehVar, Iterator it, qh qhVar) {
    }
}
