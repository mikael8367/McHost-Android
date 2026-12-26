package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.g f9834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t5 f9835f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9842n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f9836g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f9837h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f9838i = new ArrayList();
    public final ArrayList j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9839k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9840l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9841m = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f9843o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f9844p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f9845q = "";

    public ki(int i4, int i10, int i11, int i12, int i13, int i14, int i15, boolean z2) {
        this.f9830a = i4;
        this.f9831b = i10;
        this.f9832c = i11;
        this.f9833d = z2;
        this.f9834e = new a8.g(i12);
        t5 t5Var = new t5();
        t5Var.f13112a = i13;
        i14 = (i14 > 64 || i14 < 0) ? 64 : i14;
        if (i15 <= 0) {
            t5Var.f13113b = 1;
        } else {
            t5Var.f13113b = i15;
        }
        t5Var.f13114c = new ti(i14);
        this.f9835f = t5Var;
    }

    public static final String d(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            sb2.append((String) arrayList.get(i4));
            sb2.append(' ');
            i4++;
            if (sb2.length() > 100) {
                break;
            }
        }
        sb2.deleteCharAt(sb2.length() - 1);
        String string = sb2.toString();
        return string.length() < 100 ? string : string.substring(0, 100);
    }

    public final void a(String str, boolean z2, float f10, float f11, float f12, float f13) {
        c(str, z2, f10, f11, f12, f13);
        synchronized (this.f9836g) {
            try {
                if (this.f9841m < 0) {
                    int i4 = z7.z.f37050b;
                    a8.m.a("ActivityContent: negative number of WebViews.");
                }
                b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        synchronized (this.f9836g) {
            try {
                int i4 = this.f9839k;
                int i10 = this.f9840l;
                int i11 = this.f9831b;
                if (!this.f9833d) {
                    i11 = (i10 * i11) + (i4 * this.f9830a);
                }
                if (i11 > this.f9842n) {
                    this.f9842n = i11;
                    u7.k kVar = u7.k.C;
                    if (!kVar.f33314h.g().l()) {
                        a8.g gVar = this.f9834e;
                        this.f9843o = gVar.k(this.f9837h);
                        this.f9844p = gVar.k(this.f9838i);
                    }
                    if (!kVar.f33314h.g().m()) {
                        this.f9845q = this.f9835f.a(this.f9838i, this.j);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(String str, boolean z2, float f10, float f11, float f12, float f13) {
        if (str != null) {
            if (str.length() < this.f9832c) {
                return;
            }
            synchronized (this.f9836g) {
                try {
                    this.f9837h.add(str);
                    this.f9839k += str.length();
                    if (z2) {
                        ArrayList arrayList = this.f9838i;
                        arrayList.add(str);
                        this.j.add(new pi(f10, f11, f12, f13, arrayList.size() - 1));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ki)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((ki) obj).f9843o;
        return str != null && str.equals(this.f9843o);
    }

    public final int hashCode() {
        return this.f9843o.hashCode();
    }

    public final String toString() {
        int i4 = this.f9840l;
        int i10 = this.f9842n;
        int i11 = this.f9839k;
        String strD = d(this.f9837h);
        String strD2 = d(this.f9838i);
        String str = this.f9843o;
        String str2 = this.f9844p;
        String str3 = this.f9845q;
        int length = String.valueOf(i4).length();
        int length2 = String.valueOf(i10).length();
        int length3 = String.valueOf(i11).length();
        int length4 = String.valueOf(strD).length();
        int length5 = String.valueOf(strD2).length();
        int length6 = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(a4.a.b(length + 32 + length2 + 14 + length3 + 8 + length4 + 14 + length5 + 12 + length6, 20, String.valueOf(str2).length(), 32, String.valueOf(str3).length()));
        a4.a.t(sb2, "ActivityContent fetchId: ", i4, " score:", i10);
        sb2.append(" total_length:");
        sb2.append(i11);
        sb2.append("\n text: ");
        sb2.append(strD);
        a4.a.u(sb2, "\n viewableText", strD2, "\n signture: ", str);
        return s.f0.q(sb2, "\n viewableSignture: ", str2, "\n viewableSignatureForVertical: ", str3);
    }
}
