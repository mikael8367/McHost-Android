package com.google.android.gms.internal.ads;

import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10490e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f10496l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Layout.Alignment f10499o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Layout.Alignment f10500p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h8 f10502r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f10504t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f10505u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f10506v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10491f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10492g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10493h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10494i = -1;
    public int j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10497m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10498n = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f10501q = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f10503s = Float.MAX_VALUE;

    public final String a() {
        return this.f10504t;
    }

    public final String b() {
        return this.f10505u;
    }

    public final String c() {
        return this.f10506v;
    }

    public final void d(m8 m8Var) {
        int i4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (m8Var != null) {
            if (!this.f10488c && m8Var.f10488c) {
                this.f10487b = m8Var.f10487b;
                this.f10488c = true;
            }
            if (this.f10493h == -1) {
                this.f10493h = m8Var.f10493h;
            }
            if (this.f10494i == -1) {
                this.f10494i = m8Var.f10494i;
            }
            if (this.f10486a == null && (str = m8Var.f10486a) != null) {
                this.f10486a = str;
            }
            if (this.f10491f == -1) {
                this.f10491f = m8Var.f10491f;
            }
            if (this.f10492g == -1) {
                this.f10492g = m8Var.f10492g;
            }
            if (this.f10498n == -1) {
                this.f10498n = m8Var.f10498n;
            }
            if (this.f10499o == null && (alignment2 = m8Var.f10499o) != null) {
                this.f10499o = alignment2;
            }
            if (this.f10500p == null && (alignment = m8Var.f10500p) != null) {
                this.f10500p = alignment;
            }
            if (this.f10501q == -1) {
                this.f10501q = m8Var.f10501q;
            }
            if (this.j == -1) {
                this.j = m8Var.j;
                this.f10495k = m8Var.f10495k;
            }
            if (this.f10502r == null) {
                this.f10502r = m8Var.f10502r;
            }
            if (this.f10503s == Float.MAX_VALUE) {
                this.f10503s = m8Var.f10503s;
            }
            if (this.f10504t == null) {
                this.f10504t = m8Var.f10504t;
            }
            if (this.f10505u == null) {
                this.f10505u = m8Var.f10505u;
            }
            if (this.f10506v == null) {
                this.f10506v = m8Var.f10506v;
            }
            if (!this.f10490e && m8Var.f10490e) {
                this.f10489d = m8Var.f10489d;
                this.f10490e = true;
            }
            if (this.f10497m != -1 || (i4 = m8Var.f10497m) == -1) {
                return;
            }
            this.f10497m = i4;
        }
    }

    public final String e() {
        return this.f10496l;
    }
}
