package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class re0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bc0 f12403b;

    public /* synthetic */ re0(bc0 bc0Var, int i4) {
        this.f12402a = i4;
        this.f12403b = bc0Var;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f12402a) {
            case 0:
                bc0 bc0Var = this.f12403b;
                ((se0) bc0Var.f6536c).f12808a.c((ConcurrentHashMap) bc0Var.f6535b);
                break;
            default:
                bc0 bc0Var2 = this.f12403b;
                ((se0) bc0Var2.f6536c).f12808a.b((ConcurrentHashMap) bc0Var2.f6535b);
                break;
        }
    }
}
