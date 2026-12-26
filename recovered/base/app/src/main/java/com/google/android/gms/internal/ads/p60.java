package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.NetworkCapabilities;
import android.util.DisplayMetrics;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f11536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f11537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f11538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f11539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f11540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f11541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rt1 f11542h;

    public p60(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5, ot1 ot1Var, ot1 ot1Var2) {
        this.f11535a = 10;
        this.f11536b = mt1Var;
        this.f11542h = mt1Var2;
        this.f11537c = mt1Var3;
        this.f11538d = mt1Var4;
        this.f11539e = mt1Var5;
        this.f11540f = ot1Var;
        this.f11541g = ot1Var2;
    }

    public mj0 a() {
        return new mj0((v20) ((ot1) this.f11538d).f11405a, (Context) ((mt1) this.f11539e).zzb(), (Executor) this.f11536b.zzb(), (yd0) ((mt1) this.f11540f).zzb(), ((g70) this.f11537c).a(), (y41) ((mt1) this.f11541g).zzb(), (qe0) ((mt1) this.f11542h).zzb());
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f11535a) {
            case 0:
                return new o60(((e20) this.f11536b).a(), ((g70) this.f11537c).a(), ((k20) this.f11538d).a(), ((b20) this.f11539e).zzb(), (sf0) this.f11540f.zzb(), (rs0) this.f11541g.zzb(), (gg0) this.f11542h.zzb());
            case 1:
                return a();
            case 2:
                o20 o20Var = (o20) ((ot1) this.f11539e).f11405a;
                jy jyVar = ky.f9963a;
                nn1.c(jyVar);
                return new zj0(o20Var, jyVar, ((fx) this.f11540f).b(), (br0) this.f11536b.zzb(), (nd0) ((mt1) this.f11541g).zzb(), (qe0) ((mt1) this.f11542h).zzb(), ((k20) this.f11538d).a(), (Context) ((mt1) this.f11537c).zzb(), new mr(13));
            case 3:
                return new fp0((q20) this.f11536b.zzb(), (Context) ((ot1) this.f11540f).f11405a, (String) ((ot1) this.f11541g).f11405a, (cp0) ((mt1) this.f11542h).zzb(), (bp0) ((mt1) this.f11537c).zzb(), ((k20) this.f11538d).a(), (se0) this.f11539e.zzb());
            case 4:
                return new hp0((Context) ((ot1) this.f11539e).f11405a, (Executor) this.f11536b.zzb(), (v7.e3) ((ot1) this.f11540f).f11405a, (q20) this.f11538d.zzb(), (rl0) ((mt1) this.f11541g).zzb(), (tl0) ((mt1) this.f11542h).zzb(), new qq0(), (a90) ((mt1) this.f11537c).zzb());
            case 5:
                return new zy0((zz0) ((mt1) this.f11536b).zzb(), (m01) ((mt1) this.f11538d).zzb(), (p31) ((mt1) this.f11539e).zzb(), (a41) ((mt1) this.f11540f).zzb(), (oz0) ((mt1) this.f11541g).zzb(), mt1.b((mt1) this.f11542h), (bz0) ((ot1) this.f11537c).f11405a);
            case 6:
                return new l01(mt1.b((mt1) this.f11536b), mt1.b((mt1) this.f11538d), mt1.b((mt1) this.f11539e), mt1.b((mt1) this.f11540f), (bz0) ((ot1) this.f11541g).f11405a, (ExecutorService) ((ot1) this.f11542h).f11405a, (a41) ((mt1) this.f11537c).zzb());
            case 7:
                return new o01((ExecutorService) this.f11536b.zzb(), mt1.b((mt1) this.f11541g), mt1.b(this.f11538d), (p31) this.f11539e.zzb(), mt1.b((mt1) this.f11542h), (dz0) this.f11537c, (bz0) this.f11540f.zzb());
            case 8:
                Context context = (Context) this.f11536b.zzb();
                ExecutorService executorService = (ExecutorService) this.f11538d.zzb();
                u01 u01Var = (u01) this.f11539e.zzb();
                d11 d11Var = (d11) ((mt1) this.f11537c).zzb();
                File file = (File) this.f11540f.zzb();
                a41 a41Var = (a41) this.f11541g.zzb();
                bz0 bz0Var = (bz0) this.f11542h.zzb();
                b71 b71VarI = b71.i(new f11("cvLOBQjS+NNcDN0BMHTMw2kgSh7D0xH8xQUNcjoEhafXaafm0kxkj1eABekgW7gS", "//iHdvX+jWtTSFmMTH29fLyV4n+m0b019C+AOebz3cw=", Context.class), new f11("wZmsDxUwnWOYfEC6IybPugMC/+F8MJaGF4Dq7bWHWWfeEwGSZNHRv1ZpVdsal+NX", "S5hQu2fMXVVHeAr+s6ADiWuGqeaYSIiJFoJ3EF3pgvI=", new Class[0]), new f11("JHPgrF/GJ+xfdFc5M0Va3VgcDOPprwjcv3t5xEePlXbcDZRjC1x7kZViVabklJhB", "PXMSyPL2PaN0Txfytv/w/tYKy/8JjWBBsH5AksHt7WE=", NetworkCapabilities.class, Long.class, Long.class), new f11("ArAxZLR2ClYTRfrFtS5JWp8P4plPN4/dY7owCYt/AAsuWgW1cXT8x9EzMBASywXs", "3DBHKWVTYL/MWwYC53wcKZpqFt/vGpwyZfirM9Xf3v8=", String.class), new f11("+SmdN/T+SJ12/2R6bMUr7VI7s72fTI6GlxddYMnYcTah9HUb6c8xGwTAeRr3Svpr", "4ulfbTBLXezZNDG60Q+yn+SWSNT5N/XNQ2Lpr21+nZ8=", View.class, Activity.class), new f11("v/A8hKoqflb8uQc/N8/cZr4I3bjbR2AHVOWoGsz3PlSJp85s+ljQhf9E1tYq+mhV", "HSv9AQAKi+xC3Vva/4/bEBGdao0CIwcQtGQZuJDap9c=", DisplayMetrics.class, View.class), new f11("0HpQ0gpbJST4ZNYwXPhTXeMjfSkRocBP5HfYRD8d4QYBJUIV4KBwbcsOrHSK7j7P", "LecovlaXlBWjYI3Nn3ZnbdZIgTmw6ukRhkZgN4vrXK0=", Long[].class, Integer.class), new f11("LXIDgMfeh3+UOXhzmzLmwkJBUBGavR+AsKDT2XwHvEs1doOw2Z2p5cZZXp5LNMS5", "R2vl1McChzN/9BEn0vDdRqQYfltFnMCieXe/zKShTTE=", new Class[0]), new f11("kXv0ENGOypCSvw/QoVNHw70O+PaytBAWRDd5U4noknAjfuV1QTZ/52HgaGUZXFee", "O9fx1nhHvikvIrQ//tjUB0SSdZu8nQq/4KiqLm3acrQ=", Context.class, Integer.class), new f11("QC2inX2rVYlLyAvYmAXGTvbmRz6tw3/Dxo4VAeyxBtKEa41CBMsNZzZtM5Qczqdz", "65AIbr2mG+cwymkto1zLryK4Ep8XjueiX2SWmLe4Cqg=", Integer.class, Context.class, Boolean.class), new f11("vNyRaB4zU49iDzJI9btlnJqCQsi6E6aIS+iXWanlIyAREoli+vP8FFBlQwxQKV4e", "7M9jM0waRvG3HUTqX6pvU9vQVA2SV4G9z9f3c0DPHGQ=", Context.class), new f11("kp8zvMvDuQEKQNS9y60L+4ulOuSXv+Gk6pn9TnrpCuaFxVpyjSfXV6pt9nOPICn2", "djkiTpDogfg+tiYFCIXATRgDiw6fJVwJuIupmpwzg0M=", Context.class), new f11("c0TU4lHC6C/bYaxtEE8QAGFBQIOX7tyE0z3SjGdPT1bW1Qfj9M5EcfzuP8CVO/cl", "GjUHf8W4qgMpLi/PmWNPmz4KkSyD9W0awPw3Lg5XxT0=", MotionEvent.class, DisplayMetrics.class), new f11("pDhnvyaBDukinBXEI62QosMjGrhZA5oC5BLbshq7BPBaZdUQ+Zk6vmntKPHVJRvU", "qKXwzXGF9Ij9Y7Vc/UEAIoTV3WJcIgBae3Cihs9xPIc=", MotionEvent.class, DisplayMetrics.class), new f11("GURqWW4QG4REAys/dgFhV2rABuJukglkUpCWgGo2gA8o+tUa4gm5w5mbLTr1WVBG", "PM6sqImGl2uv8ekyTTAKbgbICIvsUCCuiaNt0GnSUZg=", List.class), new f11("dPrB1FLd/Bbo5RxKgSdvfibnIOv6FMtX1AY/D2kPsF68xRbDLjx5GOOKLLT66SVV", "W8iCLPrCMGpmWfg7tHbzyws4cx7ybwue/Yte0DtmBT8=", InputEvent.class, Context.class));
                nn1.c(b71VarI);
                return new e11(context, executorService, u01Var, d11Var, file, a41Var, bz0Var.g0(), b71VarI);
            case 9:
                return new k11((zd) ((ot1) this.f11541g).f11405a, (e11) this.f11536b.zzb(), (Map) ((ot1) this.f11542h).f11405a, (Context) this.f11538d.zzb(), (jz0) ((ot1) this.f11537c).f11405a, (bz0) this.f11539e.zzb(), (a41) this.f11540f.zzb());
            case 10:
                return new t21((j01) this.f11536b.zzb(), (l31) ((mt1) this.f11542h).zzb(), (g31) ((mt1) this.f11537c).zzb(), (p31) this.f11538d.zzb(), (a41) this.f11539e.zzb(), (bz0) this.f11540f.zzb(), (ExecutorService) this.f11541g.zzb());
            default:
                return new x21((Context) this.f11536b.zzb(), mt1.b((mt1) this.f11540f), (d31) ((mt1) this.f11541g).zzb(), (a41) this.f11538d.zzb(), (ExecutorService) this.f11539e.zzb(), (m21) ((mt1) this.f11542h).zzb(), (kw0) ((mt1) this.f11537c).zzb());
        }
    }

    public /* synthetic */ p60(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, Object obj, Object obj2, Object obj3, int i4) {
        this.f11535a = i4;
        this.f11536b = mt1Var;
        this.f11538d = mt1Var2;
        this.f11539e = mt1Var3;
        this.f11540f = mt1Var4;
        this.f11541g = (rt1) obj;
        this.f11542h = (rt1) obj2;
        this.f11537c = (rt1) obj3;
    }

    public p60(ot1 ot1Var, fx fxVar, rt1 rt1Var, mt1 mt1Var, mt1 mt1Var2, rt1 rt1Var2, mt1 mt1Var3) {
        this.f11535a = 2;
        this.f11539e = ot1Var;
        this.f11540f = fxVar;
        this.f11536b = rt1Var;
        this.f11541g = mt1Var;
        this.f11542h = mt1Var2;
        this.f11538d = rt1Var2;
        this.f11537c = mt1Var3;
    }

    public p60(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, dz0 dz0Var, ot1 ot1Var2) {
        this.f11535a = 7;
        this.f11536b = ot1Var;
        this.f11541g = mt1Var;
        this.f11538d = mt1Var2;
        this.f11539e = mt1Var3;
        this.f11542h = mt1Var4;
        this.f11537c = dz0Var;
        this.f11540f = ot1Var2;
    }

    public p60(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, ot1 ot1Var2, mt1 mt1Var4, mt1 mt1Var5) {
        this.f11535a = 11;
        this.f11536b = ot1Var;
        this.f11540f = mt1Var;
        this.f11541g = mt1Var2;
        this.f11538d = mt1Var3;
        this.f11539e = ot1Var2;
        this.f11542h = mt1Var4;
        this.f11537c = mt1Var5;
    }

    public p60(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4) {
        this.f11535a = 4;
        this.f11539e = ot1Var;
        this.f11536b = mt1Var;
        this.f11540f = ot1Var2;
        this.f11538d = ot1Var3;
        this.f11541g = mt1Var2;
        this.f11542h = mt1Var3;
        this.f11537c = mt1Var4;
    }

    public p60(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, ot1 ot1Var3, ot1 ot1Var4, ot1 ot1Var5, mt1 mt1Var2) {
        this.f11535a = 9;
        this.f11541g = ot1Var;
        this.f11536b = mt1Var;
        this.f11542h = ot1Var2;
        this.f11538d = ot1Var3;
        this.f11537c = ot1Var4;
        this.f11539e = ot1Var5;
        this.f11540f = mt1Var2;
    }

    public p60(ot1 ot1Var, mt1 mt1Var, rt1 rt1Var, mt1 mt1Var2, g70 g70Var, mt1 mt1Var3, mt1 mt1Var4) {
        this.f11535a = 1;
        this.f11538d = ot1Var;
        this.f11539e = mt1Var;
        this.f11536b = rt1Var;
        this.f11540f = mt1Var2;
        this.f11537c = g70Var;
        this.f11541g = mt1Var3;
        this.f11542h = mt1Var4;
    }

    public p60(ot1 ot1Var, ot1 ot1Var2, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, ot1 ot1Var3) {
        this.f11535a = 8;
        this.f11536b = ot1Var;
        this.f11538d = ot1Var2;
        this.f11539e = mt1Var;
        this.f11537c = mt1Var2;
        this.f11540f = mt1Var3;
        this.f11541g = mt1Var4;
        this.f11542h = ot1Var3;
    }

    public p60(ot1 ot1Var, ot1 ot1Var2, ot1 ot1Var3, mt1 mt1Var, mt1 mt1Var2, k20 k20Var, mt1 mt1Var3) {
        this.f11535a = 3;
        this.f11536b = ot1Var;
        this.f11540f = ot1Var2;
        this.f11541g = ot1Var3;
        this.f11542h = mt1Var;
        this.f11537c = mt1Var2;
        this.f11538d = k20Var;
        this.f11539e = mt1Var3;
    }

    public p60(rt1 rt1Var, g70 g70Var, rt1 rt1Var2, rt1 rt1Var3, rt1 rt1Var4, rt1 rt1Var5, rt1 rt1Var6) {
        this.f11535a = 0;
        this.f11536b = rt1Var;
        this.f11537c = g70Var;
        this.f11538d = rt1Var2;
        this.f11539e = rt1Var3;
        this.f11540f = rt1Var4;
        this.f11541g = rt1Var5;
        this.f11542h = rt1Var6;
    }
}
