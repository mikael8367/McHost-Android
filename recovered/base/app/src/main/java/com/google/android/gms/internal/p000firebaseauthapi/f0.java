package com.google.android.gms.internal.p000firebaseauthapi;

import q.e;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16408a = new e(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f16409b = new e(0);

    public static void a(String str) {
        e eVar = f16408a;
        synchronized (eVar) {
            if (eVar.get(str) != null) {
                throw new ClassCastException();
            }
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    public static String b(String str) {
        e eVar = f16408a;
        synchronized (eVar) {
            if (eVar.get(str) != null) {
                throw new ClassCastException();
            }
        }
        return "https://www.googleapis.com/identitytoolkit/v3/relyingparty";
    }
}
