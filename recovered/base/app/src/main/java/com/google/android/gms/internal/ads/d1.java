package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d1 implements z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v61 f7100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public jy1 f7101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f7105f;

    public d1(h1 h1Var, Context context) {
        this.f7105f = h1Var;
        zr0.l(context);
        s61 s61Var = v61.f13811b;
        this.f7100a = r71.f12346e;
        this.f7103d = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean F(boolean z2) {
        this.f7105f.f8492e.f12202a.getClass();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void S(boolean z2) {
        this.f7103d = -9223372036854775807L;
        h1 h1Var = this.f7105f;
        if (h1Var.f8500n == 1) {
            h1Var.f8499m++;
            h1Var.f8492e.S(z2);
            while (h1Var.j.n() > 1) {
                h1Var.j.o();
            }
            if (h1Var.j.n() == 1) {
                ((g1) h1Var.j.o()).getClass();
                throw null;
            }
            h1Var.f8501o = -9223372036854775807L;
            aq0 aq0Var = h1Var.f8497k;
            aq0Var.getClass();
            aq0Var.g(new g(h1Var, 3));
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void T(float f10) {
        h1 h1Var = this.f7105f;
        h1Var.f8496i.b(f10);
        h1Var.f8492e.T(f10);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean U(long j, x0 x0Var) {
        int i4;
        iz.N(false);
        long j10 = j + this.f7102c;
        h1 h1Var = this.f7105f;
        l1 l1Var = h1Var.f8496i;
        long j11 = l1Var.f10004a;
        long j12 = j11 == -9223372036854775807L ? -9223372036854775807L : (long) (((j10 - j11) * l1Var.f10006c) + l1Var.f10005b);
        if (j12 != -9223372036854775807L && j12 < h1Var.f8495h && (i4 = this.f7104e) < 2) {
            this.f7104e = i4 + 1;
            x0Var.a();
            return true;
        }
        int i10 = h1Var.f8502p;
        if (i10 == -1 || i10 != 0) {
            return false;
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void V(long j, long j10) throws y1 {
        this.f7105f.f8492e.V(j + this.f7102c, j10);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void W(int i4) {
        this.f7105f.f8492e.W(i4);
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void Y(List list) {
        if (this.f7100a.equals(list)) {
            return;
        }
        this.f7100a = v61.n(list);
        jy1 jy1Var = this.f7101b;
        if (jy1Var == null) {
            return;
        }
        nx1 nx1Var = new nx1(jy1Var);
        bm1 bm1Var = jy1Var.F;
        if (bm1Var == null || !bm1Var.d()) {
            bm1Var = bm1.f6596h;
        }
        nx1Var.E = bm1Var;
        nx1Var.b();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void Z(i1 i1Var) {
        this.f7105f.f8492e.f12211k = i1Var;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void a() {
        h1 h1Var = this.f7105f;
        h1Var.getClass();
        jn0.f9445c.getClass();
        h1Var.f8498l = null;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void a0(boolean z2) {
        h1 h1Var = this.f7105f;
        if (h1Var.f8491d) {
            h1Var.f8492e.f12202a.getClass();
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void b0(long j) {
        this.f7102c = j;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void c0(jy1 jy1Var, long j, int i4, List list) {
        iz.N(false);
        this.f7100a = v61.n(list);
        this.f7101b = jy1Var;
        this.f7105f.getClass();
        nx1 nx1Var = new nx1(jy1Var);
        bm1 bm1Var = jy1Var.F;
        if (bm1Var == null || !bm1Var.d()) {
            bm1Var = bm1.f6596h;
        }
        nx1Var.E = bm1Var;
        nx1Var.b();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void d0(Surface surface, jn0 jn0Var) {
        h1 h1Var = this.f7105f;
        Pair pair = h1Var.f8498l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((jn0) h1Var.f8498l.second).equals(jn0Var)) {
            return;
        }
        h1Var.f8498l = Pair.create(surface, jn0Var);
        jn0Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0044 A[Catch: sd0 -> 0x0036, TryCatch #0 {sd0 -> 0x0036, blocks: (B:12:0x001d, B:15:0x0026, B:18:0x002e, B:26:0x003e, B:29:0x0044, B:31:0x0048, B:38:0x005b, B:41:0x0062, B:46:0x0086, B:36:0x0053), top: B:51:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0053 A[Catch: sd0 -> 0x0036, TryCatch #0 {sd0 -> 0x0036, blocks: (B:12:0x001d, B:15:0x0026, B:18:0x002e, B:26:0x003e, B:29:0x0044, B:31:0x0048, B:38:0x005b, B:41:0x0062, B:46:0x0086, B:36:0x0053), top: B:51:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086 A[Catch: sd0 -> 0x0036, TRY_LEAVE, TryCatch #0 {sd0 -> 0x0036, blocks: (B:12:0x001d, B:15:0x0026, B:18:0x002e, B:26:0x003e, B:29:0x0044, B:31:0x0048, B:38:0x005b, B:41:0x0062, B:46:0x0086, B:36:0x0053), top: B:51:0x001d }] */
    @Override // com.google.android.gms.internal.ads.z1
    public final boolean e0(jy1 jy1Var) throws y1 {
        h1 h1Var = this.f7105f;
        boolean z2 = false;
        boolean zF = true;
        iz.N(h1Var.f8500n == 0);
        bm1 bm1Var = jy1Var.F;
        if (bm1Var == null || !bm1Var.d()) {
            bm1Var = bm1.f6596h;
        }
        try {
            int i4 = bm1Var.f6599c;
            if (i4 != 7) {
                if (i4 == 6) {
                    if (Build.VERSION.SDK_INT >= 33 && hf1.F("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        z2 = true;
                    }
                    zF = z2;
                } else if (i4 == 7) {
                    zF = hf1.F("EGL_EXT_gl_colorspace_bt2020_hlg");
                }
                if (zF && Build.VERSION.SDK_INT >= 29) {
                    String str = zr0.f15760a;
                    Locale locale = Locale.US;
                    yv0.A("PlaybackVidGraphWrapper", "Color transfer " + i4 + " is not supported. Falling back to OpenGl tone mapping.");
                    bm1 bm1Var2 = bm1.f6596h;
                } else if (i4 != 2 || i4 == 10) {
                    bm1 bm1Var3 = bm1.f6596h;
                }
            } else {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 34) {
                    if (!(i10 >= 33 && hf1.F("EGL_EXT_gl_colorspace_bt2020_pq"))) {
                    }
                }
                i4 = 7;
                if (i4 == 6) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        z2 = true;
                    }
                    zF = z2;
                } else if (i4 == 7) {
                    zF = hf1.F("EGL_EXT_gl_colorspace_bt2020_hlg");
                }
                if (zF) {
                    if (i4 != 2) {
                        bm1 bm1Var4 = bm1.f6596h;
                    } else {
                        bm1 bm1Var5 = bm1.f6596h;
                    }
                } else if (i4 != 2) {
                    bm1 bm1Var6 = bm1.f6596h;
                } else {
                    bm1 bm1Var7 = bm1.f6596h;
                }
            }
            bc1 bc1Var = h1Var.f8493f;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            h1Var.f8497k = bc1Var.r(looperMyLooper, null);
            h1Var.f8489b.a();
            throw null;
        } catch (sd0 e10) {
            throw new y1(e10, jy1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void i() {
        h1 h1Var = this.f7105f;
        if (h1Var.j.n() == 0) {
            h1Var.f8492e.i();
            return;
        }
        bi.b bVar = new bi.b(5, (byte) 0);
        if (h1Var.j.n() <= 0) {
            h1Var.j = bVar;
        } else {
            ((g1) h1Var.j.o()).getClass();
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void o() {
        h1 h1Var = this.f7105f;
        if (h1Var.f8500n == 2) {
            return;
        }
        aq0 aq0Var = h1Var.f8497k;
        if (aq0Var != null) {
            aq0Var.f6314a.removeCallbacksAndMessages(null);
        }
        h1Var.f8498l = null;
        h1Var.f8500n = 2;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zza() {
        h1 h1Var = this.f7105f;
        if (h1Var.f8491d) {
            h1Var.f8492e.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zzb() {
        h1 h1Var = this.f7105f;
        if (h1Var.f8491d) {
            h1Var.f8492e.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zzi() {
        long j = this.f7103d;
        h1 h1Var = this.f7105f;
        h1Var.getClass();
        if (h1Var.f8501o >= j) {
            h1Var.f8492e.zzi();
        }
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final boolean zzj() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final Surface zzk() {
        iz.N(false);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.z1
    public final void X(w0 w0Var) {
    }
}
