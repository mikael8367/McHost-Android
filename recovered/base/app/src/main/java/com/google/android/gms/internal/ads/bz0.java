package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bz0 extends fp1 {
    private static final bz0 zzH;
    private boolean zzC;
    private boolean zzF;
    private boolean zzG;
    private int zza;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private int zzh;
    private fz0 zzj;
    private boolean zzk;
    private hz0 zzn;
    private int zzc = 1;
    private boolean zzd = true;
    private String zzg = "unknown_host";
    private boolean zzi = true;
    private long zzl = 100;
    private long zzm = WebViewScreenCapture.CACHE_TTL_MS;
    private long zzo = 10;
    private long zzp = 100;
    private long zzu = 20000;
    private String zzv = "";
    private String zzw = "";
    private long zzx = 500;
    private long zzy = 3000;
    private boolean zzz = true;
    private boolean zzA = true;
    private boolean zzB = true;
    private boolean zzD = true;
    private boolean zzE = true;

    static {
        bz0 bz0Var = new bz0();
        zzH = bz0Var;
        fp1.t(bz0.class, bz0Var);
    }

    public static az0 p0() {
        return (az0) zzH.p();
    }

    public final /* synthetic */ void A(boolean z2) {
        this.zza |= 8;
        this.zze = z2;
    }

    public final /* synthetic */ void B(boolean z2) {
        this.zza |= 16;
        this.zzf = z2;
    }

    public final /* synthetic */ void C(String str) {
        Objects.requireNonNull(str);
        this.zza |= 32;
        this.zzg = str;
    }

    public final /* synthetic */ void D(fz0 fz0Var) {
        this.zzj = fz0Var;
        this.zza |= 256;
    }

    public final /* synthetic */ void E(long j) {
        this.zza |= 1024;
        this.zzl = j;
    }

    public final /* synthetic */ void F(long j) {
        this.zza |= 2048;
        this.zzm = j;
    }

    public final /* synthetic */ void G(hz0 hz0Var) {
        this.zzn = hz0Var;
        this.zza |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
    }

    public final /* synthetic */ void H(long j) {
        this.zza |= 524288;
        this.zzy = j;
    }

    public final /* synthetic */ void I(boolean z2) {
        this.zza |= 1048576;
        this.zzz = z2;
    }

    public final /* synthetic */ void J(boolean z2) {
        this.zza |= 16777216;
        this.zzD = z2;
    }

    public final /* synthetic */ void K(boolean z2) {
        this.zza |= 33554432;
        this.zzE = z2;
    }

    public final int L() {
        int iB = iz.b(this.zzb);
        if (iB == 0) {
            return 1;
        }
        return iB;
    }

    public final int M() {
        int iB = iz.b(this.zzc);
        if (iB == 0) {
            return 2;
        }
        return iB;
    }

    public final int N() {
        int i4;
        switch (this.zzh) {
            case 0:
                i4 = 2;
                break;
            case 1:
                i4 = 3;
                break;
            case 2:
                i4 = 4;
                break;
            case 3:
                i4 = 5;
                break;
            case 4:
                i4 = 6;
                break;
            case 5:
                i4 = 7;
                break;
            case 6:
                i4 = 8;
                break;
            default:
                i4 = 0;
                break;
        }
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    public final /* synthetic */ void O(int i4) {
        this.zzb = i4 - 1;
        this.zza |= 1;
    }

    public final /* synthetic */ void P(int i4) {
        this.zzc = i4 - 1;
        this.zza |= 2;
    }

    public final /* synthetic */ void Q(int i4) {
        this.zzh = 1;
        this.zza |= 64;
    }

    public final boolean R() {
        return this.zzd;
    }

    public final boolean S() {
        return this.zze;
    }

    public final boolean T() {
        return this.zzf;
    }

    public final String U() {
        return this.zzg;
    }

    public final boolean V() {
        return this.zzi;
    }

    public final fz0 W() {
        fz0 fz0Var = this.zzj;
        return fz0Var == null ? fz0.E() : fz0Var;
    }

    public final boolean X() {
        return this.zzk;
    }

    public final long Y() {
        return this.zzl;
    }

    public final long Z() {
        return this.zzm;
    }

    public final hz0 a0() {
        hz0 hz0Var = this.zzn;
        return hz0Var == null ? hz0.H() : hz0Var;
    }

    public final long b0() {
        return this.zzo;
    }

    public final long c0() {
        return this.zzp;
    }

    public final long d0() {
        return this.zzu;
    }

    public final String e0() {
        return this.zzv;
    }

    public final String f0() {
        return this.zzw;
    }

    public final long g0() {
        return this.zzx;
    }

    public final long h0() {
        return this.zzy;
    }

    public final boolean i0() {
        return this.zzz;
    }

    public final boolean j0() {
        return this.zzA;
    }

    public final boolean k0() {
        return this.zzC;
    }

    public final boolean l0() {
        return this.zzD;
    }

    public final boolean m0() {
        return this.zzE;
    }

    public final boolean n0() {
        return this.zzF;
    }

    public final boolean o0() {
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            qd qdVar = qd.B;
            return new fq1(zzH, "\u0004\u001c\u0000\u0001\u0001\u001d\u001c\u0000\u0000\u0000\u0001᠌\u0000\u0003ဈ\u0005\u0004ဇ\u0007\u0005ဉ\b\u0006ဇ\t\u0007ဂ\u000b\bဉ\f\tဇ\u0002\nဂ\r\u000bဂ\u000e\fဂ\u000f\rဈ\u0010\u000eဈ\u0011\u000fဂ\u0012\u0010ဂ\u0013\u0011ဇ\u0014\u0012ဂ\n\u0013ဇ\u0015\u0014ဇ\u0016\u0015ဇ\u0017\u0016᠌\u0001\u0017ဇ\u0003\u0018ဇ\u0004\u0019ဌ\u0006\u001aဇ\u0018\u001bဇ\u0019\u001cဇ\u001a\u001dဇ\u001b", new Object[]{"zza", "zzb", qdVar, "zzg", "zzi", "zzj", "zzk", "zzm", "zzn", "zzd", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzl", "zzA", "zzB", "zzC", "zzc", qdVar, "zze", "zzf", "zzh", "zzD", "zzE", "zzF", "zzG"});
        }
        if (iD == 3) {
            return new bz0();
        }
        if (iD != 4) {
            return null;
        }
        return new az0(zzH);
    }

    public final /* synthetic */ void z(boolean z2) {
        this.zza |= 4;
        this.zzd = z2;
    }
}
