package com.google.android.gms.internal.ads;

import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class en1 implements fn1, j51, ve0, ef0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ en1 f7680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ en1 f7681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ en1 f7682d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7683a;

    static {
        byte b10 = 0;
        f7680b = new en1(5, b10);
        f7681c = new en1(7, b10);
        f7682d = new en1(12, b10);
    }

    public /* synthetic */ en1(float f10) {
        this.f7683a = 13;
    }

    @Override // com.google.android.gms.internal.ads.fn1
    public /* bridge */ /* synthetic */ Object d(String str, Provider provider) {
        switch (this.f7683a) {
            case 0:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            case 1:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
            case 2:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // com.google.android.gms.internal.ads.ef0
    public /* synthetic */ void e(Object obj, fx1 fx1Var) {
        ((fe) obj).zza();
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ Object mo48zza() {
        return new iu1();
    }

    public /* synthetic */ en1(int i4) {
        this.f7683a = 11;
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public void mo33zza(Object obj) {
        switch (this.f7683a) {
            case 6:
                ((fe) obj).zzs();
                break;
            case 7:
                break;
            case 8:
                int i4 = wu1.f14302x0;
                ((fe) obj).zze();
                break;
            case 9:
                ((fe) obj).zzg();
                break;
            case 10:
                int i10 = wu1.f14302x0;
                ((fe) obj).g();
                break;
            case 11:
                int i11 = wu1.f14302x0;
                ((fe) obj).a();
                break;
            case 12:
                int i12 = wu1.f14302x0;
                ((fe) obj).K(ku1.a(new bb.m("Player release timed out.", 7), 1003));
                break;
            case 13:
                int i13 = wu1.f14302x0;
                ((fe) obj).zzr();
                break;
            case 14:
                int i14 = wu1.f14302x0;
                ((fe) obj).zzc();
                break;
            case 15:
            default:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
        }
    }

    public /* synthetic */ en1(int i4, byte b10) {
        this.f7683a = i4;
    }

    public /* synthetic */ en1(int i4, int i10) {
        this.f7683a = 10;
    }

    public /* synthetic */ en1(x4 x4Var, int i4) {
        this.f7683a = 14;
    }

    public /* synthetic */ en1(Object obj, int i4) {
        this.f7683a = i4;
    }

    public /* synthetic */ en1(boolean z2) {
        this.f7683a = 6;
    }
}
