package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bo0 implements ho0 {
    public static final on0 j = new on0(new JSONArray().toString(), new Bundle(), "");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ra1 f6626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f6627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jl0 f6628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f6629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rq0 f6630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hl0 f6631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ge0 f6632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final uf0 f6633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f6634i;

    public bo0(ra1 ra1Var, ScheduledExecutorService scheduledExecutorService, String str, jl0 jl0Var, Context context, rq0 rq0Var, hl0 hl0Var, ge0 ge0Var, uf0 uf0Var) {
        this.f6626a = ra1Var;
        this.f6627b = scheduledExecutorService;
        this.f6634i = str;
        this.f6628c = jl0Var;
        this.f6629d = context;
        this.f6630e = rq0Var;
        this.f6631f = hl0Var;
        this.f6632g = ge0Var;
        this.f6633h = uf0Var;
    }

    public final void a(ArrayList arrayList, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ml0 ml0Var = (ml0) ((Map.Entry) it.next()).getValue();
            String str = ml0Var.f10623a;
            Bundle bundle = this.f6630e.f12490d.I;
            arrayList.add(b(str, Collections.singletonList(ml0Var.f10627e), bundle != null ? bundle.getBundle(str) : null, ml0Var.f10624b, ml0Var.f10625c));
        }
    }

    public final ga1 b(String str, List list, Bundle bundle, boolean z2, boolean z8) {
        zn0 zn0Var = new zn0(this, str, list, bundle, z2, z8);
        ra1 ra1Var = this.f6626a;
        ga1 ga1VarS = ga1.s(r41.M(zn0Var, ra1Var));
        ul ulVar = yl.f15195s2;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            ga1VarS = (ga1) r41.R(ga1VarS, ((Long) rVar.f34169c.a(yl.f15078l2)).longValue(), TimeUnit.MILLISECONDS, this.f6627b);
        }
        return r41.N(ga1VarS, Throwable.class, new pp(str, 3), ra1Var);
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        rq0 rq0Var = this.f6630e;
        if (rq0Var.f12504s) {
            if (!Arrays.asList(((String) v7.r.f34166e.f34169c.a(yl.y2)).split(",")).contains(z7.e0.r(z7.e0.s(rq0Var.f12490d)))) {
                return r41.f(j);
            }
        }
        return r41.M(new tk0(this, 2), this.f6626a);
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        return 32;
    }
}
