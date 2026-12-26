package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eg0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7648d;

    public /* synthetic */ eg0(Object obj, int i4, int i10, Object obj2) {
        this.f7645a = i10;
        this.f7647c = obj;
        this.f7646b = i4;
        this.f7648d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7645a) {
            case 0:
                for (qf0 qf0Var : (CopyOnWriteArraySet) this.f7647c) {
                    ve0 ve0Var = (ve0) this.f7648d;
                    if (!qf0Var.f12046d) {
                        int i4 = this.f7646b;
                        if (i4 != -1) {
                            qf0Var.f12044b.j(i4);
                        }
                        qf0Var.f12045c = true;
                        ve0Var.mo33zza(qf0Var.f12043a);
                    }
                }
                break;
            default:
                ((t91) this.f7647c).t(this.f7646b, (ListenableFuture) this.f7648d);
                break;
        }
    }
}
