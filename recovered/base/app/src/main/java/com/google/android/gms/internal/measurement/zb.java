package com.google.android.gms.internal.measurement;

import android.os.Looper;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final va f17861a;

    public zb(va vaVar) {
        this.f17861a = vaVar;
    }

    public static pa.a b(Task task) {
        ab abVar = new ab();
        abVar.D = task;
        m6 m6Var = new m6(abVar, 10);
        pa.d0 d0Var = pa.d0.f29830a;
        task.addOnCompleteListener(d0Var, m6Var);
        return pa.m0.a(abVar, com.google.android.gms.common.api.e.class, yb.f17827b, d0Var);
    }

    public final pa.a a(d6 d6Var) throws Throwable {
        String string;
        va vaVar = this.f17861a;
        String simpleName = xa.class.getSimpleName();
        Looper looper = vaVar.C;
        w8.z.i(looper, "Looper must not be null");
        v8.j jVar = new v8.j();
        jVar.f34217a = new c6.b(looper);
        w8.z.e(simpleName);
        jVar.f34218b = new com.google.android.gms.common.api.internal.i(d6Var, simpleName);
        String strG = b9.b.g();
        if (strG == null) {
            string = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = strG.length() + 1;
            int iIdentityHashCode = System.identityHashCode(xa.class);
            StringBuilder sb2 = new StringBuilder(length + String.valueOf(iIdentityHashCode).length());
            sb2.append(strG);
            sb2.append("|");
            sb2.append(iIdentityHashCode);
            string = sb2.toString();
        }
        k9.e eVar = new k9.e(4, vaVar, string, jVar);
        c1 c1Var = c1.f17076e;
        com.google.android.gms.common.api.internal.j jVar2 = new com.google.android.gms.common.api.internal.j();
        jVar2.f6010d = jVar;
        jVar2.f6008b = eVar;
        jVar2.f6009c = c1Var;
        jVar2.f6011e = new v8.d[]{h.f17262b};
        jVar2.f6007a = false;
        com.google.android.gms.common.api.internal.i iVar = (com.google.android.gms.common.api.internal.i) ((v8.j) jVar2.f6010d).f34218b;
        w8.z.i(iVar, "Key must not be null");
        v8.j jVar3 = (v8.j) jVar2.f6010d;
        com.google.android.gms.common.api.internal.z zVar = new com.google.android.gms.common.api.internal.z(jVar2, jVar3, (v8.d[]) jVar2.f6011e, jVar2.f6007a);
        q5.j jVar4 = new q5.j(jVar2, iVar);
        w8.z.i((com.google.android.gms.common.api.internal.i) jVar3.f34218b, "Listener has already been released.");
        com.google.android.gms.common.api.internal.e eVar2 = vaVar.G;
        eVar2.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        eVar2.c(taskCompletionSource, 0, vaVar);
        com.google.android.gms.common.api.internal.x xVar = new com.google.android.gms.common.api.internal.x(new com.google.android.gms.common.api.internal.c0(new com.google.android.gms.common.api.internal.y(zVar, jVar4), taskCompletionSource), eVar2.E.get(), vaVar);
        tx0 tx0Var = eVar2.I;
        tx0Var.sendMessage(tx0Var.obtainMessage(8, xVar));
        return b(taskCompletionSource.getTask());
    }
}
