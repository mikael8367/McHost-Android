package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wb1 implements ja1, f90, vr0 {
    public static final wb1 C;
    public static final wb1 D;
    public static final wb1 E;
    public static final wb1 F;
    public static final wb1 G;
    public static final wb1 H;
    public static final wb1 I;
    public static final wb1 J;
    public static final wb1 K;
    public static final wb1 L;
    public static final wb1 M;
    public static final wb1 N;
    public static final wb1 O;
    public static final wb1 P;
    public static final wb1 Q;
    public static final wb1 R;
    public static final wb1 S;
    public static final wb1 T;
    public static final wb1 U;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wb1 f14153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wb1 f14154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wb1 f14155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final wb1 f14156f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14158b;

    static {
        int i4 = 0;
        f14153c = new wb1("UNKNOWN_PREFIX", i4);
        f14154d = new wb1("TINK", i4);
        f14155e = new wb1("LEGACY", i4);
        f14156f = new wb1("RAW", i4);
        C = new wb1("CRUNCHY", i4);
        D = new wb1("WITH_ID_REQUIREMENT", i4);
        int i10 = 1;
        E = new wb1("TINK", i10);
        F = new wb1("CRUNCHY", i10);
        G = new wb1("NO_PREFIX", i10);
        int i11 = 2;
        H = new wb1("ASSUME_AES_GCM", i11);
        I = new wb1("ASSUME_XCHACHA20POLY1305", i11);
        J = new wb1("ASSUME_CHACHA20POLY1305", i11);
        K = new wb1("ASSUME_AES_CTR_HMAC", i11);
        L = new wb1("ASSUME_AES_EAX", i11);
        M = new wb1("ASSUME_AES_GCM_SIV", i11);
        int i12 = 3;
        N = new wb1("TINK", i12);
        O = new wb1("CRUNCHY", i12);
        P = new wb1("LEGACY", i12);
        Q = new wb1("NO_PREFIX", i12);
        int i13 = 4;
        R = new wb1("TINK", i13);
        S = new wb1("CRUNCHY", i13);
        T = new wb1("LEGACY", i13);
        U = new wb1("NO_PREFIX", i13);
    }

    public /* synthetic */ wb1(String str, int i4) {
        this.f14157a = i4;
        this.f14158b = str;
    }

    public static String e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e10) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e10);
                String strJoin = TextUtils.join(", ", objArr);
                int length = str2.length();
                str2 = s.f0.q(new StringBuilder(String.valueOf(strJoin).length() + length + 2 + 1), str2, " [", strJoin, "]");
            }
        }
        return a4.a.j(new StringBuilder(str.length() + 3 + String.valueOf(str2).length()), str, " : ", str2);
    }

    public void a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", e(this.f14158b, str, objArr));
        }
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", e(this.f14158b, str, objArr));
        }
    }

    public void c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", e(this.f14158b, str, objArr));
        }
    }

    public void d(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", e(this.f14158b, str, objArr), remoteException);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        u7.k.C.f33314h.d(this.f14158b, th2);
    }

    public String toString() {
        switch (this.f14157a) {
            case 0:
                return this.f14158b;
            case 1:
                return this.f14158b;
            case 2:
                return this.f14158b;
            case 3:
                return this.f14158b;
            case 4:
                return this.f14158b;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) {
        ((SQLiteDatabase) obj).delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{this.f14158b, Integer.toString(0)});
        return null;
    }

    public wb1(String str) {
        this.f14157a = 9;
        int iMyUid = Process.myUid();
        int iMyPid = Process.myPid();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMyUid).length() + 15 + String.valueOf(iMyPid).length() + 2);
        a4.a.t(sb2, "UID: [", iMyUid, "]  PID: [", iMyPid);
        sb2.append("] ");
        this.f14158b = sb2.toString().concat(str);
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        switch (this.f14157a) {
            case 6:
                ((k90) obj).zzb(this.f14158b);
                break;
            default:
                ((z90) obj).n(this.f14158b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
    }
}
