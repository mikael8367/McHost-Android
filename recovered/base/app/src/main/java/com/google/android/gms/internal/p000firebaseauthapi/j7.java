package com.google.android.gms.internal.p000firebaseauthapi;

import a6.j;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import androidx.lifecycle.g1;
import cf.e1;
import cf.t5;
import cf.x5;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.internal.ads.b70;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.measurement.hc;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.perf.metrics.Trace;
import g4.c0;
import g4.o;
import g4.s;
import ge.a;
import hb.v;
import id.p;
import j0.r;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import kotlin.jvm.internal.m;
import n6.h;
import od.b;
import org.json.JSONException;
import org.json.JSONObject;
import p6.c;
import p6.e;
import p6.i;
import p6.l;
import pa.d0;
import pa.e0;
import pa.f0;
import pa.g0;
import pa.m0;
import pa.p0;
import pa.x0;
import pa.y;
import pa.y0;
import pa.z0;
import q6.g;
import s1.l1;
import t.f;
import t6.d;
import v.l0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class j7 implements z6, SuccessContinuation, OnCompleteListener, l0, h, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16543c;

    public /* synthetic */ j7(int i4, Object obj, Object obj2) {
        this.f16541a = i4;
        this.f16543c = obj;
        this.f16542b = obj2;
    }

    public static e z(i iVar, Throwable th2) {
        if (th2 instanceof l) {
            iVar.getClass();
            c cVar = iVar.f29701z;
            cVar.getClass();
            c cVar2 = d.f32837a;
            cVar.getClass();
        } else {
            iVar.f29701z.getClass();
            c cVar3 = d.f32837a;
        }
        return new e(null, iVar, th2);
    }

    public a A(float f10, float f11, int i4, int i10) throws id.i {
        a aVarB;
        a aVarB2;
        int i11 = (int) (f11 * f10);
        int iMax = Math.max(0, i4 - i11);
        b bVar = (b) this.f16542b;
        int iMin = Math.min(bVar.f28606a - 1, i4 + i11) - iMax;
        float f12 = 3.0f * f10;
        if (iMin < f12) {
            throw id.i.f23856c;
        }
        int iMax2 = Math.max(0, i10 - i11);
        int iMin2 = Math.min(bVar.f28607b - 1, i10 + i11) - iMax2;
        if (iMin2 < f12) {
            throw id.i.f23856c;
        }
        b bVar2 = (b) this.f16542b;
        ge.b bVar3 = new ge.b(bVar2, iMax, iMax2, iMin, iMin2, f10, (p) this.f16543c);
        int i12 = bVar3.f22274e;
        int i13 = bVar3.f22272c;
        int i14 = i12 + i13;
        int i15 = bVar3.f22275f;
        int i16 = (i15 / 2) + bVar3.f22273d;
        int[] iArr = new int[3];
        for (int i17 = 0; i17 < i15; i17++) {
            int i18 = ((i17 & 1) == 0 ? (i17 + 1) / 2 : -((i17 + 1) / 2)) + i16;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i19 = i13;
            while (i19 < i14 && !bVar2.c(i19, i18)) {
                i19++;
            }
            int i20 = 0;
            while (i19 < i14) {
                if (!bVar2.c(i19, i18)) {
                    if (i20 == 1) {
                        i20++;
                    }
                    iArr[i20] = iArr[i20] + 1;
                } else if (i20 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i20 != 2) {
                    i20++;
                    iArr[i20] = iArr[i20] + 1;
                } else {
                    if (bVar3.a(iArr) && (aVarB2 = bVar3.b(i18, i19, iArr)) != null) {
                        return aVarB2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i20 = 1;
                }
                i19++;
            }
            if (bVar3.a(iArr) && (aVarB = bVar3.b(i18, i14, iArr)) != null) {
                return aVarB;
            }
        }
        ArrayList arrayList = bVar3.f22271b;
        if (arrayList.isEmpty()) {
            throw id.i.f23856c;
        }
        return (a) arrayList.get(0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory B(String str) {
        Bundle bundle;
        Map map;
        Object obj;
        if (((Map) this.f16543c) == null) {
            Context context = (Context) this.f16542b;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.f16543c = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.f16543c = map;
        }
        String str4 = (String) ((Map) this.f16543c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e10) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e10);
            return null;
        } catch (IllegalAccessException e11) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e11);
            return null;
        } catch (InstantiationException e12) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e12);
            return null;
        } catch (NoSuchMethodException e13) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e13);
            return null;
        } catch (InvocationTargetException e14) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e14);
            return null;
        }
    }

    public File C() {
        if (((File) this.f16542b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.f16542b) == null) {
                        String str = "PersistedInstallation." + ((ra.e) this.f16543c).f() + ".json";
                        ra.e eVar = (ra.e) this.f16543c;
                        eVar.a();
                        File file = new File(eVar.f31526a.getNoBackupFilesDir(), str);
                        this.f16542b = file;
                        if (file.exists()) {
                            return (File) this.f16542b;
                        }
                        ra.e eVar2 = (ra.e) this.f16543c;
                        eVar2.a();
                        File file2 = new File(eVar2.f31526a.getFilesDir(), str);
                        if (file2.exists() && !file2.renameTo((File) this.f16542b)) {
                            Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                            return file2;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (File) this.f16542b;
    }

    public void D(dc.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", bVar.f19508a);
            jSONObject.put("Status", f.d(bVar.f19509b));
            jSONObject.put("AuthToken", bVar.f19510c);
            jSONObject.put("RefreshToken", bVar.f19511d);
            jSONObject.put("TokenCreationEpochInSecs", bVar.f19513f);
            jSONObject.put("ExpiresInSecs", bVar.f19512e);
            jSONObject.put("FisError", bVar.f19514g);
            ra.e eVar = (ra.e) this.f16543c;
            eVar.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", eVar.f31526a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(C())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public boolean E() {
        return !(((l1) ((f) this.f16543c).f16407c).isEmpty() && ((l1) ((f) this.f16542b).f16407c).isEmpty());
    }

    public void F(String token) {
        m.f(token, "token");
        ((ConcurrentHashMap.KeySetView) this.f16543c).add(token);
    }

    public boolean G(String token, boolean z2) {
        m.f(token, "token");
        return (z2 || ((ConcurrentHashMap.KeySetView) this.f16543c).contains(token)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public p6.m H(i iVar, g gVar) {
        List list = iVar.f29682f;
        Bitmap.Config config = iVar.f29680d;
        if (list.isEmpty() || wf.l.t(config, t6.e.f32838a)) {
            Bitmap.Config config2 = Bitmap.Config.HARDWARE;
            if (config == config2) {
                if (config != config2 || iVar.f29686k) {
                    if (!((t6.h) this.f16543c).c(gVar)) {
                    }
                }
                config = Bitmap.Config.ARGB_8888;
            }
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        t5 t5Var = gVar.f30363a;
        q6.b bVar = q6.b.f30353h;
        return new p6.m(iVar.f29677a, config, null, gVar, (t5Var.equals(bVar) || gVar.f30364b.equals(bVar)) ? q6.f.f30360b : iVar.f29698w, d.a(iVar), iVar.f29687l && iVar.f29682f.isEmpty() && config != Bitmap.Config.ALPHA_8, iVar.f29688m, null, iVar.f29684h, iVar.f29685i, iVar.f29699x, iVar.f29689n, iVar.f29690o, iVar.f29691p);
    }

    public dc.b I() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(C());
            while (true) {
                try {
                    int i4 = fileInputStream.read(bArr, 0, 16384);
                    if (i4 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i4);
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i10 = dc.b.f19507h;
        byte b10 = (byte) (((byte) (0 | 2)) | 1);
        int i11 = f.e(5)[iOptInt];
        if (i11 == 0) {
            throw new NullPointerException("Null registrationStatus");
        }
        byte b11 = (byte) (((byte) (b10 | 2)) | 1);
        if (b11 == 3 && i11 != 0) {
            return new dc.b(strOptString, i11, strOptString2, strOptString3, jOptLong2, jOptLong, strOptString4);
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 == 0) {
            sb2.append(" registrationStatus");
        }
        if ((b11 & 1) == 0) {
            sb2.append(" expiresInSecs");
        }
        if ((b11 & 2) == 0) {
            sb2.append(" tokenCreationEpochInSecs");
        }
        throw new IllegalStateException(com.google.android.recaptcha.internal.a.m("Missing required properties:", sb2));
    }

    public List J(String workSpecId) {
        List listJ;
        m.f(workSpecId, "workSpecId");
        synchronized (this.f16543c) {
            listJ = ((oj.a) this.f16542b).j(workSpecId);
        }
        return listJ;
    }

    public s5.h K(j id2) {
        s5.h hVarK;
        m.f(id2, "id");
        synchronized (this.f16543c) {
            hVarK = ((oj.a) this.f16542b).k(id2);
        }
        return hVarK;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d A[RETURN] */
    public float L(int i4, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = 1;
        boolean z2 = Math.abs(i12 - i10) > Math.abs(i11 - i4);
        if (z2) {
            i14 = i4;
            i13 = i10;
            i16 = i11;
            i15 = i12;
        } else {
            i13 = i4;
            i14 = i10;
            i15 = i11;
            i16 = i12;
        }
        int iAbs = Math.abs(i15 - i13);
        int iAbs2 = Math.abs(i16 - i14);
        int i19 = 2;
        int i20 = (-iAbs) / 2;
        int i21 = i13 < i15 ? 1 : -1;
        int i22 = i14 < i16 ? 1 : -1;
        int i23 = i15 + i21;
        int i24 = i13;
        int i25 = i14;
        int i26 = 0;
        while (i24 != i23) {
            boolean z8 = z2;
            if ((i26 == i18 ? i18 : 0) == ((b) this.f16542b).c(z2 ? i25 : i24, z2 ? i24 : i25)) {
                if (i26 == 2) {
                    return e1.r(i24, i25, i13, i14);
                }
                i26++;
            }
            i20 += iAbs2;
            if (i20 > 0) {
                if (i25 == i16) {
                    i17 = 2;
                    if (i26 == i17) {
                        return e1.r(i23, i16, i13, i14);
                    }
                    return Float.NaN;
                }
                i25 += i22;
                i20 -= iAbs;
            }
            i24 += i21;
            iAbs = iAbs;
            z2 = z8;
            i18 = 1;
            i19 = 2;
        }
        i17 = i19;
        if (i26 == i17) {
            return e1.r(i23, i16, i13, i14);
        }
        return Float.NaN;
    }

    public float M(int i4, int i10, int i11, int i12) {
        float f10;
        float f11;
        b bVar = (b) this.f16542b;
        float fL = L(i4, i10, i11, i12);
        int i13 = i4 - (i11 - i4);
        int i14 = 0;
        if (i13 < 0) {
            f10 = i4 / (i4 - i13);
            i13 = 0;
        } else {
            int i15 = bVar.f28606a;
            if (i13 >= i15) {
                float f12 = ((i15 - 1) - i4) / (i13 - i4);
                int i16 = i15 - 1;
                f10 = f12;
                i13 = i16;
            } else {
                f10 = 1.0f;
            }
        }
        float f13 = i10;
        int i17 = (int) (f13 - ((i12 - i10) * f10));
        if (i17 < 0) {
            f11 = f13 / (i10 - i17);
        } else {
            int i18 = bVar.f28607b;
            if (i17 >= i18) {
                f11 = ((i18 - 1) - i10) / (i17 - i10);
                i14 = i18 - 1;
            } else {
                i14 = i17;
                f11 = 1.0f;
            }
        }
        return (L(i4, i10, (int) (((i13 - i4) * f11) + i4), i14) + fL) - 1.0f;
    }

    public ListenableFuture N(y yVar, Executor executor) {
        executor.getClass();
        g0 g0Var = new g0(f0.f29844a);
        g0Var.f29855b = executor;
        g0Var.f29854a = this;
        f fVar = new f(24, g0Var, yVar);
        x0 x0Var = new x0();
        ListenableFuture listenableFuture = (ListenableFuture) ((AtomicReference) this.f16542b).getAndSet(x0Var);
        z0 z0Var = new z0();
        z0Var.E = new y0(z0Var, fVar);
        listenableFuture.a(z0Var, g0Var);
        ListenableFuture listenableFutureE = m0.e(z0Var);
        e0 e0Var = new e0(z0Var, x0Var, listenableFuture, listenableFutureE, g0Var, 0);
        d0 d0Var = d0.f29830a;
        listenableFutureE.a(e0Var, d0Var);
        z0Var.a(e0Var, d0Var);
        return listenableFutureE;
    }

    public s5.h O(j jVar) {
        s5.h hVarM;
        synchronized (this.f16543c) {
            hVarM = ((oj.a) this.f16542b).m(jVar);
        }
        return hVarM;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    public p6.m P(p6.m mVar) {
        boolean z2;
        boolean z8;
        Bitmap.Config config = mVar.f29704b;
        p6.b bVar = mVar.f29716o;
        boolean z10 = true;
        if (config != Bitmap.Config.HARDWARE || ((t6.h) this.f16543c).b()) {
            z2 = false;
        } else {
            config = Bitmap.Config.ARGB_8888;
            z2 = true;
        }
        Bitmap.Config config2 = config;
        if (mVar.f29716o.f29640a) {
            t6.k kVar = (t6.k) this.f16542b;
            synchronized (kVar) {
                kVar.a();
                z8 = kVar.f32859e;
            }
            if (z8) {
                z10 = z2;
            } else {
                bVar = p6.b.f29638d;
            }
        } else {
            z10 = z2;
        }
        return z10 ? new p6.m(mVar.f29703a, config2, mVar.f29705c, mVar.f29706d, mVar.f29707e, mVar.f29708f, mVar.f29709g, mVar.f29710h, mVar.f29711i, mVar.j, mVar.f29712k, mVar.f29713l, mVar.f29714m, mVar.f29715n, bVar) : mVar;
    }

    public void a(androidx.compose.ui.node.a aVar, boolean z2) {
        f fVar = (f) this.f16542b;
        if (z2) {
            fVar.b(aVar);
        } else {
            if (((l1) fVar.f16407c).contains(aVar)) {
                return;
            }
            ((f) this.f16543c).b(aVar);
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        int i4;
        o9.d dVar = (o9.d) this.f16542b;
        o9.b bVar = (o9.b) obj;
        k9.f fVar = new k9.f(dVar, (TaskCompletionSource) obj2);
        Context context = dVar.f5954a;
        try {
            i4 = d9.b.a(context).c(0, context.getPackageName()).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i4 = 0;
        }
        u8.b bVar2 = (u8.b) this.f16543c;
        bVar2.f33338f = i4;
        o9.c cVar = (o9.c) bVar.m();
        com.google.android.gms.common.api.f fVar2 = new com.google.android.gms.common.api.f(new com.google.android.gms.common.api.g(-1, -1, 0, true), true);
        fVar2.f5946c = false;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        int i10 = o9.a.f28576a;
        parcelObtain.writeStrongBinder(fVar);
        parcelObtain.writeInt(1);
        bVar2.writeToParcel(parcelObtain, 0);
        parcelObtain.writeInt(1);
        fVar2.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            cVar.f28577a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // n6.h
    public n6.c b(n6.b bVar) {
        n6.f fVar = (n6.f) ((b5.h) this.f16543c).c(bVar);
        if (fVar != null) {
            return new n6.c(fVar.f28403a, fVar.f28404b);
        }
        return null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z6
    public byte[] c(byte[] bArr, bc0 bc0Var) throws GeneralSecurityException {
        byte[] bArrA = ((h7) this.f16543c).a(((d) bc0Var.f6535b).b(), bArr);
        byte[] bArrJ = g3.J(bArr, ((d) bc0Var.f6536c).b());
        byte[] bArrJ2 = g3.J(d7.f16322m, d7.f16312b);
        e3 e3Var = (e3) this.f16542b;
        int macLength = Mac.getInstance(e3Var.f16381b).getMacLength();
        byte[] bArr2 = d7.f16324o;
        Charset charset = y8.f16988a;
        return e3Var.a(macLength, e3Var.b(g3.J(bArr2, bArrJ2, "eae_prk".getBytes(charset), bArrA), null), g3.J(d7.b(2, macLength), bArr2, bArrJ2, "shared_secret".getBytes(charset), bArrJ));
    }

    @Override // v.l0
    public Object d(v.c cVar, v.g gVar) {
        Object objB = ((b70) this.f16543c).b(u.x0.f33183b, new r(this, cVar, null), gVar);
        return objB == bg.a.f2840a ? objB : vf.r.f34459a;
    }

    @Override // n6.h
    public void e(n6.b bVar, Bitmap bitmap, Map map) {
        int i4;
        int iE = x5.e(bitmap);
        b5.h hVar = (b5.h) this.f16543c;
        synchronized (((kj.d) hVar.f8857g)) {
            i4 = hVar.f8852b;
        }
        if (iE <= i4) {
            ((b5.h) this.f16543c).d(bVar, new n6.f(bitmap, map, iE));
        } else {
            ((b5.h) this.f16543c).e(bVar);
            ((a8.g) this.f16542b).i(bVar, bitmap, map, iE);
        }
    }

    public void f(long j, List list) {
        Object obj;
        n1.g gVar = (n1.g) this.f16543c;
        int size = list.size();
        boolean z2 = true;
        for (int i4 = 0; i4 < size; i4++) {
            n nVar = (n) list.get(i4);
            if (z2) {
                n0.f fVar = gVar.f28304a;
                int i10 = fVar.f28283c;
                if (i10 <= 0) {
                    obj = null;
                    break;
                }
                Object[] objArr = fVar.f28281a;
                int i11 = 0;
                while (true) {
                    obj = objArr[i11];
                    if (m.a(((n1.f) obj).f28296b, nVar)) {
                        break;
                    }
                    i11++;
                    if (i11 >= i10) {
                        obj = null;
                        break;
                    }
                }
                n1.f fVar2 = (n1.f) obj;
                if (fVar2 != null) {
                    fVar2.f28302h = true;
                    fVar2.f28297c.a(j);
                    gVar = fVar2;
                } else {
                    z2 = false;
                    n1.f fVar3 = new n1.f(nVar);
                    fVar3.f28297c.a(j);
                    gVar.f28304a.b(fVar3);
                    gVar = fVar3;
                }
            } else {
                n1.f fVar4 = new n1.f(nVar);
                fVar4.f28297c.a(j);
                gVar.f28304a.b(fVar4);
                gVar = fVar4;
            }
        }
    }

    public float g(ge.c cVar, ge.c cVar2) {
        int i4 = (int) cVar.f23873a;
        int i10 = (int) cVar.f23874b;
        int i11 = (int) cVar2.f23873a;
        int i12 = (int) cVar2.f23874b;
        float fM = M(i4, i10, i11, i12);
        float fM2 = M((int) cVar2.f23873a, i12, (int) cVar.f23873a, i10);
        if (Float.isNaN(fM)) {
            return fM2 / 7.0f;
        }
        return Float.isNaN(fM2) ? fM / 7.0f : (fM + fM2) / 14.0f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        if (r9.invoke(r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kg.c] */
    /* JADX WARN: Type inference failed for: r9v1, types: [kg.c] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.lang.String r7, boolean r8, kg.c r9, cg.c r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof qf.b4
            if (r0 == 0) goto L13
            r0 = r10
            qf.b4 r0 = (qf.b4) r0
            int r1 = r0.f30547f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30547f = r1
            goto L18
        L13:
            qf.b4 r0 = new qf.b4
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f30545d
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30547f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlinx.coroutines.sync.Mutex r7 = r0.f30543b
            cf.n5.y(r10)     // Catch: java.lang.Throwable -> L2d
            goto L8c
        L2d:
            r8 = move-exception
            goto L95
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            boolean r8 = r0.f30544c
            kotlinx.coroutines.sync.Mutex r7 = r0.f30543b
            cg.i r9 = r0.f30542a
            kg.c r9 = (kg.c) r9
            cf.n5.y(r10)
            goto L7d
        L43:
            cf.n5.y(r10)
            java.lang.Object r10 = r6.f16542b
            java.util.concurrent.ConcurrentHashMap r10 = (java.util.concurrent.ConcurrentHashMap) r10
            java.lang.Object r2 = r10.get(r7)
            if (r2 != 0) goto L5d
            dh.b r2 = new dh.b
            r2.<init>()
            java.lang.Object r7 = r10.putIfAbsent(r7, r2)
            if (r7 != 0) goto L5c
            goto L5d
        L5c:
            r2 = r7
        L5d:
            r7 = r2
            kotlinx.coroutines.sync.Mutex r7 = (kotlinx.coroutines.sync.Mutex) r7
            if (r8 == 0) goto L6b
            boolean r10 = r7.tryLock()
            if (r10 != 0) goto L7d
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L6b:
            r10 = r9
            cg.i r10 = (cg.i) r10
            r0.f30542a = r10
            r0.f30543b = r7
            r0.f30544c = r8
            r0.f30547f = r4
            java.lang.Object r10 = r7.I(r0)
            if (r10 != r1) goto L7d
            goto L8b
        L7d:
            r0.f30542a = r5     // Catch: java.lang.Throwable -> L2d
            r0.f30543b = r7     // Catch: java.lang.Throwable -> L2d
            r0.f30544c = r8     // Catch: java.lang.Throwable -> L2d
            r0.f30547f = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r8 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L2d
            if (r8 != r1) goto L8c
        L8b:
            return r1
        L8c:
            kotlin.jvm.internal.m.c(r7)
            r7.Q(r5)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        L95:
            kotlin.jvm.internal.m.c(r7)
            r7.Q(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p000firebaseauthapi.j7.h(java.lang.String, boolean, kg.c, cg.c):java.lang.Object");
    }

    public boolean i(j jVar) {
        boolean zContainsKey;
        synchronized (this.f16543c) {
            zContainsKey = ((LinkedHashMap) ((oj.a) this.f16542b).f28842b).containsKey(jVar);
        }
        return zContainsKey;
    }

    @Override // n6.h
    public void j(int i4) {
        int i10;
        b5.h hVar = (b5.h) this.f16543c;
        if (i4 >= 40) {
            hVar.h(-1);
            return;
        }
        if (10 > i4 || i4 >= 20) {
            return;
        }
        synchronized (((kj.d) hVar.f8857g)) {
            i10 = hVar.f8853c;
        }
        hVar.h(i10 / 2);
    }

    public boolean k(b1.p pVar, boolean z2) {
        boolean z8;
        boolean z10;
        n1.g gVar = (n1.g) this.f16543c;
        boolean zA = gVar.a((q.j) pVar.f1847b, (q1.r) this.f16542b, pVar, z2);
        n0.f fVar = gVar.f28304a;
        if (zA) {
            int i4 = fVar.f28283c;
            if (i4 > 0) {
                Object[] objArr = fVar.f28281a;
                int i10 = 0;
                z8 = false;
                do {
                    z8 = ((n1.f) objArr[i10]).h(pVar, z2) || z8;
                    i10++;
                } while (i10 < i4);
            } else {
                z8 = false;
            }
            int i11 = fVar.f28283c;
            if (i11 > 0) {
                Object[] objArr2 = fVar.f28281a;
                int i12 = 0;
                z10 = false;
                do {
                    z10 = ((n1.f) objArr2[i12]).g(pVar) || z10;
                    i12++;
                } while (i12 < i11);
            } else {
                z10 = false;
            }
            gVar.c(pVar);
            if (z10 || z8) {
                return true;
            }
        }
        return false;
    }

    public void l(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.l(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void m(boolean z2) {
        c0 c0Var = (c0) this.f16543c;
        g4.p pVar = c0Var.f21943t.f22037f;
        g4.m mVar = c0Var.f21945v;
        if (mVar != null) {
            mVar.i().f21935l.m(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void n(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.n(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void o(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.o(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ia.c cVar = (ia.c) this.f16542b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16543c;
        synchronized (cVar.f23698f) {
            cVar.f23697e.remove(taskCompletionSource);
        }
    }

    public void p(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.p(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void q(g4.m mVar, boolean z2) {
        vc.d dVar;
        g4.m mVar2 = ((c0) this.f16543c).f21945v;
        if (mVar2 != null) {
            mVar2.i().f21935l.q(mVar, true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
            oc.a aVar = lc.e.f26611f;
            aVar.b("FragmentMonitor %s.onFragmentPaused ", mVar.getClass().getSimpleName());
            WeakHashMap weakHashMap = eVar.f26612a;
            if (weakHashMap.containsKey(mVar)) {
                Trace trace = (Trace) weakHashMap.get(mVar);
                weakHashMap.remove(mVar);
                lc.f fVar = eVar.f26616e;
                HashMap map = fVar.f26620c;
                oc.a aVar2 = lc.f.f26617e;
                if (!fVar.f26621d) {
                    aVar2.a("Cannot stop sub-recording because FrameMetricsAggregator is not recording");
                    dVar = new vc.d();
                } else if (map.containsKey(mVar)) {
                    pc.e eVar2 = (pc.e) map.remove(mVar);
                    vc.d dVarA = fVar.a();
                    if (dVarA.b()) {
                        pc.e eVar3 = (pc.e) dVarA.a();
                        dVar = new vc.d(new pc.e(eVar3.f29919a - eVar2.f29919a, eVar3.f29920b - eVar2.f29920b, eVar3.f29921c - eVar2.f29921c));
                    } else {
                        aVar2.b("stopFragment(%s): snapshot() failed", mVar.getClass().getSimpleName());
                        dVar = new vc.d();
                    }
                } else {
                    aVar2.b("Sub-recording associated with key %s was not started or does not exist", mVar.getClass().getSimpleName());
                    dVar = new vc.d();
                }
                if (dVar.b()) {
                    vc.g.a(trace, (pc.e) dVar.a());
                    trace.stop();
                } else {
                    aVar.g("onFragmentPaused: recorder failed to trace %s", mVar.getClass().getSimpleName());
                }
            } else {
                aVar.g("FragmentMonitor: missed a fragment trace from %s", mVar.getClass().getSimpleName());
            }
        }
    }

    public void r(boolean z2) {
        c0 c0Var = (c0) this.f16543c;
        g4.p pVar = c0Var.f21943t.f22037f;
        g4.m mVar = c0Var.f21945v;
        if (mVar != null) {
            mVar.i().f21935l.r(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void s(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.s(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void t(g4.m mVar, boolean z2) {
        g4.m mVar2 = ((c0) this.f16543c).f21945v;
        if (mVar2 != null) {
            mVar2.i().f21935l.t(mVar, true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
            lc.e.f26611f.b("FragmentMonitor %s.onFragmentResumed", mVar.getClass().getSimpleName());
            Trace trace = new Trace("_st_".concat(mVar.getClass().getSimpleName()), eVar.f26614c, eVar.f26613b, eVar.f26615d);
            trace.start();
            g4.m mVar3 = mVar.Q;
            trace.putAttribute("Parent_fragment", mVar3 == null ? "No parent" : mVar3.getClass().getSimpleName());
            o oVar = mVar.O;
            if ((oVar == null ? null : oVar.f22036e) != null) {
                trace.putAttribute("Hosting_activity", (oVar != null ? oVar.f22036e : null).getClass().getSimpleName());
            }
            eVar.f26612a.put(mVar, trace);
            lc.f fVar = eVar.f26616e;
            HashMap map = fVar.f26620c;
            oc.a aVar = lc.f.f26617e;
            if (!fVar.f26621d) {
                aVar.a("Cannot start sub-recording because FrameMetricsAggregator is not recording");
            } else if (map.containsKey(mVar)) {
                aVar.b("Cannot start sub-recording because one is already ongoing with the key %s", mVar.getClass().getSimpleName());
            } else {
                vc.d dVarA = fVar.a();
                if (dVarA.b()) {
                    map.put(mVar, (pc.e) dVarA.a());
                } else {
                    aVar.b("startFragment(%s): snapshot() failed", mVar.getClass().getSimpleName());
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        hb.n nVar = (hb.n) this.f16543c;
        if (bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
            }
            boolean zBooleanValue = bool.booleanValue();
            v vVar = nVar.f23294b;
            if (zBooleanValue) {
                ((TaskCompletionSource) vVar.f23352h).trySetResult(null);
                return ((Task) this.f16542b).onSuccessTask(nVar.f23297e.f23721a, new xc.c(this, 16));
            }
            vVar.getClass();
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
        }
        nb.c cVar = nVar.f23299g;
        Iterator it = nb.c.n(((File) cVar.f28446c).listFiles(hb.n.f23291r)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        nb.c cVar2 = ((nb.a) nVar.f23304m.f28445b).f28440b;
        nb.a.b(nb.c.n(((File) cVar2.f28448e).listFiles()));
        nb.a.b(nb.c.n(((File) cVar2.f28449f).listFiles()));
        nb.a.b(nb.c.n(((File) cVar2.C).listFiles()));
        nVar.f23308q.trySetResult(null);
        return Tasks.forResult(null);
    }

    public String toString() {
        switch (this.f16541a) {
            case 16:
                StringBuilder sb2 = new StringBuilder(128);
                sb2.append("LoaderManager{");
                sb2.append(Integer.toHexString(System.identityHashCode(this)));
                sb2.append(" in ");
                Class<?> cls = ((androidx.lifecycle.v) this.f16542b).getClass();
                sb2.append(cls.getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                sb2.append("}}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.u(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void v(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.v(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void w(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.w(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void x(boolean z2) {
        g4.m mVar = ((c0) this.f16543c).f21945v;
        if (mVar != null) {
            mVar.i().f21935l.x(true);
        }
        for (s sVar : (CopyOnWriteArrayList) this.f16542b) {
            if (z2) {
                sVar.getClass();
            }
            lc.e eVar = sVar.f22048a;
        }
    }

    public void y(String str, PrintWriter printWriter) {
        o4.b bVar = (o4.b) this.f16543c;
        if (bVar.f28538a.g() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i4 = 0; i4 < bVar.f28538a.g(); i4++) {
                o4.a aVar = (o4.a) bVar.f28538a.h(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(bVar.f28538a.e(i4));
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mArgs=");
                printWriter.println((Object) null);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                printWriter.println(aVar.f28534l);
                r8.d dVar = aVar.f28534l;
                String str3 = str2 + "  ";
                dVar.getClass();
                printWriter.print(str3);
                printWriter.print("mId=");
                printWriter.print(0);
                printWriter.print(" mListener=");
                printWriter.println(dVar.f31498a);
                if (dVar.f31499b || dVar.f31502e) {
                    printWriter.print(str3);
                    printWriter.print("mStarted=");
                    printWriter.print(dVar.f31499b);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(dVar.f31502e);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (dVar.f31500c || dVar.f31501d) {
                    printWriter.print(str3);
                    printWriter.print("mAbandoned=");
                    printWriter.print(dVar.f31500c);
                    printWriter.print(" mReset=");
                    printWriter.println(dVar.f31501d);
                }
                if (dVar.f31504g != null) {
                    printWriter.print(str3);
                    printWriter.print("mTask=");
                    printWriter.print(dVar.f31504g);
                    printWriter.print(" waiting=");
                    dVar.f31504g.getClass();
                    printWriter.println(false);
                }
                if (dVar.f31505h != null) {
                    printWriter.print(str3);
                    printWriter.print("mCancellingTask=");
                    printWriter.print(dVar.f31505h);
                    printWriter.print(" waiting=");
                    dVar.f31505h.getClass();
                    printWriter.println(false);
                }
                if (aVar.f28536n != null) {
                    printWriter.print(str2);
                    printWriter.print("mCallbacks=");
                    printWriter.println(aVar.f28536n);
                    ab.g gVar = aVar.f28536n;
                    gVar.getClass();
                    printWriter.print(str2 + "  ");
                    printWriter.print("mDeliveredData=");
                    printWriter.println(gVar.f347b);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                r8.d dVar2 = aVar.f28534l;
                Object obj = aVar.f1447e;
                Object obj2 = obj != androidx.lifecycle.e0.f1442k ? obj : null;
                dVar2.getClass();
                StringBuilder sb2 = new StringBuilder(64);
                if (obj2 == null) {
                    sb2.append("null");
                } else {
                    Class<?> cls = obj2.getClass();
                    sb2.append(cls.getSimpleName());
                    sb2.append("{");
                    sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                    sb2.append("}");
                }
                printWriter.println(sb2.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(aVar.f1445c > 0);
            }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z6
    public byte[] zza() throws GeneralSecurityException {
        byte[] bArr;
        switch (((e3) this.f16542b).f16381b) {
            case "HmacSha256":
                bArr = d7.f16316f;
                break;
            case "HmacSha384":
                bArr = d7.f16317g;
                break;
            case "HmacSha512":
                bArr = d7.f16318h;
                break;
            default:
                throw new GeneralSecurityException("Could not determine HPKE KDF ID");
        }
        if (Arrays.equals(bArr, d7.f16316f)) {
            return d7.f16312b;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    public /* synthetic */ j7(int i4, Object obj, Object obj2, boolean z2) {
        this.f16541a = i4;
        this.f16542b = obj;
        this.f16543c = obj2;
    }

    public /* synthetic */ j7(int i4, boolean z2) {
        this.f16541a = i4;
    }

    public /* synthetic */ j7(Context context, int i4) {
        this.f16541a = i4;
        this.f16543c = null;
        this.f16542b = context;
    }

    public /* synthetic */ j7(Object obj, int i4) {
        this.f16541a = i4;
        this.f16543c = obj;
    }

    public j7(e3 e3Var) {
        Object u6Var;
        this.f16541a = 0;
        this.f16542b = e3Var;
        try {
            Provider providerA = b8.A();
            if (providerA != null) {
                KeyFactory.getInstance("XDH", providerA);
                KeyAgreement.getInstance("XDH", providerA);
                i7 i7Var = new i7(providerA, 0);
                i7Var.i();
                u6Var = i7Var;
                this.f16543c = u6Var;
                return;
            }
            throw new GeneralSecurityException("Conscrypt is not available.");
        } catch (GeneralSecurityException unused) {
            u6Var = new u6(5);
        }
    }

    public j7(e6.i iVar, t6.k kVar) {
        Object jVar;
        this.f16541a = 18;
        this.f16542b = kVar;
        int i4 = Build.VERSION.SDK_INT;
        if (t6.a.f32831a) {
            jVar = new hc(false);
        } else if (i4 != 26 && i4 != 27) {
            jVar = new hc(true);
        } else {
            jVar = new t6.j();
        }
        this.f16543c = jVar;
    }

    public j7(qd.a aVar) {
        this.f16541a = 22;
        this.f16542b = aVar;
        ArrayList arrayList = new ArrayList();
        this.f16543c = arrayList;
        arrayList.add(new qd.b(aVar, new int[]{1}));
    }

    public j7(androidx.lifecycle.v vVar, g1 store) {
        this.f16541a = 16;
        this.f16542b = vVar;
        m.f(store, "store");
        l4.a defaultCreationExtras = l4.a.f26537b;
        m.f(defaultCreationExtras, "defaultCreationExtras");
        bf.x0 x0Var = new bf.x0(store, o4.b.f28537c, defaultCreationExtras);
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(o4.b.class);
        String strB = fVarA.b();
        if (strB != null) {
            this.f16543c = (o4.b) x0Var.p(fVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public j7(q1.r rVar) {
        this.f16541a = 14;
        this.f16542b = rVar;
        this.f16543c = new n1.g(0);
    }

    public j7(b bVar) {
        this.f16541a = 7;
        this.f16542b = bVar;
    }

    public j7(c0 c0Var) {
        this.f16541a = 6;
        this.f16542b = new CopyOnWriteArrayList();
        this.f16543c = c0Var;
    }

    public j7(int i4, a8.g gVar) {
        this.f16541a = 15;
        this.f16542b = gVar;
        this.f16543c = new b5.h(i4, this);
    }

    public j7(oj.a aVar) {
        this.f16541a = 26;
        this.f16542b = aVar;
        this.f16543c = new Object();
    }

    public j7(int i4) {
        this.f16541a = i4;
        switch (i4) {
            case 9:
                this.f16542b = new AtomicInteger();
                this.f16543c = new AtomicInteger();
                break;
            case 13:
                r8.i iVar = new r8.i(29);
                this.f16542b = iVar;
                this.f16543c = new q5.j(iVar, 28);
                break;
            case 19:
                this.f16542b = new AtomicReference(p0.f29868b);
                this.f16543c = new k9.e(12);
                break;
            case 23:
                this.f16542b = new ConcurrentHashMap();
                ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
                m.e(keySetViewNewKeySet, "newKeySet(...)");
                this.f16543c = keySetViewNewKeySet;
                break;
            case 24:
                this.f16542b = new f(29);
                this.f16543c = new f(29);
                break;
            case 28:
                this.f16542b = new n0.f(new Reference[16]);
                this.f16543c = new ReferenceQueue();
                break;
            default:
                this.f16542b = new oc.b(23);
                this.f16543c = new e2.b(16);
                break;
        }
    }

    public j7(m.n nVar) {
        this.f16541a = 1;
        this.f16542b = nVar;
        d4.i iVar = new d4.i(nVar);
        this.f16543c = iVar;
        nVar.addTextChangedListener(iVar);
        if (d4.a.f19384b == null) {
            synchronized (d4.a.f19383a) {
                try {
                    if (d4.a.f19384b == null) {
                        d4.a aVar = new d4.a();
                        try {
                            d4.a.f19385c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, d4.a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        d4.a.f19384b = aVar;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        nVar.setEditableFactory(d4.a.f19384b);
    }

    public j7(b70 b70Var) {
        this.f16541a = 11;
        this.f16543c = b70Var;
        this.f16542b = new j0.s(b70Var, 0);
    }
}
