package com.google.android.gms.internal.play_billing;

import android.os.Build;
import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends c2 {
    private static final i4 zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        i4 i4Var = new i4();
        zzb = i4Var;
        c2.f(i4.class, i4Var);
    }

    public static h4 A() {
        return (h4) zzb.k();
    }

    public static /* synthetic */ void B(i4 i4Var, int i4) {
        i4Var.zzd |= 128;
        i4Var.zzl = i4;
    }

    public static /* synthetic */ void C(i4 i4Var, int i4) {
        i4Var.zzd |= 256;
        i4Var.zzm = i4;
    }

    public static /* synthetic */ void D(i4 i4Var, int i4) {
        i4Var.zzd |= 8;
        i4Var.zzh = i4;
    }

    public static /* synthetic */ void E(i4 i4Var, long j) {
        i4Var.zzd |= 16;
        i4Var.zzi = j;
    }

    public static /* synthetic */ void F(i4 i4Var, long j) {
        i4Var.zzd |= 32;
        i4Var.zzj = j;
    }

    public static /* synthetic */ void q(i4 i4Var) {
        i4Var.zzd |= 512;
        i4Var.zzn = 846465066L;
    }

    public static /* synthetic */ void r(i4 i4Var, String str) {
        str.getClass();
        i4Var.zzd |= 4;
        i4Var.zzg = str;
    }

    public static /* synthetic */ void s(i4 i4Var) {
        String str = Build.BRAND;
        str.getClass();
        i4Var.zzd |= 1024;
        i4Var.zzo = str;
    }

    public static /* synthetic */ void t(i4 i4Var) {
        String str = Build.FINGERPRINT;
        str.getClass();
        i4Var.zzd |= 8192;
        i4Var.zzr = str;
    }

    public static /* synthetic */ void u(i4 i4Var) {
        String str = Build.MANUFACTURER;
        str.getClass();
        i4Var.zzd |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
        i4Var.zzq = str;
    }

    public static /* synthetic */ void v(i4 i4Var) {
        String str = Build.MODEL;
        str.getClass();
        i4Var.zzd |= 2048;
        i4Var.zzp = str;
    }

    public static /* synthetic */ void w(i4 i4Var, int i4) {
        i4Var.zzd |= 16384;
        i4Var.zzs = i4;
    }

    public static /* synthetic */ void x(i4 i4Var, boolean z2) {
        i4Var.zzd |= 64;
        i4Var.zzk = z2;
    }

    public static /* synthetic */ void y(i4 i4Var) {
        i4Var.zzd |= 1;
        i4Var.zze = "8.3.0";
    }

    public static /* synthetic */ void z(i4 i4Var, String str) {
        i4Var.zzd |= 2;
        i4Var.zzf = str;
    }

    @Override // com.google.android.gms.internal.play_billing.c2
    public final Object j(int i4) {
        int i10 = i4 - 1;
        if (i10 == 0) {
            return (byte) 1;
        }
        if (i10 == 2) {
            return new b3(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i10 == 3) {
            return new i4();
        }
        if (i10 == 4) {
            return new h4(zzb);
        }
        if (i10 == 5) {
            return zzb;
        }
        throw null;
    }
}
