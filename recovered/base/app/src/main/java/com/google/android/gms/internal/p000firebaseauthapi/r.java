package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.vx1;
import ic.v;
import java.util.concurrent.ScheduledExecutorService;
import nb.c;
import ra.e;
import w8.z;
import we.d;
import za.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j0 f16759b = new j0("FirebaseAuth", new String[]{"FirebaseAuthFallback:"});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7 f16760a;

    public r(e eVar, ScheduledExecutorService scheduledExecutorService) {
        z.h(eVar);
        eVar.a();
        z.h(eVar.f31526a);
        this.f16760a = new i7(new c(eVar, r9.j()), 4);
        new e0(scheduledExecutorService);
    }

    public final void a(i0 i0Var, q qVar) {
        z.h(qVar);
        z.h(i0Var.f16490c);
        za.c cVar = i0Var.f16490c;
        String str = i0Var.f16492e;
        bc0 bc0Var = new bc0(qVar, f16759b);
        i7 i7Var = this.f16760a;
        i7Var.getClass();
        z.h(cVar);
        if (cVar.f37072e) {
            i7Var.r(cVar.f37071d, new v(i7Var, cVar, str, bc0Var));
        } else {
            i7Var.o(new i0(cVar, null, str), bc0Var);
        }
    }

    public final void b(y0 y0Var, q qVar) {
        z.h(y0Var);
        z.h(qVar);
        bc0 bc0Var = new bc0(qVar, f16759b);
        i7 i7Var = this.f16760a;
        i7Var.getClass();
        y0Var.K = true;
        c cVar = (c) i7Var.f16515b;
        h hVar = new h(i7Var, bc0Var, 2);
        cVar.getClass();
        w wVar = (w) cVar.f28445b;
        b8.H(wVar.i("/verifyAssertion", (String) cVar.f28444a), y0Var, hVar, new z0(), (d) wVar.f12058c);
    }

    public final void c(o oVar, String str, q qVar) {
        z.h(qVar);
        z.h(oVar);
        vx1 vx1VarJ = g3.j(oVar);
        vx1VarJ.C = str;
        bc0 bc0Var = new bc0(qVar, f16759b);
        i7 i7Var = this.f16760a;
        i7Var.getClass();
        c cVar = (c) i7Var.f16515b;
        i iVar = new i(i7Var, bc0Var, 1);
        w wVar = (w) cVar.f28445b;
        b8.H(wVar.i("/verifyPhoneNumber", (String) cVar.f28444a), vx1VarJ, iVar, new b1(), (d) wVar.f12058c);
    }

    public final void d(String str, String str2, String str3, String str4, q qVar) {
        z.e(str);
        z.e(str2);
        z.h(qVar);
        bc0 bc0Var = new bc0(qVar, f16759b);
        i7 i7Var = this.f16760a;
        i7Var.getClass();
        z.e(str);
        z.e(str2);
        j jVar = new j();
        z.e(str);
        jVar.f6008b = str;
        z.e(str2);
        jVar.f6009c = str2;
        jVar.f6010d = str3;
        jVar.f6011e = str4;
        jVar.f6007a = true;
        c cVar = (c) i7Var.f16515b;
        h hVar = new h(i7Var, bc0Var, 0);
        cVar.getClass();
        w wVar = (w) cVar.f28445b;
        b8.H(wVar.i("/verifyPassword", (String) cVar.f28444a), jVar, hVar, new a1(), (d) wVar.f12058c);
    }
}
