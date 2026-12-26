package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ke extends fp1 {
    private static final ke zzA;
    private int zza;
    private long zzu;
    private long zzv;
    private long zzb = -1;
    private long zzc = -1;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private int zzh = 1000;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;
    private int zzl = 1000;
    private long zzm = -1;
    private long zzn = -1;
    private long zzo = -1;
    private long zzp = -1;
    private long zzw = -1;
    private long zzx = -1;
    private long zzy = -1;
    private long zzz = -1;

    static {
        ke keVar = new ke();
        zzA = keVar;
        fp1.t(ke.class, keVar);
    }

    public static je z() {
        return (je) zzA.p();
    }

    public final /* synthetic */ void A(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final /* synthetic */ void B(long j) {
        this.zza |= 2;
        this.zzc = j;
    }

    public final /* synthetic */ void C(long j) {
        this.zza |= 4;
        this.zzd = j;
    }

    public final /* synthetic */ void D(long j) {
        this.zza |= 8;
        this.zze = j;
    }

    public final /* synthetic */ void E() {
        this.zza &= -9;
        this.zze = -1L;
    }

    public final /* synthetic */ void F(long j) {
        this.zza |= 16;
        this.zzf = j;
    }

    public final /* synthetic */ void G(long j) {
        this.zza |= 32;
        this.zzg = j;
    }

    public final void H(int i4) {
        this.zzh = hc.l(i4);
        this.zza |= 64;
    }

    public final /* synthetic */ void I(long j) {
        this.zza |= 128;
        this.zzi = j;
    }

    public final /* synthetic */ void J(long j) {
        this.zza |= 256;
        this.zzj = j;
    }

    public final /* synthetic */ void K(long j) {
        this.zza |= 512;
        this.zzk = j;
    }

    public final void L(int i4) {
        this.zzl = hc.l(i4);
        this.zza |= 1024;
    }

    public final /* synthetic */ void M(long j) {
        this.zza |= 2048;
        this.zzm = j;
    }

    public final /* synthetic */ void N(long j) {
        this.zza |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        this.zzn = j;
    }

    public final /* synthetic */ void O(long j) {
        this.zza |= 8192;
        this.zzo = j;
    }

    public final /* synthetic */ void P(long j) {
        this.zza |= 16384;
        this.zzp = j;
    }

    public final /* synthetic */ void Q(long j) {
        this.zza |= 32768;
        this.zzu = j;
    }

    public final /* synthetic */ void R(long j) {
        this.zza |= 65536;
        this.zzv = j;
    }

    public final /* synthetic */ void S(long j) {
        this.zza |= 131072;
        this.zzw = j;
    }

    public final /* synthetic */ void T(long j) {
        this.zza |= 262144;
        this.zzx = j;
    }

    @Override // com.google.android.gms.internal.ads.fp1
    public final Object v(int i4, fp1 fp1Var) {
        int iD = t.f.d(i4);
        if (iD == 2) {
            qd qdVar = qd.f12004n;
            return new fq1(zzA, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf", "zzg", "zzh", qdVar, "zzi", "zzj", "zzk", "zzl", qdVar, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz"});
        }
        if (iD == 3) {
            return new ke();
        }
        if (iD != 4) {
            return null;
        }
        return new je(zzA);
    }
}
