package com.google.android.gms.internal.ads;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k1 f12202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f12203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q1 f12204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f12205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u0 f12206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Surface f12207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jy1 f12208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f12209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x1 f12210i;
    public Executor j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i1 f12211k;

    public r0(k1 k1Var, l1 l1Var, bc1 bc1Var) {
        this.f12202a = k1Var;
        this.f12203b = l1Var;
        k1Var.f9604h = bc1Var;
        u0 u0Var = new u0(new wy0(k1Var, 1));
        this.f12206e = u0Var;
        this.f12204c = new q1(new oa0(this), k1Var, l1Var, u0Var);
        this.f12205d = new ArrayDeque();
        this.f12208g = new jy1(new nx1());
        this.f12209h = -9223372036854775807L;
        this.f12210i = x1.f14381a;
        this.j = o0.f11070a;
        this.f12211k = p0.f11453b;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean F(boolean z2) {
        return this.f12202a.d(z2);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void S(boolean z2) {
        if (z2) {
            k1 k1Var = this.f12202a;
            k1Var.f9598b.a();
            k1Var.f9601e = -9223372036854775807L;
            k1Var.f9600d = Math.min(k1Var.f9600d, 1);
            k1Var.j = false;
            k1Var.f9606k = -9223372036854775807L;
            k1Var.f9607l = -9223372036854775807L;
            k1Var.f9608m = -9223372036854775807L;
            k1Var.f9609n = -9223372036854775807L;
        }
        this.f12203b.c();
        q1 q1Var = this.f12204c;
        b2 b2Var = q1Var.f11825e;
        b2Var.f6412b = 0;
        b2Var.f6413c = -1;
        b2Var.f6414d = 0;
        q1Var.f11828h = -9223372036854775807L;
        q1Var.f11829i = -9223372036854775807L;
        q1Var.j = -9223372036854775807L;
        bi.b bVar = q1Var.f11824d;
        if (bVar.n() > 0) {
            iz.l(bVar.n() > 0);
            while (bVar.n() > 1) {
                bVar.o();
            }
            Object objO = bVar.o();
            objO.getClass();
            q1Var.f11831l = ((Long) objO).longValue();
        }
        bi.b bVar2 = q1Var.f11823c;
        if (bVar2.n() > 0) {
            iz.l(bVar2.n() > 0);
            while (bVar2.n() > 1) {
                bVar2.o();
            }
            Object objO2 = bVar2.o();
            objO2.getClass();
            bVar2.m(0L, (sr) objO2);
        }
        this.f12205d.clear();
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void T(float f10) {
        this.f12202a.f(f10);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean U(long j, x0 x0Var) {
        this.f12205d.add(x0Var);
        q1 q1Var = this.f12204c;
        b2 b2Var = q1Var.f11825e;
        int i4 = b2Var.f6414d;
        long[] jArr = (long[]) b2Var.f6416f;
        int length = jArr.length;
        if (i4 == length) {
            int i10 = length + length;
            if (i10 < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[i10];
            int i11 = b2Var.f6412b;
            int i12 = length - i11;
            System.arraycopy(jArr, i11, jArr2, 0, i12);
            System.arraycopy((long[]) b2Var.f6416f, 0, jArr2, i12, i11);
            b2Var.f6412b = 0;
            b2Var.f6413c = b2Var.f6414d - 1;
            b2Var.f6416f = jArr2;
            b2Var.f6415e = i10 - 1;
            jArr = jArr2;
        }
        int i13 = (b2Var.f6413c + 1) & b2Var.f6415e;
        b2Var.f6413c = i13;
        jArr[i13] = j;
        b2Var.f6414d++;
        q1Var.f11828h = j;
        q1Var.j = -9223372036854775807L;
        this.j.execute(new g(this, 2));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void V(long j, long j10) throws y1 {
        try {
            this.f12204c.a(j, j10);
        } catch (ku1 e10) {
            throw new y1(e10, this.f12208g);
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void W(int i4) {
        p1 p1Var = this.f12202a.f9598b;
        if (p1Var.f11481i == i4) {
            return;
        }
        p1Var.f11481i = i4;
        p1Var.b(true);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void X(w0 w0Var) {
        this.f12210i = w0Var;
        this.j = da1.f7227a;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void Y(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void Z(i1 i1Var) {
        this.f12211k = i1Var;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void a() {
        this.f12207f = null;
        this.f12202a.c(null);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void a0(boolean z2) {
        this.f12202a.getClass();
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void b0(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void c0(jy1 jy1Var, long j, int i4, List list) {
        iz.N(list.isEmpty());
        int i10 = jy1Var.f9567v;
        int i11 = jy1Var.f9568w;
        jy1 jy1Var2 = this.f12208g;
        int i12 = jy1Var2.f9567v;
        q1 q1Var = this.f12204c;
        if (i10 != i12 || i11 != jy1Var2.f9568w) {
            long j10 = q1Var.f11828h;
            q1Var.f11823c.m(j10 == -9223372036854775807L ? 0L : j10 + 1, new sr(1.0f, i10, i11));
        }
        float f10 = jy1Var.f9571z;
        if (f10 != this.f12208g.f9571z) {
            u0 u0Var = this.f12206e;
            u0Var.f13392f = f10;
            u0Var.f13387a.a();
            u0Var.f13388b.a();
            u0Var.f13389c = false;
            u0Var.f13390d = -9223372036854775807L;
            u0Var.f13391e = 0;
            u0Var.c();
        }
        this.f12208g = jy1Var;
        if (j != this.f12209h) {
            if (q1Var.f11825e.f6414d == 0) {
                q1Var.f11821a.a(i4);
                q1Var.f11831l = j;
            } else {
                bi.b bVar = q1Var.f11824d;
                long j11 = q1Var.f11828h;
                bVar.m(j11 == -9223372036854775807L ? -4611686018427387904L : j11 + 1, Long.valueOf(j));
            }
            this.f12209h = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void d0(Surface surface, jn0 jn0Var) {
        this.f12207f = surface;
        this.f12202a.c(surface);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean e0(jy1 jy1Var) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void i() {
        k1 k1Var = this.f12202a;
        if (k1Var.f9600d == 0) {
            k1Var.f9600d = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zza() {
        this.f12203b.c();
        this.f12202a.b();
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zzb() {
        this.f12203b.c();
        k1 k1Var = this.f12202a;
        k1Var.f9599c = false;
        p1 p1Var = k1Var.f9598b;
        p1Var.f11476d = false;
        m1 m1Var = p1Var.f11475c;
        if (m1Var != null) {
            m1Var.b();
        }
        p1Var.c();
        k1Var.f9606k = -9223372036854775807L;
        k1Var.f9607l = -9223372036854775807L;
        k1Var.f9608m = -9223372036854775807L;
        k1Var.f9609n = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean zze() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zzf() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zzi() {
        q1 q1Var = this.f12204c;
        long j = q1Var.f11828h;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            q1Var.f11828h = Long.MIN_VALUE;
            q1Var.f11829i = Long.MIN_VALUE;
        }
        q1Var.j = j;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean zzj() {
        q1 q1Var = this.f12204c;
        long j = q1Var.j;
        return j != -9223372036854775807L && q1Var.f11829i == j;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final Surface zzk() {
        Surface surface = this.f12207f;
        surface.getClass();
        return surface;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void o() {
    }
}
