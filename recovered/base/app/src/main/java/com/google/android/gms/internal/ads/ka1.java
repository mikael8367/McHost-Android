package com.google.android.gms.internal.ads;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ka1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9772c;

    public /* synthetic */ ka1(int i4, Object obj, Object obj2) {
        this.f9770a = i4;
        this.f9771b = obj;
        this.f9772c = obj2;
    }

    private final void a() {
        zw zwVar = (zw) this.f9771b;
        Bitmap bitmap = (Bitmap) this.f9772c;
        zwVar.getClass();
        oo1 oo1Var = qo1.f12119b;
        po1 po1Var = new po1();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, po1Var);
        synchronized (zwVar.f15803h) {
            jr1 jr1Var = zwVar.f15796a;
            as1 as1VarZ = bs1.z();
            qo1 qo1VarK = po1Var.k();
            as1VarZ.c();
            ((bs1) as1VarZ.f6964b).B(qo1VarK);
            as1VarZ.c();
            ((bs1) as1VarZ.f6964b).A("image/png");
            as1VarZ.c();
            ((bs1) as1VarZ.f6964b).C(2);
            bs1 bs1Var = (bs1) as1VarZ.e();
            jr1Var.c();
            ((ks1) jr1Var.f6964b).J(bs1Var);
        }
    }

    private final void b() {
        View view;
        rb0 rb0Var = (rb0) this.f9771b;
        ViewGroup viewGroup = (ViewGroup) this.f9772c;
        rq0 rq0Var = rb0Var.f12362b;
        z7.b0 b0Var = rb0Var.f12361a;
        ib0 ib0Var = rb0Var.f12364d;
        synchronized (ib0Var) {
            view = ib0Var.f8995o;
        }
        if (view != null) {
            boolean z2 = viewGroup != null;
            if (ib0Var.q() == 2 || ib0Var.q() == 1) {
                b0Var.p(rq0Var.f12493g, String.valueOf(ib0Var.q()), z2);
            } else if (ib0Var.q() == 6) {
                String str = rq0Var.f12493g;
                b0Var.p(str, CommonGetHeaderBiddingToken.HB_TOKEN_VERSION, z2);
                b0Var.p(str, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, z2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x01a9 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:55:0x01ab A[Catch: all -> 0x01e2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:51:0x0197, B:55:0x01ab), top: B:65:0x0197 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final void c() {
        ye0 ye0Var;
        final sf0 sf0Var = (sf0) ((vf) this.f9771b).f13881b;
        String str = (String) this.f9772c;
        Context context = sf0Var.f12822f;
        int i4 = 5;
        ms0 ms0VarC = ms0.c(context, 5);
        ms0VarC.zza();
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(str).getJSONObject("initializer_settings").getJSONObject("config");
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                final ms0 ms0VarC2 = ms0.c(context, i4);
                ms0VarC2.zza();
                ms0VarC2.i(next);
                final Object obj = new Object();
                final my myVar = new my();
                ListenableFuture listenableFutureR = r41.R(myVar, ((Long) v7.r.f34166e.f34169c.a(yl.H2)).longValue(), TimeUnit.SECONDS, sf0Var.f12826k);
                sf0Var.f12827l.a(next);
                sf0Var.f12830o.zza(next);
                u7.k.C.f33316k.getClass();
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                listenableFutureR.a(new Runnable() { // from class: com.google.android.gms.internal.ads.rf0
                    @Override // java.lang.Runnable
                    public final void run() {
                        sf0 sf0Var2 = sf0Var;
                        Object obj2 = obj;
                        my myVar2 = myVar;
                        String str2 = next;
                        long j = jElapsedRealtime;
                        ms0 ms0Var = ms0VarC2;
                        sf0Var2.getClass();
                        synchronized (obj2) {
                            try {
                                if (!myVar2.f10714a.isDone()) {
                                    u7.k.C.f33316k.getClass();
                                    sf0Var2.d(str2, (int) (SystemClock.elapsedRealtime() - j), "Timeout.", false);
                                    sf0Var2.f12827l.c(str2, "timeout");
                                    sf0Var2.f12830o.zzc(str2, "timeout");
                                    rs0 rs0Var = sf0Var2.f12831p;
                                    ms0Var.m(AndroidInitializeBoldSDK.MSG_TIMEOUT);
                                    ms0Var.a(false);
                                    rs0Var.b(ms0Var.zzm());
                                    myVar2.b(Boolean.FALSE);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }, sf0Var.f12825i);
                arrayList.add(listenableFutureR);
                of0 of0Var = new of0(jElapsedRealtime, myVar, sf0Var, ms0VarC2, obj, next);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                ArrayList arrayList2 = new ArrayList();
                if (jSONObjectOptJSONObject != null) {
                    try {
                        JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("data");
                        int i10 = 0;
                        while (i10 < jSONArray.length()) {
                            JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                            String strOptString = jSONObject2.optString("format", "");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("data");
                            Bundle bundle = new Bundle();
                            if (jSONObjectOptJSONObject2 != null) {
                                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                                while (itKeys2.hasNext()) {
                                    String next2 = itKeys2.next();
                                    bundle.putString(next2, jSONObjectOptJSONObject2.optString(next2, ""));
                                    jSONArray = jSONArray;
                                }
                            }
                            JSONArray jSONArray2 = jSONArray;
                            arrayList2.add(new tq(bundle, strOptString));
                            i10++;
                            jSONArray = jSONArray2;
                        }
                    } catch (JSONException unused) {
                    }
                }
                sf0Var.d(next, 0, "", false);
                try {
                    ar0 ar0VarA = sf0Var.f12824h.a(next, new JSONObject());
                    Executor executor = sf0Var.j;
                    try {
                        sf0 sf0Var2 = sf0Var;
                        try {
                            xz xzVar = new xz(sf0Var2, next, of0Var, ar0VarA, arrayList2);
                            sf0Var = sf0Var2;
                            of0Var = of0Var;
                            executor.execute(xzVar);
                        } catch (uq0 e10) {
                            e = e10;
                            sf0Var = sf0Var2;
                            of0Var = of0Var;
                            try {
                                String string = "Failed to create Adapter.";
                                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14922bf)).booleanValue()) {
                                    String message = e.getMessage();
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 26);
                                    sb2.append("Failed to create Adapter.");
                                    sb2.append(" ");
                                    sb2.append(message);
                                    string = sb2.toString();
                                }
                                of0Var.R2(string);
                            } catch (RemoteException e11) {
                                int i11 = z7.z.f37050b;
                                a8.m.d("", e11);
                            }
                        } catch (JSONException e12) {
                            e = e12;
                            sf0Var = sf0Var2;
                            z7.z.l("Malformed CLD response", e);
                            sf0Var.f12830o.zzd("MalformedJson");
                            ye0Var = sf0Var.f12827l;
                            synchronized (ye0Var) {
                                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue()) {
                                    HashMap mapE = ye0Var.e();
                                    mapE.put(HandleInvocationsFromAdViewer.KEY_ACTION, "aaia");
                                    mapE.put("aair", "MalformedJson");
                                    ye0Var.f14850b.add(mapE);
                                }
                                sf0Var.f12821e.c(e);
                                u7.k.C.f33314h.d("AdapterInitializer.updateAdapterStatus", e);
                                rs0 rs0Var = sf0Var.f12831p;
                                ms0VarC.b(e);
                                ms0VarC.a(false);
                                rs0Var.b(ms0VarC.zzm());
                            }
                        }
                    } catch (uq0 e13) {
                        e = e13;
                    }
                } catch (uq0 e14) {
                    e = e14;
                }
                i4 = 5;
            }
            v61 v61VarN = v61.n(arrayList);
            a6.u uVar = new a6.u(5, sf0Var, ms0VarC, false);
            Executor executor2 = sf0Var.f12825i;
            ca1 ca1Var = new ca1(v61VarN, false, false);
            ca1Var.L = new ba1(ca1Var, uVar, executor2);
            ca1Var.w();
        } catch (JSONException e15) {
            e = e15;
            z7.z.l("Malformed CLD response", e);
            sf0Var.f12830o.zzd("MalformedJson");
            ye0Var = sf0Var.f12827l;
            synchronized (ye0Var) {
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.S2)).booleanValue()) {
                    HashMap mapE2 = ye0Var.e();
                    mapE2.put(HandleInvocationsFromAdViewer.KEY_ACTION, "aaia");
                    mapE2.put("aair", "MalformedJson");
                    ye0Var.f14850b.add(mapE2);
                }
            }
            sf0Var.f12821e.c(e);
            u7.k.C.f33314h.d("AdapterInitializer.updateAdapterStatus", e);
            rs0 rs0Var2 = sf0Var.f12831p;
            ms0VarC.b(e);
            ms0VarC.a(false);
            rs0Var2.b(ms0VarC.zzm());
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f9771b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005d, code lost:
    
        cb.k.f3116f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f9771b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007a, code lost:
    
        r10.f9771b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f9772c     // Catch: java.lang.Throwable -> L58
            cb.k r2 = (cb.k) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.f3118b     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f9772c     // Catch: java.lang.Throwable -> L20
            cb.k r0 = (cb.k) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f3119c     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L46
        L20:
            r0 = move-exception
            goto L7d
        L22:
            long r6 = r0.f3120d     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f3120d = r6     // Catch: java.lang.Throwable -> L20
            r0.f3119c = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f9772c     // Catch: java.lang.Throwable -> L20
            cb.k r4 = (cb.k) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f3118b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f9771b = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r0 = r10.f9772c     // Catch: java.lang.Throwable -> L20
            cb.k r0 = (cb.k) r0     // Catch: java.lang.Throwable -> L20
            r0.f3119c = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f9771b     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
        L55:
            r10.f9771b = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r0 = move-exception
            goto L7f
        L5a:
            r0 = move-exception
            goto L7a
        L5c:
            r3 = move-exception
            java.util.logging.Logger r4 = cb.k.f3116f     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r10.f9771b     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5a
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L7a:
            r10.f9771b = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L7d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L58
        L7f:
            if (r1 == 0) goto L88
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L88:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.ka1.d():void");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    /* JADX WARN: Code duplicated, block: B:340:0x06f9 A[Catch: all -> 0x06f7, TryCatch #15 {all -> 0x06f7, blocks: (B:326:0x06d9, B:328:0x06dd, B:330:0x06e1, B:335:0x06ee, B:340:0x06f9, B:341:0x0704), top: B:403:0x06d9 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v75, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thB;
        boolean z2;
        boolean z8;
        MediaPlayer.TrackInfo[] trackInfoArr;
        MediaFormat format;
        int i4;
        int i10 = 3;
        int i11 = 0;
        Application application = null;
        Object zhVar = null;
        int i12 = 1;
        switch (this.f9770a) {
            case 0:
                ja1 ja1Var = (ja1) this.f9772c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f9771b;
                if ((listenableFuture instanceof eb1) && (thB = ((eb1) listenableFuture).b()) != null) {
                    ja1Var.g(thB);
                    return;
                }
                try {
                    ja1Var.mo41zzb(r41.c0(listenableFuture));
                    return;
                } catch (ExecutionException e10) {
                    ja1Var.g(e10.getCause());
                    return;
                } catch (Throwable th2) {
                    ja1Var.g(th2);
                    return;
                }
            case 1:
                ra.e eVarE = ra.e.e((String) this.f9771b);
                ((za.x) eVarE.b(za.x.class)).getClass();
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(eVarE);
                ab.d dVar = firebaseAuth.f18329f;
                if (dVar != null) {
                    Task taskF = firebaseAuth.f(dVar, true);
                    ab.f.f340e.r("Token refreshing started", new Object[0]);
                    taskF.addOnFailureListener(new q5.j(this, i10));
                    return;
                }
                return;
            case 2:
                ((b3.f) this.f9771b).accept(this.f9772c);
                return;
            case 3:
                try {
                    d();
                    return;
                } catch (Error e11) {
                    synchronized (((cb.k) this.f9772c).f3118b) {
                        ((cb.k) this.f9772c).f3119c = 1;
                        throw e11;
                    }
                }
            case 4:
                v8.j jVar = (v8.j) this.f9771b;
                com.google.android.gms.internal.measurement.m6 m6Var = (com.google.android.gms.internal.measurement.m6) this.f9772c;
                com.google.android.gms.common.api.internal.i iVar = (com.google.android.gms.common.api.internal.i) jVar.f34218b;
                if (iVar == null) {
                    return;
                }
                com.google.android.gms.internal.measurement.d6 d6Var = iVar.f6003a;
                m6Var.getClass();
                try {
                    byte[] bArr = (byte[]) m6Var.f17458b;
                    com.google.android.gms.internal.measurement.x0 x0Var = com.google.android.gms.internal.measurement.x0.f17779a;
                    int i13 = com.google.android.gms.internal.measurement.n0.f17470a;
                    com.google.android.gms.internal.measurement.md mdVarU = com.google.android.gms.internal.measurement.md.u(bArr, com.google.android.gms.internal.measurement.x0.f17780b);
                    boolean z10 = false;
                    for (com.google.android.gms.internal.measurement.id idVar : ((com.google.android.gms.internal.measurement.vd) d6Var.f17114c).f17727f) {
                        List listT = mdVarU.t();
                        idVar.getClass();
                        com.google.android.gms.internal.measurement.m6 m6Var2 = com.google.android.gms.internal.measurement.ld.f17417i;
                        m6Var2.getClass();
                        if (listT == null || listT.isEmpty()) {
                            z2 = false;
                        } else {
                            Iterator it = listT.iterator();
                            z2 = false;
                            while (it.hasNext()) {
                                com.google.android.gms.internal.measurement.ed edVar = (com.google.android.gms.internal.measurement.ed) ((ConcurrentHashMap) m6Var2.f17458b).get((String) it.next());
                                if (edVar != null) {
                                    com.google.android.gms.internal.measurement.ld ldVar = edVar.f17153a;
                                    if (ldVar.f17422e) {
                                        com.google.android.gms.common.api.internal.j jVar2 = ldVar.f17418a;
                                        if (jVar2 != null && (jVar2.f6007a || ((q3) jVar2.f6011e).f11887b == 3 || ldVar.f17425h.u())) {
                                            synchronized (ldVar) {
                                                try {
                                                    com.google.android.gms.common.api.internal.j jVar3 = ldVar.f17418a;
                                                    if (jVar3 != null) {
                                                        if (jVar3.f6007a) {
                                                            ldVar.f17418a = null;
                                                            ((AtomicInteger) ldVar.f17424g.f17458b).incrementAndGet();
                                                        } else if ((((q3) jVar3.f6011e).f11887b == 3) || ldVar.f17425h.u()) {
                                                            ldVar.f17418a = null;
                                                            ((AtomicInteger) ldVar.f17424g.f17458b).incrementAndGet();
                                                        }
                                                    }
                                                } catch (Throwable th3) {
                                                    throw th3;
                                                }
                                            }
                                        }
                                        z8 = false;
                                    } else {
                                        z8 = true;
                                    }
                                    z2 |= z8;
                                }
                            }
                        }
                        if (z2 && !z10) {
                            ((com.google.android.gms.internal.measurement.yd) d6Var.f17113b).zza();
                            z10 = true;
                        }
                    }
                    return;
                } catch (com.google.android.gms.internal.measurement.r1 unused) {
                    return;
                }
            case 5:
                zu zuVar = (zu) this.f9771b;
                sr srVar = (sr) this.f9772c;
                String str = zr0.f15760a;
                pu1 pu1Var = (pu1) zuVar.f15779b;
                pu1Var.getClass();
                sq0 sq0Var = new sq0(srVar, 11);
                zg0 zg0Var = pu1Var.f11749a.I;
                zg0Var.c(25, sq0Var);
                zg0Var.d();
                return;
            case 6:
                zu zuVar2 = (zu) this.f9771b;
                du1 du1Var = (du1) this.f9772c;
                zuVar2.getClass();
                String str2 = zr0.f15760a;
                ((pu1) zuVar2.f15779b).f11749a.Z.o(du1Var);
                return;
            case 7:
                oi oiVar = (oi) this.f9772c;
                View view = (View) this.f9771b;
                oiVar.getClass();
                try {
                    ki kiVar = new ki(oiVar.f11331f, oiVar.C, oiVar.D, oiVar.E, oiVar.F, oiVar.G, oiVar.H, oiVar.K);
                    b1.p pVar = u7.k.C.f33313g;
                    synchronized (pVar.f1847b) {
                        try {
                            li liVar = (li) pVar.f1848c;
                            if (liVar != null) {
                                application = liVar.f10229b;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    if (application != null) {
                        String str3 = oiVar.I;
                        if (!TextUtils.isEmpty(str3)) {
                            String str4 = (String) view.getTag(application.getResources().getIdentifier((String) v7.r.f34166e.f34169c.a(yl.Q0), "id", application.getPackageName()));
                            if (str4 != null && str4.equals(str3)) {
                                return;
                            }
                        }
                    }
                    q3 q3VarA = oiVar.a(view, kiVar);
                    kiVar.b();
                    if (q3VarA.f11887b == 0 && q3VarA.f11888c == 0) {
                        return;
                    }
                    int i14 = q3VarA.f11888c;
                    if (i14 == 0 && kiVar.f9839k == 0) {
                        return;
                    }
                    if (i14 == 0) {
                        ob obVar = oiVar.f11329d;
                        synchronized (obVar.f11263b) {
                            try {
                                if (((LinkedList) obVar.f11264c).contains(kiVar)) {
                                    return;
                                }
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                    oiVar.f11329d.n(kiVar);
                    return;
                } catch (Exception e12) {
                    int i15 = z7.z.f37050b;
                    a8.m.d("Exception in fetchContentOnUIThread", e12);
                    u7.k.C.f33314h.d("ContentFetchTask.fetchContent", e12);
                    return;
                }
            case 8:
                boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15183r6)).booleanValue();
                Context context = (Context) this.f9772c;
                b1.p pVar2 = (b1.p) this.f9771b;
                if (zBooleanValue) {
                    try {
                        try {
                            IBinder iBinderB = cf.th.S(context).b("com.google.android.gms.ads.clearcut.DynamiteClearcutLogger");
                            int i16 = ai.f6236a;
                            if (iBinderB != null) {
                                IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.clearcut.IClearcut");
                                zhVar = iInterfaceQueryLocalInterface instanceof bi ? (bi) iInterfaceQueryLocalInterface : new zh(iBinderB, "com.google.android.gms.ads.clearcut.IClearcut", 0);
                            }
                            pVar2.f1847b = zhVar;
                            ((zh) ((bi) pVar2.f1847b)).i4(new e9.b(context));
                            pVar2.f1846a = true;
                            return;
                        } catch (Exception e13) {
                            throw new a8.n(e13);
                        }
                    } catch (a8.n | RemoteException | NullPointerException unused2) {
                        a8.m.a("Cannot dynamite load clearcut");
                        return;
                    }
                }
                return;
            case 9:
                x9.a0 a0Var = u7.k.C.f33308b;
                x9.a0.j(((zzbyy) this.f9772c).f15875a, (AdOverlayInfoParcel) this.f9771b, true, null);
                return;
            case 10:
                a();
                return;
            case 11:
                ty tyVar = (ty) this.f9772c;
                MediaPlayer mediaPlayer = (MediaPlayer) this.f9771b;
                String str5 = "height";
                u00 u00Var = tyVar.f13365c;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue() && u00Var != null && mediaPlayer != null) {
                    try {
                        MediaPlayer.TrackInfo[] trackInfo = mediaPlayer.getTrackInfo();
                        if (trackInfo != null) {
                            HashMap map = new HashMap();
                            while (i11 < trackInfo.length) {
                                MediaPlayer.TrackInfo trackInfo2 = trackInfo[i11];
                                if (trackInfo2 == null) {
                                    trackInfoArr = trackInfo;
                                } else {
                                    int trackType = trackInfo2.getTrackType();
                                    trackInfoArr = trackInfo;
                                    if (trackType == i12) {
                                        MediaFormat format2 = trackInfo2.getFormat();
                                        if (format2 != null) {
                                            if (format2.containsKey("frame-rate")) {
                                                try {
                                                    map.put("frameRate", String.valueOf(format2.getFloat("frame-rate")));
                                                } catch (ClassCastException unused3) {
                                                    map.put("frameRate", String.valueOf(format2.getInteger("frame-rate")));
                                                }
                                            }
                                            if (format2.containsKey("bitrate")) {
                                                Integer numValueOf = Integer.valueOf(format2.getInteger("bitrate"));
                                                tyVar.O = numValueOf;
                                                map.put("bitRate", String.valueOf(numValueOf));
                                            }
                                            if (format2.containsKey("width") && format2.containsKey(str5)) {
                                                int integer = format2.getInteger("width");
                                                int integer2 = format2.getInteger(str5);
                                                StringBuilder sb2 = new StringBuilder(s.f0.e(integer, 1) + String.valueOf(integer2).length());
                                                sb2.append(integer);
                                                sb2.append("x");
                                                sb2.append(integer2);
                                                map.put("resolution", sb2.toString());
                                            }
                                            if (format2.containsKey("mime")) {
                                                map.put("videoMime", format2.getString("mime"));
                                            }
                                            if (Build.VERSION.SDK_INT >= 30 && format2.containsKey("codecs-string")) {
                                                map.put("videoCodec", format2.getString("codecs-string"));
                                            }
                                        }
                                        i11++;
                                        trackInfo = trackInfoArr;
                                        str5 = str5;
                                        i12 = 1;
                                    } else if (trackType == 2 && (format = trackInfo2.getFormat()) != null) {
                                        if (format.containsKey("mime")) {
                                            map.put("audioMime", format.getString("mime"));
                                        }
                                        if (Build.VERSION.SDK_INT >= 30 && format.containsKey("codecs-string")) {
                                            map.put("audioCodec", format.getString("codecs-string"));
                                        }
                                    }
                                }
                                str5 = str5;
                                i11++;
                                trackInfo = trackInfoArr;
                                str5 = str5;
                                i12 = 1;
                                break;
                            }
                            if (!map.isEmpty()) {
                                u00Var.c("onMetadataEvent", map);
                            }
                        }
                    } catch (RuntimeException e14) {
                        u7.k.C.f33314h.d("AdMediaPlayerView.reportMetadata", e14);
                    }
                }
                yy yyVar = tyVar.M;
                if (yyVar != null) {
                    yyVar.e();
                    return;
                }
                return;
            case 12:
                kz kzVar = (kz) this.f9771b;
                String str6 = (String) this.f9772c;
                yy yyVar2 = kzVar.C;
                if (yyVar2 != null) {
                    yyVar2.c("exception", "what", "ExoPlayerAdapter exception", "extra", str6);
                    return;
                }
                return;
            case 13:
                AtomicInteger atomicInteger = k00.Q;
                ((u00) this.f9771b).c("onGcacheInfoEvent", (HashMap) this.f9772c);
                return;
            case 14:
                ((k10) this.f9771b).t((String) this.f9772c);
                return;
            case 15:
                n10 n10Var = (n10) this.f9771b;
                String str7 = (String) this.f9772c;
                ry0 ry0Var = n10Var.f10736a;
                Uri uri = Uri.parse(str7);
                o10 o10Var = ((k10) ry0Var.f12567b).J;
                if (o10Var != null) {
                    o10Var.h(uri);
                    return;
                } else {
                    int i17 = z7.z.f37050b;
                    a8.m.c("Unable to pass GMSG, no AdWebViewClient for AdWebView!");
                    return;
                }
            case 16:
                f30 f30Var = (f30) this.f9771b;
                Runnable runnable = (Runnable) this.f9772c;
                w8.z.d("Adapters must be initialized on the main thread.");
                HashMap map2 = u7.k.C.f33314h.g().n().f6373c;
                if (map2.isEmpty()) {
                    return;
                }
                if (runnable != null) {
                    try {
                        runnable.run();
                    } catch (Throwable th6) {
                        int i18 = z7.z.f37050b;
                        a8.m.g("Could not initialize rewarded ads.", th6);
                        return;
                    }
                    break;
                }
                if (((ks) ((AtomicReference) f30Var.f7845c.f8261a.f15754d).get()) != null) {
                    HashMap map3 = new HashMap();
                    Iterator it2 = map2.values().iterator();
                    while (it2.hasNext()) {
                        for (gs gsVar : ((hs) it2.next()).f8787a) {
                            String str8 = gsVar.f8374b;
                            for (String str9 : gsVar.f8373a) {
                                if (!map3.containsKey(str9)) {
                                    map3.put(str9, new ArrayList());
                                }
                                if (str8 != null) {
                                    ((List) map3.get(str9)).add(str8);
                                }
                            }
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map3.entrySet()) {
                        String str10 = (String) entry.getKey();
                        try {
                            yi0 yi0VarA = f30Var.f7846d.a(str10, jSONObject);
                            if (yi0VarA != null) {
                                ar0 ar0Var = (ar0) yi0VarA.f14877b;
                                boolean zA = ar0Var.a();
                                ms msVar = ar0Var.f6316a;
                                if (!zA) {
                                    try {
                                        if (msVar.o()) {
                                            try {
                                                msVar.f3(new e9.b(f30Var.f7843a), (tj0) yi0VarA.f14878c, (List) entry.getValue());
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(str10).length() + 45);
                                                sb3.append("Initialized rewarded video mediation adapter ");
                                                sb3.append(str10);
                                                String string = sb3.toString();
                                                int i19 = z7.z.f37050b;
                                                a8.m.a(string);
                                            } catch (Throwable th7) {
                                                throw new uq0(th7);
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        throw new uq0(th8);
                                    }
                                }
                            }
                        } catch (uq0 e15) {
                            String strJ = a4.a.j(new StringBuilder(String.valueOf(str10).length() + 56), "Failed to initialize rewarded video mediation adapter \"", str10, "\"");
                            int i20 = z7.z.f37050b;
                            a8.m.g(strJ, e15);
                        }
                    }
                    return;
                }
                return;
            case 17:
                w30 w30Var = (w30) this.f9771b;
                Throwable th9 = (Throwable) this.f9772c;
                Context context2 = w30Var.f14050a;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14919bc)).booleanValue()) {
                    dv.e(context2).b("AttributionReporting.getUpdatedUrlAndRegisterSource", th9);
                    return;
                } else {
                    dv.a(context2).b("AttributionReportingSampled.getUpdatedUrlAndRegisterSource", th9);
                    return;
                }
            case 18:
                p40 p40Var = (p40) this.f9771b;
                JSONObject jSONObject2 = (JSONObject) this.f9772c;
                String string2 = jSONObject2.toString();
                String strJ2 = a4.a.j(new StringBuilder(string2.length() + 31), "Calling AFMA_updateActiveView(", string2, ")");
                int i21 = z7.z.f37050b;
                a8.m.a(strJ2);
                p40Var.f11516a.b("AFMA_updateActiveView", jSONObject2);
                return;
            case 19:
                try {
                    ((f90) this.f9771b).mo38zza(this.f9772c);
                    return;
                } catch (Throwable th10) {
                    u7.k.C.f33314h.e("EventEmitter.notify", th10);
                    z7.z.l("Event emitter exception.", th10);
                    return;
                }
            case 20:
                ba0 ba0Var = (ba0) this.f9771b;
                Object objApply = ((ou1) this.f9772c).apply(ba0Var.f6525f);
                ba0Var.f6525f = objApply;
                pa.k0 k0Var = new pa.k0(18, ba0Var, objApply);
                aq0 aq0Var = (aq0) ba0Var.f6522c;
                if (aq0Var.f6314a.getLooper().getThread().isAlive()) {
                    aq0Var.g(k0Var);
                    return;
                }
                return;
            case 21:
                ((db0) this.f9771b).h((uh) this.f9772c);
                return;
            case 22:
                b();
                return;
            case 23:
                ((xe0) this.f9771b).f14551d.a((String) this.f9772c, null);
                return;
            case 24:
                c();
                return;
            case 25:
                try {
                    ((rq) this.f9772c).t1(((sf0) this.f9771b).b());
                    return;
                } catch (RemoteException e16) {
                    int i22 = z7.z.f37050b;
                    a8.m.d("", e16);
                    return;
                }
            case 26:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue() && bp1.F.f11534b) {
                    View view2 = (View) this.f9772c;
                    uu0 uu0Var = (uu0) this.f9771b;
                    yu0 yu0Var = yu0.f15390a;
                    if (uu0Var.f13691f) {
                        return;
                    }
                    uu0Var.f13687b.a(view2, yu0Var);
                    return;
                }
                return;
            case 27:
                av0 av0Var = (av0) this.f9771b;
                dl0 dl0Var = (dl0) this.f9772c;
                Iterator it3 = av0Var.f6339d.values().iterator();
                while (it3.hasNext()) {
                    ((uu0) it3.next()).c();
                }
                Timer timer = new Timer();
                timer.schedule(new ki0(av0Var, dl0Var, timer), 1000L);
                return;
            case 28:
                mj0 mj0Var = (mj0) this.f9771b;
                u00 u00Var2 = (u00) this.f9772c;
                u00Var2.S0();
                rq0 rq0Var = mj0Var.f10619d;
                m10 m10VarZzh = u00Var2.zzh();
                v7.y2 y2Var = rq0Var.f12487a;
                if (y2Var != null && m10VarZzh != null) {
                    m10VarZzh.j4(y2Var);
                }
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f14927c2)).booleanValue() || u00Var2.isAttachedToWindow()) {
                    return;
                }
                u00Var2.onPause();
                u00Var2.R0();
                return;
            default:
                wk0 wk0Var = (wk0) ((lg) this.f9771b).f10216b;
                Context context3 = (Context) this.f9772c;
                wk0Var.getClass();
                ConnectivityManager connectivityManager = (ConnectivityManager) context3.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i4 = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i4 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i4 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i4 = 4;
                                        break;
                                    case 13:
                                        i4 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i4 = 6;
                                        break;
                                    case 18:
                                        i4 = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            i4 = 9;
                                        } else {
                                            i4 = 0;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i4 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i4 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i4 = 4;
                                        break;
                                    case 13:
                                        i4 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i4 = 6;
                                        break;
                                    case 18:
                                        i4 = 2;
                                        break;
                                    case 20:
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            i4 = 9;
                                        } else {
                                            i4 = 0;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i4 = type != 9 ? 8 : 7;
                            } else {
                                i4 = 5;
                            }
                        }
                    } catch (SecurityException unused4) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i4 != 5) {
                    wk0Var.c(i4);
                    return;
                }
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context3.getSystemService("phone");
                    if (telephonyManager == null) {
                        throw null;
                    }
                    gi0 gi0Var = new gi0(wk0Var);
                    telephonyManager.registerTelephonyCallback(wk0Var.f14222a, gi0Var);
                    telephonyManager.unregisterTelephonyCallback(gi0Var);
                    return;
                } catch (RuntimeException unused5) {
                    wk0Var.c(5);
                    return;
                }
        }
    }

    public String toString() {
        String str;
        switch (this.f9770a) {
            case 0:
                ju0 ju0Var = new ju0(ka1.class.getSimpleName());
                ja1 ja1Var = (ja1) this.f9772c;
                bc0 bc0Var = new bc0(15);
                ((bc0) ju0Var.f9496d).f6536c = bc0Var;
                ju0Var.f9496d = bc0Var;
                bc0Var.f6535b = ja1Var;
                return ju0Var.toString();
            case 3:
                Runnable runnable = (Runnable) this.f9771b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb2 = new StringBuilder("SequentialExecutorWorker{state=");
                int i4 = ((cb.k) this.f9772c).f3119c;
                if (i4 == 1) {
                    str = "IDLE";
                } else if (i4 == 2) {
                    str = "QUEUING";
                } else if (i4 != 3) {
                    str = i4 != 4 ? "null" : "RUNNING";
                } else {
                    str = "QUEUED";
                }
                sb2.append(str);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ka1(int i4, Object obj, Object obj2, boolean z2) {
        this.f9770a = i4;
        this.f9771b = obj2;
        this.f9772c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ka1(db0 db0Var, ec0 ec0Var) {
        this.f9770a = 21;
        this.f9771b = db0Var;
        this.f9772c = (uh) ec0Var;
    }

    public ka1(ab.f fVar, String str) {
        this.f9770a = 1;
        this.f9772c = fVar;
        w8.z.e(str);
        this.f9771b = str;
    }

    public ka1(cb.k kVar) {
        this.f9770a = 3;
        this.f9772c = kVar;
    }
}
