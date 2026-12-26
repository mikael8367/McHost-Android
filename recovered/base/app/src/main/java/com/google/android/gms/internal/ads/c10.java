package com.google.android.gms.internal.ads;

import android.app.Application;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c10 implements x91, com.google.android.gms.internal.consent_sdk.g0, com.google.android.gms.internal.consent_sdk.c7 {
    public Object C;
    public Object D;
    public Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6750f;

    public /* synthetic */ c10(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i4) {
        this.f6745a = i4;
        this.f6746b = obj;
        this.f6747c = obj2;
        this.f6748d = obj3;
        this.f6749e = obj4;
        this.f6750f = obj5;
        this.C = obj6;
        this.D = obj7;
        this.E = obj8;
    }

    public static final void a(c10 c10Var, x0.n nVar, s1.w0 w0Var) {
        for (x0.n nVar2 = nVar.f35305e; nVar2 != null; nVar2 = nVar2.f35305e) {
            if (nVar2 == androidx.compose.ui.node.b.f1220a) {
                androidx.compose.ui.node.a aVarR = ((androidx.compose.ui.node.a) c10Var.f6746b).r();
                w0Var.G = aVarR != null ? (s1.u) aVarR.S.f6747c : null;
                c10Var.f6748d = w0Var;
                return;
            } else {
                if ((nVar2.f35303c & 2) != 0) {
                    return;
                }
                nVar2.y0(w0Var);
            }
        }
    }

    public static x0.n c(x0.m mVar, x0.n nVar) {
        x0.n nVarF;
        if (mVar instanceof s1.s0) {
            nVarF = ((s1.s0) mVar).f();
            nVarF.f35303c = s1.f.n(nVarF);
        } else {
            s1.c cVar = new s1.c();
            cVar.f35303c = s1.f.l(mVar);
            cVar.J = mVar;
            cVar.L = new HashSet();
            nVarF = cVar;
        }
        if (nVarF.I) {
            throw new IllegalStateException("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        nVarF.E = true;
        x0.n nVar2 = nVar.f35306f;
        if (nVar2 != null) {
            nVar2.f35305e = nVarF;
            nVarF.f35306f = nVar2;
        }
        nVar.f35306f = nVarF;
        nVarF.f35305e = nVar;
        return nVarF;
    }

    public static x0.n d(x0.n nVar) {
        boolean z2 = nVar.I;
        if (z2) {
            if (!z2) {
                throw new IllegalStateException("autoInvalidateRemovedNode called on unattached node");
            }
            s1.f.i(nVar, -1, 2);
            nVar.x0();
            nVar.r0();
        }
        x0.n nVar2 = nVar.f35306f;
        x0.n nVar3 = nVar.f35305e;
        if (nVar2 != null) {
            nVar2.f35305e = nVar3;
            nVar.f35306f = null;
        }
        if (nVar3 != null) {
            nVar3.f35306f = nVar2;
            nVar.f35305e = null;
        }
        kotlin.jvm.internal.m.c(nVar3);
        return nVar3;
    }

    public static void i(x0.m mVar, x0.m mVar2, x0.n nVar) {
        if ((mVar instanceof s1.s0) && (mVar2 instanceof s1.s0)) {
            s1.t0 t0Var = androidx.compose.ui.node.b.f1220a;
            kotlin.jvm.internal.m.d(nVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((s1.s0) mVar2).m(nVar);
            if (nVar.I) {
                s1.f.k(nVar);
                return;
            } else {
                nVar.F = true;
                return;
            }
        }
        if (!(nVar instanceof s1.c)) {
            throw new IllegalStateException("Unknown Modifier.Node type");
        }
        s1.c cVar = (s1.c) nVar;
        if (cVar.I) {
            cVar.A0();
        }
        cVar.J = mVar2;
        cVar.f35303c = s1.f.l(mVar2);
        if (cVar.I) {
            cVar.z0(false);
        }
        if (nVar.I) {
            s1.f.k(nVar);
        } else {
            nVar.F = true;
        }
    }

    public static com.google.android.gms.internal.p000firebaseauthapi.i7 l(byte[] bArr) throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            com.google.android.gms.internal.p000firebaseauthapi.de deVarT = com.google.android.gms.internal.p000firebaseauthapi.de.t(byteArrayInputStream, com.google.android.gms.internal.p000firebaseauthapi.p1.f16709a);
            byteArrayInputStream.close();
            com.google.android.gms.internal.p000firebaseauthapi.de deVarP = rb1.d(deVarT).p();
            com.google.android.gms.internal.p000firebaseauthapi.s1 s1Var = (com.google.android.gms.internal.p000firebaseauthapi.s1) deVarP.h(5);
            s1Var.b(deVarP);
            return new com.google.android.gms.internal.p000firebaseauthapi.i7((com.google.android.gms.internal.p000firebaseauthapi.ce) s1Var, 12);
        } catch (Throwable th2) {
            byteArrayInputStream.close();
            throw th2;
        }
    }

    public static byte[] o(Context context, String str, String str2) throws CharConversionException {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        Context applicationContext = context.getApplicationContext();
        try {
            String string = (str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0)).getString(str, null);
            if (string == null) {
                return null;
            }
            return com.google.android.gms.internal.p000firebaseauthapi.b8.O(string);
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(s.f0.o("can't read keyset; the pref value ", str, " is not a valid hex string"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    @Override // com.google.android.gms.internal.consent_sdk.g0
    public boolean b(String str, JSONObject jSONObject) {
        int i4;
        Dialog dialog;
        com.google.android.gms.internal.consent_sdk.k kVar;
        qf.d dVar;
        com.google.android.gms.internal.consent_sdk.m mVar = (com.google.android.gms.internal.consent_sdk.m) this.D;
        switch (str) {
            case "load_complete":
                com.google.android.gms.internal.consent_sdk.l lVar = (com.google.android.gms.internal.consent_sdk.l) mVar.j.getAndSet(null);
                if (lVar != null) {
                    if (!mVar.f16017m && !mVar.f16018n) {
                        com.google.android.gms.internal.consent_sdk.a0 a0Var = mVar.f16011f;
                        a0Var.a((Queue) a0Var.f15888g.get(), 4, 5, null);
                    }
                    lVar.a(mVar);
                    return true;
                }
            case "configure_app_assets":
                ((Executor) this.f6749e).execute(new com.google.android.gms.internal.consent_sdk.s(this, 1));
                return true;
            case "browser":
                String strOptString = jSONObject.optString("url");
                if (TextUtils.isEmpty(strOptString)) {
                    Log.d("UserMessagingPlatform", "Action[browser]: empty url.");
                }
                Uri uri = Uri.parse(strOptString);
                if (uri.getScheme() == null) {
                    Log.d("UserMessagingPlatform", "Action[browser]: empty scheme: ".concat(String.valueOf(strOptString)));
                }
                try {
                    ((com.google.android.gms.internal.consent_sdk.u) this.f6747c).startActivity(new Intent("android.intent.action.VIEW", uri));
                    return true;
                } catch (ActivityNotFoundException e10) {
                    Log.d("UserMessagingPlatform", "Action[browser]: can not open url: ".concat(String.valueOf(strOptString)), e10);
                    return true;
                }
            case "dismiss":
                switch (jSONObject.optString("status")) {
                    case "CONSENT_SIGNAL_NON_PERSONALIZED_ADS":
                    case "personalized":
                    case "CONSENT_SIGNAL_SUFFICIENT":
                    case "CONSENT_SIGNAL_PERSONALIZED_ADS":
                    case "non_personalized":
                        i4 = 3;
                        dialog = mVar.f16012g;
                        if (dialog != null) {
                            dialog.dismiss();
                            mVar.f16012g = null;
                        }
                        mVar.f16007b.f16090a = null;
                        kVar = (com.google.android.gms.internal.consent_sdk.k) mVar.f16016l.getAndSet(null);
                        if (kVar != null) {
                            kVar.f15989b.f16006a.unregisterActivityLifecycleCallbacks(kVar);
                        }
                        dVar = (qf.d) mVar.f16015k.getAndSet(null);
                        if (dVar != null) {
                            mVar.f16008c.f15955b.edit().putInt("consent_status", i4).commit();
                            dVar.a(null);
                            return true;
                        }
                    case "CONSENT_SIGNAL_NOT_REQUIRED":
                        i4 = 1;
                        dialog = mVar.f16012g;
                        if (dialog != null) {
                            dialog.dismiss();
                            mVar.f16012g = null;
                        }
                        mVar.f16007b.f16090a = null;
                        kVar = (com.google.android.gms.internal.consent_sdk.k) mVar.f16016l.getAndSet(null);
                        if (kVar != null) {
                            kVar.f15989b.f16006a.unregisterActivityLifecycleCallbacks(kVar);
                        }
                        dVar = (qf.d) mVar.f16015k.getAndSet(null);
                        if (dVar != null) {
                            mVar.f16008c.f15955b.edit().putInt("consent_status", i4).commit();
                            dVar.a(null);
                            return true;
                        }
                    default:
                        com.google.android.gms.internal.consent_sdk.n1 n1Var = new com.google.android.gms.internal.consent_sdk.n1(1, "We are getting something wrong with the webview.");
                        Dialog dialog2 = mVar.f16012g;
                        if (dialog2 != null) {
                            dialog2.dismiss();
                            mVar.f16012g = null;
                        }
                        mVar.f16007b.f16090a = null;
                        com.google.android.gms.internal.consent_sdk.k kVar2 = (com.google.android.gms.internal.consent_sdk.k) mVar.f16016l.getAndSet(null);
                        if (kVar2 != null) {
                            kVar2.f15989b.f16006a.unregisterActivityLifecycleCallbacks(kVar2);
                        }
                        qf.d dVar2 = (qf.d) mVar.f16015k.getAndSet(null);
                        if (dVar2 != null) {
                            mVar.d(n1Var);
                            dVar2.a(n1Var.a());
                            return true;
                        }
                }
            default:
                return false;
        }
    }

    public boolean e(int i4) {
        return (i4 & ((x0.n) this.f6750f).f35304d) != 0;
    }

    public void f() {
        for (x0.n nVar = (x0.n) this.f6750f; nVar != null; nVar = nVar.f35306f) {
            nVar.w0();
            if (nVar.E) {
                s1.f.h(nVar);
            }
            if (nVar.F) {
                s1.f.k(nVar);
            }
            nVar.E = false;
            nVar.F = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:158:0x0139 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:39:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x0115  */
    /* JADX WARN: Code duplicated, block: B:47:0x011f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:74:0x0187  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:76:0x018f
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public void g(int r32, n0.f r33, n0.f r34, x0.n r35, boolean r36) {
        /*
            Method dump skipped, instruction units count: 875
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.c10.g(int, n0.f, n0.f, x0.n, boolean):void");
    }

    public void h() {
        s1.a0 a0Var;
        s1.a1 a1Var;
        androidx.compose.ui.node.a aVar = (androidx.compose.ui.node.a) this.f6746b;
        s1.w0 w0Var = (s1.u) this.f6747c;
        for (x0.n nVar = ((s1.i1) this.f6749e).f35305e; nVar != null; nVar = nVar.f35305e) {
            s1.y yVarG = s1.f.g(nVar);
            if (yVarG != null) {
                s1.w0 w0Var2 = nVar.D;
                if (w0Var2 != null) {
                    a0Var = (s1.a0) w0Var2;
                    s1.y yVar = a0Var.f31792c0;
                    a0Var.f31792c0 = yVarG;
                    if (yVar != nVar && (a1Var = a0Var.W) != null) {
                        a1Var.invalidate();
                    }
                } else {
                    a0Var = new s1.a0(aVar, yVarG);
                    nVar.y0(a0Var);
                }
                w0Var.G = a0Var;
                a0Var.F = w0Var;
                w0Var = a0Var;
            } else {
                nVar.y0(w0Var);
            }
        }
        androidx.compose.ui.node.a aVarR = aVar.r();
        w0Var.G = aVarR != null ? (s1.u) aVarR.S.f6747c : null;
        this.f6748d = w0Var;
    }

    @Override // com.google.android.gms.internal.consent_sdk.d7
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.internal.consent_sdk.d zzb() {
        Application application = (Application) ((com.google.android.gms.internal.consent_sdk.y5) this.f6746b).f16148b;
        Handler handler = com.google.android.gms.internal.consent_sdk.f0.f15944a;
        com.google.android.gms.internal.consent_sdk.h0.c(handler);
        com.google.android.gms.internal.consent_sdk.e0 e0Var = com.google.android.gms.internal.consent_sdk.f0.f15945b;
        com.google.android.gms.internal.consent_sdk.h0.c(e0Var);
        return new com.google.android.gms.internal.consent_sdk.d(application, handler, e0Var, (com.google.android.gms.internal.consent_sdk.h) ((com.google.android.gms.internal.consent_sdk.b7) this.f6748d).zzb(), (com.google.android.gms.internal.consent_sdk.q) ((com.google.android.gms.internal.consent_sdk.b7) this.f6749e).zzb(), ((com.google.android.gms.internal.consent_sdk.h4) this.f6750f).a(), ((ic.v) this.C).j(), (com.google.android.gms.internal.consent_sdk.r0) ((com.google.android.gms.internal.consent_sdk.b7) this.D).zzb(), (com.google.android.gms.internal.consent_sdk.a0) ((com.google.android.gms.internal.consent_sdk.b7) this.E).zzb());
    }

    public synchronized com.google.android.gms.internal.p000firebaseauthapi.i7 k() {
        com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var;
        try {
            if (((String) this.E) == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            com.google.android.gms.internal.p000firebaseauthapi.wd wdVar = (com.google.android.gms.internal.p000firebaseauthapi.wd) this.C;
            if (wdVar != null && ((com.google.android.gms.internal.p000firebaseauthapi.i7) this.f6750f) == null) {
                this.f6750f = new com.google.android.gms.internal.p000firebaseauthapi.i7(com.google.android.gms.internal.p000firebaseauthapi.b8.n(wdVar.c()), 11);
            }
            synchronized (com.google.android.gms.internal.p000firebaseauthapi.i7.f16513e) {
                try {
                    byte[] bArrO = o((Context) this.f6746b, (String) this.E, (String) this.f6747c);
                    if (bArrO == null) {
                        if (((String) this.f6748d) != null) {
                            this.f6749e = n();
                        }
                        com.google.android.gms.internal.p000firebaseauthapi.i7 i7Var2 = (com.google.android.gms.internal.p000firebaseauthapi.i7) this.f6750f;
                        if (i7Var2 == null) {
                            throw new GeneralSecurityException("cannot read or generate keyset");
                        }
                        rb1 rb1VarB = rb1.b(i7Var2);
                        com.google.android.gms.internal.p000firebaseauthapi.f fVar = new com.google.android.gms.internal.p000firebaseauthapi.f((Context) this.f6746b, (String) this.E, (String) this.f6747c);
                        com.google.android.gms.internal.p000firebaseauthapi.n7 n7Var = (com.google.android.gms.internal.p000firebaseauthapi.n7) this.f6749e;
                        try {
                            if (n7Var != null) {
                                rb1VarB.i(fVar, n7Var, new byte[0]);
                            } else {
                                fVar.u(rb1VarB.p());
                            }
                            com.google.android.gms.internal.p000firebaseauthapi.de deVarP = rb1VarB.p();
                            com.google.android.gms.internal.p000firebaseauthapi.s1 s1Var = (com.google.android.gms.internal.p000firebaseauthapi.s1) deVarP.h(5);
                            s1Var.b(deVarP);
                            this.D = new com.google.android.gms.internal.p000firebaseauthapi.i7((com.google.android.gms.internal.p000firebaseauthapi.ce) s1Var, 12);
                        } catch (IOException e10) {
                            throw new GeneralSecurityException(e10);
                        }
                    } else if (((String) this.f6748d) != null) {
                        this.D = m(bArrO);
                    } else {
                        this.D = l(bArrO);
                    }
                    i7Var = new com.google.android.gms.internal.p000firebaseauthapi.i7(this);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return i7Var;
    }

    public com.google.android.gms.internal.p000firebaseauthapi.i7 m(byte[] bArr) {
        try {
            this.f6749e = new com.google.android.gms.internal.p000firebaseauthapi.o7().a((String) this.f6748d);
            try {
                com.google.android.gms.internal.p000firebaseauthapi.de deVarP = rb1.c(new com.google.android.gms.internal.p000firebaseauthapi.i7(new ByteArrayInputStream(bArr), 10), (com.google.android.gms.internal.p000firebaseauthapi.n7) this.f6749e, new byte[0]).p();
                com.google.android.gms.internal.p000firebaseauthapi.s1 s1Var = (com.google.android.gms.internal.p000firebaseauthapi.s1) deVarP.h(5);
                s1Var.b(deVarP);
                return new com.google.android.gms.internal.p000firebaseauthapi.i7((com.google.android.gms.internal.p000firebaseauthapi.ce) s1Var, 12);
            } catch (IOException | GeneralSecurityException e10) {
                try {
                    return l(bArr);
                } catch (IOException unused) {
                    throw e10;
                }
            }
        } catch (GeneralSecurityException | ProviderException e11) {
            try {
                com.google.android.gms.internal.p000firebaseauthapi.i7 i7VarL = l(bArr);
                Object obj = com.google.android.gms.internal.p000firebaseauthapi.i7.f16513e;
                Log.w("i7", "cannot use Android Keystore, it'll be disabled", e11);
                return i7VarL;
            } catch (IOException unused2) {
                throw e11;
            }
        }
    }

    public com.google.android.gms.internal.p000firebaseauthapi.n7 n() throws KeyStoreException {
        Object obj = com.google.android.gms.internal.p000firebaseauthapi.i7.f16513e;
        com.google.android.gms.internal.p000firebaseauthapi.o7 o7Var = new com.google.android.gms.internal.p000firebaseauthapi.o7();
        try {
            boolean zB = com.google.android.gms.internal.p000firebaseauthapi.o7.b((String) this.f6748d);
            try {
                return o7Var.a((String) this.f6748d);
            } catch (GeneralSecurityException | ProviderException e10) {
                if (!zB) {
                    throw new KeyStoreException(s.f0.o("the master key ", (String) this.f6748d, " exists but is unusable"), e10);
                }
                Object obj2 = com.google.android.gms.internal.p000firebaseauthapi.i7.f16513e;
                Log.w("i7", "cannot use Android Keystore, it'll be disabled", e10);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e11) {
            Object obj3 = com.google.android.gms.internal.p000firebaseauthapi.i7.f16513e;
            Log.w("i7", "cannot use Android Keystore, it'll be disabled", e11);
            return null;
        }
    }

    public void p(String str) {
        Log.d("UserMessagingPlatform", "Receive consent action: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter(HandleInvocationsFromAdViewer.KEY_ACTION);
        String queryParameter2 = uri.getQueryParameter("args");
        com.google.android.gms.internal.consent_sdk.g0[] g0VarArr = {this, (we.m) this.C};
        com.google.android.gms.internal.consent_sdk.r0 r0Var = (com.google.android.gms.internal.consent_sdk.r0) this.f6750f;
        r0Var.getClass();
        r0Var.f16076a.execute(new androidx.room.n0(3, queryParameter, queryParameter2, g0VarArr));
    }

    public String toString() {
        switch (this.f6745a) {
            case 5:
                StringBuilder sb2 = new StringBuilder("[");
                x0.n nVar = (x0.n) this.f6750f;
                s1.i1 i1Var = (s1.i1) this.f6749e;
                if (nVar == i1Var) {
                    sb2.append("]");
                } else {
                    while (nVar != null && nVar != i1Var) {
                        sb2.append(String.valueOf(nVar));
                        if (nVar.f35306f == i1Var) {
                            sb2.append("]");
                        } else {
                            sb2.append(",");
                            nVar = nVar.f35306f;
                        }
                    }
                }
                String string = sb2.toString();
                kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.x91
    public ListenableFuture zza() throws d10 {
        mr mrVar = u7.k.C.f33310d;
        Context context = (Context) this.f6746b;
        y0 y0Var = new y0(0, 0, 0);
        u0.m mVar = (u0.m) this.f6749e;
        pj pjVar = new pj();
        oi0 oi0Var = (oi0) this.f6750f;
        tq0 tq0Var = (tq0) this.C;
        se0 se0Var = (se0) this.D;
        u00 u00VarE = mr.e(context, y0Var, "", false, false, (qf) this.f6747c, null, (a8.a) this.f6748d, null, mVar, pjVar, null, null, oi0Var, tq0Var, se0Var);
        lj ljVar = new lj(u00VarE);
        u00VarE.P().C = new b10(ljVar, 0);
        u00VarE.loadUrl((String) this.E);
        return ljVar;
    }

    public c10(androidx.compose.ui.node.a aVar) {
        this.f6745a = 5;
        this.f6746b = aVar;
        s1.u uVar = new s1.u(aVar);
        this.f6747c = uVar;
        this.f6748d = uVar;
        s1.i1 i1Var = uVar.f31906c0;
        this.f6749e = i1Var;
        this.f6750f = i1Var;
    }

    public c10() {
        this.f6745a = 3;
        this.f6746b = null;
        this.E = null;
        this.f6747c = null;
        this.f6748d = null;
        this.f6749e = null;
        this.f6750f = null;
        this.C = null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.g0
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public Executor mo36zza() {
        final Handler handler = (Handler) this.f6748d;
        Objects.requireNonNull(handler);
        return new Executor() { // from class: com.google.android.gms.internal.consent_sdk.v
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
    }

    public c10(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, com.google.android.gms.internal.p000firebaseauthapi.j7 j7Var) {
        this.f6745a = 4;
        this.E = str;
        this.f6746b = str2;
        this.f6747c = arrayList;
        this.f6748d = str3;
        this.f6749e = str4;
        this.f6750f = str5;
        this.C = str6;
        this.D = j7Var;
    }

    public c10(Context context, r5.b bVar, c6.c cVar, s5.c cVar2, WorkDatabase workDatabase, a6.r rVar, ArrayList arrayList) {
        this.f6745a = 6;
        kotlin.jvm.internal.m.f(context, "context");
        this.f6747c = bVar;
        this.f6748d = cVar;
        this.f6749e = cVar2;
        this.f6750f = workDatabase;
        this.C = rVar;
        this.D = arrayList;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.m.e(applicationContext, "context.applicationContext");
        this.f6746b = applicationContext;
        this.E = new bf.x0(14);
    }
}
