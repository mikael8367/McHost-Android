package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n41 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ uj0 f10770a;

    public /* synthetic */ n41(uj0 uj0Var) {
        this.f10770a = uj0Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        uj0 uj0Var = this.f10770a;
        ((wb1) uj0Var.f13599d).a("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        uj0Var.f(new cr0(4, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        uj0 uj0Var = this.f10770a;
        ((wb1) uj0Var.f13599d).a("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        uj0Var.f(new wr0(this, 11));
    }
}
