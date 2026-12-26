package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t11 implements s11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e11 f13034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zd f13035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z31 f13036e;

    public t11(String str, String str2, zd zdVar, e11 e11Var, z31 z31Var) {
        this.f13032a = str;
        this.f13033b = str2;
        this.f13035d = zdVar;
        this.f13034c = e11Var;
        this.f13036e = z31Var;
    }

    public abstract void a(Method method, zd zdVar);

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        z31 z31Var = this.f13036e;
        try {
            z31Var.a();
            Method methodB = this.f13034c.b(this.f13032a, this.f13033b);
            if (methodB != null) {
                a(methodB, this.f13035d);
            }
            z31Var.c();
            return null;
        } catch (Throwable th2) {
            try {
                z31Var.b(th2);
                throw th2;
            } catch (Throwable th3) {
                z31Var.c();
                throw th3;
            }
        }
    }
}
