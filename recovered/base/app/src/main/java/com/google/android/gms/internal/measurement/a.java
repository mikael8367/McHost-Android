package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17028b;

    public /* synthetic */ a(Object obj, int i4) {
        this.f17027a = i4;
        this.f17028b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        switch (this.f17027a) {
            case 0:
                return new ua(((n6) this.f17028b).f17480c);
            case 1:
                return new ua(((n6) this.f17028b).f17481d);
            default:
                d6 d6Var = (d6) this.f17028b;
                synchronized (((ff) d6Var.f17114c).f17197g) {
                    d6Var.f17113b = null;
                    break;
                }
                return null;
        }
    }
}
