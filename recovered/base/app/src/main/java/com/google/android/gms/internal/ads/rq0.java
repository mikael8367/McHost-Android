package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v7.y2 f12487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uq f12488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rl0 f12489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v7.b3 f12490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f12491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v7.e3 f12492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f12494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f12495i;
    public final xn j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v7.h3 f12496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12497l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s7.a f12498m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final s7.d f12499n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final v7.v0 f12500o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final r9 f12501p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f12502q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f12503r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f12504s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Bundle f12505t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicLong f12506u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f12507v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final JSONArray f12508w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final v7.y0 f12509x;

    public rq0(qq0 qq0Var) {
        this.f12492f = qq0Var.f12126b;
        this.f12493g = qq0Var.f12127c;
        this.f12509x = qq0Var.f12147x;
        v7.b3 b3Var = qq0Var.f12125a;
        this.f12491e = b3Var.Y;
        int i4 = b3Var.f34024a;
        long j = b3Var.f34025b;
        Bundle bundle = b3Var.f34026c;
        int i10 = b3Var.f34027d;
        List list = b3Var.f34028e;
        boolean z2 = b3Var.f34029f;
        int i11 = b3Var.C;
        boolean z8 = true;
        if (!b3Var.D && !qq0Var.f12129e) {
            z8 = false;
        }
        String str = b3Var.E;
        v7.x2 x2Var = b3Var.F;
        Location location = b3Var.G;
        String str2 = b3Var.H;
        Bundle bundle2 = b3Var.I;
        Bundle bundle3 = b3Var.J;
        List list2 = b3Var.K;
        String str3 = b3Var.L;
        String str4 = b3Var.M;
        boolean z10 = b3Var.N;
        v7.o0 o0Var = b3Var.O;
        int i12 = b3Var.P;
        String str5 = b3Var.Q;
        List list3 = b3Var.R;
        int iU = z7.d0.u(b3Var.S);
        v7.b3 b3Var2 = qq0Var.f12125a;
        v7.b3 b3Var3 = new v7.b3(i4, j, bundle, i10, list, z2, i11, z8, str, x2Var, location, str2, bundle2, bundle3, list2, str3, str4, z10, o0Var, i12, str5, list3, iU, b3Var2.T, b3Var2.U, b3Var2.V, b3Var2.W, b3Var2.X);
        this.f12490d = b3Var3;
        v7.y2 y2Var = qq0Var.f12128d;
        xn xnVar = null;
        if (y2Var == null) {
            xn xnVar2 = qq0Var.f12132h;
            y2Var = xnVar2 != null ? xnVar2.f14603f : null;
        }
        this.f12487a = y2Var;
        ArrayList arrayList = qq0Var.f12130f;
        this.f12494h = arrayList;
        this.f12495i = qq0Var.f12131g;
        if (arrayList != null && (xnVar = qq0Var.f12132h) == null) {
            xnVar = new xn(new s7.c(new s7.c()));
        }
        this.j = xnVar;
        this.f12496k = qq0Var.f12133i;
        this.f12497l = qq0Var.f12136m;
        this.f12498m = qq0Var.j;
        this.f12499n = qq0Var.f12134k;
        this.f12500o = qq0Var.f12135l;
        this.f12488b = qq0Var.f12137n;
        this.f12501p = new r9(qq0Var.f12138o);
        this.f12502q = qq0Var.f12139p;
        this.f12503r = qq0Var.f12140q;
        this.f12489c = qq0Var.f12141r;
        this.f12504s = qq0Var.f12142s;
        this.f12505t = qq0Var.f12143t;
        long j10 = b3Var3.W;
        this.f12506u = j10 != 0 ? new AtomicLong(j10) : qq0Var.f12144u;
        this.f12507v = qq0Var.f12145v;
        this.f12508w = qq0Var.f12146w;
    }

    public final boolean a() {
        return this.f12493g.matches((String) v7.r.f34166e.f34169c.a(yl.f15181r4));
    }
}
