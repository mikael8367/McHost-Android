package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f1 f8489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseArray f8490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r0 f8492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bc1 f8493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArraySet f8494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f8495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l1 f8496i;
    public bi.b j = new bi.b(5, (byte) 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public aq0 f8497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Pair f8498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f8501o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8502p;

    public h1(c1 c1Var) {
        this.f8488a = c1Var.f6737a;
        f1 f1Var = c1Var.f6739c;
        f1Var.getClass();
        this.f8489b = f1Var;
        this.f8490c = new SparseArray();
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        this.f8491d = c1Var.f6740d;
        bc1 bc1Var = c1Var.f6741e;
        this.f8493f = bc1Var;
        this.f8495h = -c1Var.f6743g;
        l1 l1Var = c1Var.f6744h;
        this.f8496i = l1Var;
        this.f8492e = new r0(c1Var.f6738b, l1Var, bc1Var);
        this.f8494g = new CopyOnWriteArraySet();
        new jy1(new nx1());
        this.f8501o = -9223372036854775807L;
        this.f8502p = -1;
        this.f8500n = 0;
    }
}
