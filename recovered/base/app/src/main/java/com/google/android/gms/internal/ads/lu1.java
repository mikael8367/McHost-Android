package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import io.github.ladysnake.pal.AbilitySource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lu1 {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc1 f10321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fl0 f10322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rl f10323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j51 f10324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j51 f10325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final pv0 f10326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Looper f10327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f10328i;
    public final a60 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f10329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final cw1 f10331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final bw1 f10332n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f10333o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f10334p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f10335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f10336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f10337s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f10338t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f10339u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10340v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f10341w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f10342x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f10343y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final gu1 f10344z;

    static {
        String str = zr0.f15760a;
        String strI = r41.i(Build.DEVICE);
        if (strI.contains("emulator") || strI.contains("emu64a") || strI.contains("emu64x") || strI.contains("generic")) {
            return;
        }
        strI.contains("vsoc");
    }

    public lu1(Context context, dl0 dl0Var) {
        fl0 fl0Var = new fl0(dl0Var, 16);
        rl rlVar = new rl(context, 4);
        xl xlVar = new xl(context, 2);
        en1 en1Var = en1.f7680b;
        pv0 pv0Var = new pv0(context);
        context.getClass();
        this.f10320a = context;
        this.f10322c = fl0Var;
        this.f10323d = rlVar;
        this.f10324e = xlVar;
        this.f10325f = en1Var;
        this.f10326g = pv0Var;
        String str = zr0.f15760a;
        Looper looperMyLooper = Looper.myLooper();
        this.f10327h = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.j = a60.f6143b;
        this.f10329k = 1;
        this.f10330l = true;
        this.f10331m = cw1.f7029c;
        this.f10332n = bw1.f6686b;
        this.f10344z = new gu1(zr0.u(20L), zr0.u(500L));
        this.f10321b = bc1.f6538c;
        this.f10333o = 500L;
        this.f10334p = WebViewScreenCapture.CACHE_TTL_MS;
        this.f10335q = 600000;
        this.f10336r = Integer.MAX_VALUE;
        this.f10337s = Integer.MAX_VALUE;
        this.f10338t = 600000;
        this.f10339u = true;
        this.f10341w = "";
        this.f10328i = AbilitySource.CONSUMABLE;
        if (Build.VERSION.SDK_INT >= 35) {
            int i4 = ju1.f9497a;
        }
        this.f10342x = true;
        this.f10343y = true;
    }
}
