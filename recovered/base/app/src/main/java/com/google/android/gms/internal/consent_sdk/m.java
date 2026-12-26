package com.google.android.gms.internal.consent_sdk;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Window;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.hw0;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f16006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f16007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f16008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f16009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f16010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f16011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Dialog f16012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public t f16013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f16014i = new AtomicBoolean();
    public final AtomicReference j = new AtomicReference();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicReference f16015k = new AtomicReference();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicReference f16016l = new AtomicReference();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16017m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16018n = false;

    public m(Application application, u uVar, h hVar, r rVar, p pVar, a0 a0Var) {
        this.f16006a = application;
        this.f16007b = uVar;
        this.f16008c = hVar;
        this.f16009d = rVar;
        this.f16010e = pVar;
        this.f16011f = a0Var;
    }

    public final void a(Activity activity, qf.d dVar) {
        f0.a();
        ((Queue) this.f16011f.f15889h.get()).add(Long.valueOf(System.currentTimeMillis()));
        if (!this.f16014i.compareAndSet(false, true)) {
            n1 n1Var = new n1(3, true != this.f16017m ? "ConsentForm#show can only be invoked once." : "Privacy options form is being loading. Please try again later.");
            d(n1Var);
            dVar.a(n1Var.a());
            return;
        }
        t tVar = this.f16013h;
        c10 c10Var = tVar.f16086b;
        Objects.requireNonNull(c10Var);
        tVar.f16085a.post(new s(c10Var, 0));
        k kVar = new k(this, activity);
        this.f16006a.registerActivityLifecycleCallbacks(kVar);
        this.f16016l.set(kVar);
        this.f16007b.f16090a = activity;
        Dialog dialog = new Dialog(activity, R.style.Theme.Translucent.NoTitleBar);
        dialog.setContentView(this.f16013h);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window == null) {
            n1 n1Var2 = new n1(3, "Activity with null windows is passed in.");
            d(n1Var2);
            dVar.a(n1Var2.a());
            return;
        }
        window.setLayout(-1, -1);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setFlags(16777216, 16777216);
        cf.x5.m(window, false);
        this.f16015k.set(dVar);
        dialog.show();
        this.f16012g = dialog;
        this.f16013h.a("UMP_messagePresented", "");
        d(null);
    }

    public final void b(ja.e eVar, ja.d dVar) {
        p pVar = this.f16010e;
        u uVar = (u) ((b7) pVar.f16053a).zzb();
        Handler handler = f0.f15944a;
        h0.c(handler);
        this.f16013h = new t(uVar, handler, ((v7.n) pVar.f16054b).zzb());
        boolean z2 = this.f16017m;
        a0 a0Var = this.f16011f;
        if (!z2) {
            ((Queue) a0Var.j.get()).add(Long.valueOf(System.currentTimeMillis()));
        }
        t tVar = this.f16013h;
        tVar.setBackgroundColor(0);
        tVar.getSettings().setJavaScriptEnabled(true);
        tVar.getSettings().setAllowFileAccess(false);
        tVar.getSettings().setAllowContentAccess(false);
        tVar.setWebViewClient(new hw0(tVar));
        if (!this.f16017m) {
            a0Var.a((Queue) a0Var.j.get(), 3, 2, null);
        }
        this.j.set(new l(eVar, dVar));
        t tVar2 = this.f16013h;
        r rVar = this.f16009d;
        tVar2.loadDataWithBaseURL(rVar.f16074a, rVar.f16075b, "text/html", "UTF-8", null);
        handler.postDelayed(new j(this, 0), 10000L);
    }

    public final void c(n1 n1Var) {
        l lVar = (l) this.j.getAndSet(null);
        if (lVar == null) {
            return;
        }
        if (!this.f16017m) {
            String message = n1Var.getMessage();
            boolean z2 = this.f16018n;
            a0 a0Var = this.f16011f;
            if (z2) {
                a0Var.a((Queue) a0Var.f15890i.get(), 10, 11, message);
            } else {
                a0Var.a((Queue) a0Var.f15888g.get(), 4, 5, message);
            }
        }
        lVar.b(n1Var.a());
    }

    public final void d(n1 n1Var) {
        if (this.f16017m) {
            return;
        }
        String message = n1Var == null ? null : n1Var.getMessage();
        boolean z2 = this.f16018n;
        a0 a0Var = this.f16011f;
        if (z2) {
            a0Var.a((Queue) a0Var.f15890i.get(), 10, 11, message);
        } else {
            a0Var.a((Queue) a0Var.f15889h.get(), 6, 7, message);
        }
    }
}
