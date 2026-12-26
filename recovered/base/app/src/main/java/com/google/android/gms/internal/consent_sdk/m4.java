package com.google.android.gms.internal.consent_sdk;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m4 implements c6, c7, ja.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m4 f16020b = new m4(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m4 f16021c = new m4(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m4 f16022d = new m4(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m4 f16023e = new m4(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m4 f16024f = new m4(4);
    public static final m4 C = new m4(5);
    public static final m4 D = new m4(6);
    public static final m4 E = new m4(7);
    public static final m4 F = new m4(8);
    public static final m4 G = new m4(9);
    public static final m4 H = new m4(10);
    public static final m4 I = new m4(11);
    public static final m4 J = new m4(12);
    public static final m4 K = new m4(13);
    public static final m4 L = new m4(14);
    public static final m4 M = new m4(15);
    public static final m4 N = new m4(16);
    public static final m4 O = new m4(17);
    public static final m4 P = new m4(18);
    public static final m4 Q = new m4(19);
    public static final m4 R = new m4(20);

    public /* synthetic */ m4(int i4) {
        this.f16025a = i4;
    }

    @Override // ja.d
    public void b(ja.c cVar) {
        Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf(cVar.f24909b)));
    }

    @Override // com.google.android.gms.internal.consent_sdk.c6
    public j6 zzb(Class cls) {
        switch (this.f16025a) {
            case 20:
                if (!q5.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (j6) q5.h(cls.asSubclass(q5.class)).f(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.c6
    public boolean zzc(Class cls) {
        switch (this.f16025a) {
            case 20:
                return q5.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    public Object zzb() {
        switch (this.f16025a) {
            case 21:
                return new b();
            default:
                e0 e0Var = f0.f15945b;
                h0.c(e0Var);
                return new r0(e0Var);
        }
    }
}
