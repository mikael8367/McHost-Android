package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yy f14663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14664c;

    public xy(yy yyVar) {
        this.f14662a = 2;
        this.f14664c = false;
        this.f14663b = yyVar;
    }

    public void a() {
        this.f14664c = true;
        this.f14663b.b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f14662a) {
            case 0:
                this.f14663b.c("windowVisibilityChanged", "isVisible", String.valueOf(this.f14664c));
                break;
            case 1:
                boolean z2 = this.f14664c;
                yy yyVar = this.f14663b;
                yyVar.getClass();
                yyVar.c("windowFocusChanged", "hasWindowFocus", String.valueOf(z2));
                break;
            default:
                if (!this.f14664c) {
                    this.f14663b.b();
                    z7.a0 a0Var = z7.d0.f36977l;
                    a0Var.removeCallbacks(this);
                    a0Var.postDelayed(this, 250L);
                }
                break;
        }
    }

    public /* synthetic */ xy(yy yyVar, boolean z2, int i4) {
        this.f14662a = i4;
        this.f14664c = z2;
        this.f14663b = yyVar;
    }
}
