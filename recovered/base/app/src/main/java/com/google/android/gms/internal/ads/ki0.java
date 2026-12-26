package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ki0 extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9846a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Timer f9847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f9849d;

    public ki0(oi0 oi0Var, AlertDialog alertDialog, Timer timer, y7.d dVar) {
        this.f9848c = alertDialog;
        this.f9847b = timer;
        this.f9849d = dVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.f9846a) {
            case 0:
                ((AlertDialog) this.f9848c).dismiss();
                this.f9847b.cancel();
                y7.d dVar = (y7.d) this.f9849d;
                if (dVar != null) {
                    dVar.c();
                }
                break;
            default:
                ((av0) this.f9849d).f6341f.mo34zzb();
                k10 k10Var = ((f10) ((dl0) this.f9848c).f7314b).f7826a;
                z7.a0 a0Var = z7.d0.f36977l;
                Objects.requireNonNull(k10Var);
                a0Var.post(new e10(k10Var, 0));
                this.f9847b.cancel();
                break;
        }
    }

    public ki0(av0 av0Var, dl0 dl0Var, Timer timer) {
        this.f9848c = dl0Var;
        this.f9847b = timer;
        Objects.requireNonNull(av0Var);
        this.f9849d = av0Var;
    }
}
