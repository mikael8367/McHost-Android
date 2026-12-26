package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import bf.x0;
import com.google.android.gms.common.api.internal.d0;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public final Looper C;
    public final int D;
    public final s E;
    public final zb.d F;
    public final com.google.android.gms.common.api.internal.e G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q5.j f5956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zu f5957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f5958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.a f5959f;

    public i(Context context, zu zuVar, b bVar, h hVar) {
        z.i(context, "Null context is not permitted.");
        z.i(zuVar, "Api must not be null.");
        z.i(hVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        z.i(applicationContext, "The provided context did not have an application context.");
        this.f5954a = applicationContext;
        int i4 = Build.VERSION.SDK_INT;
        String strA = (i4 < 30 || i4 < 30) ? null : u2.a.a(context);
        this.f5955b = strA;
        this.f5956c = i4 >= 31 ? new q5.j(context.getAttributionSource(), 9) : null;
        this.f5957d = zuVar;
        this.f5958e = bVar;
        this.C = hVar.f5953b;
        this.f5959f = new com.google.android.gms.common.api.internal.a(zuVar, bVar, strA);
        this.E = new s(this);
        com.google.android.gms.common.api.internal.e eVarE = com.google.android.gms.common.api.internal.e.e(applicationContext);
        this.G = eVarE;
        this.D = eVarE.D.getAndIncrement();
        this.F = hVar.f5952a;
        tx0 tx0Var = eVarE.I;
        tx0Var.sendMessage(tx0Var.obtainMessage(7, this));
    }

    public final x0 b() {
        x0 x0Var = new x0(16, false);
        Set set = Collections.EMPTY_SET;
        if (((q.f) x0Var.f2795b) == null) {
            x0Var.f2795b = new q.f(0);
        }
        ((q.f) x0Var.f2795b).addAll(set);
        Context context = this.f5954a;
        x0Var.f2797d = context.getClass().getName();
        x0Var.f2796c = context.getPackageName();
        return x0Var;
    }

    public final Task c(int i4, com.google.android.gms.common.api.internal.m mVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        com.google.android.gms.common.api.internal.e eVar = this.G;
        eVar.getClass();
        eVar.c(taskCompletionSource, mVar.f6020c, this);
        x xVar = new x(new d0(i4, mVar, taskCompletionSource, this.F), eVar.E.get(), this);
        tx0 tx0Var = eVar.I;
        tx0Var.sendMessage(tx0Var.obtainMessage(4, xVar));
        return taskCompletionSource.getTask();
    }
}
