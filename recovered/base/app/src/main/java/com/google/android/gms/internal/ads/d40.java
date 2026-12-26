package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d40 implements f20 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f7127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f7128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j00 f7129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j00 f7130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j00 f7131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j00 f7132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7133i;
    public u30 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ByteBuffer f7134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ByteBuffer f7135l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f7136m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f7137n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7138o;

    @Override // com.google.android.gms.internal.ads.f20
    public final long a(long j) {
        if (this.f7137n < 1024) {
            return (long) (j / ((double) this.f7127c));
        }
        long j10 = this.f7136m;
        u30 u30Var = this.j;
        u30Var.getClass();
        long jZza = j10 - ((long) (u30Var.f13461i.zza() * (u30Var.j * u30Var.f13454b)));
        int i4 = this.f7132h.f9234a;
        int i10 = this.f7131g.f9234a;
        return i4 == i10 ? zr0.w(j, this.f7137n, jZza, RoundingMode.DOWN) : zr0.w(j, this.f7137n * ((long) i10), jZza * ((long) i4), RoundingMode.DOWN);
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            u30 u30Var = this.j;
            u30Var.getClass();
            this.f7136m += (long) byteBuffer.remaining();
            i30 i30Var = u30Var.f13461i;
            int iRemaining = byteBuffer.remaining();
            int iZza = iRemaining / (i30Var.zza() * u30Var.f13454b);
            i30Var.b(iZza);
            i30Var.i(iRemaining, byteBuffer);
            u30Var.j += iZza;
            u30Var.b();
        }
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final j00 c(j00 j00Var) throws t10 {
        int i4 = j00Var.f9236c;
        if (i4 != 2 && i4 != 4) {
            throw new t10("Unhandled input format:", j00Var);
        }
        int i10 = this.f7126b;
        if (i10 == -1) {
            i10 = j00Var.f9234a;
        }
        this.f7129e = j00Var;
        j00 j00Var2 = new j00(i10, j00Var.f9235b, i4);
        this.f7130f = j00Var2;
        this.f7133i = true;
        return j00Var2;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void d(i10 i10Var) {
        if (zzc()) {
            j00 j00Var = this.f7129e;
            this.f7131g = j00Var;
            j00 j00Var2 = this.f7130f;
            this.f7132h = j00Var2;
            if (this.f7133i) {
                this.j = new u30(j00Var.f9234a, j00Var.f9235b, this.f7127c, this.f7128d, j00Var2.f9234a, j00Var.f9236c == 4);
            } else {
                u30 u30Var = this.j;
                if (u30Var != null) {
                    u30Var.j = 0;
                    u30Var.f13462k = 0;
                    u30Var.f13463l = 0;
                    u30Var.f13464m = 0;
                    u30Var.f13465n = 0;
                    u30Var.f13466o = 0;
                    u30Var.f13467p = 0;
                    u30Var.f13468q = 0.0d;
                    u30Var.f13461i.zzg();
                }
            }
        }
        this.f7135l = f20.f7832a;
        this.f7136m = 0L;
        this.f7137n = 0L;
        this.f7138o = false;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final boolean zzc() {
        if (this.f7130f.f9234a != -1) {
            return Math.abs(this.f7127c + (-1.0f)) >= 1.0E-4f || Math.abs(this.f7128d + (-1.0f)) >= 1.0E-4f || this.f7130f.f9234a != this.f7129e.f9234a;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void zze() {
        u30 u30Var = this.j;
        if (u30Var != null) {
            int i4 = u30Var.j;
            int i10 = u30Var.f13466o;
            int i11 = u30Var.f13462k;
            float f10 = u30Var.f13455c;
            float f11 = u30Var.f13456d;
            int i12 = i11 + ((int) ((((((((double) (i4 - i10)) / ((double) (f10 / f11))) + ((double) i10)) + u30Var.f13468q) + ((double) u30Var.f13463l)) / ((double) (u30Var.f13457e * f11))) + 0.5d));
            u30Var.f13468q = 0.0d;
            int i13 = u30Var.f13460h;
            int i14 = i13 + i13;
            i30 i30Var = u30Var.f13461i;
            i30Var.b(i4 + i14);
            i30Var.j(i4 * u30Var.f13454b, i14);
            u30Var.j += i14;
            u30Var.b();
            if (u30Var.f13462k > i12) {
                u30Var.f13462k = Math.max(i12, 0);
            }
            u30Var.j = 0;
            u30Var.f13466o = 0;
            u30Var.f13463l = 0;
        }
        this.f7138o = true;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final ByteBuffer zzf() {
        u30 u30Var = this.j;
        if (u30Var != null) {
            i30 i30Var = u30Var.f13461i;
            int i4 = u30Var.f13454b;
            iz.N(u30Var.f13462k >= 0);
            int iZza = i30Var.zza() * u30Var.f13462k * i4;
            if (iZza > 0) {
                if (this.f7134k.capacity() < iZza) {
                    this.f7134k = ByteBuffer.allocateDirect(iZza).order(ByteOrder.nativeOrder());
                } else {
                    this.f7134k.clear();
                }
                ByteBuffer byteBuffer = this.f7134k;
                iz.N(u30Var.f13462k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (i30Var.zza() * i4), u30Var.f13462k);
                i30Var.l(iMin, byteBuffer);
                u30Var.f13462k -= iMin;
                System.arraycopy(i30Var.a(), iMin * i4, i30Var.a(), 0, u30Var.f13462k * i4);
                this.f7134k.flip();
                this.f7137n += (long) iZza;
                this.f7135l = this.f7134k;
            }
        }
        ByteBuffer byteBuffer2 = this.f7135l;
        this.f7135l = f20.f7832a;
        return byteBuffer2;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final boolean zzg() {
        if (this.f7138o) {
            u30 u30Var = this.j;
            if (u30Var != null) {
                iz.N(u30Var.f13462k >= 0);
                if (u30Var.f13461i.zza() * u30Var.f13462k * u30Var.f13454b != 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.f20
    public final void zzj() {
        this.f7127c = 1.0f;
        this.f7128d = 1.0f;
        j00 j00Var = j00.f9233e;
        this.f7129e = j00Var;
        this.f7130f = j00Var;
        this.f7131g = j00Var;
        this.f7132h = j00Var;
        ByteBuffer byteBuffer = f20.f7832a;
        this.f7134k = byteBuffer;
        this.f7135l = byteBuffer;
        this.f7126b = -1;
        this.f7133i = false;
        this.j = null;
        this.f7136m = 0L;
        this.f7137n = 0L;
        this.f7138o = false;
    }
}
