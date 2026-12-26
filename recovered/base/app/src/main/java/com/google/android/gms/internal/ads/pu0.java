package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.ClientApi;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f11741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f11742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yr0 f11743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ClientApi f11744e = new ClientApi();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final zq0 f11745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b9.a f11746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final au0 f11747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final fl0 f11748i;

    public pu0(Context context, a8.a aVar, ScheduledExecutorService scheduledExecutorService, yr0 yr0Var, zq0 zq0Var, b9.a aVar2, au0 au0Var, fl0 fl0Var) {
        this.f11740a = context;
        this.f11741b = aVar;
        this.f11742c = scheduledExecutorService;
        this.f11743d = yr0Var;
        this.f11746g = aVar2;
        this.f11745f = zq0Var;
        this.f11747h = au0Var;
        this.f11748i = fl0Var;
    }

    public final du0 a(v7.v2 v2Var, v7.p0 p0Var) {
        p7.a aVarA = p7.a.a(v2Var.f34175b);
        if (aVarA == null) {
            return null;
        }
        int iOrdinal = aVarA.ordinal();
        Context context = this.f11740a;
        a8.a aVar = this.f11741b;
        if (iOrdinal == 1) {
            return new du0(this.f11744e, context, aVar.f276c, this.f11745f, v2Var, p0Var, this.f11742c, this.f11743d, b(), this.f11746g, 1);
        }
        if (iOrdinal == 2) {
            return new du0(this.f11744e, context, aVar.f276c, this.f11745f, v2Var, p0Var, this.f11742c, this.f11743d, b(), this.f11746g, 2);
        }
        if (iOrdinal != 5) {
            return null;
        }
        return new du0(this.f11744e, context, aVar.f276c, this.f11745f, v2Var, p0Var, this.f11742c, this.f11743d, b(), this.f11746g, 0);
    }

    public final eu0 b() {
        ul ulVar = yl.J;
        v7.r rVar = v7.r.f34166e;
        return new eu0(((Long) rVar.f34169c.a(ulVar)).longValue(), ((Long) rVar.f34169c.a(yl.K)).longValue(), this.f11746g, this.f11748i);
    }
}
