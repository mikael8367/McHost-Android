package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pc0 implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v7.e3 f11611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hq0 f11612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jq0 f11613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u7.a f11614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bx f11615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f11616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f11617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11618i;

    public /* synthetic */ pc0(Object obj, v7.e3 e3Var, hq0 hq0Var, jq0 jq0Var, u7.a aVar, bx bxVar, String str, String str2, int i4) {
        this.f11610a = i4;
        this.f11618i = obj;
        this.f11611b = e3Var;
        this.f11612c = hq0Var;
        this.f11613d = jq0Var;
        this.f11614e = aVar;
        this.f11615f = bxVar;
        this.f11616g = str;
        this.f11617h = str2;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) {
        df0 df0Var;
        switch (this.f11610a) {
            case 0:
                rc0 rc0Var = (rc0) this.f11618i;
                v7.e3 e3Var = this.f11611b;
                hq0 hq0Var = this.f11612c;
                jq0 jq0Var = this.f11613d;
                u7.a aVar = this.f11614e;
                bx bxVar = this.f11615f;
                String str = this.f11616g;
                String str2 = this.f11617h;
                u00 u00VarA = rc0Var.j.a(e3Var, hq0Var, jq0Var);
                lj ljVar = new lj(u00VarA);
                ld0 ld0Var = rc0Var.f12385l.f10867a;
                o10 o10VarP = u00VarA.P();
                ul ulVar = yl.Jf;
                v7.r rVar = v7.r.f34166e;
                o10VarP.j(ld0Var, ld0Var, ld0Var, ld0Var, ld0Var, false, null, !((Boolean) rVar.f34169c.a(ulVar)).booleanValue() ? new u7.a(rc0Var.f12375a, null) : aVar, null, true != ((Boolean) rVar.f34169c.a(ulVar)).booleanValue() ? null : bxVar, rc0Var.f12388o, rc0Var.f12387n, rc0Var.f12386m, null, ld0Var, null, null, null, null, null, null, null, rc0Var.f12393t);
                u00VarA.C0("/getNativeAdViewSignals", sp.f12884n);
                u00VarA.C0("/getNativeClickMeta", sp.f12885o);
                if (((Boolean) rVar.f34169c.a(yl.X8)).booleanValue()) {
                    if (((Boolean) rVar.f34169c.a(yl.Z8)).booleanValue() && (df0Var = rc0Var.f12392s) != null) {
                        u00VarA.C0("/onDeviceStorageEvent", new jp(df0Var, 3));
                    }
                }
                o10 o10VarP2 = u00VarA.P();
                synchronized (o10VarP2.f11100d) {
                    o10VarP2.O = true;
                    break;
                }
                u00VarA.P().C = new b10(ljVar, 1);
                u00VarA.p0(str, str2);
                return ljVar;
            default:
                xc0 xc0Var = (xc0) this.f11618i;
                v7.e3 e3Var2 = this.f11611b;
                hq0 hq0Var2 = this.f11612c;
                jq0 jq0Var2 = this.f11613d;
                u7.a aVar2 = this.f11614e;
                bx bxVar2 = this.f11615f;
                String str3 = this.f11616g;
                String str4 = this.f11617h;
                u00 u00VarA2 = xc0Var.f14511c.a(e3Var2, hq0Var2, jq0Var2);
                lj ljVar2 = new lj(u00VarA2);
                if (xc0Var.f14509a.f12488b != null) {
                    xc0Var.a(u00VarA2, aVar2, bxVar2);
                    u00VarA2.f0(new y0(5, 0, 0));
                } else {
                    ld0 ld0Var2 = xc0Var.f14512d.f10867a;
                    o10 o10VarP3 = u00VarA2.P();
                    ul ulVar2 = yl.Jf;
                    v7.r rVar2 = v7.r.f34166e;
                    o10VarP3.j(ld0Var2, ld0Var2, ld0Var2, ld0Var2, ld0Var2, false, null, !((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue() ? new u7.a(xc0Var.f14513e, null) : aVar2, null, true != ((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue() ? null : bxVar2, xc0Var.f14516h, xc0Var.f14515g, xc0Var.f14514f, null, ld0Var2, null, null, null, null, xc0Var.f14518k, null, null, xc0Var.f14517i);
                    xc0.b(u00VarA2);
                }
                u00VarA2.P().C = new wc0(xc0Var, u00VarA2, ljVar2, 0);
                u00VarA2.p0(str3, str4);
                return ljVar2;
        }
    }
}
