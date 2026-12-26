package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dl0 implements m, q7, w8.c, InitializationStatus, oy, c8.e, ja1, vr0, f90, r10, qh0, p50 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f7311c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static dl0 f7312d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7314b;

    public /* synthetic */ dl0(Object obj, int i4) {
        this.f7313a = i4;
        this.f7314b = obj;
    }

    @Override // w8.c
    public void M(v8.b bVar) {
        fj fjVar = (fj) this.f7314b;
        synchronized (fjVar.f8023c) {
            try {
                fjVar.f8026f = null;
                if (((ij) fjVar.f8024d) != null) {
                    fjVar.f8024d = null;
                }
                fjVar.f8023c.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void a(long j, long j10, long j11) {
        int[] iArr = {1857962504, 67802545, 822753858, 1178641841, 1658857550, -1514359837, 393474692, 1520223205, 452867621};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        yc ycVar = new yc(j, j10, j11);
        ArrayDeque arrayDeque = (ArrayDeque) this.f7314b;
        if (arrayDeque.size() >= (hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15) ^ (i16 % 452867621))) {
            throw new zc();
        }
        arrayDeque.push(ycVar);
    }

    @Override // com.google.android.gms.internal.ads.qh0
    public /* synthetic */ ListenableFuture b(qv qvVar) {
        return ((wh0) ((jt1) ((zq0) this.f7314b).f15754d).zzb()).j4(qvVar, Binder.getCallingUid());
    }

    @Override // com.google.android.gms.internal.ads.m
    public r71 c(int i4, ii iiVar, int[] iArr) {
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iiVar.f9061a) {
            int i12 = i4;
            ii iiVar2 = iiVar;
            h hVar = new h(i12, iiVar2, i10, (k) this.f7314b, iArr[i10]);
            int length = objArrCopyOf.length;
            int i13 = i11 + 1;
            int iD = p61.d(length, i13);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i11] = hVar;
            i10++;
            i11 = i13;
            i4 = i12;
            iiVar = iiVar2;
        }
        return v61.p(objArrCopyOf, i11);
    }

    public void d(j2 j2Var) {
        long[] jArr = j2Var.f9253e;
        if (jArr.length > 0) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f7314b;
            if (linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
                return;
            }
            linkedHashMap.put(Long.valueOf(jArr[0]), j2Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.q7
    public void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        f50 f50VarA;
        bn0 bn0Var = (bn0) this.f7314b;
        bn0Var.z(i4 + i10, bArr);
        bn0Var.E(i4);
        ArrayList arrayList = new ArrayList();
        while (bn0Var.B() > 0) {
            iz.u("Incomplete Mp4Webvtt Top Level box header found.", bn0Var.B() >= 8);
            int iB = bn0Var.b() - 8;
            if (bn0Var.b() == 1987343459) {
                CharSequence charSequenceA = null;
                b50 b50VarA = null;
                while (iB > 0) {
                    iz.u("Incomplete vtt cue box header found.", iB >= 8);
                    int iB2 = bn0Var.b();
                    int iB3 = bn0Var.b();
                    int i11 = iB - 8;
                    int i12 = iB2 - 8;
                    byte[] bArr2 = bn0Var.f6617a;
                    int i13 = bn0Var.f6618b;
                    String str = zr0.f15760a;
                    String str2 = new String(bArr2, i13, i12, StandardCharsets.UTF_8);
                    bn0Var.G(i12);
                    if (iB3 == 1937011815) {
                        x8 x8Var = new x8();
                        y8.c(str2, x8Var);
                        b50VarA = x8Var.a();
                    } else if (iB3 == 1885436268) {
                        charSequenceA = y8.a(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                    iB = i11 - i12;
                }
                if (charSequenceA == null) {
                    charSequenceA = "";
                }
                if (b50VarA != null) {
                    b50VarA.f6464a = charSequenceA;
                    b50VarA.f6465b = null;
                    f50VarA = b50VarA.a();
                } else {
                    Pattern pattern = y8.f14790a;
                    x8 x8Var2 = new x8();
                    x8Var2.f14483c = charSequenceA;
                    f50VarA = x8Var2.a().a();
                }
                arrayList.add(f50VarA);
            } else {
                bn0Var.G(iB);
            }
        }
        cVar.mo33zza(new l7(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    public yy1[] f(Handler handler, pu1 pu1Var, pu1 pu1Var2) {
        k00 k00Var = (k00) this.f7314b;
        qx1 qx1Var = qx1.f12190e;
        Context context = k00Var.f9586a;
        vx1 vx1Var = new vx1();
        vx1Var.f14001b = context;
        vx1Var.f14002c = sw1.f12955f;
        iz.N(!vx1Var.f14000a);
        vx1Var.f14000a = true;
        if (((ju0) vx1Var.f14005f) == null) {
            vx1Var.f14005f = new ju0(new f20[0]);
        }
        if (((rx1) vx1Var.f14004e) == null) {
            if (((u50) vx1Var.C) == null) {
                vx1Var.C = new u50(context, 26);
            }
            if (((bc1) vx1Var.f14003d) == null) {
                vx1Var.f14003d = bc1.f6541f;
            }
            ju0 ju0Var = new ju0(context);
            sw1 sw1Var = context != null ? null : (sw1) vx1Var.f14002c;
            Context context2 = (Context) ju0Var.f9494b;
            if (context2 == null) {
                ju0Var.f9495c = sw1Var;
            }
            u50 u50Var = (u50) vx1Var.C;
            ju0Var.f9496d = u50Var;
            if (u50Var == null) {
                ju0Var.f9496d = new u50(context2, 26);
            }
            vx1Var.f14004e = new rx1(ju0Var);
        } else {
            iz.N(((u50) vx1Var.C) == null);
            iz.N(((bc1) vx1Var.f14003d) == null);
        }
        by1 by1Var = new by1(context, new cv(context), handler, pu1Var2, new zx1(vx1Var));
        com.google.android.gms.common.api.internal.r rVar = new com.google.android.gms.common.api.internal.r();
        rVar.f6033b = context;
        rVar.f6034c = qx1.f12190e;
        rVar.f6035d = new cv(context);
        rVar.f6034c = qx1Var;
        rVar.f6036e = handler;
        rVar.f6037f = pu1Var;
        iz.N(!rVar.f6032a);
        Handler handler2 = (Handler) rVar.f6036e;
        iz.N((handler2 == null && ((pu1) rVar.f6037f) == null) || !(handler2 == null || ((pu1) rVar.f6037f) == null));
        rVar.f6032a = true;
        return new yy1[]{by1Var, new z0(rVar)};
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        int i4 = this.f7313a;
    }

    @Override // com.google.android.gms.ads.initialization.InitializationStatus
    public Map getAdapterStatusMap() {
        return (HashMap) this.f7314b;
    }

    @Override // c8.e
    public void h(u8.m mVar) {
        try {
            ((ft) this.f7314b).b(mVar.p());
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
    }

    public j2 l() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (j2 j2Var : ((LinkedHashMap) this.f7314b).values()) {
            arrayList.add(j2Var.f9250b);
            arrayList2.add(j2Var.f9251c);
            arrayList3.add(j2Var.f9252d);
            arrayList4.add(j2Var.f9253e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()][]);
        long length = 0;
        for (int[] iArr2 : iArr) {
            length += (long) iArr2.length;
        }
        int i4 = (int) length;
        iz.G(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i4));
        int[] iArr3 = new int[i4];
        int i10 = 0;
        for (int[] iArr4 : iArr) {
            int length2 = iArr4.length;
            System.arraycopy(iArr4, 0, iArr3, i10, length2);
            i10 += length2;
        }
        return new j2(iArr3, tt.o((long[][]) arrayList2.toArray(new long[arrayList2.size()][])), tt.o((long[][]) arrayList3.toArray(new long[arrayList3.size()][])), tt.o((long[][]) arrayList4.toArray(new long[arrayList4.size()][])));
    }

    public yc m() {
        return (yc) Optional.ofNullable((yc) ((ArrayDeque) this.f7314b).peek()).orElseThrow(xc.f14507b);
    }

    public String n(Context context) {
        String string;
        zy0 zy0Var = (zy0) this.f7314b;
        oz0 oz0Var = zy0Var.f15857e;
        zz0 zz0Var = zy0Var.f15853a;
        boolean z2 = zy0Var.f15863l;
        a41 a41Var = zy0Var.f15856d;
        long j = zy0Var.f15861i;
        boolean z8 = zy0Var.j && System.currentTimeMillis() - j <= zy0Var.f15862k;
        z31 z31VarA = a41Var.a(3);
        q91 q91VarT = r41.T(z2 ? r41.a0(zz0Var.a()) : zz0Var.a(), new bs(14, zy0Var, context), da1.f7227a);
        try {
            try {
                try {
                    z31VarA.a();
                    string = (String) q91VarT.get(z8 ? zy0Var.f15860h : zy0Var.f15858f, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    z31VarA.b(e10);
                    string = "";
                } catch (Throwable th2) {
                    z31VarA.b(th2);
                    throw th2;
                }
            } catch (ExecutionException e11) {
                e = e11;
                Throwable cause = e.getCause();
                if (cause != null) {
                    e = cause;
                }
                z31VarA.b(e);
                string = Integer.toString(3);
            } catch (TimeoutException unused) {
                if (z2) {
                    q91VarT.cancel(false);
                }
                if (z8) {
                    string = ((w11) zy0Var.f15859g.zzb()).a(j);
                } else {
                    a41Var.b(56);
                    string = Integer.toString(17);
                }
            }
            z31VarA.c();
            oz0Var.zzb();
            return string;
        } catch (Throwable th3) {
            z31VarA.c();
            oz0Var.zzb();
            throw th3;
        }
    }

    public String o(Context context, String str, View view) {
        String string;
        zy0 zy0Var = (zy0) this.f7314b;
        oz0 oz0Var = zy0Var.f15857e;
        zz0 zz0Var = zy0Var.f15853a;
        a41 a41Var = zy0Var.f15856d;
        z31 z31VarA = a41Var.a(5);
        boolean z2 = zy0Var.f15863l;
        q91 q91VarT = r41.T(z2 ? r41.a0(zz0Var.a()) : zz0Var.a(), new zr((Object) zy0Var, (Object) context, str, (Object) view, 7), da1.f7227a);
        try {
            try {
                try {
                    try {
                        z31VarA.a();
                        string = (String) q91VarT.get(zy0Var.f15858f, TimeUnit.MILLISECONDS);
                    } catch (Throwable th2) {
                        z31VarA.b(th2);
                        throw th2;
                    }
                } catch (TimeoutException unused) {
                    if (z2) {
                        q91VarT.cancel(false);
                    }
                    a41Var.b(58);
                    string = Integer.toString(17);
                }
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                z31VarA.b(e10);
                string = "";
            } catch (ExecutionException e11) {
                Throwable th3 = e11;
                Throwable cause = th3.getCause();
                if (cause != null) {
                    th3 = cause;
                }
                z31VarA.b(th3);
                string = Integer.toString(3);
            }
            z31VarA.c();
            oz0Var.zzb();
            return string;
        } catch (Throwable th4) {
            z31VarA.c();
            oz0Var.zzb();
            throw th4;
        }
    }

    @Override // c8.e
    public /* synthetic */ Object onSuccess(Object obj) {
        throw new ClassCastException();
    }

    public void p(MotionEvent motionEvent) {
        m01 m01Var = ((zy0) this.f7314b).f15854b;
        i01 i01Var = (i01) m01Var.f10412f.get();
        if (i01Var == null) {
            m01Var.f10411e.b(54);
        } else {
            i01Var.c(motionEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9, types: [com.google.android.gms.internal.ads.ex] */
    @Override // com.google.android.gms.internal.ads.vr0
    public Object zza(Object obj) throws Throwable {
        g8.a aVar;
        g8.c cVar;
        g8.b bVar;
        switch (this.f7313a) {
            case 17:
                nq0 nq0Var = (nq0) obj;
                com.google.android.gms.common.api.internal.n nVar = ((c60) this.f7314b).f6804d;
                ArrayList arrayList = (ArrayList) nq0Var.f10971b.f8823d;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    mq0 mq0Var = (mq0) obj2;
                    Map map = nVar.f6022a;
                    String str = mq0Var.f10672a;
                    JSONObject jSONObject = mq0Var.f10673b;
                    if (map.containsKey(str) && jSONObject != null) {
                        r30 r30Var = (r30) map.get(str);
                        switch (r30Var.f12290a) {
                            case 0:
                                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Sa)).booleanValue()) {
                                    continue;
                                } else {
                                    gg0 gg0Var = (gg0) r30Var.f12291b;
                                    synchronized (gg0Var) {
                                        gg0Var.f8285p = jSONObject;
                                    }
                                }
                                break;
                            case 1:
                                if (jSONObject.has("AvailableMemoryTier")) {
                                    int iOptInt = jSONObject.optInt("AvailableMemoryTier", -1);
                                    g8.b[] bVarArrValues = g8.b.values();
                                    int length = bVarArrValues.length;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < length) {
                                            bVar = bVarArrValues[i10];
                                            if (bVar.f22122a != iOptInt) {
                                                i10++;
                                            }
                                        } else {
                                            bVar = null;
                                        }
                                    }
                                    if (bVar != null) {
                                        ((g8.d) r30Var.f12291b).f22129d.set(bVar);
                                    }
                                }
                                if (jSONObject.has("AvailableProcessorTier")) {
                                    int iOptInt2 = jSONObject.optInt("AvailableProcessorTier", -1);
                                    g8.c[] cVarArrValues = g8.c.values();
                                    int length2 = cVarArrValues.length;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < length2) {
                                            cVar = cVarArrValues[i11];
                                            if (cVar.f22125a != iOptInt2) {
                                                i11++;
                                            }
                                        } else {
                                            cVar = null;
                                        }
                                    }
                                    if (cVar != null) {
                                        ((g8.d) r30Var.f12291b).f22130e.set(cVar);
                                    }
                                }
                                if (!jSONObject.has("AdvertisedMemoryTier")) {
                                    continue;
                                } else {
                                    int iOptInt3 = jSONObject.optInt("AdvertisedMemoryTier", -1);
                                    g8.a[] aVarArrValues = g8.a.values();
                                    int length3 = aVarArrValues.length;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < length3) {
                                            g8.a aVar2 = aVarArrValues[i12];
                                            if (aVar2.f22119a == iOptInt3) {
                                                aVar = aVar2;
                                            } else {
                                                i12++;
                                            }
                                        } else {
                                            aVar = null;
                                        }
                                    }
                                    if (aVar == null) {
                                        continue;
                                    } else {
                                        g8.d dVar = (g8.d) r30Var.f12291b;
                                        synchronized (dVar) {
                                            dVar.f22128c.set(aVar);
                                            dVar.f22126a.getSharedPreferences("admob", 0).edit().putInt("advertised_memory_tier", aVar.f22119a).apply();
                                        }
                                    }
                                }
                                break;
                            default:
                                ((ex) ((oa0) r30Var.f12291b).f11259c).a(jSONObject.optBoolean("npa_reset") ? -1 : jSONObject.optBoolean("npa"), jSONObject.optLong("timestamp"));
                                break;
                        }
                    } else {
                        Map map2 = nVar.f6023b;
                        if (map2.containsKey(str) && jSONObject != null) {
                            k30 k30Var = (k30) map2.get(str);
                            HashMap map3 = new HashMap();
                            Iterator<String> itKeys = jSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String strOptString = jSONObject.optString(next);
                                if (strOptString != null) {
                                    map3.put(next, strOptString);
                                }
                            }
                            k30Var.a(map3);
                        }
                    }
                }
                return nq0Var;
            default:
                ji0.Q((SQLiteDatabase) obj, (a8.p) this.f7314b);
                return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        switch (this.f7313a) {
            case 16:
                e40 e40Var = (e40) this.f7314b;
                vt0 vt0Var = e40Var.C;
                nq0 nq0Var = e40Var.f7555e;
                hq0 hq0Var = e40Var.f7556f;
                e40Var.D.b(true == u7.k.C.f33314h.i(e40Var.f7551a) ? 2 : 1, vt0Var.a(nq0Var, hq0Var, false, "", (String) obj, hq0Var.f8733c, null, null));
                break;
            case 24:
                ((yf0) obj).I = true;
                ((og0) this.f7314b).f11318d.b();
                break;
            default:
                nq0 nq0Var2 = (nq0) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14892a3)).booleanValue()) {
                    ((ch0) this.f7314b).f6881k.h(nq0Var2);
                }
                break;
        }
    }

    public dl0(int i4) {
        this.f7313a = i4;
        switch (i4) {
            case 5:
                this.f7314b = new bn0();
                break;
            case 6:
            default:
                this.f7314b = new LinkedHashMap();
                break;
            case 7:
                this.f7314b = new ArrayDeque();
                break;
        }
    }

    public dl0(Context context, Executor executor) {
        this.f7313a = 8;
        this.f7314b = r41.F(executor, new sf(context, 0));
    }

    public dl0(ao aoVar) {
        go foVar;
        this.f7313a = 10;
        this.f7314b = new ArrayList();
        try {
            aoVar.zza();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        try {
            ArrayList arrayListZzb = aoVar.zzb();
            int size = arrayListZzb.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListZzb.get(i4);
                i4++;
                if (obj instanceof IBinder) {
                    IBinder iBinder = (IBinder) obj;
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    foVar = iInterfaceQueryLocalInterface instanceof go ? (go) iInterfaceQueryLocalInterface : new fo(iBinder);
                } else {
                    foVar = null;
                }
                if (foVar != null) {
                    ((ArrayList) this.f7314b).add(new ho(foVar));
                }
            }
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
    }

    public dl0(or orVar) {
        this.f7313a = 12;
        Objects.requireNonNull(orVar);
        this.f7314b = orVar;
    }

    public dl0(ut utVar, ft ftVar, ps psVar) {
        this.f7313a = 13;
        this.f7314b = ftVar;
    }

    public dl0(Context context, jy jyVar, bz0 bz0Var) {
        this.f7313a = 1;
        context.getClass();
        jyVar.getClass();
        this.f7314b = (zy0) ((mt1) new ai.a(jyVar, context, bz0Var).f979m).zzb();
    }

    private final void i(Throwable th2) {
    }

    private final void j(Throwable th2) {
    }

    private final void k(Throwable th2) {
    }

    @Override // com.google.android.gms.internal.ads.p50
    /* JADX INFO: renamed from: zza */
    public v7.a2 mo44zza() throws uq0 {
        try {
            return ((ar0) this.f7314b).f6316a.H();
        } catch (Throwable th2) {
            throw new uq0(th2);
        }
    }

    @Override // com.google.android.gms.internal.ads.r10
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo37zza() {
        switch (this.f7313a) {
            case 22:
                ((lj) this.f7314b).d();
                break;
            default:
                ListenableFuture listenableFutureA = ((y7) this.f7314b).a();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.T8)).booleanValue()) {
                    mc1 mc1Var = new mc1("persistFlags", 5);
                    listenableFutureA.a(new ka1(0, listenableFutureA, mc1Var), ky.f9970h);
                } else {
                    s80.p(listenableFutureA, "persistFlags", ky.f9970h);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public /* synthetic */ void mo38zza(Object obj) {
        switch (this.f7313a) {
            case 12:
                z7.z.k("Releasing engine reference.");
                ((or) this.f7314b).f11386e.t();
                break;
            case 18:
                ((r70) obj).e((v7.z1) this.f7314b);
                break;
            case 19:
                ((k80) obj).b((v7.f3) this.f7314b);
                break;
            case 20:
                ((c90) obj).f((tk) this.f7314b);
                break;
            default:
                ((z90) obj).a((h8.m) this.f7314b);
                break;
        }
    }
}
