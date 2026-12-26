package com.google.android.gms.internal.p000firebaseauthapi;

import ab.d;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import g9.f;
import java.util.ArrayList;
import ra.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i7 f16991b = new i7(this, 6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f16992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f16993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f16994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f16995f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f16996g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p0 f16997h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m0 f16998i;
    public f j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f16999k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f17000l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q0 f17001m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17002n;

    public z(int i4) {
        new ArrayList();
        this.f16990a = i4;
    }

    public static /* synthetic */ void c(z zVar) {
        zVar.f();
        w8.z.j("no success or failure set on method implementation", zVar.f17002n);
    }

    public abstract String a();

    public final void b(Status status) {
        this.f17002n = true;
        this.f16996g.w(null, status);
    }

    public abstract void d(TaskCompletionSource taskCompletionSource, r rVar);

    public final void e(e eVar) {
        w8.z.i(eVar, "firebaseApp cannot be null");
        this.f16992c = eVar;
    }

    public abstract void f();

    public final void g(Object obj) {
        this.f17002n = true;
        this.f16996g.w(obj, null);
    }
}
