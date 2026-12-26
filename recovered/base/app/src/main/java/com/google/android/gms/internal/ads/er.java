package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class er implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fr f7704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7705c;

    public /* synthetic */ er(fr frVar, String str, int i4) {
        this.f7703a = i4;
        this.f7704b = frVar;
        this.f7705c = str;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f7703a) {
            case 0:
                u00 u00Var = this.f7704b.f8076a;
                if (u00Var != null) {
                    u00Var.loadData(this.f7705c, "text/html", "UTF-8");
                }
                break;
            default:
                u00 u00Var2 = this.f7704b.f8076a;
                if (u00Var2 != null) {
                    u00Var2.zza(this.f7705c);
                }
                break;
        }
    }
}
