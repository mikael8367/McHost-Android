package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wc0 implements q10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xc0 f14164b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u00 f14165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lj f14166d;

    public /* synthetic */ wc0(xc0 xc0Var, u00 u00Var, lj ljVar, int i4) {
        this.f14163a = i4;
        this.f14164b = xc0Var;
        this.f14165c = u00Var;
        this.f14166d = ljVar;
    }

    @Override // com.google.android.gms.internal.ads.q10
    public final void q(String str, int i4, String str2, boolean z2) {
        switch (this.f14163a) {
            case 0:
                xc0 xc0Var = this.f14164b;
                lj ljVar = this.f14166d;
                if (!z2) {
                    xc0Var.getClass();
                    int length = String.valueOf(i4).length();
                    StringBuilder sb2 = new StringBuilder(length + 63 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
                    sb2.append("Html video Web View failed to load. Error code: ");
                    sb2.append(i4);
                    sb2.append(", Description: ");
                    sb2.append(str);
                    ljVar.c(new mk0(1, l.c.n(sb2, ", Failing URL: ", str2)));
                } else {
                    v7.y2 y2Var = xc0Var.f14509a.f12487a;
                    if (y2Var != null) {
                        u00 u00Var = this.f14165c;
                        if (u00Var.zzh() != null) {
                            u00Var.zzh().j4(y2Var);
                        }
                    }
                    ljVar.d();
                }
                break;
            default:
                xc0 xc0Var2 = this.f14164b;
                xc0Var2.getClass();
                rq0 rq0Var = xc0Var2.f14509a;
                boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f14948d5)).booleanValue();
                u00 u00Var2 = this.f14165c;
                lj ljVar2 = this.f14166d;
                if (!zBooleanValue) {
                    v7.y2 y2Var2 = rq0Var.f12487a;
                    if (y2Var2 != null && u00Var2.zzh() != null) {
                        u00Var2.zzh().j4(y2Var2);
                    }
                    ljVar2.d();
                } else if (!z2) {
                    int length2 = String.valueOf(i4).length();
                    StringBuilder sb3 = new StringBuilder(length2 + 64 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
                    sb3.append("Native Video WebView failed to load. Error code: ");
                    sb3.append(i4);
                    sb3.append(", Description: ");
                    sb3.append(str);
                    ljVar2.c(new mk0(1, l.c.n(sb3, ", Failing URL: ", str2)));
                } else {
                    v7.y2 y2Var3 = rq0Var.f12487a;
                    if (y2Var3 != null && u00Var2.zzh() != null) {
                        u00Var2.zzh().j4(y2Var3);
                    }
                    ljVar2.d();
                }
                break;
        }
    }
}
