package qf;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import com.fatfrog.mchost.R;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FirebaseAuth f30702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vf.k f30703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vf.k f30704d;

    public i0(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f30701a = context;
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        kotlin.jvm.internal.m.e(firebaseAuth, "getInstance(...)");
        this.f30702b = firebaseAuth;
        final int i4 = 0;
        this.f30703c = cf.j5.z(new kg.a(this) { // from class: qf.c0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i0 f30555b;

            {
                this.f30555b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        Context context2 = this.f30555b.f30701a;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new i3.g(context2);
                    default:
                        Context context3 = this.f30555b.f30701a;
                        String string = context3.getString(R.string.default_web_client_id);
                        kotlin.jvm.internal.m.e(string, "getString(...)");
                        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.G;
                        new HashSet();
                        new HashMap();
                        w8.z.h(googleSignInOptions);
                        HashSet hashSet = new HashSet(googleSignInOptions.f5921b);
                        boolean z2 = googleSignInOptions.f5924e;
                        boolean z8 = googleSignInOptions.f5925f;
                        String str = googleSignInOptions.C;
                        Account account = googleSignInOptions.f5922c;
                        String str2 = googleSignInOptions.D;
                        HashMap mapF = GoogleSignInOptions.f(googleSignInOptions.E);
                        String str3 = googleSignInOptions.F;
                        w8.z.e(string);
                        w8.z.a("two different server client ids provided", str == null || str.equals(string));
                        hashSet.add(GoogleSignInOptions.H);
                        if (hashSet.contains(GoogleSignInOptions.K)) {
                            Scope scope = GoogleSignInOptions.J;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        if (account == null || !hashSet.isEmpty()) {
                            hashSet.add(GoogleSignInOptions.I);
                        }
                        return new q8.a(context3, o8.a.f28572a, new GoogleSignInOptions(3, new ArrayList(hashSet), account, true, z2, z8, string, str2, mapF, str3), new com.google.android.gms.common.api.h(new zb.d(8), Looper.getMainLooper()));
                }
            }
        });
        final int i10 = 1;
        this.f30704d = cf.j5.z(new kg.a(this) { // from class: qf.c0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ i0 f30555b;

            {
                this.f30555b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        Context context2 = this.f30555b.f30701a;
                        kotlin.jvm.internal.m.f(context2, "context");
                        return new i3.g(context2);
                    default:
                        Context context3 = this.f30555b.f30701a;
                        String string = context3.getString(R.string.default_web_client_id);
                        kotlin.jvm.internal.m.e(string, "getString(...)");
                        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.G;
                        new HashSet();
                        new HashMap();
                        w8.z.h(googleSignInOptions);
                        HashSet hashSet = new HashSet(googleSignInOptions.f5921b);
                        boolean z2 = googleSignInOptions.f5924e;
                        boolean z8 = googleSignInOptions.f5925f;
                        String str = googleSignInOptions.C;
                        Account account = googleSignInOptions.f5922c;
                        String str2 = googleSignInOptions.D;
                        HashMap mapF = GoogleSignInOptions.f(googleSignInOptions.E);
                        String str3 = googleSignInOptions.F;
                        w8.z.e(string);
                        w8.z.a("two different server client ids provided", str == null || str.equals(string));
                        hashSet.add(GoogleSignInOptions.H);
                        if (hashSet.contains(GoogleSignInOptions.K)) {
                            Scope scope = GoogleSignInOptions.J;
                            if (hashSet.contains(scope)) {
                                hashSet.remove(scope);
                            }
                        }
                        if (account == null || !hashSet.isEmpty()) {
                            hashSet.add(GoogleSignInOptions.I);
                        }
                        return new q8.a(context3, o8.a.f28572a, new GoogleSignInOptions(3, new ArrayList(hashSet), account, true, z2, z8, string, str2, mapF, str3), new com.google.android.gms.common.api.h(new zb.d(8), Looper.getMainLooper()));
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(Intent intent, cg.c cVar) {
        d0 d0Var;
        String strK;
        String string;
        if (cVar instanceof d0) {
            d0Var = (d0) cVar;
            int i4 = d0Var.f30578c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d0Var.f30578c = i4 - Integer.MIN_VALUE;
            } else {
                d0Var = new d0(this, cVar);
            }
        } else {
            d0Var = new d0(this, cVar);
        }
        d0 d0Var2 = d0Var;
        Object objQ = d0Var2.f30576a;
        Object obj = bg.a.f2840a;
        int i10 = d0Var2.f30578c;
        ag.c cVar2 = null;
        try {
            if (i10 == 0) {
                cf.n5.y(objQ);
                if (intent == null) {
                    throw new IllegalStateException("Google sign-in was cancelled before an account was selected.");
                }
                af.t3 t3Var = new af.t3(intent, cVar2, 17);
                d0Var2.f30578c = 1;
                objQ = ug.e0.Q(60000L, t3Var, d0Var2);
                if (objQ == obj) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cf.n5.y(objQ);
                return objQ;
            }
            cf.n5.y(objQ);
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) objQ;
            String str = googleSignInAccount.f5915b;
            if (str == null) {
                throw new IllegalStateException("Google sign-in returned no ID token. Check default_web_client_id and Firebase OAuth configuration.");
            }
            String str2 = googleSignInAccount.f5917d;
            String str3 = googleSignInAccount.f5916c;
            Uri uri = googleSignInAccount.f5918e;
            String string2 = uri != null ? uri.toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            d0Var2.f30578c = 2;
            Object objC = c(str, str2, str3, string2, d0Var2);
            return objC == obj ? obj : objC;
        } catch (com.google.android.gms.common.api.e e10) {
            int statusCode = e10.getStatusCode();
            switch (statusCode) {
                case 12500:
                    strK = "A non-recoverable sign in failure occurred";
                    break;
                case 12501:
                    strK = "Sign in action cancelled";
                    break;
                case 12502:
                    strK = "Sign-in in progress";
                    break;
                default:
                    strK = cf.x5.k(statusCode);
                    break;
            }
            kotlin.jvm.internal.m.e(strK, "getStatusCodeString(...)");
            if (e10.getStatusCode() == 10 || strK.equals("DEVELOPER_ERROR")) {
                string = "Google rejected this app build (DEVELOPER_ERROR). Check Firebase and Google Cloud OAuth for package com.fatfrog.mchost, including the Google Play App Signing SHA-1 and SHA-256 certificates, then rebuild with the current google-services.json.";
            } else {
                StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Google sign-in failed (", strK, " / ");
                sbO.append(e10.getStatusCode());
                sbO.append("). Try again, or check Firebase OAuth configuration for com.fatfrog.mchost.");
                string = sbO.toString();
            }
            throw new IllegalStateException(string, e10);
        } catch (ug.f2 e11) {
            throw new IllegalStateException("Google sign-in did not return an account in time. Check Google Play Services and try again.", e11);
        }
    }

    public final Intent b() {
        q8.a aVar = (q8.a) this.f30704d.getValue();
        com.google.android.gms.common.api.b bVar = aVar.f5958e;
        Context context = aVar.f5954a;
        int iE = aVar.e();
        int i4 = iE - 1;
        if (iE == 0) {
            throw null;
        }
        if (i4 == 2) {
            r8.h.f31510a.f("getFallbackSignInIntent()", new Object[0]);
            Intent intentA = r8.h.a(context, (GoogleSignInOptions) bVar);
            intentA.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return intentA;
        }
        if (i4 == 3) {
            return r8.h.a(context, (GoogleSignInOptions) bVar);
        }
        r8.h.f31510a.f("getNoImplementationSignInIntent()", new Object[0]);
        Intent intentA2 = r8.h.a(context, (GoogleSignInOptions) bVar);
        intentA2.setAction("com.google.android.gms.auth.NO_IMPL");
        return intentA2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, String str3, String str4, cg.c cVar) {
        f0 f0Var;
        String string;
        if (cVar instanceof f0) {
            f0Var = (f0) cVar;
            int i4 = f0Var.f30631f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                f0Var.f30631f = i4 - Integer.MIN_VALUE;
            } else {
                f0Var = new f0(this, cVar);
            }
        } else {
            f0Var = new f0(this, cVar);
        }
        Object objQ = f0Var.f30629d;
        bg.a aVar = bg.a.f2840a;
        int i10 = f0Var.f30631f;
        try {
            if (i10 == 0) {
                cf.n5.y(objQ);
                e5.a aVar2 = new e5.a(this, new za.m(str, null), (ag.c) null, 29);
                f0Var.f30626a = str2;
                f0Var.f30627b = str3;
                f0Var.f30628c = str4;
                f0Var.f30631f = 1;
                objQ = ug.e0.Q(20000L, aVar2, f0Var);
                if (objQ == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = f0Var.f30628c;
                str3 = f0Var.f30627b;
                str2 = f0Var.f30626a;
                cf.n5.y(objQ);
            }
            ab.d dVar = ((ab.y) objQ).f384a;
            if (dVar == null) {
                throw new IllegalStateException("Firebase user missing");
            }
            String str5 = dVar.f333b.f387a;
            kotlin.jvm.internal.m.e(str5, "getUid(...)");
            ab.z zVar = dVar.f333b;
            String str6 = zVar.f389c;
            if (str6 != null) {
                str2 = str6;
            } else if (str2 == null) {
                str2 = "Google User";
            }
            String str7 = zVar.f392f;
            if (str7 != null) {
                str3 = str7;
            } else if (str3 == null) {
                str3 = "";
            }
            String str8 = zVar.f390d;
            if (!TextUtils.isEmpty(str8) && zVar.f391e == null) {
                zVar.f391e = Uri.parse(str8);
            }
            Uri uri = zVar.f391e;
            if (uri != null && (string = uri.toString()) != null) {
                str4 = string;
            }
            return new j0(str5, str2, str3, str4);
        } catch (ug.f2 e10) {
            throw new IllegalStateException("Firebase did not finish Google sign-in in time. Check network access and Firebase authentication status.", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0094, code lost:
    
        if (r0.a(r4, r6) == r7) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, qf.i0] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(android.app.Activity r13, cg.c r14) {
        /*
            Method dump skipped, instruction units count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.i0.d(android.app.Activity, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r7.a(r2, r0) == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(cg.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof qf.h0
            if (r0 == 0) goto L13
            r0 = r7
            qf.h0 r0 = (qf.h0) r0
            int r1 = r0.f30678c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30678c = r1
            goto L18
        L13:
            qf.h0 r0 = new qf.h0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f30676a
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30678c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            cf.n5.y(r7)     // Catch: java.lang.Throwable -> L2a
            goto L6b
        L2a:
            r7 = move-exception
            goto L68
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            cf.n5.y(r7)
            goto L52
        L38:
            cf.n5.y(r7)
            com.google.firebase.auth.FirebaseAuth r7 = r6.f30702b
            r7.d()
            qf.e0 r7 = new qf.e0
            r2 = 2
            r5 = 0
            r7.<init>(r6, r5, r2)
            r0.f30678c = r4
            r4 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r7 = ug.e0.Q(r4, r7, r0)
            if (r7 != r1) goto L52
            goto L67
        L52:
            vf.k r7 = r6.f30703c     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L2a
            i3.g r7 = (i3.g) r7     // Catch: java.lang.Throwable -> L2a
            i3.a r2 = new i3.a     // Catch: java.lang.Throwable -> L2a
            r2.<init>()     // Catch: java.lang.Throwable -> L2a
            r0.f30678c = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r7 = r7.a(r2, r0)     // Catch: java.lang.Throwable -> L2a
            if (r7 != r1) goto L6b
        L67:
            return r1
        L68:
            cf.n5.i(r7)
        L6b:
            vf.r r7 = vf.r.f34459a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.i0.e(cg.c):java.lang.Object");
    }
}
