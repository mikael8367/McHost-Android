package x9;

import android.app.BroadcastOptions;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.ads.h00;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.oa;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.b9;
import com.google.android.gms.internal.measurement.d9;
import com.google.android.gms.internal.measurement.da;
import com.google.android.gms.internal.measurement.e9;
import com.google.android.gms.internal.measurement.ea;
import com.google.android.gms.internal.measurement.fa;
import com.google.android.gms.internal.measurement.h9;
import com.google.android.gms.internal.measurement.i9;
import com.google.android.gms.internal.measurement.j9;
import com.google.android.gms.internal.measurement.k8;
import com.google.android.gms.internal.measurement.k9;
import com.google.android.gms.internal.measurement.l8;
import com.google.android.gms.internal.measurement.m8;
import com.google.android.gms.internal.measurement.n8;
import com.google.android.gms.internal.measurement.n9;
import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.p6;
import com.google.android.gms.internal.measurement.q9;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.r9;
import com.google.android.gms.internal.measurement.s8;
import com.google.android.gms.internal.measurement.t9;
import com.google.android.gms.internal.measurement.u9;
import com.google.android.gms.internal.measurement.v9;
import com.google.android.gms.internal.measurement.w9;
import com.google.android.gms.internal.measurement.y8;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import io.github.ladysnake.pal.AbilitySource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z3 implements r1 {
    public static volatile z3 g0;
    public final b4 C;
    public w0 D;
    public e3 E;
    public b1 G;
    public final j1 H;
    public boolean J;
    public long K;
    public ArrayList L;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public FileLock S;
    public FileChannel T;
    public ArrayList U;
    public ArrayList V;
    public final HashMap X;
    public final HashMap Y;
    public final HashMap Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f35874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f35876b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public r2 f35877b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f35878c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f35879c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u6.b f35880d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public j3 f35881d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p3 f35882e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f35883e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f35884f;
    public final AtomicBoolean I = new AtomicBoolean(false);
    public final LinkedList M = new LinkedList();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final HashMap f35875a0 = new HashMap();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final n6.a f35885f0 = new n6.a(this, 19);
    public long W = -1;
    public final w3 F = new w3(this);

    public z3(d7.j jVar) {
        this.H = j1.r(jVar.f19458a, null, null, null);
        b4 b4Var = new b4(this);
        b4Var.z();
        this.C = b4Var;
        w0 w0Var = new w0(this, 0);
        w0Var.z();
        this.f35876b = w0Var;
        d1 d1Var = new d1(this);
        d1Var.z();
        this.f35874a = d1Var;
        this.X = new HashMap();
        this.Y = new HashMap();
        this.Z = new HashMap();
        h().H(new h3(this, jVar));
    }

    public static z3 C(Context context) {
        w8.z.h(context);
        w8.z.h(context.getApplicationContext());
        if (g0 == null) {
            synchronized (z3.class) {
                try {
                    if (g0 == null) {
                        g0 = new z3(new d7.j(context, 4));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return g0;
    }

    public static final void D(n9 n9Var, int i4, String str) {
        List listI = n9Var.i();
        for (int i10 = 0; i10 < listI.size(); i10++) {
            if ("_err".equals(((r9) listI.get(i10)).u())) {
                return;
            }
        }
        q9 q9VarF = r9.F();
        q9VarF.i("_err");
        q9VarF.l(i4);
        r9 r9Var = (r9) q9VarF.f();
        q9 q9VarF2 = r9.F();
        q9VarF2.i("_ev");
        q9VarF2.j(str);
        r9 r9Var2 = (r9) q9VarF2.f();
        n9Var.m(r9Var);
        n9Var.m(r9Var2);
    }

    public static final void E(n9 n9Var, String str) {
        List listI = n9Var.i();
        for (int i4 = 0; i4 < listI.size(); i4++) {
            if (str.equals(((r9) listI.get(i4)).u())) {
                n9Var.o(i4);
                return;
            }
        }
    }

    public static final boolean S(g4 g4Var) {
        return !TextUtils.isEmpty(g4Var.f35546b);
    }

    public static final void T(u3 u3Var) {
        if (u3Var == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (!u3Var.f35773c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(u3Var.getClass())));
        }
    }

    public static final Boolean U(g4 g4Var) {
        Boolean bool = g4Var.L;
        String str = g4Var.Y;
        if (!TextUtils.isEmpty(str)) {
            int iOrdinal = ((s1) n6.a.y(str).f28395b).ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    public final void A(x0 x0Var) {
        q.e eVar;
        q.e eVar2;
        h().x();
        if (TextUtils.isEmpty(x0Var.H())) {
            String strE = x0Var.E();
            w8.z.h(strE);
            B(strE, 204, null, null, null);
            return;
        }
        String strE2 = x0Var.E();
        w8.z.h(strE2);
        c().J.f(strE2, "Fetching remote configuration");
        d1 d1Var = this.f35874a;
        T(d1Var);
        s8 s8VarL = d1Var.L(strE2);
        T(d1Var);
        d1Var.x();
        String str = (String) d1Var.J.get(strE2);
        if (s8VarL != null) {
            if (TextUtils.isEmpty(str)) {
                eVar2 = null;
            } else {
                eVar2 = new q.e(0);
                eVar2.put("If-Modified-Since", str);
            }
            T(d1Var);
            d1Var.x();
            String str2 = (String) d1Var.K.get(strE2);
            if (!TextUtils.isEmpty(str2)) {
                if (eVar2 == null) {
                    eVar2 = new q.e(0);
                }
                eVar2.put("If-None-Match", str2);
            }
            eVar = eVar2;
        } else {
            eVar = null;
        }
        this.P = true;
        w0 w0Var = this.f35876b;
        T(w0Var);
        n6.d dVar = new n6.d(this);
        j1 j1Var = (j1) w0Var.f20791a;
        w0Var.x();
        w0Var.y();
        w3 w3Var = w0Var.f35702b.F;
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) e0.f35464f.a(null)).encodedAuthority((String) e0.f35467g.a(null)).path("config/app/".concat(String.valueOf(x0Var.H()))).appendQueryParameter("platform", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
        ((j1) w3Var.f20791a).f35597d.E();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(161000L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.L(new v0(w0Var, x0Var.E(), url, (byte[]) null, eVar, dVar));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.g("Failed to parse config URL. Not fetching. appId", t0.G(x0Var.E()), string);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c A[PHI: r11
      0x005c: PHI (r11v12 int) = (r11v2 int), (r11v0 int) binds: [B:18:0x005e, B:15:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:57:0x0174 A[Catch: all -> 0x0074, TryCatch #0 {all -> 0x0074, blocks: (B:11:0x0045, B:21:0x0063, B:58:0x0177, B:29:0x0080, B:34:0x00dc, B:33:0x00ca, B:35:0x00e1, B:39:0x00f8, B:43:0x010e, B:45:0x0126, B:47:0x0141, B:49:0x014a, B:51:0x0150, B:52:0x0154, B:54:0x015d, B:56:0x016c, B:57:0x0174, B:46:0x0132, B:40:0x00ff, B:42:0x0108), top: B:66:0x0045, outer: #1 }] */
    public final void B(String str, int i4, Throwable th2, byte[] bArr, Map map) {
        boolean z2;
        w0 w0Var = this.f35876b;
        h().x();
        l0();
        w8.z.e(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th3) {
                this.P = false;
                O();
                throw th3;
            }
        }
        xs xsVar = c().J;
        Integer numValueOf = Integer.valueOf(bArr.length);
        xsVar.f(numValueOf, "onConfigFetched. Response size");
        if (e0().K(null, e0.f35463e1)) {
            b4 b4Var = this.C;
            T(b4Var);
            b4Var.E(map);
        }
        m mVar = this.f35878c;
        T(mVar);
        mVar.n0();
        try {
            m mVar2 = this.f35878c;
            T(mVar2);
            x0 x0VarD0 = mVar2.D0(str);
            if (i4 == 200 || i4 == 204) {
                if (th2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else if (i4 == 304) {
                i4 = 304;
                if (th2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (x0VarD0 == null) {
                c().E.f(t0.G(str), "App does not exist in onConfigFetched. appId");
            } else {
                d1 d1Var = this.f35874a;
                if (z2 || i4 == 404) {
                    j0();
                    String strK = b4.K("Last-Modified", map);
                    j0();
                    String strK2 = b4.K("ETag", map);
                    if (i4 == 404 || i4 == 304) {
                        T(d1Var);
                        if (d1Var.L(str) == null) {
                            T(d1Var);
                            d1Var.N(str, null, null, null);
                        }
                    } else {
                        T(d1Var);
                        d1Var.N(str, strK, strK2, bArr);
                    }
                    f().getClass();
                    x0VarD0.f(System.currentTimeMillis());
                    m mVar3 = this.f35878c;
                    T(mVar3);
                    mVar3.E0(x0VarD0, false);
                    if (i4 == 404) {
                        c().G.f(str, "Config not found. Using empty config. appId");
                    } else {
                        c().J.g("Successfully fetched config. Got network response. code, size", Integer.valueOf(i4), numValueOf);
                    }
                    T(w0Var);
                    if (w0Var.B() && M()) {
                        q();
                    } else {
                        T(w0Var);
                        if (w0Var.B()) {
                            m mVar4 = this.f35878c;
                            T(mVar4);
                            if (mVar4.E(x0VarD0.E())) {
                                t(x0VarD0.E());
                            } else {
                                N();
                            }
                        } else {
                            N();
                        }
                    }
                } else {
                    f().getClass();
                    x0VarD0.g(System.currentTimeMillis());
                    m mVar5 = this.f35878c;
                    T(mVar5);
                    mVar5.E0(x0VarD0, false);
                    c().J.g("Fetching config failed. code, error", Integer.valueOf(i4), th2);
                    T(d1Var);
                    d1Var.x();
                    d1Var.J.put(str, null);
                    z0 z0Var = this.E.E;
                    f().getClass();
                    z0Var.b(System.currentTimeMillis());
                    if (i4 == 503 || i4 == 429) {
                        z0 z0Var2 = this.E.C;
                        f().getClass();
                        z0Var2.b(System.currentTimeMillis());
                    }
                    N();
                }
            }
            m mVar6 = this.f35878c;
            T(mVar6);
            mVar6.o0();
            m mVar7 = this.f35878c;
            T(mVar7);
            mVar7.p0();
            this.P = false;
            O();
        } catch (Throwable th4) {
            m mVar8 = this.f35878c;
            T(mVar8);
            mVar8.p0();
            throw th4;
        }
    }

    public final int F(String str, oj.a aVar) {
        s1 s1VarB;
        d1 d1Var = this.f35874a;
        n8 n8VarV = d1Var.V(str);
        u1 u1Var = u1.AD_PERSONALIZATION;
        if (n8VarV == null) {
            aVar.t(u1Var, h.FAILSAFE);
            return 1;
        }
        m mVar = this.f35878c;
        T(mVar);
        x0 x0VarD0 = mVar.D0(str);
        if (x0VarD0 == null || ((s1) n6.a.y(x0VarD0.s()).f28395b) != s1.POLICY || (s1VarB = d1Var.B(str, u1Var)) == s1.UNINITIALIZED) {
            aVar.t(u1Var, h.REMOTE_DEFAULT);
            if (d1Var.U(str, u1Var)) {
                return 0;
            }
        } else {
            aVar.t(u1Var, h.REMOTE_ENFORCED_DEFAULT);
            if (s1VarB == s1.GRANTED) {
                return 0;
            }
        }
        return 1;
    }

    public final HashMap G(o9 o9Var) {
        Serializable serializableR;
        HashMap map = new HashMap();
        j0();
        HashMap map2 = new HashMap();
        for (r9 r9Var : o9Var.v()) {
            if (r9Var.u().startsWith("gad_") && (serializableR = b4.R(r9Var)) != null) {
                map2.put(r9Var.u(), serializableR);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    public final void H() {
        h().x();
        if (this.M.isEmpty()) {
            return;
        }
        if (this.f35881d0 == null) {
            this.f35881d0 = new j3(this, this.H, 2);
        }
        if (this.f35881d0.f35643c != 0) {
            return;
        }
        f().getClass();
        long jMax = Math.max(0L, ((long) ((Integer) e0.A0.a(null)).intValue()) - (SystemClock.elapsedRealtime() - this.f35883e0));
        c().J.f(Long.valueOf(jMax), "Scheduling notify next app runnable, delay in ms");
        if (this.f35881d0 == null) {
            this.f35881d0 = new j3(this, this.H, 2);
        }
        this.f35881d0.b(jMax);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x030b A[Catch: all -> 0x0125, TRY_ENTER, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0319 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x033b A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0349 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x036f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:111:0x039e  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a4 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0401 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0405  */
    /* JADX WARN: Code duplicated, block: B:120:0x0411 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x046b A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0479 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0481 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x048b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0492 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0494 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0498  */
    /* JADX WARN: Code duplicated, block: B:137:0x0499 A[DONT_INVERT, PHI: r4
      0x0499: PHI (r4v57 com.google.android.gms.internal.measurement.q9) = (r4v56 com.google.android.gms.internal.measurement.q9), (r4v62 com.google.android.gms.internal.measurement.q9) binds: [B:133:0x0490, B:136:0x0498] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:138:0x049b A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x04ba A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x04d5 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x04e4 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:152:0x0522  */
    /* JADX WARN: Code duplicated, block: B:153:0x052d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0531 A[PHI: r10 r12
      0x0531: PHI (r10v39 com.google.android.gms.internal.measurement.v9) = (r10v36 com.google.android.gms.internal.measurement.v9), (r10v41 com.google.android.gms.internal.measurement.v9) binds: [B:158:0x0554, B:153:0x052d] A[DONT_GENERATE, DONT_INLINE]
      0x0531: PHI (r12v26 int) = (r12v22 int), (r12v28 int) binds: [B:158:0x0554, B:153:0x052d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x0535 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0545 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0556  */
    /* JADX WARN: Code duplicated, block: B:164:0x0576 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x058a A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x05bd A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x05d8 A[Catch: all -> 0x0125, LOOP:8: B:177:0x05b7->B:182:0x05d8, LOOP_END, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0606 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x061b A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x062d A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x06b4 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x06c2 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0704 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x072b A[Catch: all -> 0x0125, LOOP:7: B:223:0x0729->B:224:0x072b, LOOP_END, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0737  */
    /* JADX WARN: Code duplicated, block: B:235:0x0789 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0792 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0798 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:484:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x06d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x019f  */
    /* JADX WARN: Code duplicated, block: B:493:0x0717 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x06fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x05cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:503:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x07b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x01c1 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e7 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0289 A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x029d  */
    /* JADX WARN: Code duplicated, block: B:80:0x029e A[Catch: all -> 0x0125, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x02b0 A[Catch: all -> 0x0125, TRY_ENTER, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02c1 A[Catch: all -> 0x0125, LOOP:2: B:81:0x02a8->B:87:0x02c1, LOOP_END, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02db A[Catch: all -> 0x0125, TRY_LEAVE, TryCatch #1 {all -> 0x0125, blocks: (B:3:0x0019, B:5:0x0035, B:8:0x003e, B:9:0x005e, B:12:0x007a, B:15:0x00a6, B:17:0x00e5, B:20:0x00fe, B:22:0x0108, B:227:0x074f, B:26:0x0135, B:29:0x014b, B:31:0x0151, B:33:0x0157, B:35:0x016a, B:39:0x0177, B:41:0x0182, B:43:0x0190, B:45:0x0196, B:49:0x01a1, B:50:0x01af, B:52:0x01c1, B:55:0x01e1, B:57:0x01e7, B:59:0x01f7, B:61:0x0205, B:63:0x0215, B:64:0x0220, B:65:0x0223, B:67:0x0230, B:69:0x023a, B:70:0x024a, B:72:0x0269, B:74:0x0273, B:76:0x0289, B:77:0x0293, B:80:0x029e, B:81:0x02a8, B:84:0x02b0, B:87:0x02c1, B:88:0x02c4, B:90:0x02db, B:141:0x04d5, B:142:0x04d8, B:144:0x04e4, B:147:0x04f5, B:149:0x0506, B:151:0x0512, B:184:0x05dd, B:186:0x05ea, B:188:0x05f0, B:190:0x05f6, B:192:0x0606, B:193:0x0609, B:194:0x0615, B:196:0x061b, B:197:0x0627, B:199:0x062d, B:201:0x063d, B:203:0x0647, B:204:0x065c, B:206:0x0662, B:207:0x067d, B:209:0x0683, B:210:0x06a1, B:211:0x06ae, B:215:0x06d7, B:212:0x06b4, B:214:0x06c2, B:216:0x06df, B:217:0x06fe, B:219:0x0704, B:221:0x0717, B:222:0x0724, B:224:0x072b, B:226:0x073b, B:155:0x0535, B:157:0x0545, B:160:0x0558, B:162:0x056a, B:164:0x0576, B:167:0x058a, B:170:0x0598, B:172:0x05a2, B:174:0x05ac, B:177:0x05b7, B:179:0x05bd, B:181:0x05cd, B:182:0x05d8, B:98:0x0301, B:101:0x030b, B:103:0x0319, B:107:0x036a, B:104:0x033b, B:106:0x0349, B:110:0x0371, B:113:0x03a4, B:114:0x03cc, B:116:0x0401, B:118:0x0407, B:121:0x0413, B:123:0x0448, B:124:0x0465, B:126:0x046b, B:128:0x0479, B:132:0x048d, B:129:0x0481, B:135:0x0494, B:138:0x049b, B:139:0x04ba, B:230:0x0766, B:232:0x0778, B:234:0x0781, B:245:0x07b3, B:235:0x0789, B:237:0x0792, B:239:0x0798, B:242:0x07a4, B:244:0x07ae, B:246:0x07b6, B:247:0x07c2, B:250:0x07ca, B:252:0x07dc, B:253:0x07e7, B:255:0x07ef, B:259:0x081e, B:261:0x083a, B:263:0x084f, B:265:0x086b, B:267:0x0880, B:268:0x089c, B:270:0x08a2, B:272:0x08ba, B:273:0x08c8, B:275:0x08d8, B:276:0x08e6, B:277:0x08e9, B:279:0x0933, B:281:0x0939, B:287:0x0964, B:289:0x096c, B:290:0x098a, B:292:0x0990, B:293:0x09a4, B:295:0x09bb, B:297:0x09d5, B:299:0x09e7, B:301:0x09f1, B:302:0x09f4, B:304:0x0a4f, B:305:0x0a62, B:308:0x0a6a, B:311:0x0a89, B:313:0x0aa2, B:315:0x0ab7, B:317:0x0abc, B:319:0x0ac0, B:321:0x0ac4, B:323:0x0ace, B:325:0x0ad7, B:327:0x0adb, B:329:0x0ae1, B:331:0x0aec, B:333:0x0afa, B:400:0x0d5b, B:335:0x0b02, B:337:0x0b1e, B:342:0x0b3b, B:344:0x0b5b, B:345:0x0b63, B:347:0x0b69, B:349:0x0b7b, B:355:0x0b91, B:357:0x0ba7, B:358:0x0bca, B:360:0x0bd6, B:362:0x0bec, B:363:0x0c2c, B:369:0x0c48, B:371:0x0c53, B:373:0x0c57, B:375:0x0c5b, B:377:0x0c5f, B:378:0x0c6b, B:379:0x0c70, B:381:0x0c76, B:383:0x0c8c, B:384:0x0c91, B:399:0x0d58, B:386:0x0cd0, B:388:0x0cd4, B:392:0x0ce8, B:394:0x0d04, B:395:0x0d0b, B:398:0x0d4c, B:389:0x0cd9, B:340:0x0b24, B:401:0x0d61, B:403:0x0d6b, B:404:0x0d7f, B:405:0x0d87, B:407:0x0d8d, B:408:0x0da1, B:410:0x0db3, B:430:0x0e66, B:432:0x0e6c, B:434:0x0e83, B:437:0x0e8e, B:439:0x0e98, B:441:0x0ebf, B:443:0x0ecf, B:444:0x0ed9, B:446:0x0ee7, B:447:0x0ef1, B:448:0x0efc, B:450:0x0f0e, B:453:0x0f15, B:458:0x0f58, B:454:0x0f24, B:456:0x0f32, B:457:0x0f3f, B:459:0x0f67, B:460:0x0f7a, B:464:0x0f9a, B:463:0x0f85, B:411:0x0dce, B:413:0x0dd4, B:415:0x0de6, B:417:0x0ded, B:423:0x0e05, B:425:0x0e0c, B:427:0x0e57, B:429:0x0e5e, B:428:0x0e5b, B:424:0x0e09, B:416:0x0dea, B:282:0x0949, B:284:0x094f, B:286:0x0955, B:266:0x087d, B:262:0x084c, B:256:0x07f5, B:258:0x07fb, B:465:0x0fa3), top: B:473:0x0019, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x02f7  */
    public final boolean I(long j, String str) {
        boolean z2;
        int i4;
        Long l10;
        j1 j1Var;
        x0 x0VarD0;
        Long l11;
        long j10;
        long j11;
        int iR;
        long jS;
        r9 r9VarJ;
        Long lValueOf;
        v9 v9Var;
        int i10;
        int i11;
        g gVarE0;
        d0 d0Var;
        boolean zP;
        int i12;
        boolean z8;
        boolean z10;
        int i13;
        boolean z11;
        q9 q9Var;
        int i14;
        r9 r9VarL;
        int i15;
        int i16;
        int i17;
        r9 r9VarL2;
        n9 n9Var;
        String str2;
        String str3;
        int i18;
        Bundle bundleH;
        int i19;
        b4 b4VarJ0;
        ArrayList arrayList;
        int size;
        int i20;
        q9 q9VarF;
        Object obj;
        r9 r9VarL3;
        String str4;
        int i21;
        String str5;
        long jF;
        String strP;
        String strT;
        ArrayList arrayList2;
        int i22;
        int i23;
        String str6;
        z3 z3Var = this;
        String str7 = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        String str8 = "_ai";
        String str9 = "purchase";
        String str10 = "items";
        Long l12 = 1L;
        z3Var.g0().n0();
        try {
            nr nrVar = new nr(z3Var);
            z3Var.g0().l0(str, j, z3Var.W, nrVar);
            ArrayList arrayList3 = (ArrayList) nrVar.f10976d;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                g0().o0();
                z2 = false;
            } else {
                v9 v9Var2 = (v9) ((w9) nrVar.f10974b).k();
                v9Var2.c();
                ((w9) v9Var2.f17106b).e0();
                int i24 = -1;
                int i25 = -1;
                int i26 = 0;
                int i27 = 0;
                boolean z12 = false;
                n9 n9Var2 = null;
                n9 n9Var3 = null;
                boolean z13 = false;
                while (true) {
                    int size2 = ((ArrayList) nrVar.f10976d).size();
                    i4 = i27;
                    l10 = l12;
                    j1Var = z3Var.H;
                    if (i26 >= size2) {
                        break;
                    }
                    n9 n9Var4 = (n9) ((o9) ((ArrayList) nrVar.f10976d).get(i26)).k();
                    int i28 = i26;
                    if (z3Var.f0().O(((w9) nrVar.f10974b).t(), n9Var4.p())) {
                        String str11 = str10;
                        z3Var.c().D().g("Dropping blocked raw event. appId", t0.G(((w9) nrVar.f10974b).t()), j1Var.m().a(n9Var4.p()));
                        if (!str7.equals(z3Var.f0().I(((w9) nrVar.f10974b).t(), "measurement.upload.blacklist_internal")) && !str7.equals(z3Var.f0().I(((w9) nrVar.f10974b).t(), "measurement.upload.blacklist_public")) && !"_err".equals(n9Var4.p())) {
                            z3Var.k0();
                            e4.R(z3Var.f35885f0, ((w9) nrVar.f10974b).t(), 11, "_ev", n9Var4.p(), 0);
                        }
                        str9 = str9;
                        i27 = i4;
                        i18 = i28;
                        str2 = str11;
                        str3 = str8;
                    } else {
                        String str12 = str10;
                        String strP2 = n9Var4.p();
                        if (strP2.equals(str9) || strP2.equals("_iap") || strP2.equals("ecommerce_purchase")) {
                            v9Var = v9Var2;
                            i10 = i24;
                            i11 = i25;
                        } else {
                            i11 = i25;
                            v9Var = v9Var2;
                            i10 = i24;
                            if (z3Var.e0().K(null, e0.f35466f1) && strP2.equals("in_app_purchase")) {
                            }
                            if (n9Var4.p().equals(w1.g(str8, w1.f35795f, w1.f35790a))) {
                                n9Var4.q(str8);
                                z3Var.c().F().e("Renaming ad_impression to _ai");
                                if (Log.isLoggable(z3Var.c().J(), 5)) {
                                    for (i23 = 0; i23 < n9Var4.j(); i23++) {
                                        if (!"ad_platform".equals(n9Var4.l(i23).u()) && !n9Var4.l(i23).w().isEmpty() && "admob".equalsIgnoreCase(n9Var4.l(i23).w())) {
                                            z3Var.c().G.e("AdMob ad impression logged from app. Potentially duplicative.");
                                        }
                                    }
                                }
                            }
                            gVarE0 = z3Var.e0();
                            d0Var = e0.f35466f1;
                            if (gVarE0.K(null, d0Var) && n9Var4.p().equals("in_app_purchase")) {
                                n9Var4.q("_iap");
                                z3Var.c().F().e("Renaming in_app_purchase to _iap");
                            }
                            zP = z3Var.f0().P(((w9) nrVar.f10974b).t(), n9Var4.p());
                            if (z3Var.e0().K(null, d0Var) && "_iap".equals(n9Var4.p())) {
                                zP = z3Var.y(n9Var4);
                                strT = ((w9) nrVar.f10974b).t();
                                if ("_iap".equals(n9Var4.p())) {
                                    z3Var.L(n9Var4, "value", strT);
                                    z3Var.L(n9Var4, InAppPurchaseMetaData.KEY_PRICE, strT);
                                }
                                if (!"_iap".equals(n9Var4.p())) {
                                    arrayList2 = new ArrayList(n9Var4.i());
                                    i22 = 0;
                                    while (true) {
                                        if (i22 < arrayList2.size()) {
                                            q9 q9VarF2 = r9.F();
                                            q9VarF2.i("quantity");
                                            q9VarF2.l(1L);
                                            n9Var4.m((r9) q9VarF2.f());
                                            break;
                                        }
                                        if ("quantity".equals(((r9) arrayList2.get(i22)).u())) {
                                            break;
                                        }
                                        i22++;
                                    }
                                }
                            }
                            if (zP) {
                                z8 = false;
                                z10 = false;
                                for (i12 = 0; i12 < n9Var4.j(); i12++) {
                                    if ("_c".equals(n9Var4.l(i12).u())) {
                                        q9 q9Var2 = (q9) n9Var4.l(i12).k();
                                        q9Var2.l(1L);
                                        r9 r9Var = (r9) q9Var2.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i12, r9Var);
                                        z8 = true;
                                    } else if ("_r".equals(n9Var4.l(i12).u())) {
                                        q9 q9Var3 = (q9) n9Var4.l(i12).k();
                                        q9Var3.l(1L);
                                        r9 r9Var2 = (r9) q9Var3.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i12, r9Var2);
                                        z10 = true;
                                    }
                                }
                                if (z8) {
                                }
                                if (!z10) {
                                    z3Var.c().F().f(j1Var.m().a(n9Var4.p()), "Marking event as real-time");
                                    q9 q9VarF3 = r9.F();
                                    q9VarF3.i("_r");
                                    q9VarF3.l(1L);
                                    n9Var4.n(q9VarF3);
                                }
                                if (z3Var.g0().F0(z3Var.d(), ((w9) nrVar.f10974b).t(), false, true, false, false).f35589e > z3Var.e0().H(((w9) nrVar.f10974b).t(), e0.f35486p)) {
                                    E(n9Var4, "_r");
                                } else {
                                    z13 = true;
                                }
                                if (e4.y0(n9Var4.p())) {
                                    z3Var.c().D().f(t0.G(((w9) nrVar.f10974b).t()), "Too many conversions. Not logging as conversion. appId");
                                    z11 = false;
                                    q9Var = null;
                                    i14 = -1;
                                    for (i13 = 0; i13 < n9Var4.j(); i13++) {
                                        r9VarL = n9Var4.l(i13);
                                        if ("_c".equals(r9VarL.u())) {
                                            q9Var = (q9) r9VarL.k();
                                            i14 = i13;
                                        } else if ("_err".equals(r9VarL.u())) {
                                            z11 = true;
                                        }
                                    }
                                    if (z11) {
                                        if (q9Var != null) {
                                            n9Var4.o(i14);
                                        } else {
                                            q9Var = null;
                                            if (q9Var != null) {
                                                q9 q9Var4 = (q9) q9Var.clone();
                                                q9Var4.i("_err");
                                                q9Var4.l(10L);
                                                r9 r9Var3 = (r9) q9Var4.f();
                                                n9Var4.c();
                                                ((o9) n9Var4.f17106b).K(i14, r9Var3);
                                            } else {
                                                z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                            }
                                        }
                                    } else if (q9Var != null) {
                                        q9 q9Var5 = (q9) q9Var.clone();
                                        q9Var5.i("_err");
                                        q9Var5.l(10L);
                                        r9 r9Var4 = (r9) q9Var5.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i14, r9Var4);
                                    } else {
                                        z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                    }
                                }
                            } else {
                                z3Var.j0();
                                strP = n9Var4.p();
                                w8.z.e(strP);
                                if (strP.hashCode() == 95027 && strP.equals("_ui")) {
                                    z8 = false;
                                    z10 = false;
                                    while (i12 < n9Var4.j()) {
                                        if ("_c".equals(n9Var4.l(i12).u())) {
                                            q9 q9Var6 = (q9) n9Var4.l(i12).k();
                                            q9Var6.l(1L);
                                            r9 r9Var5 = (r9) q9Var6.f();
                                            n9Var4.c();
                                            ((o9) n9Var4.f17106b).K(i12, r9Var5);
                                            z8 = true;
                                        } else if ("_r".equals(n9Var4.l(i12).u())) {
                                            q9 q9Var7 = (q9) n9Var4.l(i12).k();
                                            q9Var7.l(1L);
                                            r9 r9Var6 = (r9) q9Var7.f();
                                            n9Var4.c();
                                            ((o9) n9Var4.f17106b).K(i12, r9Var6);
                                            z10 = true;
                                        }
                                    }
                                    if (z8 && zP) {
                                        z3Var.c().F().f(j1Var.m().a(n9Var4.p()), "Marking event as conversion");
                                        q9 q9VarF4 = r9.F();
                                        q9VarF4.i("_c");
                                        q9VarF4.l(1L);
                                        n9Var4.n(q9VarF4);
                                    }
                                    if (!z10) {
                                        z3Var.c().F().f(j1Var.m().a(n9Var4.p()), "Marking event as real-time");
                                        q9 q9VarF5 = r9.F();
                                        q9VarF5.i("_r");
                                        q9VarF5.l(1L);
                                        n9Var4.n(q9VarF5);
                                    }
                                    if (z3Var.g0().F0(z3Var.d(), ((w9) nrVar.f10974b).t(), false, true, false, false).f35589e > z3Var.e0().H(((w9) nrVar.f10974b).t(), e0.f35486p)) {
                                        E(n9Var4, "_r");
                                    } else {
                                        z13 = true;
                                    }
                                    if (e4.y0(n9Var4.p()) && zP != 0 && z3Var.g0().F0(z3Var.d(), ((w9) nrVar.f10974b).t(), true, false, false, false).f35587c > z3Var.e0().H(((w9) nrVar.f10974b).t(), e0.f35484o)) {
                                        z3Var.c().D().f(t0.G(((w9) nrVar.f10974b).t()), "Too many conversions. Not logging as conversion. appId");
                                        z11 = false;
                                        q9Var = null;
                                        i14 = -1;
                                        while (i13 < n9Var4.j()) {
                                            r9VarL = n9Var4.l(i13);
                                            if ("_c".equals(r9VarL.u())) {
                                                q9Var = (q9) r9VarL.k();
                                                i14 = i13;
                                            } else if ("_err".equals(r9VarL.u())) {
                                                z11 = true;
                                            }
                                        }
                                        if (z11) {
                                            if (q9Var != null) {
                                                q9 q9Var8 = (q9) q9Var.clone();
                                                q9Var8.i("_err");
                                                q9Var8.l(10L);
                                                r9 r9Var7 = (r9) q9Var8.f();
                                                n9Var4.c();
                                                ((o9) n9Var4.f17106b).K(i14, r9Var7);
                                            } else {
                                                z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                            }
                                        } else if (q9Var != null) {
                                            n9Var4.o(i14);
                                        } else {
                                            q9Var = null;
                                            if (q9Var != null) {
                                                q9 q9Var9 = (q9) q9Var.clone();
                                                q9Var9.i("_err");
                                                q9Var9.l(10L);
                                                r9 r9Var8 = (r9) q9Var9.f();
                                                n9Var4.c();
                                                ((o9) n9Var4.f17106b).K(i14, r9Var8);
                                            } else {
                                                z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                            }
                                        }
                                    }
                                } else {
                                    str8 = str8;
                                    str9 = str9;
                                    zP = false;
                                }
                            }
                            if (zP) {
                                z3Var.y(n9Var4);
                            }
                            if ("_e".equals(n9Var4.p())) {
                                z3Var.j0();
                                if (b4.J((o9) n9Var4.f(), "_fr") == null) {
                                    v9Var2 = v9Var;
                                    i15 = i10;
                                    i16 = i11;
                                    i24 = i15;
                                    i25 = i16;
                                } else if (n9Var3 != null || Math.abs(n9Var3.r() - n9Var4.r()) > 1000) {
                                    v9Var2 = v9Var;
                                    n9Var2 = n9Var4;
                                    i24 = i10;
                                    i25 = i4;
                                } else {
                                    n9 n9Var5 = (n9) n9Var3.clone();
                                    if (z3Var.K(n9Var4, n9Var5)) {
                                        v9Var2 = v9Var;
                                        int i29 = i10;
                                        v9Var2.a0(i29, n9Var5);
                                        i24 = i29;
                                        i25 = i11;
                                        n9Var2 = null;
                                        n9Var3 = null;
                                    } else {
                                        v9Var2 = v9Var;
                                        n9Var2 = n9Var4;
                                        i24 = i10;
                                        i25 = i4;
                                    }
                                }
                            } else {
                                v9Var2 = v9Var;
                                i15 = i10;
                                if ("_vs".equals(n9Var4.p())) {
                                    z3Var.j0();
                                    if (b4.J((o9) n9Var4.f(), "_et") == null) {
                                        if (n9Var2 != null && Math.abs(n9Var2.r() - n9Var4.r()) <= 1000) {
                                            n9Var = (n9) n9Var2.clone();
                                            if (z3Var.K(n9Var, n9Var4)) {
                                                i16 = i11;
                                                v9Var2.a0(i16, n9Var);
                                                i24 = i15;
                                                n9Var2 = null;
                                                n9Var3 = null;
                                                i25 = i16;
                                            }
                                        }
                                        i25 = i11;
                                        n9Var3 = n9Var4;
                                        i24 = i4;
                                    } else {
                                        i16 = i11;
                                        i24 = i15;
                                        i25 = i16;
                                    }
                                } else {
                                    i16 = i11;
                                    if (("_f".equals(n9Var4.p()) || "_v".equals(n9Var4.p())) && ("_f".equals(n9Var4.p()) || "_v".equals(n9Var4.p()))) {
                                        for (i17 = 0; i17 < n9Var4.j(); i17++) {
                                            r9VarL2 = n9Var4.l(i17);
                                            if ("_elt".equals(r9VarL2.u())) {
                                                n9Var4.t(r9VarL2.y());
                                                n9Var4.o(i17);
                                                break;
                                            }
                                        }
                                    }
                                    i24 = i15;
                                    i25 = i16;
                                }
                            }
                            if (z3Var.e0().K(null, e0.f35463e1) && n9Var4.w() && !n9Var4.u()) {
                                jF = z3Var.j0().F(n9Var4.x());
                                if (jF != 0) {
                                    n9Var4.v(jF);
                                }
                                n9Var4.c();
                                ((o9) n9Var4.f17106b).t(0L);
                            }
                            if (n9Var4.j() != 0) {
                                z3Var.j0();
                                bundleH = b4.H(n9Var4.i());
                                i19 = 0;
                                while (i19 < n9Var4.j()) {
                                    r9VarL3 = n9Var4.l(i19);
                                    str4 = str12;
                                    if (r9VarL3.u().equals(str4) || r9VarL3.D().isEmpty()) {
                                        i21 = i19;
                                        str5 = str8;
                                        if (!r9VarL3.u().equals(str4)) {
                                            z3Var.x(n9Var4.p(), (q9) r9VarL3.k(), bundleH, ((w9) nrVar.f10974b).t());
                                        }
                                    } else {
                                        String strT2 = ((w9) nrVar.f10974b).t();
                                        com.google.android.gms.internal.measurement.p1 p1VarD = r9VarL3.D();
                                        Bundle[] bundleArr = new Bundle[p1VarD.size()];
                                        i21 = i19;
                                        int i30 = 0;
                                        while (i30 < p1VarD.size()) {
                                            r9 r9Var9 = (r9) p1VarD.get(i30);
                                            z3Var.j0();
                                            Bundle bundleH2 = b4.H(r9Var9.D());
                                            Iterator it = r9Var9.D().iterator();
                                            while (it.hasNext()) {
                                                z3Var.x(n9Var4.p(), (q9) ((r9) it.next()).k(), bundleH2, strT2);
                                                p1VarD = p1VarD;
                                                str8 = str8;
                                            }
                                            bundleArr[i30] = bundleH2;
                                            i30++;
                                            p1VarD = p1VarD;
                                            str8 = str8;
                                        }
                                        str5 = str8;
                                        bundleH.putParcelableArray(str4, bundleArr);
                                    }
                                    i19 = i21 + 1;
                                    str8 = str5;
                                    str12 = str4;
                                }
                                str2 = str12;
                                str3 = str8;
                                n9Var4.c();
                                ((o9) n9Var4.f17106b).N();
                                b4VarJ0 = z3Var.j0();
                                arrayList = new ArrayList();
                                for (String str13 : bundleH.keySet()) {
                                    q9VarF = r9.F();
                                    q9VarF.i(str13);
                                    obj = bundleH.get(str13);
                                    if (obj != null) {
                                        b4VarJ0.X(q9VarF, obj);
                                        arrayList.add((r9) q9VarF.f());
                                    }
                                }
                                size = arrayList.size();
                                i20 = 0;
                                while (i20 < size) {
                                    Object obj2 = arrayList.get(i20);
                                    i20++;
                                    n9Var4.m((r9) obj2);
                                }
                            } else {
                                str2 = str12;
                                str3 = str8;
                            }
                            i18 = i28;
                            ((ArrayList) nrVar.f10976d).set(i18, (o9) n9Var4.f());
                            v9Var2.b0(n9Var4);
                            i27 = i4 + 1;
                        }
                        q9 q9VarF6 = r9.F();
                        q9VarF6.i("_ct");
                        if (z12) {
                            str6 = "returning";
                        } else {
                            String strT3 = ((w9) nrVar.f10974b).t();
                            if (z3Var.R(strT3, str9) && z3Var.R(strT3, "_iap") && z3Var.R(strT3, "ecommerce_purchase")) {
                                str6 = "new";
                            } else {
                                str6 = "returning";
                            }
                        }
                        q9VarF6.j(str6);
                        n9Var4.m((r9) q9VarF6.f());
                        z12 = true;
                        if (n9Var4.p().equals(w1.g(str8, w1.f35795f, w1.f35790a))) {
                            n9Var4.q(str8);
                            z3Var.c().F().e("Renaming ad_impression to _ai");
                            if (Log.isLoggable(z3Var.c().J(), 5)) {
                                while (i23 < n9Var4.j()) {
                                    if (!"ad_platform".equals(n9Var4.l(i23).u())) {
                                    }
                                }
                            }
                        }
                        gVarE0 = z3Var.e0();
                        d0Var = e0.f35466f1;
                        if (gVarE0.K(null, d0Var)) {
                            n9Var4.q("_iap");
                            z3Var.c().F().e("Renaming in_app_purchase to _iap");
                        }
                        zP = z3Var.f0().P(((w9) nrVar.f10974b).t(), n9Var4.p());
                        if (z3Var.e0().K(null, d0Var)) {
                            zP = z3Var.y(n9Var4);
                            strT = ((w9) nrVar.f10974b).t();
                            if ("_iap".equals(n9Var4.p())) {
                                z3Var.L(n9Var4, "value", strT);
                                z3Var.L(n9Var4, InAppPurchaseMetaData.KEY_PRICE, strT);
                            }
                            if (!"_iap".equals(n9Var4.p())) {
                                arrayList2 = new ArrayList(n9Var4.i());
                                i22 = 0;
                                while (true) {
                                    if (i22 < arrayList2.size()) {
                                        q9 q9VarF7 = r9.F();
                                        q9VarF7.i("quantity");
                                        q9VarF7.l(1L);
                                        n9Var4.m((r9) q9VarF7.f());
                                        break;
                                    }
                                    if ("quantity".equals(((r9) arrayList2.get(i22)).u())) {
                                        break;
                                        break;
                                    }
                                    i22++;
                                }
                            }
                        }
                        if (zP) {
                            z3Var.j0();
                            strP = n9Var4.p();
                            w8.z.e(strP);
                            if (strP.hashCode() == 95027) {
                                z8 = false;
                                z10 = false;
                                while (i12 < n9Var4.j()) {
                                    if ("_c".equals(n9Var4.l(i12).u())) {
                                        q9 q9Var10 = (q9) n9Var4.l(i12).k();
                                        q9Var10.l(1L);
                                        r9 r9Var10 = (r9) q9Var10.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i12, r9Var10);
                                        z8 = true;
                                    } else if ("_r".equals(n9Var4.l(i12).u())) {
                                        q9 q9Var11 = (q9) n9Var4.l(i12).k();
                                        q9Var11.l(1L);
                                        r9 r9Var11 = (r9) q9Var11.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i12, r9Var11);
                                        z10 = true;
                                    }
                                }
                                if (z8) {
                                }
                                if (!z10) {
                                    z3Var.c().F().f(j1Var.m().a(n9Var4.p()), "Marking event as real-time");
                                    q9 q9VarF8 = r9.F();
                                    q9VarF8.i("_r");
                                    q9VarF8.l(1L);
                                    n9Var4.n(q9VarF8);
                                }
                                if (z3Var.g0().F0(z3Var.d(), ((w9) nrVar.f10974b).t(), false, true, false, false).f35589e > z3Var.e0().H(((w9) nrVar.f10974b).t(), e0.f35486p)) {
                                    E(n9Var4, "_r");
                                } else {
                                    z13 = true;
                                }
                                if (e4.y0(n9Var4.p())) {
                                    z3Var.c().D().f(t0.G(((w9) nrVar.f10974b).t()), "Too many conversions. Not logging as conversion. appId");
                                    z11 = false;
                                    q9Var = null;
                                    i14 = -1;
                                    while (i13 < n9Var4.j()) {
                                        r9VarL = n9Var4.l(i13);
                                        if ("_c".equals(r9VarL.u())) {
                                            q9Var = (q9) r9VarL.k();
                                            i14 = i13;
                                        } else if ("_err".equals(r9VarL.u())) {
                                            z11 = true;
                                        }
                                    }
                                    if (z11) {
                                        if (q9Var != null) {
                                            q9 q9Var12 = (q9) q9Var.clone();
                                            q9Var12.i("_err");
                                            q9Var12.l(10L);
                                            r9 r9Var12 = (r9) q9Var12.f();
                                            n9Var4.c();
                                            ((o9) n9Var4.f17106b).K(i14, r9Var12);
                                        } else {
                                            z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                        }
                                    } else if (q9Var != null) {
                                        n9Var4.o(i14);
                                    } else {
                                        q9Var = null;
                                        if (q9Var != null) {
                                            q9 q9Var13 = (q9) q9Var.clone();
                                            q9Var13.i("_err");
                                            q9Var13.l(10L);
                                            r9 r9Var13 = (r9) q9Var13.f();
                                            n9Var4.c();
                                            ((o9) n9Var4.f17106b).K(i14, r9Var13);
                                        } else {
                                            z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                        }
                                    }
                                }
                            }
                            str8 = str8;
                            str9 = str9;
                            zP = false;
                        } else {
                            z8 = false;
                            z10 = false;
                            while (i12 < n9Var4.j()) {
                                if ("_c".equals(n9Var4.l(i12).u())) {
                                    q9 q9Var14 = (q9) n9Var4.l(i12).k();
                                    q9Var14.l(1L);
                                    r9 r9Var14 = (r9) q9Var14.f();
                                    n9Var4.c();
                                    ((o9) n9Var4.f17106b).K(i12, r9Var14);
                                    z8 = true;
                                } else if ("_r".equals(n9Var4.l(i12).u())) {
                                    q9 q9Var15 = (q9) n9Var4.l(i12).k();
                                    q9Var15.l(1L);
                                    r9 r9Var15 = (r9) q9Var15.f();
                                    n9Var4.c();
                                    ((o9) n9Var4.f17106b).K(i12, r9Var15);
                                    z10 = true;
                                }
                            }
                            if (z8) {
                            }
                            if (!z10) {
                                z3Var.c().F().f(j1Var.m().a(n9Var4.p()), "Marking event as real-time");
                                q9 q9VarF9 = r9.F();
                                q9VarF9.i("_r");
                                q9VarF9.l(1L);
                                n9Var4.n(q9VarF9);
                            }
                            if (z3Var.g0().F0(z3Var.d(), ((w9) nrVar.f10974b).t(), false, true, false, false).f35589e > z3Var.e0().H(((w9) nrVar.f10974b).t(), e0.f35486p)) {
                                E(n9Var4, "_r");
                            } else {
                                z13 = true;
                            }
                            if (e4.y0(n9Var4.p())) {
                                z3Var.c().D().f(t0.G(((w9) nrVar.f10974b).t()), "Too many conversions. Not logging as conversion. appId");
                                z11 = false;
                                q9Var = null;
                                i14 = -1;
                                while (i13 < n9Var4.j()) {
                                    r9VarL = n9Var4.l(i13);
                                    if ("_c".equals(r9VarL.u())) {
                                        q9Var = (q9) r9VarL.k();
                                        i14 = i13;
                                    } else if ("_err".equals(r9VarL.u())) {
                                        z11 = true;
                                    }
                                }
                                if (z11) {
                                    if (q9Var != null) {
                                        q9 q9Var16 = (q9) q9Var.clone();
                                        q9Var16.i("_err");
                                        q9Var16.l(10L);
                                        r9 r9Var16 = (r9) q9Var16.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i14, r9Var16);
                                    } else {
                                        z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                    }
                                } else if (q9Var != null) {
                                    n9Var4.o(i14);
                                } else {
                                    q9Var = null;
                                    if (q9Var != null) {
                                        q9 q9Var17 = (q9) q9Var.clone();
                                        q9Var17.i("_err");
                                        q9Var17.l(10L);
                                        r9 r9Var17 = (r9) q9Var17.f();
                                        n9Var4.c();
                                        ((o9) n9Var4.f17106b).K(i14, r9Var17);
                                    } else {
                                        z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find conversion parameter. appId");
                                    }
                                }
                            }
                        }
                        if (zP) {
                            z3Var.y(n9Var4);
                        }
                        if ("_e".equals(n9Var4.p())) {
                            z3Var.j0();
                            if (b4.J((o9) n9Var4.f(), "_fr") == null) {
                                v9Var2 = v9Var;
                                i15 = i10;
                                i16 = i11;
                                i24 = i15;
                                i25 = i16;
                            } else if (n9Var3 != null) {
                                v9Var2 = v9Var;
                                n9Var2 = n9Var4;
                                i24 = i10;
                                i25 = i4;
                            } else {
                                v9Var2 = v9Var;
                                n9Var2 = n9Var4;
                                i24 = i10;
                                i25 = i4;
                            }
                        } else {
                            v9Var2 = v9Var;
                            i15 = i10;
                            if ("_vs".equals(n9Var4.p())) {
                                z3Var.j0();
                                if (b4.J((o9) n9Var4.f(), "_et") == null) {
                                    if (n9Var2 != null) {
                                        n9Var = (n9) n9Var2.clone();
                                        if (z3Var.K(n9Var, n9Var4)) {
                                            i16 = i11;
                                            v9Var2.a0(i16, n9Var);
                                            i24 = i15;
                                            n9Var2 = null;
                                            n9Var3 = null;
                                            i25 = i16;
                                        }
                                    }
                                    i25 = i11;
                                    n9Var3 = n9Var4;
                                    i24 = i4;
                                } else {
                                    i16 = i11;
                                    i24 = i15;
                                    i25 = i16;
                                }
                            } else {
                                i16 = i11;
                                if ("_f".equals(n9Var4.p())) {
                                    while (i17 < n9Var4.j()) {
                                        r9VarL2 = n9Var4.l(i17);
                                        if ("_elt".equals(r9VarL2.u())) {
                                            n9Var4.t(r9VarL2.y());
                                            n9Var4.o(i17);
                                            break;
                                        }
                                    }
                                } else {
                                    while (i17 < n9Var4.j()) {
                                        r9VarL2 = n9Var4.l(i17);
                                        if ("_elt".equals(r9VarL2.u())) {
                                            n9Var4.t(r9VarL2.y());
                                            n9Var4.o(i17);
                                            break;
                                        }
                                    }
                                }
                                i24 = i15;
                                i25 = i16;
                            }
                        }
                        if (z3Var.e0().K(null, e0.f35463e1)) {
                            jF = z3Var.j0().F(n9Var4.x());
                            if (jF != 0) {
                                n9Var4.v(jF);
                            }
                            n9Var4.c();
                            ((o9) n9Var4.f17106b).t(0L);
                        }
                        if (n9Var4.j() != 0) {
                            z3Var.j0();
                            bundleH = b4.H(n9Var4.i());
                            i19 = 0;
                            while (i19 < n9Var4.j()) {
                                r9VarL3 = n9Var4.l(i19);
                                str4 = str12;
                                if (r9VarL3.u().equals(str4)) {
                                    i21 = i19;
                                    str5 = str8;
                                    if (!r9VarL3.u().equals(str4)) {
                                        z3Var.x(n9Var4.p(), (q9) r9VarL3.k(), bundleH, ((w9) nrVar.f10974b).t());
                                    }
                                } else {
                                    i21 = i19;
                                    str5 = str8;
                                    if (!r9VarL3.u().equals(str4)) {
                                        z3Var.x(n9Var4.p(), (q9) r9VarL3.k(), bundleH, ((w9) nrVar.f10974b).t());
                                    }
                                }
                                i19 = i21 + 1;
                                str8 = str5;
                                str12 = str4;
                            }
                            str2 = str12;
                            str3 = str8;
                            n9Var4.c();
                            ((o9) n9Var4.f17106b).N();
                            b4VarJ0 = z3Var.j0();
                            arrayList = new ArrayList();
                            while (r5.hasNext()) {
                                q9VarF = r9.F();
                                q9VarF.i(str13);
                                obj = bundleH.get(str13);
                                if (obj != null) {
                                    b4VarJ0.X(q9VarF, obj);
                                    arrayList.add((r9) q9VarF.f());
                                }
                            }
                            size = arrayList.size();
                            i20 = 0;
                            while (i20 < size) {
                                Object obj3 = arrayList.get(i20);
                                i20++;
                                n9Var4.m((r9) obj3);
                            }
                        } else {
                            str2 = str12;
                            str3 = str8;
                        }
                        i18 = i28;
                        ((ArrayList) nrVar.f10976d).set(i18, (o9) n9Var4.f());
                        v9Var2.b0(n9Var4);
                        i27 = i4 + 1;
                    }
                    i26 = i18 + 1;
                    str9 = str9;
                    str10 = str2;
                    l12 = l10;
                    str8 = str3;
                    str7 = str7;
                }
                int i31 = i4;
                int i32 = 0;
                long jLongValue = 0;
                while (i32 < i31) {
                    o9 o9VarY1 = ((w9) v9Var2.f17106b).Y1(i32);
                    if ("_e".equals(o9VarY1.y())) {
                        z3Var.j0();
                        if (b4.J(o9VarY1, "_fr") != null) {
                            v9Var2.c0(i32);
                            i31--;
                            i32--;
                        } else {
                            z3Var.j0();
                            r9VarJ = b4.J(o9VarY1, "_et");
                            if (r9VarJ == null) {
                                if (r9VarJ.x()) {
                                    lValueOf = Long.valueOf(r9VarJ.y());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf == null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        z3Var.j0();
                        r9VarJ = b4.J(o9VarY1, "_et");
                        if (r9VarJ == null) {
                            if (r9VarJ.x()) {
                                lValueOf = Long.valueOf(r9VarJ.y());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf == null) {
                            }
                        }
                    }
                    i32++;
                }
                z3Var.J(v9Var2, jLongValue, false);
                Iterator it2 = v9Var2.Y().iterator();
                while (it2.hasNext()) {
                    if ("_s".equals(((o9) it2.next()).y())) {
                        z3Var.g0().t0(v9Var2.q(), "_se");
                        break;
                    }
                }
                if (b4.l0(v9Var2, "_sid") >= 0) {
                    z3Var.J(v9Var2, jLongValue, true);
                } else {
                    int iL0 = b4.l0(v9Var2, "_se");
                    if (iL0 >= 0) {
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).i0(iL0);
                        z3Var.c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Session engagement user property is in the bundle without session ID. appId");
                    }
                }
                String strT4 = ((w9) nrVar.f10974b).t();
                z3Var.h().x();
                z3Var.l0();
                x0 x0VarD1 = z3Var.g0().D0(strT4);
                if (x0VarD1 == null) {
                    z3Var.c().B().f(t0.G(strT4), "Cannot fix consent fields without appInfo. appId");
                } else {
                    z3Var.m(x0VarD1, v9Var2);
                }
                String strT5 = ((w9) nrVar.f10974b).t();
                z3Var.h().x();
                z3Var.l0();
                x0 x0VarD2 = z3Var.g0().D0(strT5);
                if (x0VarD2 == null) {
                    z3Var.c().D().f(t0.G(strT5), "Cannot populate ad_campaign_info without appInfo. appId");
                } else {
                    z3Var.n(x0VarD2, v9Var2);
                }
                v9Var2.c();
                ((w9) v9Var2.f17106b).l0(Long.MAX_VALUE);
                v9Var2.c();
                ((w9) v9Var2.f17106b).m0(Long.MIN_VALUE);
                for (int i33 = 0; i33 < v9Var2.Z(); i33++) {
                    o9 o9VarY2 = ((w9) v9Var2.f17106b).Y1(i33);
                    if (o9VarY2.A() < ((w9) v9Var2.f17106b).f2()) {
                        long jA = o9VarY2.A();
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).l0(jA);
                    }
                    if (o9VarY2.A() > ((w9) v9Var2.f17106b).h2()) {
                        long jA2 = o9VarY2.A();
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).m0(jA2);
                    }
                }
                v9Var2.P();
                v1 v1Var = v1.f35781c;
                v1 v1VarJ = z3Var.a(((w9) nrVar.f10974b).t()).j(v1.c(100, ((w9) nrVar.f10974b).y0()));
                v1 v1VarI0 = z3Var.g0().i0(((w9) nrVar.f10974b).t());
                z3Var.g0().h0(((w9) nrVar.f10974b).t(), v1VarJ);
                u1 u1Var = u1.ANALYTICS_STORAGE;
                if (!v1VarJ.i(u1Var) && v1VarI0.i(u1Var)) {
                    z3Var.g0().r0(((w9) nrVar.f10974b).t());
                } else if (v1VarJ.i(u1Var) && !v1VarI0.i(u1Var)) {
                    z3Var.g0().s0(((w9) nrVar.f10974b).t());
                }
                u1 u1Var2 = u1.AD_STORAGE;
                if (!v1VarJ.i(u1Var2)) {
                    v9Var2.c();
                    ((w9) v9Var2.f17106b).D1();
                    v9Var2.c();
                    ((w9) v9Var2.f17106b).F1();
                    v9Var2.c();
                    ((w9) v9Var2.f17106b).W0();
                }
                if (!v1VarJ.i(u1Var)) {
                    v9Var2.c();
                    ((w9) v9Var2.f17106b).H1();
                    v9Var2.c();
                    ((w9) v9Var2.f17106b).d1();
                }
                r4.a();
                if (z3Var.e0().K(((w9) nrVar.f10974b).t(), e0.O0)) {
                    z3Var.k0();
                    if (e4.a0((String) e0.f35489q0.a(null), ((w9) nrVar.f10974b).t()) && z3Var.a(((w9) nrVar.f10974b).t()).i(u1Var2) && ((w9) nrVar.f10974b).D0()) {
                        z3Var.w(v9Var2, nrVar);
                    }
                }
                v9Var2.c();
                ((w9) v9Var2.f17106b).P1();
                v9Var2.M(z3Var.i0().B(v9Var2.q(), v9Var2.Y(), Collections.unmodifiableList(((w9) v9Var2.f17106b).Z1()), Long.valueOf(((w9) v9Var2.f17106b).f2()), Long.valueOf(((w9) v9Var2.f17106b).h2()), !v1VarJ.i(u1Var)));
                if (z3Var.e0().z(((w9) nrVar.f10974b).t())) {
                    HashMap map = new HashMap();
                    ArrayList arrayList4 = new ArrayList();
                    SecureRandom secureRandomX0 = z3Var.k0().x0();
                    int i34 = 0;
                    while (i34 < v9Var2.Z()) {
                        n9 n9Var6 = (n9) ((w9) v9Var2.f17106b).Y1(i34).k();
                        if (n9Var6.p().equals("_ep")) {
                            z3Var.j0();
                            String str14 = (String) b4.L((o9) n9Var6.f(), "_en");
                            r rVarZ = (r) map.get(str14);
                            if (rVarZ == null) {
                                m mVarG0 = z3Var.g0();
                                String strT6 = ((w9) nrVar.f10974b).t();
                                w8.z.h(str14);
                                rVarZ = mVarG0.Z("events", strT6, str14);
                                if (rVarZ != null) {
                                    map.put(str14, rVarZ);
                                }
                            }
                            if (rVarZ == null || rVarZ.f35711i != null) {
                                l11 = l10;
                            } else {
                                Long l13 = rVarZ.j;
                                if (l13 != null && l13.longValue() > 1) {
                                    z3Var.j0();
                                    b4.G(n9Var6, "_sr", l13);
                                }
                                Boolean bool = rVarZ.f35712k;
                                if (bool == null || !bool.booleanValue()) {
                                    l11 = l10;
                                } else {
                                    z3Var.j0();
                                    l11 = l10;
                                    b4.G(n9Var6, "_efs", l11);
                                }
                                arrayList4.add((o9) n9Var6.f());
                            }
                            v9Var2.a0(i34, n9Var6);
                        } else {
                            l11 = l10;
                            d1 d1VarF0 = z3Var.f0();
                            String strT7 = ((w9) nrVar.f10974b).t();
                            String strI = d1VarF0.I(strT7, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strI)) {
                                j10 = 0;
                            } else {
                                try {
                                    j10 = Long.parseLong(strI);
                                } catch (NumberFormatException e10) {
                                    ((j1) d1VarF0.f20791a).c().D().g("Unable to parse timezone offset. appId", t0.G(strT7), e10);
                                    j10 = 0;
                                }
                            }
                            z3Var.k0();
                            long j12 = j10 * 60000;
                            long jR = (n9Var6.r() + j12) / 86400000;
                            o9 o9Var = (o9) n9Var6.f();
                            if (TextUtils.isEmpty("_dbg")) {
                                j11 = j12;
                            } else {
                                Iterator it3 = o9Var.v().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        r9 r9Var18 = (r9) it3.next();
                                        j11 = j12;
                                        if ("_dbg".equals(r9Var18.u())) {
                                            iR = !l11.equals(Long.valueOf(r9Var18.y())) ? f0().R(((w9) nrVar.f10974b).t(), n9Var6.p()) : 1;
                                        } else {
                                            j12 = j11;
                                        }
                                    } else {
                                        j11 = j12;
                                    }
                                }
                            }
                            if (iR <= 0) {
                                c().D().g("Sample rate must be positive. event, rate", n9Var6.p(), Integer.valueOf(iR));
                                arrayList4.add((o9) n9Var6.f());
                                v9Var2.a0(i34, n9Var6);
                            } else {
                                r rVarB = (r) map.get(n9Var6.p());
                                if (rVarB == null && (rVarB = g0().Z("events", ((w9) nrVar.f10974b).t(), n9Var6.p())) == null) {
                                    c().D().g("Event being bundled has no eventAggregate. appId, eventName", ((w9) nrVar.f10974b).t(), n9Var6.p());
                                    rVarB = new r(((w9) nrVar.f10974b).t(), n9Var6.p(), 1L, 1L, 1L, n9Var6.r(), 0L, null, null, null, null);
                                }
                                j0();
                                Long l14 = (Long) b4.L((o9) n9Var6.f(), "_eid");
                                boolean z14 = l14 != null;
                                if (iR == 1) {
                                    arrayList4.add((o9) n9Var6.f());
                                    if (z14 && (rVarB.f35711i != null || rVarB.j != null || rVarB.f35712k != null)) {
                                        map.put(n9Var6.p(), rVarB.b(null, null, null));
                                    }
                                    v9Var2.a0(i34, n9Var6);
                                } else {
                                    if (secureRandomX0.nextInt(iR) == 0) {
                                        j0();
                                        Long lValueOf2 = Long.valueOf(iR);
                                        b4.G(n9Var6, "_sr", lValueOf2);
                                        arrayList4.add((o9) n9Var6.f());
                                        if (z14) {
                                            rVarB = rVarB.b(null, lValueOf2, null);
                                        }
                                        map.put(n9Var6.p(), new r(rVarB.f35703a, rVarB.f35704b, rVarB.f35705c, rVarB.f35706d, rVarB.f35707e, rVarB.f35708f, n9Var6.r(), Long.valueOf(jR), rVarB.f35711i, rVarB.j, rVarB.f35712k));
                                        l10 = l11;
                                    } else {
                                        Long l15 = rVarB.f35710h;
                                        if (l15 != null) {
                                            jS = l15.longValue();
                                        } else {
                                            k0();
                                            jS = (j11 + n9Var6.s()) / 86400000;
                                        }
                                        if (jS != jR) {
                                            j0();
                                            b4.G(n9Var6, "_efs", l11);
                                            j0();
                                            Long lValueOf3 = Long.valueOf(iR);
                                            b4.G(n9Var6, "_sr", lValueOf3);
                                            arrayList4.add((o9) n9Var6.f());
                                            if (z14) {
                                                rVarB = rVarB.b(null, lValueOf3, Boolean.TRUE);
                                            }
                                            l10 = l11;
                                            map.put(n9Var6.p(), new r(rVarB.f35703a, rVarB.f35704b, rVarB.f35705c, rVarB.f35706d, rVarB.f35707e, rVarB.f35708f, n9Var6.r(), Long.valueOf(jR), rVarB.f35711i, rVarB.j, rVarB.f35712k));
                                        } else {
                                            l10 = l11;
                                            if (z14) {
                                                map.put(n9Var6.p(), rVarB.b(l14, null, null));
                                            }
                                            v9Var2.a0(i34, n9Var6);
                                        }
                                    }
                                    v9Var2.a0(i34, n9Var6);
                                }
                                i34++;
                                z3Var = this;
                            }
                        }
                        l10 = l11;
                        i34++;
                        z3Var = this;
                    }
                    if (arrayList4.size() < v9Var2.Z()) {
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).e0();
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).d0(arrayList4);
                    }
                    Iterator it4 = map.entrySet().iterator();
                    while (it4.hasNext()) {
                        g0().a0("events", (r) ((Map.Entry) it4.next()).getValue());
                    }
                }
                String strT8 = ((w9) nrVar.f10974b).t();
                x0 x0VarD3 = g0().D0(strT8);
                if (x0VarD3 == null) {
                    c().B().f(t0.G(((w9) nrVar.f10974b).t()), "Bundling raw events w/o app info. appId");
                } else if (v9Var2.Z() > 0) {
                    h1 h1Var = x0VarD3.f35812a.C;
                    j1.l(h1Var);
                    h1Var.x();
                    long j13 = x0VarD3.f35820i;
                    if (j13 != 0) {
                        v9Var2.i(j13);
                    } else {
                        v9Var2.j();
                    }
                    h1 h1Var2 = x0VarD3.f35812a.C;
                    j1.l(h1Var2);
                    h1Var2.x();
                    long j14 = x0VarD3.f35819h;
                    if (j14 != 0) {
                        j13 = j14;
                    }
                    if (j13 != 0) {
                        v9Var2.f0(j13);
                    } else {
                        v9Var2.g0();
                    }
                    x0VarD3.h(v9Var2.Z());
                    h1 h1Var3 = x0VarD3.f35812a.C;
                    j1.l(h1Var3);
                    h1Var3.x();
                    int i35 = (int) x0VarD3.F;
                    v9Var2.c();
                    ((w9) v9Var2.f17106b).n1(i35);
                    h1 h1Var4 = x0VarD3.f35812a.C;
                    j1.l(h1Var4);
                    h1Var4.x();
                    v9Var2.z((int) x0VarD3.f35818g);
                    x0VarD3.M(((w9) v9Var2.f17106b).f2());
                    x0VarD3.N(((w9) v9Var2.f17106b).h2());
                    String strV = x0VarD3.v();
                    if (strV != null) {
                        v9Var2.H(strV);
                    } else {
                        v9Var2.J();
                    }
                    g0().E0(x0VarD3, false);
                }
                if (v9Var2.Z() > 0) {
                    j1Var.getClass();
                    if (e0().K(((w9) nrVar.f10974b).t(), e0.f35475j1)) {
                        String strQ = v9Var2.q();
                        if (!TextUtils.isEmpty(strQ) && (x0VarD0 = g0().D0(strQ)) != null) {
                            f().getClass();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            h1 h1Var5 = x0VarD0.f35812a.C;
                            j1.l(h1Var5);
                            h1Var5.x();
                            if (jCurrentTimeMillis - x0VarD0.J >= e0().G(strQ, e0.B0)) {
                                List listG0 = g0().g0("");
                                if (!listG0.isEmpty()) {
                                    v9Var2.c();
                                    ((w9) v9Var2.f17106b).W1(listG0);
                                }
                                List listG1 = g0().g0(strQ);
                                if (!listG1.isEmpty()) {
                                    v9Var2.c();
                                    ((w9) v9Var2.f17106b).W1(listG1);
                                }
                                x0VarD0.u(jCurrentTimeMillis);
                                g0().E0(x0VarD0, false);
                            }
                        }
                    }
                    s8 s8VarL = f0().L(((w9) nrVar.f10974b).t());
                    if (s8VarL != null && s8VarL.t()) {
                        long jU = s8VarL.u();
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).U0(jU);
                    } else if (((w9) nrVar.f10974b).I().isEmpty()) {
                        v9Var2.c();
                        ((w9) v9Var2.f17106b).U0(-1L);
                    } else {
                        c().D().f(t0.G(((w9) nrVar.f10974b).t()), "Did not find measurement config or missing version info. appId");
                    }
                    g0().I0((w9) v9Var2.f(), z13);
                }
                g0().P((ArrayList) nrVar.f10975c);
                m mVarG1 = g0();
                try {
                    mVarG1.q0().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strT8, strT8});
                } catch (SQLiteException e11) {
                    ((j1) mVarG1.f20791a).c().B().g("Failed to remove unused event metadata. appId", t0.G(strT8), e11);
                }
                g0().o0();
                z2 = true;
            }
            g0().p0();
            return z2;
        } catch (Throwable th2) {
            g0().p0();
            throw th2;
        }
    }

    public final void J(v9 v9Var, long j, boolean z2) {
        d4 d4Var;
        Object obj;
        String str = true != z2 ? "_lte" : "_se";
        m mVar = this.f35878c;
        T(mVar);
        d4 d4VarV0 = mVar.v0(v9Var.q(), str);
        if (d4VarV0 == null || (obj = d4VarV0.f35442e) == null) {
            String strQ = v9Var.q();
            f().getClass();
            d4Var = new d4(strQ, "auto", str, System.currentTimeMillis(), Long.valueOf(j));
        } else {
            String strQ2 = v9Var.q();
            f().getClass();
            d4Var = new d4(strQ2, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        }
        ea eaVarE = fa.E();
        eaVarE.c();
        ((fa) eaVarE.f17106b).G(str);
        f().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        eaVarE.c();
        ((fa) eaVarE.f17106b).F(jCurrentTimeMillis);
        Object obj2 = d4Var.f35442e;
        long jLongValue = ((Long) obj2).longValue();
        eaVarE.c();
        ((fa) eaVarE.f17106b).J(jLongValue);
        fa faVar = (fa) eaVarE.f();
        int iL0 = b4.l0(v9Var, str);
        if (iL0 >= 0) {
            v9Var.c();
            ((w9) v9Var.f17106b).g0(iL0, faVar);
        } else {
            v9Var.c();
            ((w9) v9Var.f17106b).h0(faVar);
        }
        if (j > 0) {
            m mVar2 = this.f35878c;
            T(mVar2);
            mVar2.u0(d4Var);
            c().J.g("Updated engagement user property. scope, value", true != z2 ? "lifetime" : "session-scoped", obj2);
        }
    }

    public final boolean K(n9 n9Var, n9 n9Var2) {
        w8.z.b("_e".equals(n9Var.p()));
        j0();
        r9 r9VarJ = b4.J((o9) n9Var.f(), "_sc");
        String strW = r9VarJ == null ? null : r9VarJ.w();
        j0();
        r9 r9VarJ2 = b4.J((o9) n9Var2.f(), "_pc");
        String strW2 = r9VarJ2 != null ? r9VarJ2.w() : null;
        if (strW2 == null || !strW2.equals(strW)) {
            return false;
        }
        w8.z.b("_e".equals(n9Var.p()));
        j0();
        r9 r9VarJ3 = b4.J((o9) n9Var.f(), "_et");
        if (r9VarJ3 == null || !r9VarJ3.x() || r9VarJ3.y() <= 0) {
            return true;
        }
        long jY = r9VarJ3.y();
        j0();
        r9 r9VarJ4 = b4.J((o9) n9Var2.f(), "_et");
        if (r9VarJ4 != null && r9VarJ4.y() > 0) {
            jY += r9VarJ4.y();
        }
        j0();
        b4.G(n9Var2, "_et", Long.valueOf(jY));
        j0();
        b4.G(n9Var, "_fr", 1L);
        return true;
    }

    public final void L(n9 n9Var, String str, String str2) {
        ArrayList arrayList = new ArrayList(n9Var.i());
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                i4 = -1;
                break;
            } else if (str.equals(((r9) arrayList.get(i4)).u())) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 == -1) {
            return;
        }
        double dC = n9Var.l(i4).C() * 1000000.0d;
        if (dC == 0.0d) {
            dC = n9Var.l(i4).y() * 1000000.0d;
        }
        if (dC > 9.223372036854776E18d || dC < -9.223372036854776E18d) {
            c().E.g(s.f0.o("Data lost. Purchase ", str, " is too big. appId"), t0.G(str2), Double.valueOf(dC));
            return;
        }
        n9Var.o(i4);
        q9 q9VarF = r9.F();
        q9VarF.i(str);
        q9VarF.l(Math.round(dC));
        n9Var.m((r9) q9VarF.f());
    }

    public final boolean M() {
        h().x();
        l0();
        m mVar = this.f35878c;
        T(mVar);
        if (mVar.V("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        m mVar2 = this.f35878c;
        T(mVar2);
        return !TextUtils.isEmpty(mVar2.G());
    }

    /* JADX WARN: Code duplicated, block: B:107:0x035b  */
    /* JADX WARN: Code duplicated, block: B:110:0x037d  */
    /* JADX WARN: Code duplicated, block: B:15:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0203  */
    /* JADX WARN: Code duplicated, block: B:66:0x0221  */
    /* JADX WARN: Code duplicated, block: B:69:0x026e  */
    /* JADX WARN: Code duplicated, block: B:72:0x027e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0327  */
    public final void N() {
        boolean z2;
        long jMax;
        long jMax2;
        int i4;
        w0 w0Var;
        u6.b bVarH0;
        z3 z3Var;
        long jA;
        long jMax3;
        long jCurrentTimeMillis;
        p3 p3Var;
        t0 t0Var;
        Context context;
        JobInfo jobInfoBuild;
        JobScheduler jobScheduler;
        Method method;
        int iIntValue;
        b4 b4Var = this.C;
        h().x();
        l0();
        if (this.K > 0) {
            f().getClass();
            long jAbs = 3600000 - Math.abs(SystemClock.elapsedRealtime() - this.K);
            if (jAbs > 0) {
                c().J.f(Long.valueOf(jAbs), "Upload has been suspended. Will update scheduling later in approximately ms");
                h0().b();
                p3 p3Var2 = this.f35882e;
                T(p3Var2);
                p3Var2.D();
                return;
            }
            this.K = 0L;
        }
        if (!this.H.e() || !M()) {
            c().J.e("Nothing to upload or uploading impossible");
            h0().b();
            p3 p3Var3 = this.f35882e;
            T(p3Var3);
            p3Var3.D();
            return;
        }
        f().getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        e0();
        long jMax4 = Math.max(0L, ((Long) e0.O.a(null)).longValue());
        m mVar = this.f35878c;
        T(mVar);
        if (mVar.V("select count(1) > 0 from raw_events where realtime = 1", null) != 0) {
            z2 = true;
        } else {
            m mVar2 = this.f35878c;
            T(mVar2);
            if (mVar2.V("select count(1) > 0 from queue where has_realtime = 1", null) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            String strB = e0().B("debug.firebase.analytics.app");
            if (TextUtils.isEmpty(strB) || ".none.".equals(strB)) {
                e0();
                jMax = Math.max(0L, ((Long) e0.I.a(null)).longValue());
            } else {
                e0();
                jMax = Math.max(0L, ((Long) e0.J.a(null)).longValue());
            }
        } else {
            e0();
            jMax = Math.max(0L, ((Long) e0.H.a(null)).longValue());
        }
        long jA2 = this.E.D.a();
        long jA3 = this.E.E.a();
        m mVar3 = this.f35878c;
        T(mVar3);
        long jW = mVar3.W("select max(bundle_end_timestamp) from queue", null, 0L);
        m mVar4 = this.f35878c;
        T(mVar4);
        long jMax5 = Math.max(jW, mVar4.W("select max(timestamp) from raw_events", null, 0L));
        if (jMax5 != 0) {
            long jAbs2 = jCurrentTimeMillis2 - Math.abs(jMax5 - jCurrentTimeMillis2);
            long jAbs3 = jCurrentTimeMillis2 - Math.abs(jA2 - jCurrentTimeMillis2);
            long jAbs4 = jCurrentTimeMillis2 - Math.abs(jA3 - jCurrentTimeMillis2);
            long jMin = jMax4 + jAbs2;
            long jMax6 = Math.max(jAbs3, jAbs4);
            if (z2 && jMax6 > 0) {
                jMin = Math.min(jAbs2, jMax6) + jMax;
            }
            T(b4Var);
            jMax2 = !b4Var.h0(jMax6, jMax) ? jMax6 + jMax : jMin;
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i10 = 0;
                while (true) {
                    e0();
                    i4 = 0;
                    if (i10 >= Math.min(20, Math.max(0, ((Integer) e0.Q.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    e0();
                    jMax2 += Math.max(0L, ((Long) e0.P.a(null)).longValue()) * (1 << i10);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            if (jMax2 == 0) {
                c().J.e("Next upload time is 0");
                h0().b();
                p3 p3Var4 = this.f35882e;
                T(p3Var4);
                p3Var4.D();
                return;
            }
            w0Var = this.f35876b;
            T(w0Var);
            if (w0Var.B()) {
                c().J.e("No network");
                bVarH0 = h0();
                z3Var = (z3) bVarH0.f33267d;
                z3Var.l0();
                z3Var.h().x();
                if (!bVarH0.f33265b) {
                    z3Var.H.f35593a.registerReceiver(bVarH0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    w0 w0Var2 = z3Var.f35876b;
                    T(w0Var2);
                    bVarH0.f33266c = w0Var2.B();
                    z3Var.c().J.f(Boolean.valueOf(bVarH0.f33266c), "Registering connectivity change receiver. Network connected");
                    bVarH0.f33265b = true;
                }
                p3 p3Var5 = this.f35882e;
                T(p3Var5);
                p3Var5.D();
                return;
            }
            jA = this.E.C.a();
            e0();
            jMax3 = Math.max(0L, ((Long) e0.G.a(null)).longValue());
            T(b4Var);
            if (!b4Var.h0(jA, jMax3)) {
                jMax2 = Math.max(jMax2, jA + jMax3);
            }
            h0().b();
            f().getClass();
            jCurrentTimeMillis = jMax2 - System.currentTimeMillis();
            if (jCurrentTimeMillis <= 0) {
                e0();
                jCurrentTimeMillis = Math.max(0L, ((Long) e0.K.a(null)).longValue());
                z0 z0Var = this.E.D;
                f().getClass();
                z0Var.b(System.currentTimeMillis());
            }
            c().J.f(Long.valueOf(jCurrentTimeMillis), "Upload scheduled in approximately ms");
            p3Var = this.f35882e;
            T(p3Var);
            p3Var.y();
            j1 j1Var = (j1) p3Var.f20791a;
            j1Var.getClass();
            t0Var = j1Var.f35599f;
            context = j1Var.f35593a;
            if (!e4.t0(context)) {
                j1.l(t0Var);
                t0Var.I.e("Receiver not registered/enabled");
            }
            if (!e4.U(context)) {
                j1.l(t0Var);
                t0Var.I.e("Service not registered/enabled");
            }
            p3Var.D();
            j1.l(t0Var);
            t0Var.J.f(Long.valueOf(jCurrentTimeMillis), "Scheduling upload, millis");
            j1Var.G.getClass();
            SystemClock.elapsedRealtime();
            if (jCurrentTimeMillis < Math.max(0L, ((Long) e0.L.a(null)).longValue()) && p3Var.B().f35643c == 0) {
                p3Var.B().b(jCurrentTimeMillis);
            }
            ComponentName componentName = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
            int iF = p3Var.F();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString(HandleInvocationsFromAdViewer.KEY_ACTION, "com.google.android.gms.measurement.UPLOAD");
            jobInfoBuild = new JobInfo.Builder(iF, componentName).setMinimumLatency(jCurrentTimeMillis).setOverrideDeadline(jCurrentTimeMillis + jCurrentTimeMillis).setExtras(persistableBundle).build();
            Method method2 = p6.f17541a;
            jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            jobScheduler.getClass();
            method = p6.f17541a;
            if (method != null || context.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") != 0) {
                jobScheduler.schedule(jobInfoBuild);
            }
            Method method3 = p6.f17542b;
            if (method3 != null) {
                try {
                    Integer num = (Integer) method3.invoke(UserHandle.class, null);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = i4;
                    }
                } catch (IllegalAccessException | InvocationTargetException e10) {
                    if (Log.isLoggable("JobSchedulerCompat", 6)) {
                        Log.e("JobSchedulerCompat", "myUserId invocation illegal", e10);
                    }
                }
            } else {
                iIntValue = i4;
            }
            try {
                return;
            } catch (IllegalAccessException | InvocationTargetException e11) {
                Log.e("UploadAlarm", "error calling scheduleAsPackage", e11);
                jobScheduler.schedule(jobInfoBuild);
                return;
            }
        }
        jMax2 = 0;
        i4 = 0;
        if (jMax2 == 0) {
            c().J.e("Next upload time is 0");
            h0().b();
            p3 p3Var6 = this.f35882e;
            T(p3Var6);
            p3Var6.D();
            return;
        }
        w0Var = this.f35876b;
        T(w0Var);
        if (w0Var.B()) {
            c().J.e("No network");
            bVarH0 = h0();
            z3Var = (z3) bVarH0.f33267d;
            z3Var.l0();
            z3Var.h().x();
            if (!bVarH0.f33265b) {
                z3Var.H.f35593a.registerReceiver(bVarH0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                w0 w0Var3 = z3Var.f35876b;
                T(w0Var3);
                bVarH0.f33266c = w0Var3.B();
                z3Var.c().J.f(Boolean.valueOf(bVarH0.f33266c), "Registering connectivity change receiver. Network connected");
                bVarH0.f33265b = true;
            }
            p3 p3Var7 = this.f35882e;
            T(p3Var7);
            p3Var7.D();
            return;
        }
        jA = this.E.C.a();
        e0();
        jMax3 = Math.max(0L, ((Long) e0.G.a(null)).longValue());
        T(b4Var);
        if (!b4Var.h0(jA, jMax3)) {
            jMax2 = Math.max(jMax2, jA + jMax3);
        }
        h0().b();
        f().getClass();
        jCurrentTimeMillis = jMax2 - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 0) {
            e0();
            jCurrentTimeMillis = Math.max(0L, ((Long) e0.K.a(null)).longValue());
            z0 z0Var2 = this.E.D;
            f().getClass();
            z0Var2.b(System.currentTimeMillis());
        }
        c().J.f(Long.valueOf(jCurrentTimeMillis), "Upload scheduled in approximately ms");
        p3Var = this.f35882e;
        T(p3Var);
        p3Var.y();
        j1 j1Var2 = (j1) p3Var.f20791a;
        j1Var2.getClass();
        t0Var = j1Var2.f35599f;
        context = j1Var2.f35593a;
        if (!e4.t0(context)) {
            j1.l(t0Var);
            t0Var.I.e("Receiver not registered/enabled");
        }
        if (!e4.U(context)) {
            j1.l(t0Var);
            t0Var.I.e("Service not registered/enabled");
        }
        p3Var.D();
        j1.l(t0Var);
        t0Var.J.f(Long.valueOf(jCurrentTimeMillis), "Scheduling upload, millis");
        j1Var2.G.getClass();
        SystemClock.elapsedRealtime();
        if (jCurrentTimeMillis < Math.max(0L, ((Long) e0.L.a(null)).longValue())) {
            p3Var.B().b(jCurrentTimeMillis);
        }
        ComponentName componentName2 = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iF2 = p3Var.F();
        PersistableBundle persistableBundle2 = new PersistableBundle();
        persistableBundle2.putString(HandleInvocationsFromAdViewer.KEY_ACTION, "com.google.android.gms.measurement.UPLOAD");
        jobInfoBuild = new JobInfo.Builder(iF2, componentName2).setMinimumLatency(jCurrentTimeMillis).setOverrideDeadline(jCurrentTimeMillis + jCurrentTimeMillis).setExtras(persistableBundle2).build();
        Method method4 = p6.f17541a;
        jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.getClass();
        method = p6.f17541a;
        if (method != null) {
        }
        jobScheduler.schedule(jobInfoBuild);
    }

    public final void O() {
        h().x();
        if (this.P || this.Q || this.R) {
            c().J.h("Not stopping services. fetch, network, upload", Boolean.valueOf(this.P), Boolean.valueOf(this.Q), Boolean.valueOf(this.R));
            return;
        }
        c().J.e("Stopping uploading service(s)");
        ArrayList arrayList = this.L;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((Runnable) obj).run();
        }
        ArrayList arrayList2 = this.L;
        w8.z.h(arrayList2);
        arrayList2.clear();
    }

    public final Boolean P(x0 x0Var) {
        try {
            long jQ = x0Var.Q();
            j1 j1Var = this.H;
            if (jQ != -2147483648L) {
                if (x0Var.Q() == d9.b.a(j1Var.f35593a).c(0, x0Var.E()).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = d9.b.a(j1Var.f35593a).c(0, x0Var.E()).versionName;
                String strO = x0Var.O();
                if (strO != null && strO.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final g4 Q(String str) {
        m mVar = this.f35878c;
        T(mVar);
        x0 x0VarD0 = mVar.D0(str);
        if (x0VarD0 != null) {
            j1 j1Var = x0VarD0.f35812a;
            if (!TextUtils.isEmpty(x0VarD0.O())) {
                Boolean boolP = P(x0VarD0);
                if (boolP != null && !boolP.booleanValue()) {
                    c().f35750f.f(t0.G(str), "App version does not match; dropping. appId");
                    return null;
                }
                String strH = x0VarD0.H();
                String strO = x0VarD0.O();
                long jQ = x0VarD0.Q();
                h1 h1Var = j1Var.C;
                j1.l(h1Var);
                h1Var.x();
                String str2 = x0VarD0.f35822l;
                h1 h1Var2 = j1Var.C;
                j1.l(h1Var2);
                h1Var2.x();
                long j = x0VarD0.f35823m;
                h1 h1Var3 = j1Var.C;
                j1.l(h1Var3);
                h1Var3.x();
                long j10 = x0VarD0.f35824n;
                h1 h1Var4 = j1Var.C;
                j1.l(h1Var4);
                h1Var4.x();
                boolean z2 = x0VarD0.f35825o;
                String strK = x0VarD0.K();
                h1 h1Var5 = j1Var.C;
                j1.l(h1Var5);
                h1Var5.x();
                boolean z8 = x0VarD0.f35826p;
                Boolean boolX = x0VarD0.x();
                long jB = x0VarD0.b();
                h1 h1Var6 = j1Var.C;
                j1.l(h1Var6);
                h1Var6.x();
                ArrayList arrayList = x0VarD0.f35829s;
                String strG = a(str).g();
                boolean z10 = x0VarD0.z();
                h1 h1Var7 = j1Var.C;
                j1.l(h1Var7);
                h1Var7.x();
                long j11 = x0VarD0.f35832v;
                int i4 = a(str).f35783b;
                String str3 = o0(str).f35655b;
                h1 h1Var8 = j1Var.C;
                j1.l(h1Var8);
                h1Var8.x();
                int i10 = x0VarD0.f35834x;
                h1 h1Var9 = j1Var.C;
                j1.l(h1Var9);
                h1Var9.x();
                return new g4(str, strH, strO, jQ, str2, j, j10, (String) null, z2, false, strK, 0L, 0, z8, false, boolX, jB, (List) arrayList, strG, "", (String) null, z10, j11, i4, str3, i10, x0VarD0.B, x0VarD0.D(), x0VarD0.s(), 0L, x0VarD0.t(), 0L);
            }
        }
        c().I.f(str, "No app data available; dropping");
        return null;
    }

    public final boolean R(String str, String str2) {
        m mVar = this.f35878c;
        T(mVar);
        r rVarZ = mVar.Z("events", str, str2);
        return rVarZ == null || rVarZ.f35705c < 1;
    }

    public final void V() {
        h().x();
        l0();
        if (this.J) {
            return;
        }
        this.J = true;
        h().x();
        FileLock fileLock = this.S;
        j1 j1Var = this.H;
        if (fileLock == null || !fileLock.isValid()) {
            ((j1) this.f35878c.f20791a).getClass();
            try {
                FileChannel channel = new RandomAccessFile(new File(new File(j1Var.f35593a.getFilesDir(), "google_app_measurement.db").getPath()), "rw").getChannel();
                this.T = channel;
                FileLock fileLockTryLock = channel.tryLock();
                this.S = fileLockTryLock;
                if (fileLockTryLock == null) {
                    c().f35750f.e("Storage concurrent data access panic");
                    return;
                }
                c().J.e("Storage concurrent access okay");
            } catch (FileNotFoundException e10) {
                c().f35750f.f(e10, "Failed to acquire storage lock");
                return;
            } catch (IOException e11) {
                c().f35750f.f(e11, "Failed to access storage lock file");
                return;
            } catch (OverlappingFileLockException e12) {
                c().E.f(e12, "Storage lock already acquired");
                return;
            }
        } else {
            c().J.e("Storage concurrent access okay");
        }
        FileChannel fileChannel = this.T;
        h().x();
        int i4 = 0;
        if (fileChannel == null || !fileChannel.isOpen()) {
            c().f35750f.e("Bad channel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i10 = fileChannel.read(byteBufferAllocate);
                if (i10 == 4) {
                    byteBufferAllocate.flip();
                    i4 = byteBufferAllocate.getInt();
                } else if (i10 != -1) {
                    c().E.f(Integer.valueOf(i10), "Unexpected data length. Bytes read");
                }
            } catch (IOException e13) {
                c().f35750f.f(e13, "Failed to read from channel");
            }
        }
        m0 m0VarQ = j1Var.q();
        m0VarQ.y();
        int i11 = m0VarQ.f35629e;
        h().x();
        if (i4 > i11) {
            c().f35750f.g("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i4), Integer.valueOf(i11));
            return;
        }
        if (i4 < i11) {
            FileChannel fileChannel2 = this.T;
            h().x();
            if (fileChannel2 == null || !fileChannel2.isOpen()) {
                c().f35750f.e("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.putInt(i11);
                byteBufferAllocate2.flip();
                try {
                    fileChannel2.truncate(0L);
                    fileChannel2.write(byteBufferAllocate2);
                    fileChannel2.force(true);
                    if (fileChannel2.size() != 4) {
                        c().f35750f.f(Long.valueOf(fileChannel2.size()), "Error writing to channel. Bytes written");
                    }
                    c().J.g("Storage version upgraded. Previous, current version", Integer.valueOf(i4), Integer.valueOf(i11));
                    return;
                } catch (IOException e14) {
                    c().f35750f.f(e14, "Failed to write to channel");
                }
            }
            c().f35750f.g("Storage version upgrade failed. Previous, current version", Integer.valueOf(i4), Integer.valueOf(i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    public final void W(c4 c4Var, g4 g4Var) {
        r rVarZ;
        long jLongValue;
        h().x();
        l0();
        boolean zS = S(g4Var);
        String str = g4Var.f35544a;
        if (zS) {
            if (!g4Var.D) {
                c0(g4Var);
                return;
            }
            e4 e4VarK0 = k0();
            String str2 = c4Var.f35415b;
            int iH0 = e4VarK0.H0(str2);
            n6.a aVar = this.f35885f0;
            if (iH0 != 0) {
                k0();
                e0();
                String strF = e4.F(str2, true, 24);
                int length = str2 != null ? str2.length() : 0;
                k0();
                e4.R(aVar, g4Var.f35544a, iH0, "_ev", strF, length);
                return;
            }
            int iO = k0().O(c4Var.e(), str2);
            if (iO != 0) {
                k0();
                e0();
                String strF2 = e4.F(str2, true, 24);
                Object objE = c4Var.e();
                int length2 = (objE == null || !((objE instanceof String) || (objE instanceof CharSequence))) ? 0 : objE.toString().length();
                k0();
                e4.R(aVar, g4Var.f35544a, iO, "_ev", strF2, length2);
                return;
            }
            Object objP = k0().P(c4Var.e(), str2);
            if (objP != null) {
                String str3 = "_sid";
                if ("_sid".equals(str2)) {
                    long j = c4Var.f35416c;
                    String str4 = c4Var.f35419f;
                    w8.z.h(str);
                    m mVar = this.f35878c;
                    T(mVar);
                    d4 d4VarV0 = mVar.v0(str, "_sno");
                    if (d4VarV0 != null) {
                        Object obj = d4VarV0.f35442e;
                        if (obj instanceof Long) {
                            jLongValue = ((Long) obj).longValue();
                        } else {
                            if (d4VarV0 != null) {
                                c().E.f(d4VarV0.f35442e, "Retrieved last session number from database does not contain a valid (long) value");
                            }
                            m mVar2 = this.f35878c;
                            T(mVar2);
                            rVarZ = mVar2.Z("events", str, "_s");
                            if (rVarZ != null) {
                                xs xsVar = c().J;
                                long j10 = rVarZ.f35705c;
                                xsVar.f(Long.valueOf(j10), "Backfill the session number. Last used session number");
                                jLongValue = j10;
                            } else {
                                jLongValue = 0;
                            }
                        }
                    } else {
                        if (d4VarV0 != null) {
                            c().E.f(d4VarV0.f35442e, "Retrieved last session number from database does not contain a valid (long) value");
                        }
                        m mVar3 = this.f35878c;
                        T(mVar3);
                        rVarZ = mVar3.Z("events", str, "_s");
                        if (rVarZ != null) {
                            xs xsVar2 = c().J;
                            long j11 = rVarZ.f35705c;
                            xsVar2.f(Long.valueOf(j11), "Backfill the session number. Last used session number");
                            jLongValue = j11;
                        } else {
                            jLongValue = 0;
                        }
                    }
                    W(new c4(j, Long.valueOf(jLongValue + 1), "_sno", str4), g4Var);
                } else {
                    str3 = "_sid";
                }
                w8.z.h(str);
                String str5 = c4Var.f35419f;
                w8.z.h(str5);
                d4 d4Var = new d4(str, str5, str2, c4Var.f35416c, objP);
                xs xsVar3 = c().J;
                j1 j1Var = this.H;
                p0 p0Var = j1Var.F;
                String str6 = d4Var.f35440c;
                xsVar3.g("Setting user property", p0Var.c(str6), objP);
                m mVar4 = this.f35878c;
                T(mVar4);
                mVar4.n0();
                try {
                    boolean zEquals = "_id".equals(str6);
                    Object obj2 = d4Var.f35442e;
                    if (zEquals) {
                        m mVar5 = this.f35878c;
                        T(mVar5);
                        d4 d4VarV1 = mVar5.v0(str, "_id");
                        if (d4VarV1 != null && !obj2.equals(d4VarV1.f35442e)) {
                            m mVar6 = this.f35878c;
                            T(mVar6);
                            mVar6.t0(str, "_lair");
                        }
                    }
                    c0(g4Var);
                    m mVar7 = this.f35878c;
                    T(mVar7);
                    boolean zU0 = mVar7.u0(d4Var);
                    if (str3.equals(str2)) {
                        b4 b4Var = this.C;
                        T(b4Var);
                        String str7 = g4Var.Q;
                        long jI0 = TextUtils.isEmpty(str7) ? 0L : b4Var.i0(str7.getBytes(StandardCharsets.UTF_8));
                        m mVar8 = this.f35878c;
                        T(mVar8);
                        x0 x0VarD0 = mVar8.D0(str);
                        if (x0VarD0 != null) {
                            x0VarD0.B(jI0);
                            if (x0VarD0.o()) {
                                m mVar9 = this.f35878c;
                                T(mVar9);
                                mVar9.E0(x0VarD0, false);
                            }
                        }
                    }
                    m mVar10 = this.f35878c;
                    T(mVar10);
                    mVar10.o0();
                    if (!zU0) {
                        c().f35750f.g("Too many unique user properties are set. Ignoring user property", j1Var.F.c(str6), obj2);
                        k0();
                        e4.R(aVar, str, 9, null, null, 0);
                    }
                } finally {
                    m mVar11 = this.f35878c;
                    T(mVar11);
                    mVar11.p0();
                }
            }
        }
    }

    public final void X(String str, g4 g4Var) {
        h().x();
        l0();
        boolean zS = S(g4Var);
        String str2 = g4Var.f35544a;
        if (zS) {
            if (!g4Var.D) {
                c0(g4Var);
                return;
            }
            Boolean boolU = U(g4Var);
            if ("_npa".equals(str) && boolU != null) {
                c().I.e("Falling back to manifest metadata value for ad personalization");
                f().getClass();
                W(new c4(System.currentTimeMillis(), Long.valueOf(true != boolU.booleanValue() ? 0L : 1L), "_npa", "auto"), g4Var);
                return;
            }
            xs xsVar = c().I;
            j1 j1Var = this.H;
            xsVar.f(j1Var.F.c(str), "Removing user property");
            m mVar = this.f35878c;
            T(mVar);
            mVar.n0();
            try {
                c0(g4Var);
                if ("_id".equals(str)) {
                    m mVar2 = this.f35878c;
                    T(mVar2);
                    w8.z.h(str2);
                    mVar2.t0(str2, "_lair");
                }
                m mVar3 = this.f35878c;
                T(mVar3);
                w8.z.h(str2);
                mVar3.t0(str2, str);
                m mVar4 = this.f35878c;
                T(mVar4);
                mVar4.o0();
                c().I.f(j1Var.F.c(str), "User property removed");
            } finally {
                m mVar5 = this.f35878c;
                T(mVar5);
                mVar5.p0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02c6 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02ea A[Catch: all -> 0x00fc, TRY_LEAVE, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0320 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0328 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x032e A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x033b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0341 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x034c A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0352  */
    /* JADX WARN: Code duplicated, block: B:132:0x035b  */
    /* JADX WARN: Code duplicated, block: B:133:0x035e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0371  */
    /* JADX WARN: Code duplicated, block: B:142:0x0393 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x039b A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03a9 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03b2 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03de A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0413 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x043c A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0443 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0301 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0144 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x014b A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0156 A[Catch: all -> 0x00fc, TRY_ENTER, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0163 A[Catch: all -> 0x00fc, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0171 A[Catch: all -> 0x00fc, TRY_LEAVE, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x018a A[Catch: all -> 0x00fc, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00fc, blocks: (B:33:0x00dc, B:35:0x00ec, B:43:0x0103, B:47:0x0113, B:49:0x0122, B:55:0x0137, B:57:0x0144, B:59:0x014f, B:62:0x0156, B:65:0x0171, B:68:0x018a, B:71:0x01ae, B:74:0x01be, B:76:0x01d6, B:105:0x029a, B:107:0x02c6, B:108:0x02c9, B:110:0x02ea, B:151:0x03b2, B:152:0x03b5, B:160:0x0461, B:113:0x0301, B:118:0x0320, B:120:0x0328, B:122:0x032e, B:126:0x0341, B:130:0x0354, B:134:0x0360, B:137:0x0374, B:142:0x0393, B:144:0x039b, B:146:0x03a3, B:148:0x03a9, B:140:0x0381, B:128:0x034c, B:116:0x030e, B:77:0x01e6, B:79:0x0210, B:80:0x021c, B:82:0x0223, B:84:0x0229, B:86:0x0233, B:88:0x0239, B:90:0x023f, B:92:0x0245, B:93:0x024a, B:99:0x0263, B:101:0x0267, B:102:0x0278, B:103:0x0283, B:104:0x028e, B:153:0x03de, B:155:0x0413, B:156:0x0416, B:157:0x043c, B:159:0x0443, B:63:0x0163, B:58:0x014b, B:51:0x012c, B:54:0x0134), top: B:169:0x00dc, inners: #0, #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b4  */
    public final void Y(g4 g4Var) {
        long j;
        long j10;
        long j11;
        long j12;
        r rVarZ;
        boolean z2;
        long j13;
        long j14;
        Bundle bundle;
        long j15;
        j1 j1Var;
        j1 j1Var2;
        String str;
        String str2;
        String str3;
        Bundle bundle2;
        long j16;
        String str4;
        long jN;
        j1 j1Var3;
        PackageInfo packageInfoC;
        g4 g4Var2;
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfoB;
        long j17;
        long j18;
        boolean z8;
        long j19;
        long j20;
        long jElapsedRealtime;
        j1 j1Var4 = this.H;
        h().x();
        l0();
        w8.z.h(g4Var);
        boolean z10 = g4Var.K;
        String str5 = g4Var.f35544a;
        w8.z.e(str5);
        if (S(g4Var)) {
            m mVar = this.f35878c;
            T(mVar);
            x0 x0VarD0 = mVar.D0(str5);
            if (x0VarD0 != null && TextUtils.isEmpty(x0VarD0.H()) && !TextUtils.isEmpty(g4Var.f35546b)) {
                x0VarD0.f(0L);
                m mVar2 = this.f35878c;
                T(mVar2);
                mVar2.E0(x0VarD0, false);
                d1 d1Var = this.f35874a;
                T(d1Var);
                d1Var.x();
                d1Var.E.remove(str5);
            }
            if (!g4Var.D) {
                c0(g4Var);
                return;
            }
            long j21 = g4Var.H;
            g gVarE0 = e0();
            d0 d0Var = e0.f35463e1;
            long j22 = gVarE0.K(null, d0Var) ? g4Var.f35547b0 : 0L;
            if (j21 == 0) {
                f().getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (e0().K(null, d0Var)) {
                    f().getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = 0;
                }
                j10 = jCurrentTimeMillis;
                j = jElapsedRealtime;
            } else {
                j = j22;
                j10 = j21;
            }
            int i4 = g4Var.I;
            if (i4 != 0 && i4 != 1) {
                c().E.g("Incorrect app type, assuming installed app. appId, appType", t0.G(str5), Integer.valueOf(i4));
                i4 = 0;
            }
            m mVar3 = this.f35878c;
            T(mVar3);
            mVar3.n0();
            try {
                m mVar4 = this.f35878c;
                T(mVar4);
                d4 d4VarV0 = mVar4.v0(str5, "_npa");
                Boolean boolU = U(g4Var);
                if (d4VarV0 != null) {
                    j11 = 1;
                    if (!"auto".equals(d4VarV0.f35439b)) {
                        j12 = j10;
                    }
                    if (e0().K(null, e0.W0)) {
                        b0(g4Var, g4Var.Z);
                    } else {
                        b0(g4Var, j12);
                    }
                    c0(g4Var);
                    if (i4 == 0) {
                        m mVar5 = this.f35878c;
                        T(mVar5);
                        rVarZ = mVar5.Z("events", str5, "_f");
                        z2 = false;
                    } else {
                        m mVar6 = this.f35878c;
                        T(mVar6);
                        rVarZ = mVar6.Z("events", str5, "_v");
                        z2 = true;
                    }
                    if (rVarZ == null) {
                        j14 = ((j12 / 3600000) + j11) * 3600000;
                        if (z2) {
                            Long lValueOf = Long.valueOf(j14);
                            long j23 = j12;
                            W(new c4(j23, lValueOf, "_fvt", "auto"), g4Var);
                            h().x();
                            l0();
                            bundle = new Bundle();
                            bundle.putLong("_c", 1L);
                            bundle.putLong("_r", 1L);
                            bundle.putLong("_et", 1L);
                            if (z10) {
                                bundle.putLong("_dac", 1L);
                            }
                            f().getClass();
                            bundle.putLong("_elt", System.currentTimeMillis());
                            g(new u("_v", new t(bundle), "auto", j23, j), g4Var);
                        } else {
                            Long lValueOf2 = Long.valueOf(j14);
                            j15 = j12;
                            W(new c4(j15, lValueOf2, "_fot", "auto"), g4Var);
                            h().x();
                            b1 b1Var = this.G;
                            w8.z.h(b1Var);
                            j1Var = b1Var.f35389a;
                            if (str5 != null || str5.isEmpty()) {
                                j1Var2 = j1Var4;
                                str = "_elt";
                                str2 = str5;
                                str3 = "_et";
                                t0 t0Var = j1Var.f35599f;
                                j1.l(t0Var);
                                t0Var.F.e("Install Referrer Reporter was called with invalid app package name");
                            } else {
                                str3 = "_et";
                                h1 h1Var = j1Var.C;
                                t0 t0Var2 = j1Var.f35599f;
                                str = "_elt";
                                Context context = j1Var.f35593a;
                                j1.l(h1Var);
                                h1Var.x();
                                if (b1Var.a()) {
                                    oa oaVar = new oa(b1Var, str5);
                                    h1 h1Var2 = j1Var.C;
                                    j1.l(h1Var2);
                                    h1Var2.x();
                                    j1Var2 = j1Var4;
                                    Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                    str2 = str5;
                                    intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                    PackageManager packageManager = context.getPackageManager();
                                    if (packageManager == null) {
                                        j1.l(t0Var2);
                                        t0Var2.F.e("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                    } else {
                                        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                            j1.l(t0Var2);
                                            t0Var2.H.e("Play Service for fetching Install Referrer is unavailable on device");
                                        } else {
                                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                            if (serviceInfo != null) {
                                                String str6 = serviceInfo.packageName;
                                                if (serviceInfo.name != null && "com.android.vending".equals(str6) && b1Var.a()) {
                                                    try {
                                                        boolean zA = a9.b.b().a(context, new Intent(intent), oaVar, 1);
                                                        j1.l(t0Var2);
                                                        t0Var2.J.f(zA ? "available" : "not available", "Install Referrer Service is");
                                                    } catch (RuntimeException e10) {
                                                        t0 t0Var3 = j1Var.f35599f;
                                                        j1.l(t0Var3);
                                                        t0Var3.f35750f.f(e10.getMessage(), "Exception occurred while binding to Install Referrer Service");
                                                    }
                                                } else {
                                                    j1.l(t0Var2);
                                                    t0Var2.E.e("Play Store version 8.3.73 or higher required for Install Referrer");
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    j1.l(t0Var2);
                                    t0Var2.H.e("Install Referrer Reporter is not available");
                                    j1Var2 = j1Var4;
                                    str2 = str5;
                                }
                            }
                            h().x();
                            l0();
                            bundle2 = new Bundle();
                            j16 = j11;
                            bundle2.putLong("_c", j16);
                            bundle2.putLong("_r", j16);
                            bundle2.putLong("_uwa", 0L);
                            bundle2.putLong("_pfo", 0L);
                            bundle2.putLong("_sys", 0L);
                            bundle2.putLong("_sysu", 0L);
                            bundle2.putLong(str3, j16);
                            if (z10) {
                                bundle2.putLong("_dac", j16);
                            }
                            w8.z.h(str2);
                            m mVar7 = this.f35878c;
                            T(mVar7);
                            w8.z.e(str2);
                            mVar7.x();
                            mVar7.y();
                            str4 = str2;
                            jN = mVar7.N(str4);
                            j1Var3 = j1Var2;
                            if (j1Var3.f35593a.getPackageManager() == null) {
                                c().f35750f.f(t0.G(str4), "PackageManager is null, first open report might be inaccurate. appId");
                                g4Var2 = g4Var;
                            } else {
                                try {
                                    packageInfoC = d9.b.a(j1Var3.f35593a).c(0, str4);
                                } catch (PackageManager.NameNotFoundException e11) {
                                    c().f35750f.g("Package info is null, first open report might be inaccurate. appId", t0.G(str4), e11);
                                    packageInfoC = null;
                                }
                                if (packageInfoC != null) {
                                    j18 = packageInfoC.firstInstallTime;
                                    if (j18 != 0) {
                                        if (j18 != packageInfoC.lastUpdateTime) {
                                            applicationInfo = null;
                                            if (!e0().K(null, e0.I0)) {
                                                bundle2.putLong("_uwa", 1L);
                                            } else if (jN == 0) {
                                                bundle2.putLong("_uwa", 1L);
                                                z8 = false;
                                                jN = 0;
                                            }
                                            z8 = false;
                                        } else {
                                            applicationInfo = null;
                                            z8 = true;
                                        }
                                        if (true != z8) {
                                            j19 = 0;
                                        } else {
                                            j19 = 1;
                                        }
                                        c4 c4Var = new c4(j15, Long.valueOf(j19), "_fi", "auto");
                                        g4Var2 = g4Var;
                                        W(c4Var, g4Var2);
                                    } else {
                                        g4Var2 = g4Var;
                                        applicationInfo = null;
                                    }
                                } else {
                                    g4Var2 = g4Var;
                                    applicationInfo = null;
                                }
                                try {
                                    applicationInfoB = d9.b.a(j1Var3.f35593a).b(0, str4);
                                } catch (PackageManager.NameNotFoundException e12) {
                                    c().f35750f.g("Application info is null, first open report might be inaccurate. appId", t0.G(str4), e12);
                                    applicationInfoB = applicationInfo;
                                }
                                if (applicationInfoB != null) {
                                    if ((applicationInfoB.flags & 1) != 0) {
                                        j17 = 1;
                                        bundle2.putLong("_sys", 1L);
                                    } else {
                                        j17 = 1;
                                    }
                                    if ((applicationInfoB.flags & 128) != 0) {
                                        bundle2.putLong("_sysu", j17);
                                    }
                                }
                            }
                            j20 = jN;
                            if (j20 >= 0) {
                                bundle2.putLong("_pfo", j20);
                            }
                            f().getClass();
                            bundle2.putLong(str, System.currentTimeMillis());
                            g(new u("_f", new t(bundle2), "auto", j15, j), g4Var2);
                        }
                    } else {
                        j13 = j12;
                        if (g4Var.E) {
                            g(new u("_cd", new t(new Bundle()), "auto", j13, 0L), g4Var);
                        }
                    }
                    m mVar8 = this.f35878c;
                    T(mVar8);
                    mVar8.o0();
                    m mVar9 = this.f35878c;
                    T(mVar9);
                    mVar9.p0();
                }
                j11 = 1;
                if (boolU != null) {
                    c4 c4Var2 = new c4(j10, Long.valueOf(true != boolU.booleanValue() ? 0L : j11), "_npa", "auto");
                    j12 = j10;
                    if (d4VarV0 == null || !d4VarV0.f35442e.equals(c4Var2.f35417d)) {
                        W(c4Var2, g4Var);
                    }
                } else {
                    j12 = j10;
                    if (d4VarV0 != null) {
                        X("_npa", g4Var);
                    }
                }
                if (e0().K(null, e0.W0)) {
                    b0(g4Var, g4Var.Z);
                } else {
                    b0(g4Var, j12);
                }
                c0(g4Var);
                if (i4 == 0) {
                    m mVar10 = this.f35878c;
                    T(mVar10);
                    rVarZ = mVar10.Z("events", str5, "_f");
                    z2 = false;
                } else {
                    m mVar11 = this.f35878c;
                    T(mVar11);
                    rVarZ = mVar11.Z("events", str5, "_v");
                    z2 = true;
                }
                if (rVarZ == null) {
                    j14 = ((j12 / 3600000) + j11) * 3600000;
                    if (z2) {
                        Long lValueOf3 = Long.valueOf(j14);
                        j15 = j12;
                        W(new c4(j15, lValueOf3, "_fot", "auto"), g4Var);
                        h().x();
                        b1 b1Var2 = this.G;
                        w8.z.h(b1Var2);
                        j1Var = b1Var2.f35389a;
                        if (str5 != null) {
                            j1Var2 = j1Var4;
                            str = "_elt";
                            str2 = str5;
                            str3 = "_et";
                            t0 t0Var4 = j1Var.f35599f;
                            j1.l(t0Var4);
                            t0Var4.F.e("Install Referrer Reporter was called with invalid app package name");
                            h().x();
                            l0();
                            bundle2 = new Bundle();
                            j16 = j11;
                            bundle2.putLong("_c", j16);
                            bundle2.putLong("_r", j16);
                            bundle2.putLong("_uwa", 0L);
                            bundle2.putLong("_pfo", 0L);
                            bundle2.putLong("_sys", 0L);
                            bundle2.putLong("_sysu", 0L);
                            bundle2.putLong(str3, j16);
                            if (z10) {
                                bundle2.putLong("_dac", j16);
                            }
                            w8.z.h(str2);
                            m mVar12 = this.f35878c;
                            T(mVar12);
                            w8.z.e(str2);
                            mVar12.x();
                            mVar12.y();
                            str4 = str2;
                            jN = mVar12.N(str4);
                            j1Var3 = j1Var2;
                            if (j1Var3.f35593a.getPackageManager() == null) {
                                c().f35750f.f(t0.G(str4), "PackageManager is null, first open report might be inaccurate. appId");
                                g4Var2 = g4Var;
                            } else {
                                packageInfoC = d9.b.a(j1Var3.f35593a).c(0, str4);
                                if (packageInfoC != null) {
                                    j18 = packageInfoC.firstInstallTime;
                                    if (j18 != 0) {
                                        if (j18 != packageInfoC.lastUpdateTime) {
                                            applicationInfo = null;
                                            if (!e0().K(null, e0.I0)) {
                                                bundle2.putLong("_uwa", 1L);
                                            } else if (jN == 0) {
                                                bundle2.putLong("_uwa", 1L);
                                                z8 = false;
                                                jN = 0;
                                            }
                                            z8 = false;
                                        } else {
                                            applicationInfo = null;
                                            z8 = true;
                                        }
                                        if (true != z8) {
                                            j19 = 0;
                                        } else {
                                            j19 = 1;
                                        }
                                        c4 c4Var3 = new c4(j15, Long.valueOf(j19), "_fi", "auto");
                                        g4Var2 = g4Var;
                                        W(c4Var3, g4Var2);
                                    } else {
                                        g4Var2 = g4Var;
                                        applicationInfo = null;
                                    }
                                } else {
                                    g4Var2 = g4Var;
                                    applicationInfo = null;
                                }
                                applicationInfoB = d9.b.a(j1Var3.f35593a).b(0, str4);
                                if (applicationInfoB != null) {
                                    if ((applicationInfoB.flags & 1) != 0) {
                                        j17 = 1;
                                        bundle2.putLong("_sys", 1L);
                                    } else {
                                        j17 = 1;
                                    }
                                    if ((applicationInfoB.flags & 128) != 0) {
                                        bundle2.putLong("_sysu", j17);
                                    }
                                }
                            }
                            j20 = jN;
                            if (j20 >= 0) {
                                bundle2.putLong("_pfo", j20);
                            }
                            f().getClass();
                            bundle2.putLong(str, System.currentTimeMillis());
                            g(new u("_f", new t(bundle2), "auto", j15, j), g4Var2);
                        } else {
                            j1Var2 = j1Var4;
                            str = "_elt";
                            str2 = str5;
                            str3 = "_et";
                            t0 t0Var5 = j1Var.f35599f;
                            j1.l(t0Var5);
                            t0Var5.F.e("Install Referrer Reporter was called with invalid app package name");
                            h().x();
                            l0();
                            bundle2 = new Bundle();
                            j16 = j11;
                            bundle2.putLong("_c", j16);
                            bundle2.putLong("_r", j16);
                            bundle2.putLong("_uwa", 0L);
                            bundle2.putLong("_pfo", 0L);
                            bundle2.putLong("_sys", 0L);
                            bundle2.putLong("_sysu", 0L);
                            bundle2.putLong(str3, j16);
                            if (z10) {
                                bundle2.putLong("_dac", j16);
                            }
                            w8.z.h(str2);
                            m mVar13 = this.f35878c;
                            T(mVar13);
                            w8.z.e(str2);
                            mVar13.x();
                            mVar13.y();
                            str4 = str2;
                            jN = mVar13.N(str4);
                            j1Var3 = j1Var2;
                            if (j1Var3.f35593a.getPackageManager() == null) {
                                c().f35750f.f(t0.G(str4), "PackageManager is null, first open report might be inaccurate. appId");
                                g4Var2 = g4Var;
                            } else {
                                packageInfoC = d9.b.a(j1Var3.f35593a).c(0, str4);
                                if (packageInfoC != null) {
                                    j18 = packageInfoC.firstInstallTime;
                                    if (j18 != 0) {
                                        if (j18 != packageInfoC.lastUpdateTime) {
                                            applicationInfo = null;
                                            if (!e0().K(null, e0.I0)) {
                                                bundle2.putLong("_uwa", 1L);
                                            } else if (jN == 0) {
                                                bundle2.putLong("_uwa", 1L);
                                                z8 = false;
                                                jN = 0;
                                            }
                                            z8 = false;
                                        } else {
                                            applicationInfo = null;
                                            z8 = true;
                                        }
                                        if (true != z8) {
                                            j19 = 0;
                                        } else {
                                            j19 = 1;
                                        }
                                        c4 c4Var4 = new c4(j15, Long.valueOf(j19), "_fi", "auto");
                                        g4Var2 = g4Var;
                                        W(c4Var4, g4Var2);
                                    } else {
                                        g4Var2 = g4Var;
                                        applicationInfo = null;
                                    }
                                } else {
                                    g4Var2 = g4Var;
                                    applicationInfo = null;
                                }
                                applicationInfoB = d9.b.a(j1Var3.f35593a).b(0, str4);
                                if (applicationInfoB != null) {
                                    if ((applicationInfoB.flags & 1) != 0) {
                                        j17 = 1;
                                        bundle2.putLong("_sys", 1L);
                                    } else {
                                        j17 = 1;
                                    }
                                    if ((applicationInfoB.flags & 128) != 0) {
                                        bundle2.putLong("_sysu", j17);
                                    }
                                }
                            }
                            j20 = jN;
                            if (j20 >= 0) {
                                bundle2.putLong("_pfo", j20);
                            }
                            f().getClass();
                            bundle2.putLong(str, System.currentTimeMillis());
                            g(new u("_f", new t(bundle2), "auto", j15, j), g4Var2);
                        }
                    } else {
                        Long lValueOf4 = Long.valueOf(j14);
                        long j24 = j12;
                        W(new c4(j24, lValueOf4, "_fvt", "auto"), g4Var);
                        h().x();
                        l0();
                        bundle = new Bundle();
                        bundle.putLong("_c", 1L);
                        bundle.putLong("_r", 1L);
                        bundle.putLong("_et", 1L);
                        if (z10) {
                            bundle.putLong("_dac", 1L);
                        }
                        f().getClass();
                        bundle.putLong("_elt", System.currentTimeMillis());
                        g(new u("_v", new t(bundle), "auto", j24, j), g4Var);
                    }
                } else {
                    j13 = j12;
                    if (g4Var.E) {
                        g(new u("_cd", new t(new Bundle()), "auto", j13, 0L), g4Var);
                    }
                }
                m mVar14 = this.f35878c;
                T(mVar14);
                mVar14.o0();
                m mVar15 = this.f35878c;
                T(mVar15);
                mVar15.p0();
            } catch (Throwable th2) {
                m mVar16 = this.f35878c;
                T(mVar16);
                mVar16.p0();
                throw th2;
            }
        }
    }

    public final void Z(e eVar, g4 g4Var) {
        u uVar;
        w8.z.e(eVar.f35443a);
        w8.z.h(eVar.f35444b);
        w8.z.h(eVar.f35445c);
        w8.z.e(eVar.f35445c.f35415b);
        h().x();
        l0();
        if (S(g4Var)) {
            if (!g4Var.D) {
                c0(g4Var);
                return;
            }
            e eVar2 = new e(eVar);
            boolean z2 = false;
            eVar2.f35447e = false;
            m mVar = this.f35878c;
            T(mVar);
            mVar.n0();
            try {
                m mVar2 = this.f35878c;
                T(mVar2);
                String str = eVar2.f35443a;
                w8.z.h(str);
                e eVarZ0 = mVar2.z0(str, eVar2.f35445c.f35415b);
                j1 j1Var = this.H;
                if (eVarZ0 != null && !eVarZ0.f35444b.equals(eVar2.f35444b)) {
                    c().E.h("Updating a conditional user property with different origin. name, origin, origin (from DB)", j1Var.F.c(eVar2.f35445c.f35415b), eVar2.f35444b, eVarZ0.f35444b);
                }
                if (eVarZ0 != null && eVarZ0.f35447e) {
                    eVar2.f35444b = eVarZ0.f35444b;
                    eVar2.f35446d = eVarZ0.f35446d;
                    eVar2.D = eVarZ0.D;
                    eVar2.f35448f = eVarZ0.f35448f;
                    eVar2.E = eVarZ0.E;
                    eVar2.f35447e = true;
                    c4 c4Var = eVar2.f35445c;
                    eVar2.f35445c = new c4(eVarZ0.f35445c.f35416c, c4Var.e(), c4Var.f35415b, eVarZ0.f35445c.f35419f);
                } else if (TextUtils.isEmpty(eVar2.f35448f)) {
                    c4 c4Var2 = eVar2.f35445c;
                    eVar2.f35445c = new c4(eVar2.f35446d, c4Var2.e(), c4Var2.f35415b, eVar2.f35445c.f35419f);
                    eVar2.f35447e = true;
                    z2 = true;
                }
                if (eVar2.f35447e) {
                    c4 c4Var3 = eVar2.f35445c;
                    String str2 = eVar2.f35443a;
                    w8.z.h(str2);
                    String str3 = eVar2.f35444b;
                    String str4 = c4Var3.f35415b;
                    long j = c4Var3.f35416c;
                    Object objE = c4Var3.e();
                    w8.z.h(objE);
                    d4 d4Var = new d4(str2, str3, str4, j, objE);
                    Object obj = d4Var.f35442e;
                    String str5 = d4Var.f35440c;
                    m mVar3 = this.f35878c;
                    T(mVar3);
                    if (mVar3.u0(d4Var)) {
                        c().I.h("User property updated immediately", eVar2.f35443a, j1Var.F.c(str5), obj);
                    } else {
                        c().f35750f.h("(2)Too many active user properties, ignoring", t0.G(eVar2.f35443a), j1Var.F.c(str5), obj);
                    }
                    if (z2 && (uVar = eVar2.E) != null) {
                        l(new u(uVar, eVar2.f35446d, 0L), g4Var);
                    }
                }
                m mVar4 = this.f35878c;
                T(mVar4);
                if (mVar4.y0(eVar2)) {
                    c().I.h("Conditional property added", eVar2.f35443a, j1Var.F.c(eVar2.f35445c.f35415b), eVar2.f35445c.e());
                } else {
                    c().f35750f.h("Too many conditional properties, ignoring", t0.G(eVar2.f35443a), j1Var.F.c(eVar2.f35445c.f35415b), eVar2.f35445c.e());
                }
                m mVar5 = this.f35878c;
                T(mVar5);
                mVar5.o0();
            } finally {
                m mVar6 = this.f35878c;
                T(mVar6);
                mVar6.p0();
            }
        }
    }

    public final v1 a(String str) {
        v1 v1Var = v1.f35781c;
        h().x();
        l0();
        HashMap map = this.X;
        v1 v1VarT = (v1) map.get(str);
        if (v1VarT == null) {
            m mVar = this.f35878c;
            T(mVar);
            v1VarT = mVar.T(str);
            if (v1VarT == null) {
                v1VarT = v1.f35781c;
            }
            h().x();
            l0();
            map.put(str, v1VarT);
            m mVar2 = this.f35878c;
            T(mVar2);
            mVar2.f0(str, v1VarT);
        }
        return v1VarT;
    }

    public final void a0(e eVar, g4 g4Var) {
        w8.z.e(eVar.f35443a);
        w8.z.h(eVar.f35445c);
        w8.z.e(eVar.f35445c.f35415b);
        h().x();
        l0();
        if (S(g4Var)) {
            if (!g4Var.D) {
                c0(g4Var);
                return;
            }
            m mVar = this.f35878c;
            T(mVar);
            mVar.n0();
            try {
                c0(g4Var);
                String str = eVar.f35443a;
                w8.z.h(str);
                m mVar2 = this.f35878c;
                T(mVar2);
                e eVarZ0 = mVar2.z0(str, eVar.f35445c.f35415b);
                j1 j1Var = this.H;
                if (eVarZ0 != null) {
                    c().I.g("Removing conditional user property", eVar.f35443a, j1Var.F.c(eVar.f35445c.f35415b));
                    m mVar3 = this.f35878c;
                    T(mVar3);
                    mVar3.A0(str, eVar.f35445c.f35415b);
                    if (eVarZ0.f35447e) {
                        m mVar4 = this.f35878c;
                        T(mVar4);
                        mVar4.t0(str, eVar.f35445c.f35415b);
                    }
                    u uVar = eVar.G;
                    if (uVar != null) {
                        t tVar = uVar.f35759b;
                        u uVarF0 = k0().f0(uVar.f35758a, tVar != null ? tVar.h() : null, eVarZ0.f35444b, uVar.f35761d, uVar.f35762e, true);
                        w8.z.h(uVarF0);
                        l(uVarF0, g4Var);
                    }
                } else {
                    c().E.g("Conditional user property doesn't exist", t0.G(eVar.f35443a), j1Var.F.c(eVar.f35445c.f35415b));
                }
                m mVar5 = this.f35878c;
                T(mVar5);
                mVar5.o0();
            } finally {
                m mVar6 = this.f35878c;
                T(mVar6);
                mVar6.p0();
            }
        }
    }

    @Override // x9.r1
    public final kj.d b() {
        return this.H.f35596c;
    }

    public final void b0(g4 g4Var, long j) throws Throwable {
        m mVar = this.f35878c;
        T(mVar);
        String str = g4Var.f35544a;
        w8.z.h(str);
        x0 x0VarD0 = mVar.D0(str);
        if (x0VarD0 != null) {
            k0();
            String str2 = g4Var.f35546b;
            String strH = x0VarD0.H();
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean zIsEmpty2 = TextUtils.isEmpty(strH);
            if (!zIsEmpty && !zIsEmpty2) {
                w8.z.h(str2);
                if (!str2.equals(strH)) {
                    c().E.f(t0.G(x0VarD0.E()), "New GMP App Id passed in. Removing cached database data. appId");
                    m mVar2 = this.f35878c;
                    T(mVar2);
                    j1 j1Var = (j1) mVar2.f20791a;
                    String strE = x0VarD0.E();
                    mVar2.y();
                    mVar2.x();
                    w8.z.e(strE);
                    try {
                        SQLiteDatabase sQLiteDatabaseQ0 = mVar2.q0();
                        String[] strArr = {strE};
                        int iDelete = sQLiteDatabaseQ0.delete("events", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("apps", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseQ0.delete("diagnostic_signals", "app_id=?", strArr);
                        if (j1Var.f35597d.K(null, e0.f35457c1)) {
                            iDelete += sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=?", strArr);
                        }
                        if (iDelete > 0) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.J.g("Deleted application data. app, records", strE, Integer.valueOf(iDelete));
                        }
                    } catch (SQLiteException e10) {
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.f35750f.g("Error deleting application data. appId, error", t0.G(strE), e10);
                    }
                    x0VarD0 = null;
                }
            }
        }
        if (x0VarD0 != null) {
            boolean z2 = (x0VarD0.Q() == -2147483648L || x0VarD0.Q() == g4Var.F) ? false : true;
            String strO = x0VarD0.O();
            if (z2 || ((x0VarD0.Q() != -2147483648L || strO == null || strO.equals(g4Var.f35548c)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strO);
                u uVar = new u("_au", new t(bundle), "auto", j, 0L);
                if (e0().K(null, e0.X0)) {
                    g(uVar, g4Var);
                } else {
                    j(uVar, g4Var);
                }
            }
        }
    }

    @Override // x9.r1
    public final t0 c() {
        j1 j1Var = this.H;
        w8.z.h(j1Var);
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        return t0Var;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0112  */
    /* JADX WARN: Code duplicated, block: B:45:0x013a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145  */
    /* JADX WARN: Code duplicated, block: B:51:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x015c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0171  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:61:0x0184  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01da  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0201  */
    /* JADX WARN: Code duplicated, block: B:74:0x0217  */
    /* JADX WARN: Code duplicated, block: B:75:0x0219  */
    /* JADX WARN: Code duplicated, block: B:78:0x022e  */
    /* JADX WARN: Code duplicated, block: B:80:0x023e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0240  */
    /* JADX WARN: Code duplicated, block: B:85:0x025b  */
    /* JADX WARN: Code duplicated, block: B:86:0x025d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0273  */
    /* JADX WARN: Code duplicated, block: B:92:0x027f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x0283  */
    public final x0 c0(g4 g4Var) {
        boolean z2;
        j1 j1Var;
        String str;
        long j;
        String str2;
        String str3;
        String str4;
        boolean z8;
        com.google.android.gms.internal.measurement.v3 v3Var;
        boolean z10;
        boolean z11;
        String str5;
        boolean z12;
        String str6;
        boolean z13;
        int i4;
        boolean z14;
        h().x();
        l0();
        w8.z.h(g4Var);
        boolean z15 = g4Var.J;
        String str7 = g4Var.f35544a;
        w8.z.e(str7);
        String str8 = g4Var.P;
        if (!str8.isEmpty()) {
            this.Z.put(str7, new x3(this, str8));
        }
        m mVar = this.f35878c;
        T(mVar);
        x0 x0VarD0 = mVar.D0(str7);
        v1 v1VarJ = a(str7).j(v1.c(100, g4Var.O));
        String strE = this.E.E(g4Var, v1VarJ);
        boolean z16 = true;
        u1 u1Var = u1.AD_STORAGE;
        u1 u1Var2 = u1.ANALYTICS_STORAGE;
        if (x0VarD0 != null) {
            j1 j1Var2 = x0VarD0.f35812a;
            if (v1VarJ.i(u1Var) && strE != null) {
                h1 h1Var = j1Var2.C;
                j1.l(h1Var);
                h1Var.x();
                if (!strE.equals(x0VarD0.f35816e)) {
                    h1 h1Var2 = j1Var2.C;
                    j1.l(h1Var2);
                    h1Var2.x();
                    boolean zIsEmpty = TextUtils.isEmpty(x0VarD0.f35816e);
                    x0VarD0.J(strE);
                    if (z15 && !"00000000-0000-0000-0000-000000000000".equals(this.E.B(g4Var, v1VarJ).first) && !zIsEmpty) {
                        if (v1VarJ.i(u1Var2)) {
                            x0VarD0.G(o(v1VarJ));
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        m mVar2 = this.f35878c;
                        T(mVar2);
                        if (mVar2.v0(str7, "_id") != null) {
                            m mVar3 = this.f35878c;
                            T(mVar3);
                            if (mVar3.v0(str7, "_lair") == null) {
                                f().getClass();
                                d4 d4Var = new d4(str7, "auto", "_lair", System.currentTimeMillis(), 1L);
                                m mVar4 = this.f35878c;
                                T(mVar4);
                                mVar4.u0(d4Var);
                            }
                        }
                    } else if (TextUtils.isEmpty(x0VarD0.F()) && v1VarJ.i(u1Var2)) {
                        x0VarD0.G(o(v1VarJ));
                    }
                } else if (TextUtils.isEmpty(x0VarD0.F())) {
                    x0VarD0.G(o(v1VarJ));
                }
            } else if (TextUtils.isEmpty(x0VarD0.F()) && v1VarJ.i(u1Var2)) {
                x0VarD0.G(o(v1VarJ));
            }
            j1Var = x0VarD0.f35812a;
            x0VarD0.I(g4Var.f35546b);
            str = g4Var.G;
            if (!TextUtils.isEmpty(str)) {
                x0VarD0.L(str);
            }
            j = g4Var.f35550e;
            if (j != 0) {
                x0VarD0.T(j);
            }
            str2 = g4Var.f35548c;
            if (!TextUtils.isEmpty(str2)) {
                x0VarD0.P(str2);
            }
            x0VarD0.R(g4Var.F);
            str3 = g4Var.f35549d;
            if (str3 != null) {
                x0VarD0.S(str3);
            }
            x0VarD0.a(g4Var.f35551f);
            x0VarD0.d(g4Var.D);
            str4 = g4Var.C;
            if (!TextUtils.isEmpty(str4)) {
                x0VarD0.w(str4);
            }
            h1 h1Var3 = j1Var.C;
            j1.l(h1Var3);
            h1Var3.x();
            boolean z17 = x0VarD0.R;
            if (x0VarD0.f35826p != z15) {
                z8 = true;
            } else {
                z8 = false;
            }
            x0VarD0.R = z17 | z8;
            x0VarD0.f35826p = z15;
            Boolean bool = g4Var.L;
            h1 h1Var4 = j1Var.C;
            j1.l(h1Var4);
            h1Var4.x();
            x0VarD0.R |= !Objects.equals(x0VarD0.f35827q, bool);
            x0VarD0.f35827q = bool;
            x0VarD0.c(g4Var.M);
            String str9 = g4Var.Q;
            h1 h1Var5 = j1Var.C;
            j1.l(h1Var5);
            h1Var5.x();
            x0VarD0.R |= !Objects.equals(x0VarD0.f35830t, str9);
            x0VarD0.f35830t = str9;
            v3Var = com.google.android.gms.internal.measurement.v3.f17710b;
            if (e0().K(null, e0.L0)) {
                x0VarD0.y(g4Var.N);
            } else {
                if (e0().K(null, e0.K0)) {
                    x0VarD0.y(null);
                }
            }
            z10 = g4Var.R;
            h1 h1Var6 = j1Var.C;
            j1.l(h1Var6);
            h1Var6.x();
            boolean z18 = x0VarD0.R;
            if (x0VarD0.f35831u != z10) {
                z11 = true;
            } else {
                z11 = false;
            }
            x0VarD0.R = z18 | z11;
            x0VarD0.f35831u = z10;
            str5 = g4Var.X;
            h1 h1Var7 = j1Var.C;
            j1.l(h1Var7);
            h1Var7.x();
            boolean z19 = x0VarD0.R;
            if (x0VarD0.C != str5) {
                z12 = true;
            } else {
                z12 = false;
            }
            x0VarD0.R = z19 | z12;
            x0VarD0.C = str5;
            r4.a();
            if (e0().K(null, e0.O0)) {
                i4 = g4Var.V;
                h1 h1Var8 = j1Var.C;
                j1.l(h1Var8);
                h1Var8.x();
                boolean z20 = x0VarD0.R;
                if (x0VarD0.f35834x != i4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                x0VarD0.R = z20 | z14;
                x0VarD0.f35834x = i4;
            }
            x0VarD0.A(g4Var.S);
            str6 = g4Var.Y;
            h1 h1Var9 = j1Var.C;
            j1.l(h1Var9);
            h1Var9.x();
            boolean z21 = x0VarD0.R;
            if (x0VarD0.G != str6) {
                z13 = true;
            } else {
                z13 = false;
            }
            x0VarD0.R = z21 | z13;
            x0VarD0.G = str6;
            int i10 = g4Var.f35545a0;
            h1 h1Var10 = j1Var.C;
            j1.l(h1Var10);
            h1Var10.x();
            x0VarD0.R |= x0VarD0.I != i10;
            x0VarD0.I = i10;
            if (!x0VarD0.o()) {
                z16 = z2;
            } else if (!z2) {
                return x0VarD0;
            }
            m mVar5 = this.f35878c;
            T(mVar5);
            mVar5.E0(x0VarD0, z16);
            return x0VarD0;
        }
        x0VarD0 = new x0(this.H, str7);
        if (v1VarJ.i(u1Var2)) {
            x0VarD0.G(o(v1VarJ));
        }
        if (v1VarJ.i(u1Var)) {
            x0VarD0.J(strE);
        }
        z2 = false;
        j1Var = x0VarD0.f35812a;
        x0VarD0.I(g4Var.f35546b);
        str = g4Var.G;
        if (!TextUtils.isEmpty(str)) {
            x0VarD0.L(str);
        }
        j = g4Var.f35550e;
        if (j != 0) {
            x0VarD0.T(j);
        }
        str2 = g4Var.f35548c;
        if (!TextUtils.isEmpty(str2)) {
            x0VarD0.P(str2);
        }
        x0VarD0.R(g4Var.F);
        str3 = g4Var.f35549d;
        if (str3 != null) {
            x0VarD0.S(str3);
        }
        x0VarD0.a(g4Var.f35551f);
        x0VarD0.d(g4Var.D);
        str4 = g4Var.C;
        if (!TextUtils.isEmpty(str4)) {
            x0VarD0.w(str4);
        }
        h1 h1Var11 = j1Var.C;
        j1.l(h1Var11);
        h1Var11.x();
        boolean z110 = x0VarD0.R;
        if (x0VarD0.f35826p != z15) {
            z8 = true;
        } else {
            z8 = false;
        }
        x0VarD0.R = z110 | z8;
        x0VarD0.f35826p = z15;
        Boolean bool2 = g4Var.L;
        h1 h1Var12 = j1Var.C;
        j1.l(h1Var12);
        h1Var12.x();
        x0VarD0.R |= !Objects.equals(x0VarD0.f35827q, bool2);
        x0VarD0.f35827q = bool2;
        x0VarD0.c(g4Var.M);
        String str10 = g4Var.Q;
        h1 h1Var13 = j1Var.C;
        j1.l(h1Var13);
        h1Var13.x();
        x0VarD0.R |= !Objects.equals(x0VarD0.f35830t, str10);
        x0VarD0.f35830t = str10;
        v3Var = com.google.android.gms.internal.measurement.v3.f17710b;
        if (e0().K(null, e0.L0)) {
            x0VarD0.y(g4Var.N);
        } else {
            if (e0().K(null, e0.K0)) {
                x0VarD0.y(null);
            }
        }
        z10 = g4Var.R;
        h1 h1Var14 = j1Var.C;
        j1.l(h1Var14);
        h1Var14.x();
        boolean z111 = x0VarD0.R;
        if (x0VarD0.f35831u != z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        x0VarD0.R = z111 | z11;
        x0VarD0.f35831u = z10;
        str5 = g4Var.X;
        h1 h1Var15 = j1Var.C;
        j1.l(h1Var15);
        h1Var15.x();
        boolean z112 = x0VarD0.R;
        if (x0VarD0.C != str5) {
            z12 = true;
        } else {
            z12 = false;
        }
        x0VarD0.R = z112 | z12;
        x0VarD0.C = str5;
        r4.a();
        if (e0().K(null, e0.O0)) {
            i4 = g4Var.V;
            h1 h1Var16 = j1Var.C;
            j1.l(h1Var16);
            h1Var16.x();
            boolean z22 = x0VarD0.R;
            if (x0VarD0.f35834x != i4) {
                z14 = true;
            } else {
                z14 = false;
            }
            x0VarD0.R = z22 | z14;
            x0VarD0.f35834x = i4;
        }
        x0VarD0.A(g4Var.S);
        str6 = g4Var.Y;
        h1 h1Var17 = j1Var.C;
        j1.l(h1Var17);
        h1Var17.x();
        boolean z23 = x0VarD0.R;
        if (x0VarD0.G != str6) {
            z13 = true;
        } else {
            z13 = false;
        }
        x0VarD0.R = z23 | z13;
        x0VarD0.G = str6;
        int i11 = g4Var.f35545a0;
        h1 h1Var18 = j1Var.C;
        j1.l(h1Var18);
        h1Var18.x();
        x0VarD0.R |= x0VarD0.I != i11;
        x0VarD0.I = i11;
        if (!x0VarD0.o()) {
            z16 = z2;
        } else if (!z2) {
            return x0VarD0;
        }
        m mVar6 = this.f35878c;
        T(mVar6);
        mVar6.E0(x0VarD0, z16);
        return x0VarD0;
    }

    public final long d() {
        f().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        e3 e3Var = this.E;
        e3Var.y();
        e3Var.x();
        z0 z0Var = e3Var.F;
        long jA = z0Var.a();
        if (jA == 0) {
            e4 e4Var = ((j1) e3Var.f20791a).E;
            j1.j(e4Var);
            jA = ((long) e4Var.x0().nextInt(86400000)) + 1;
            z0Var.b(jA);
        }
        return ((((jCurrentTimeMillis + jA) / 1000) / 60) / 60) / 24;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final List d0(Bundle bundle, g4 g4Var) {
        int[] iArr;
        h().x();
        r4.a();
        g gVarE0 = e0();
        String str = g4Var.f35544a;
        if (!gVarE0.K(str, e0.O0) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    c().f35750f.e("Uri sources and timestamps do not match");
                } else {
                    int i4 = 0;
                    while (i4 < intArray.length) {
                        m mVar = this.f35878c;
                        T(mVar);
                        j1 j1Var = (j1) mVar.f20791a;
                        int i10 = intArray[i4];
                        long j = longArray[i4];
                        w8.z.e(str);
                        mVar.x();
                        mVar.y();
                        try {
                            iArr = intArray;
                            try {
                                int iDelete = mVar.q0().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i10), String.valueOf(j)});
                                t0 t0Var = j1Var.f35599f;
                                j1.l(t0Var);
                                xs xsVar = t0Var.J;
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iDelete).length() + 46);
                                sb2.append("Pruned ");
                                sb2.append(iDelete);
                                sb2.append(" trigger URIs. appId, source, timestamp");
                                xsVar.h(sb2.toString(), str, Integer.valueOf(i10), Long.valueOf(j));
                            } catch (SQLiteException e10) {
                                e = e10;
                                t0 t0Var2 = j1Var.f35599f;
                                j1.l(t0Var2);
                                t0Var2.f35750f.g("Error pruning trigger URIs. appId", t0.G(str), e);
                            }
                        } catch (SQLiteException e11) {
                            e = e11;
                            iArr = intArray;
                        }
                        i4++;
                        intArray = iArr;
                    }
                }
            }
        }
        m mVar2 = this.f35878c;
        T(mVar2);
        String str2 = g4Var.f35544a;
        w8.z.e(str2);
        mVar2.x();
        mVar2.y();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = mVar2.q0().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str2}, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(new o3(string, cursorQuery.getLong(1), cursorQuery.getInt(2)));
                    } while (cursorQuery.moveToNext());
                }
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (SQLiteException e12) {
            t0 t0Var3 = ((j1) mVar2.f20791a).f35599f;
            j1.l(t0Var3);
            t0Var3.f35750f.g("Error querying trigger uris. appId", t0.G(str2), e12);
            arrayList = Collections.EMPTY_LIST;
        }
        return arrayList;
    }

    public final void e(String str, u uVar) {
        m mVar = this.f35878c;
        T(mVar);
        x0 x0VarD0 = mVar.D0(str);
        if (x0VarD0 != null) {
            j1 j1Var = x0VarD0.f35812a;
            if (!TextUtils.isEmpty(x0VarD0.O())) {
                Boolean boolP = P(x0VarD0);
                if (boolP == null) {
                    if (!"_ui".equals(uVar.f35758a)) {
                        c().E.f(t0.G(str), "Could not find package. appId");
                    }
                } else if (!boolP.booleanValue()) {
                    c().f35750f.f(t0.G(str), "App version does not match; dropping event. appId");
                    return;
                }
                String strH = x0VarD0.H();
                String strO = x0VarD0.O();
                long jQ = x0VarD0.Q();
                h1 h1Var = j1Var.C;
                j1.l(h1Var);
                h1Var.x();
                String str2 = x0VarD0.f35822l;
                h1 h1Var2 = j1Var.C;
                j1.l(h1Var2);
                h1Var2.x();
                long j = x0VarD0.f35823m;
                h1 h1Var3 = j1Var.C;
                j1.l(h1Var3);
                h1Var3.x();
                long j10 = x0VarD0.f35824n;
                h1 h1Var4 = j1Var.C;
                j1.l(h1Var4);
                h1Var4.x();
                boolean z2 = x0VarD0.f35825o;
                String strK = x0VarD0.K();
                h1 h1Var5 = j1Var.C;
                j1.l(h1Var5);
                h1Var5.x();
                boolean z8 = x0VarD0.f35826p;
                Boolean boolX = x0VarD0.x();
                long jB = x0VarD0.b();
                h1 h1Var6 = j1Var.C;
                j1.l(h1Var6);
                h1Var6.x();
                ArrayList arrayList = x0VarD0.f35829s;
                String strG = a(str).g();
                boolean z10 = x0VarD0.z();
                h1 h1Var7 = j1Var.C;
                j1.l(h1Var7);
                h1Var7.x();
                long j11 = x0VarD0.f35832v;
                int i4 = a(str).f35783b;
                String str3 = o0(str).f35655b;
                h1 h1Var8 = j1Var.C;
                j1.l(h1Var8);
                h1Var8.x();
                int i10 = x0VarD0.f35834x;
                h1 h1Var9 = j1Var.C;
                j1.l(h1Var9);
                h1Var9.x();
                g(uVar, new g4(str, strH, strO, jQ, str2, j, j10, (String) null, z2, false, strK, 0L, 0, z8, false, boolX, jB, (List) arrayList, strG, "", (String) null, z10, j11, i4, str3, i10, x0VarD0.B, x0VarD0.D(), x0VarD0.s(), 0L, x0VarD0.t(), 0L));
                return;
            }
        }
        c().I.f(str, "No app data available; dropping event");
    }

    public final g e0() {
        j1 j1Var = this.H;
        w8.z.h(j1Var);
        return j1Var.f35597d;
    }

    @Override // x9.r1
    public final b9.a f() {
        j1 j1Var = this.H;
        w8.z.h(j1Var);
        return j1Var.G;
    }

    public final d1 f0() {
        d1 d1Var = this.f35874a;
        T(d1Var);
        return d1Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x010d  */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0080: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:129), block:B:18:0x0080 */
    public final void g(u uVar, g4 g4Var) throws Throwable {
        Throwable th2;
        Cursor cursorRawQuery;
        Cursor cursor;
        Bundle bundleH;
        u uVarG;
        t tVar;
        String string;
        String str = g4Var.f35544a;
        w8.z.e(str);
        h00 h00VarB = h00.b(uVar);
        Bundle bundle = (Bundle) h00VarB.f8475f;
        e4 e4VarK0 = k0();
        m mVar = this.f35878c;
        T(mVar);
        j1 j1Var = (j1) mVar.f20791a;
        mVar.x();
        mVar.y();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = mVar.q0().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            o9 o9Var = (o9) ((n9) b4.k0(o9.J(), cursorRawQuery.getBlob(0))).f();
                            mVar.f35702b.j0();
                            bundleH = b4.H(o9Var.v());
                            cursorRawQuery.close();
                        } catch (IOException e10) {
                            t0 t0Var = j1Var.f35599f;
                            j1.l(t0Var);
                            t0Var.f35750f.g("Failed to retrieve default event parameters. appId", t0.G(str), e10);
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            bundleH = null;
                        }
                        e4VarK0.M(bundle, bundleH);
                        e4 e4VarK1 = k0();
                        g gVarE0 = e0();
                        gVarE0.getClass();
                        e4VarK1.K(h00VarB, Math.max(Math.min(gVarE0.H(str, e0.X), 100), 25));
                        uVarG = h00VarB.g();
                        if (!e0().K(null, e0.Z0) && "_cmp".equals(uVarG.f35758a)) {
                            tVar = uVarG.f35759b;
                            if ("referrer API v2".equals(tVar.f35746a.getString("_cis"))) {
                                string = tVar.f35746a.getString("gclid");
                                if (!TextUtils.isEmpty(string)) {
                                    W(new c4(uVarG.f35761d, string, "_lgclid", "auto"), g4Var);
                                }
                            }
                        }
                        j(uVarG, g4Var);
                    }
                    t0 t0Var2 = j1Var.f35599f;
                    j1.l(t0Var2);
                    t0Var2.J.e("Default event parameters not found");
                } catch (SQLiteException e11) {
                    e = e11;
                    t0 t0Var3 = j1Var.f35599f;
                    j1.l(t0Var3);
                    t0Var3.f35750f.f(e, "Error selecting default event parameters");
                }
            } catch (Throwable th3) {
                th2 = th3;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th2;
                }
                cursor2.close();
                throw th2;
            }
        } catch (SQLiteException e12) {
            e = e12;
            cursorRawQuery = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (cursor2 != null) {
                throw th2;
            }
            cursor2.close();
            throw th2;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        bundleH = null;
        e4VarK0.M(bundle, bundleH);
        e4 e4VarK2 = k0();
        g gVarE1 = e0();
        gVarE1.getClass();
        e4VarK2.K(h00VarB, Math.max(Math.min(gVarE1.H(str, e0.X), 100), 25));
        uVarG = h00VarB.g();
        if (!e0().K(null, e0.Z0)) {
            tVar = uVarG.f35759b;
            if ("referrer API v2".equals(tVar.f35746a.getString("_cis"))) {
                string = tVar.f35746a.getString("gclid");
                if (!TextUtils.isEmpty(string)) {
                    W(new c4(uVarG.f35761d, string, "_lgclid", "auto"), g4Var);
                }
            }
        }
        j(uVarG, g4Var);
    }

    public final m g0() {
        m mVar = this.f35878c;
        T(mVar);
        return mVar;
    }

    @Override // x9.r1
    public final h1 h() {
        j1 j1Var = this.H;
        w8.z.h(j1Var);
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        return h1Var;
    }

    public final u6.b h0() {
        u6.b bVar = this.f35880d;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // x9.r1
    public final Context i() {
        return this.H.f35593a;
    }

    public final c i0() {
        c cVar = this.f35884f;
        T(cVar);
        return cVar;
    }

    public final void j(u uVar, g4 g4Var) {
        List listC0;
        j1 j1Var;
        List listC1;
        List listC2;
        String str;
        w8.z.h(g4Var);
        String str2 = g4Var.f35544a;
        w8.z.e(str2);
        h().x();
        l0();
        long j = uVar.f35761d;
        long j10 = uVar.f35762e;
        h00 h00VarB = h00.b(uVar);
        h().x();
        r2 r2Var = this.f35877b0;
        if (r2Var == null || (str = this.f35879c0) == null || !str.equals(str2)) {
            r2Var = null;
        }
        e4.u0(r2Var, (Bundle) h00VarB.f8475f, false);
        u uVarG = h00VarB.g();
        j0();
        if (TextUtils.isEmpty(g4Var.f35546b)) {
            return;
        }
        if (!g4Var.D) {
            c0(g4Var);
            return;
        }
        List list = g4Var.N;
        if (list != null) {
            String str3 = uVarG.f35758a;
            if (!list.contains(str3)) {
                c().I.h("Dropping non-safelisted event. appId, event name, origin", str2, str3, uVarG.f35760c);
                return;
            } else {
                Bundle bundleH = uVarG.f35759b.h();
                bundleH.putLong("ga_safelisted", 1L);
                uVarG = new u(str3, new t(bundleH), uVarG.f35760c, uVarG.f35761d, uVarG.f35762e);
            }
        }
        m mVar = this.f35878c;
        T(mVar);
        mVar.n0();
        try {
            String str4 = uVarG.f35758a;
            if ("_s".equals(str4)) {
                m mVar2 = this.f35878c;
                T(mVar2);
                if (!mVar2.O(str2, "_s") && uVarG.f35759b.f35746a.getLong("_sid") != 0) {
                    m mVar3 = this.f35878c;
                    T(mVar3);
                    if (mVar3.O(str2, "_f")) {
                        m mVar4 = this.f35878c;
                        T(mVar4);
                        mVar4.S(str2, null, "_sid", k(str2, uVarG));
                    } else {
                        m mVar5 = this.f35878c;
                        T(mVar5);
                        if (mVar5.O(str2, "_v")) {
                            m mVar6 = this.f35878c;
                            T(mVar6);
                            mVar6.S(str2, null, "_sid", k(str2, uVarG));
                        } else {
                            m mVar7 = this.f35878c;
                            T(mVar7);
                            f().getClass();
                            mVar7.S(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", k(str2, uVarG));
                        }
                    }
                }
            }
            m mVar8 = this.f35878c;
            T(mVar8);
            w8.z.e(str2);
            mVar8.x();
            mVar8.y();
            int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i4 < 0) {
                t0 t0Var = ((j1) mVar8.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.E.g("Invalid time querying timed out conditional properties", t0.G(str2), Long.valueOf(j));
                listC0 = Collections.EMPTY_LIST;
            } else {
                listC0 = mVar8.C0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
            }
            Iterator it = listC0.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                j1Var = this.H;
                if (!zHasNext) {
                    break;
                }
                e eVar = (e) it.next();
                if (eVar != null) {
                    Iterator it2 = it;
                    c().J.h("User property timed out", eVar.f35443a, j1Var.F.c(eVar.f35445c.f35415b), eVar.f35445c.e());
                    u uVar2 = eVar.C;
                    if (uVar2 != null) {
                        l(new u(uVar2, j, j10), g4Var);
                    }
                    m mVar9 = this.f35878c;
                    T(mVar9);
                    mVar9.A0(str2, eVar.f35445c.f35415b);
                    it = it2;
                }
            }
            m mVar10 = this.f35878c;
            T(mVar10);
            w8.z.e(str2);
            mVar10.x();
            mVar10.y();
            if (i4 < 0) {
                t0 t0Var2 = ((j1) mVar10.f20791a).f35599f;
                j1.l(t0Var2);
                t0Var2.E.g("Invalid time querying expired conditional properties", t0.G(str2), Long.valueOf(j));
                listC1 = Collections.EMPTY_LIST;
            } else {
                listC1 = mVar10.C0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
            }
            ArrayList arrayList = new ArrayList(listC1.size());
            Iterator it3 = listC1.iterator();
            while (it3.hasNext()) {
                e eVar2 = (e) it3.next();
                if (eVar2 != null) {
                    Iterator it4 = it3;
                    int i10 = i4;
                    long j11 = j;
                    c().J.h("User property expired", eVar2.f35443a, j1Var.F.c(eVar2.f35445c.f35415b), eVar2.f35445c.e());
                    m mVar11 = this.f35878c;
                    T(mVar11);
                    mVar11.t0(str2, eVar2.f35445c.f35415b);
                    u uVar3 = eVar2.G;
                    if (uVar3 != null) {
                        arrayList.add(uVar3);
                    }
                    m mVar12 = this.f35878c;
                    T(mVar12);
                    mVar12.A0(str2, eVar2.f35445c.f35415b);
                    it3 = it4;
                    i4 = i10;
                    j = j11;
                }
            }
            int i11 = i4;
            long j12 = j;
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                long j13 = j12;
                l(new u((u) obj, j13, j10), g4Var);
                j12 = j13;
                j10 = j10;
            }
            long j14 = j10;
            long j15 = j12;
            m mVar13 = this.f35878c;
            T(mVar13);
            w8.z.e(str2);
            w8.z.e(str4);
            mVar13.x();
            mVar13.y();
            if (i11 < 0) {
                j1 j1Var2 = (j1) mVar13.f20791a;
                t0 t0Var3 = j1Var2.f35599f;
                j1.l(t0Var3);
                t0Var3.E.h("Invalid time querying triggered conditional properties", t0.G(str2), j1Var2.F.a(str4), Long.valueOf(j15));
                listC2 = Collections.EMPTY_LIST;
            } else {
                listC2 = mVar13.C0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j15)});
            }
            ArrayList arrayList2 = new ArrayList(listC2.size());
            Iterator it5 = listC2.iterator();
            while (it5.hasNext()) {
                e eVar3 = (e) it5.next();
                if (eVar3 != null) {
                    c4 c4Var = eVar3.f35445c;
                    String str5 = eVar3.f35443a;
                    w8.z.h(str5);
                    long j16 = j15;
                    String str6 = eVar3.f35444b;
                    String str7 = c4Var.f35415b;
                    Object objE = c4Var.e();
                    w8.z.h(objE);
                    d4 d4Var = new d4(str5, str6, str7, j16, objE);
                    j15 = j16;
                    Object obj2 = d4Var.f35442e;
                    String str8 = d4Var.f35440c;
                    m mVar14 = this.f35878c;
                    T(mVar14);
                    if (mVar14.u0(d4Var)) {
                        c().J.h("User property triggered", eVar3.f35443a, j1Var.F.c(str8), obj2);
                    } else {
                        c().f35750f.h("Too many active user properties, ignoring", t0.G(eVar3.f35443a), j1Var.F.c(str8), obj2);
                    }
                    u uVar4 = eVar3.E;
                    if (uVar4 != null) {
                        arrayList2.add(uVar4);
                    }
                    eVar3.f35445c = new c4(d4Var);
                    eVar3.f35447e = true;
                    m mVar15 = this.f35878c;
                    T(mVar15);
                    mVar15.y0(eVar3);
                    it5 = it5;
                }
            }
            l(uVarG, g4Var);
            int size2 = arrayList2.size();
            int i13 = 0;
            while (i13 < size2) {
                Object obj3 = arrayList2.get(i13);
                i13++;
                long j17 = j14;
                l(new u((u) obj3, j15, j17), g4Var);
                j14 = j17;
            }
            m mVar16 = this.f35878c;
            T(mVar16);
            mVar16.o0();
        } finally {
            m mVar17 = this.f35878c;
            T(mVar17);
            mVar17.p0();
        }
    }

    public final b4 j0() {
        b4 b4Var = this.C;
        T(b4Var);
        return b4Var;
    }

    public final Bundle k(String str, u uVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", uVar.f35759b.f35746a.getLong("_sid"));
        m mVar = this.f35878c;
        T(mVar);
        d4 d4VarV0 = mVar.v0(str, "_sno");
        if (d4VarV0 != null) {
            Object obj = d4VarV0.f35442e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final e4 k0() {
        j1 j1Var = this.H;
        w8.z.h(j1Var);
        e4 e4Var = j1Var.E;
        j1.j(e4Var);
        return e4Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03d3 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x03d8 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x03f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x03fa A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0414 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x041a A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x044e A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0469  */
    /* JADX WARN: Code duplicated, block: B:118:0x046d A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x04aa A[Catch: all -> 0x01c5, TRY_ENTER, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x04c6 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x04d6 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x052f A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0573 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x059b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x060f A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x064c A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0657 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0662 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x066d A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0679 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x068b A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x06bf A[Catch: all -> 0x01c5, TRY_ENTER, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x06d1 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:182:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:183:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:186:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:187:0x06fd A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0707  */
    /* JADX WARN: Code duplicated, block: B:190:0x070c  */
    /* JADX WARN: Code duplicated, block: B:193:0x071a  */
    /* JADX WARN: Code duplicated, block: B:194:0x071d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0729  */
    /* JADX WARN: Code duplicated, block: B:198:0x072c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0738  */
    /* JADX WARN: Code duplicated, block: B:202:0x073b  */
    /* JADX WARN: Code duplicated, block: B:205:0x0747  */
    /* JADX WARN: Code duplicated, block: B:206:0x074a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0754  */
    /* JADX WARN: Code duplicated, block: B:210:0x0757  */
    /* JADX WARN: Code duplicated, block: B:213:0x0763  */
    /* JADX WARN: Code duplicated, block: B:214:0x0766  */
    /* JADX WARN: Code duplicated, block: B:216:0x0774  */
    /* JADX WARN: Code duplicated, block: B:219:0x077c A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0797 A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x07ae A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x07d3 A[Catch: all -> 0x0855, TryCatch #3 {all -> 0x0855, blocks: (B:230:0x07cf, B:232:0x07d3, B:235:0x07e5, B:238:0x07f9, B:240:0x0803, B:242:0x080f, B:244:0x0819, B:246:0x0827, B:248:0x0841, B:252:0x085c, B:254:0x086a, B:255:0x0873, B:257:0x0880, B:259:0x08c3, B:262:0x08ce, B:263:0x08d8, B:264:0x08d9, B:266:0x08e3), top: B:342:0x07cf }] */
    /* JADX WARN: Code duplicated, block: B:234:0x07e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:256:0x087c  */
    /* JADX WARN: Code duplicated, block: B:259:0x08c3 A[Catch: all -> 0x0855, TryCatch #3 {all -> 0x0855, blocks: (B:230:0x07cf, B:232:0x07d3, B:235:0x07e5, B:238:0x07f9, B:240:0x0803, B:242:0x080f, B:244:0x0819, B:246:0x0827, B:248:0x0841, B:252:0x085c, B:254:0x086a, B:255:0x0873, B:257:0x0880, B:259:0x08c3, B:262:0x08ce, B:263:0x08d8, B:264:0x08d9, B:266:0x08e3), top: B:342:0x07cf }] */
    /* JADX WARN: Code duplicated, block: B:261:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:262:0x08ce A[Catch: all -> 0x0855, TryCatch #3 {all -> 0x0855, blocks: (B:230:0x07cf, B:232:0x07d3, B:235:0x07e5, B:238:0x07f9, B:240:0x0803, B:242:0x080f, B:244:0x0819, B:246:0x0827, B:248:0x0841, B:252:0x085c, B:254:0x086a, B:255:0x0873, B:257:0x0880, B:259:0x08c3, B:262:0x08ce, B:263:0x08d8, B:264:0x08d9, B:266:0x08e3), top: B:342:0x07cf }] */
    /* JADX WARN: Code duplicated, block: B:266:0x08e3 A[Catch: all -> 0x0855, TRY_LEAVE, TryCatch #3 {all -> 0x0855, blocks: (B:230:0x07cf, B:232:0x07d3, B:235:0x07e5, B:238:0x07f9, B:240:0x0803, B:242:0x080f, B:244:0x0819, B:246:0x0827, B:248:0x0841, B:252:0x085c, B:254:0x086a, B:255:0x0873, B:257:0x0880, B:259:0x08c3, B:262:0x08ce, B:263:0x08d8, B:264:0x08d9, B:266:0x08e3), top: B:342:0x07cf }] */
    /* JADX WARN: Code duplicated, block: B:270:0x0901 A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x0943  */
    /* JADX WARN: Code duplicated, block: B:278:0x094e A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x096c A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x0985 A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:289:0x09cf A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x09e1 A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:294:0x09f0 A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0a0c A[Catch: all -> 0x090d, TRY_LEAVE, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:306:0x0a87 A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0aba A[Catch: all -> 0x090d, TryCatch #7 {all -> 0x090d, blocks: (B:268:0x08ea, B:270:0x0901, B:274:0x0910, B:276:0x0946, B:278:0x094e, B:280:0x0958, B:281:0x0962, B:283:0x096c, B:284:0x0976, B:285:0x097f, B:287:0x0985, B:289:0x09cf, B:291:0x09e1, B:295:0x09fc, B:297:0x0a0c, B:294:0x09f0, B:301:0x0a1f, B:302:0x0a61, B:303:0x0a6c, B:304:0x0a81, B:306:0x0a87, B:315:0x0ace, B:316:0x0b21, B:318:0x0b32, B:332:0x0b99, B:323:0x0b4c, B:324:0x0b4f, B:309:0x0a94, B:311:0x0aba, B:329:0x0b6a, B:330:0x0b83, B:331:0x0b84), top: B:348:0x08ea, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:314:0x0acc A[EDGE_INSN: B:314:0x0acc->B:315:0x0ace BREAK  A[LOOP:2: B:304:0x0a81->B:357:?]] */
    /* JADX WARN: Code duplicated, block: B:318:0x0b32 A[Catch: all -> 0x090d, SQLiteException -> 0x0b48, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x0b48, blocks: (B:316:0x0b21, B:318:0x0b32), top: B:337:0x0b21, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:322:0x0b4a  */
    /* JADX WARN: Code duplicated, block: B:342:0x07cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0a19 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x0a94 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x038a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x031c A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0349  */
    /* JADX WARN: Code duplicated, block: B:92:0x0367  */
    /* JADX WARN: Code duplicated, block: B:93:0x036a A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x037c A[Catch: all -> 0x01c5, TryCatch #5 {all -> 0x01c5, blocks: (B:37:0x01a3, B:40:0x01b2, B:42:0x01ba, B:48:0x01c9, B:90:0x0358, B:99:0x0390, B:101:0x03d3, B:103:0x03d8, B:104:0x03ef, B:106:0x03fa, B:108:0x0414, B:110:0x041a, B:111:0x0431, B:114:0x044e, B:118:0x046d, B:119:0x0484, B:120:0x048d, B:123:0x04aa, B:124:0x04be, B:126:0x04c6, B:128:0x04d0, B:130:0x04d6, B:131:0x04dd, B:132:0x04ea, B:138:0x052f, B:139:0x0544, B:141:0x0573, B:144:0x059d, B:146:0x05a7, B:150:0x05f4, B:152:0x061f, B:154:0x064c, B:155:0x064f, B:157:0x0657, B:158:0x065a, B:160:0x0662, B:161:0x0665, B:163:0x066d, B:164:0x0670, B:166:0x0679, B:167:0x067d, B:169:0x068b, B:170:0x068e, B:173:0x06bf, B:175:0x06d1, B:179:0x06e6, B:184:0x06f4, B:217:0x0776, B:219:0x077c, B:220:0x077f, B:222:0x0797, B:223:0x07a1, B:225:0x07ae, B:227:0x07b8, B:228:0x07bb, B:237:0x07f0, B:187:0x06fd, B:191:0x070f, B:195:0x071e, B:199:0x072d, B:203:0x073c, B:207:0x074b, B:211:0x0758, B:215:0x0767, B:151:0x060f, B:135:0x0514, B:93:0x036a, B:94:0x0376, B:96:0x037c, B:98:0x038a, B:53:0x01e7, B:56:0x01f9, B:58:0x020e, B:64:0x0226, B:69:0x0256, B:71:0x025c, B:73:0x026a, B:75:0x0278, B:78:0x028b, B:85:0x0312, B:87:0x031c, B:79:0x02bb, B:80:0x02d4, B:84:0x02fc, B:83:0x02e7, B:67:0x0232, B:68:0x0250), top: B:345:0x01a3, inners: #4, #6 }] */
    public final void l(u uVar, g4 g4Var) throws Throwable {
        z3 z3Var;
        String str;
        t tVar;
        long jRound;
        String str2;
        n6.a aVar;
        m mVarG0;
        int iH;
        d4 d4Var;
        boolean zY0;
        String str3;
        boolean zEquals;
        Iterator<String> it;
        long length;
        Object objE;
        t tVar2;
        j jVarG0;
        long jIntValue;
        Bundle bundleH;
        m mVarG1;
        long jDelete;
        q qVar;
        j1 j1Var;
        String str4;
        String str5;
        r rVarZ;
        q qVar2;
        r rVar;
        v9 v9VarY;
        String str6;
        String str7;
        String str8;
        long j;
        long j10;
        String str9;
        v1 v1VarJ;
        boolean zK;
        u1 u1Var;
        String str10;
        String str11;
        long j11;
        long j12;
        String str12;
        String str13;
        v1 v1VarJ2;
        boolean z2;
        Pair pairB;
        x0 x0VarD0;
        x0 x0VarD1;
        int i4;
        List listW0;
        int i10;
        m mVarG2;
        m mVarG3;
        q qVar3;
        Iterator<String> it2;
        boolean zP;
        String str14;
        ContentValues contentValues;
        String str15;
        b4 b4VarJ0;
        long jI0;
        List listQ;
        long j13;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        long jQ;
        g gVarE0;
        d0 d0Var;
        d4 d4VarV0;
        Object obj;
        long jMax;
        long jIntValue2;
        String str16 = "_fx";
        w8.z.h(g4Var);
        boolean z17 = g4Var.D;
        String str17 = g4Var.f35544a;
        w8.z.e(str17);
        long jNanoTime = System.nanoTime();
        h().x();
        l0();
        j0();
        String str18 = g4Var.f35546b;
        if (TextUtils.isEmpty(str18)) {
            return;
        }
        if (!z17) {
            c0(g4Var);
            return;
        }
        d1 d1VarF0 = f0();
        String str19 = uVar.f35758a;
        boolean zO = d1VarF0.O(str17, str19);
        String str20 = "_err";
        j1 j1Var2 = this.H;
        String str21 = str18;
        n6.a aVar2 = this.f35885f0;
        if (zO) {
            c().D().g("Dropping blocked event. appId", t0.G(str17), j1Var2.m().a(str19));
            if (!UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(f0().I(str17, "measurement.upload.blacklist_internal")) && !UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION.equals(f0().I(str17, "measurement.upload.blacklist_public"))) {
                if ("_err".equals(str19)) {
                    return;
                }
                k0();
                e4.R(aVar2, str17, 11, "_ev", str19, 0);
                return;
            }
            x0 x0VarD2 = g0().D0(str17);
            if (x0VarD2 != null) {
                j1 j1Var3 = x0VarD2.f35812a;
                h1 h1Var = j1Var3.C;
                j1.l(h1Var);
                h1Var.x();
                long j14 = x0VarD2.T;
                h1 h1Var2 = j1Var3.C;
                j1.l(h1Var2);
                h1Var2.x();
                long jMax2 = Math.max(j14, x0VarD2.S);
                f().getClass();
                long jAbs = Math.abs(System.currentTimeMillis() - jMax2);
                e0();
                if (jAbs > ((Long) e0.N.a(null)).longValue()) {
                    c().E().e("Fetching config for blocked app");
                    A(x0VarD2);
                    return;
                }
                return;
            }
            return;
        }
        h00 h00VarB = h00.b(uVar);
        e4 e4VarK0 = k0();
        g gVarE1 = e0();
        gVarE1.getClass();
        e4VarK0.K(h00VarB, Math.max(Math.min(gVarE1.H(str17, e0.X), 100), 25));
        int iMax = Math.max(Math.min(e0().H(str17, e0.f35465f0), 35), 10);
        Bundle bundle = (Bundle) h00VarB.f8475f;
        Iterator it3 = new TreeSet(bundle.keySet()).iterator();
        while (it3.hasNext()) {
            String str22 = (String) it3.next();
            Iterator it4 = it3;
            if ("items".equals(str22)) {
                k0().L(bundle.getParcelableArray(str22), iMax);
            }
            it3 = it4;
        }
        u uVarG = h00VarB.g();
        t tVar3 = uVarG.f35759b;
        String str23 = uVarG.f35758a;
        if (Log.isLoggable(c().J(), 2)) {
            c().F().f(j1Var2.m().d(uVarG), "Logging event");
        }
        g0().n0();
        try {
            c0(g4Var);
            int i11 = 1;
            boolean z18 = "ecommerce_purchase".equals(str23) || "purchase".equals(str23) || "refund".equals(str23);
            if (!"_iap".equals(str23)) {
                if (z18) {
                    z18 = true;
                } else {
                    str = "app_id";
                    str16 = "_fx";
                    z17 = z17;
                    tVar = tVar3;
                    str2 = str23;
                    str21 = str21;
                    aVar = aVar2;
                    str20 = str20;
                }
                zY0 = e4.y0(str2);
                str3 = str2;
                zEquals = str20.equals(str3);
                k0();
                if (tVar == null) {
                    length = 0;
                } else {
                    it = tVar.f35746a.keySet().iterator();
                    length = 0;
                    while (it.hasNext()) {
                        objE = tVar.e(it.next());
                        if (objE instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objE).length;
                        }
                    }
                }
                tVar2 = tVar;
                jVarG0 = g0().G0(d(), str17, length + 1, true, zY0, false, zEquals, false, false, false);
                long j15 = jVarG0.f35586b;
                e0();
                jIntValue = j15 - ((long) ((Integer) e0.f35478l.a(null)).intValue());
                if (jIntValue > 0) {
                    if (jIntValue % 1000 == 1) {
                        c().B().g("Data loss. Too many events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35586b));
                    }
                    g0().o0();
                } else {
                    if (zY0) {
                        long j16 = jVarG0.f35585a;
                        e0();
                        jIntValue2 = j16 - ((long) ((Integer) e0.f35482n.a(null)).intValue());
                        if (jIntValue2 > 0) {
                            if (jIntValue2 % 1000 == 1) {
                                c().B().g("Data loss. Too many public events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35585a));
                            }
                            k0();
                            e4.R(aVar, str17, 16, "_ev", uVarG.f35758a, 0);
                            g0().o0();
                        }
                    }
                    if (zEquals) {
                        jMax = jVarG0.f35588d - ((long) Math.max(0, Math.min(1000000, e0().H(str17, e0.f35480m))));
                        if (jMax > 0) {
                            if (jMax == 1) {
                                c().B().g("Too many error events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35588d));
                            }
                            g0().o0();
                        }
                    }
                    bundleH = tVar2.h();
                    k0().Q(bundleH, "_o", uVarG.f35760c);
                    if (k0().d0(str17, g4Var.X)) {
                        k0().Q(bundleH, "_dbg", 1L);
                        k0().Q(bundleH, "_r", 1L);
                    }
                    if ("_s".equals(str3) && (d4VarV0 = g0().v0(str17, "_sno")) != null) {
                        obj = d4VarV0.f35442e;
                        if (obj instanceof Long) {
                            k0().Q(bundleH, "_sno", obj);
                        }
                    }
                    mVarG1 = g0();
                    w8.z.e(str17);
                    mVarG1.x();
                    mVarG1.y();
                    try {
                        jDelete = mVarG1.q0().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str17, String.valueOf(Math.max(0, Math.min(1000000, ((j1) mVarG1.f20791a).f35597d.H(str17, e0.f35488q))))});
                    } catch (SQLiteException e10) {
                        ((j1) mVarG1.f20791a).c().B().g("Error deleting over the limit events. appId", t0.G(str17), e10);
                        jDelete = 0;
                    }
                    if (jDelete > 0) {
                        c().D().g("Data lost. Too many events stored on disk, deleted. appId", t0.G(str17), Long.valueOf(jDelete));
                    }
                    j1Var = this.H;
                    qVar = new q(j1Var, uVarG.f35760c, str17, uVarG.f35758a, uVarG.f35761d, uVarG.f35762e, 0L, bundleH);
                    str4 = str17;
                    m mVarG4 = g0();
                    str5 = qVar.f35689b;
                    rVarZ = mVarG4.Z("events", str4, str5);
                    if (rVarZ == null) {
                        jQ = g0().Q(str4);
                        gVarE0 = e0();
                        gVarE0.getClass();
                        d0Var = e0.W;
                        if (jQ >= Math.max(Math.min(gVarE0.H(str4, d0Var), AbilitySource.FREE), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE) || !zY0 || k0().G0(str5)) {
                            str4 = str4;
                            rVar = new r(str4, str5, 0L, 0L, 0L, qVar.f35691d, 0L, null, null, null, null);
                            qVar2 = qVar;
                        } else {
                            xs xsVarB = c().B();
                            s0 s0VarG = t0.G(str4);
                            String strA = j1Var.m().a(str5);
                            g gVarE2 = e0();
                            gVarE2.getClass();
                            xsVarB.h("Too many event names used, ignoring event. appId, name, supported count", s0VarG, strA, Integer.valueOf(Math.max(Math.min(gVarE2.H(str4, d0Var), AbilitySource.FREE), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)));
                            k0();
                            e4.R(aVar, str4, 8, null, null, 0);
                        }
                    } else {
                        q qVarA = qVar.a(j1Var, rVarZ.f35708f);
                        r rVarA = rVarZ.a(qVarA.f35691d);
                        qVar2 = qVarA;
                        rVar = rVarA;
                    }
                    g0().a0("events", rVar);
                    h().x();
                    l0();
                    String str24 = qVar2.f35688a;
                    w8.z.e(str24);
                    w8.z.b(str24.equals(str4));
                    v9VarY = w9.Y();
                    v9VarY.A();
                    v9VarY.l();
                    if (!TextUtils.isEmpty(str4)) {
                        v9VarY.r(str4);
                    }
                    str6 = g4Var.f35549d;
                    if (!TextUtils.isEmpty(str6)) {
                        v9VarY.p(str6);
                    }
                    str7 = g4Var.f35548c;
                    if (!TextUtils.isEmpty(str7)) {
                        v9VarY.s(str7);
                    }
                    str8 = g4Var.Q;
                    if (!TextUtils.isEmpty(str8)) {
                        v9VarY.V(str8);
                    }
                    j = g4Var.F;
                    if (j != -2147483648L) {
                        v9VarY.O((int) j);
                    }
                    j10 = g4Var.f35550e;
                    v9VarY.t(j10);
                    if (!TextUtils.isEmpty(str21)) {
                        v9VarY.K(str21);
                    }
                    w8.z.h(str4);
                    v1 v1VarA = a(str4);
                    str9 = str8;
                    String str25 = g4Var.O;
                    v1VarJ = v1VarA.j(v1.c(100, str25));
                    v9VarY.U(v1VarJ.f());
                    r4.a();
                    zK = e0().K(str4, e0.O0);
                    u1Var = u1.AD_STORAGE;
                    if (zK) {
                        k0();
                        if (e4.a0((String) e0.f35489q0.a(null), str4)) {
                            v9VarY.B(g4Var.V);
                            str10 = str21;
                            str11 = str7;
                            j13 = g4Var.W;
                            if (!v1VarJ.i(u1Var) && j13 != 0) {
                                j13 = (j13 & (-2)) | 32;
                            }
                            if (j13 == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            v9VarY.X(z8);
                            if (j13 != 0) {
                                d9 d9VarA = e9.A();
                                if ((j13 & 1) != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                d9VarA.i(z10);
                                if ((j13 & 2) != 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                d9VarA.j(z11);
                                if ((j13 & 4) != 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                d9VarA.l(z12);
                                if ((j13 & 8) != 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                d9VarA.m(z13);
                                if ((j13 & 16) != 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                d9VarA.n(z14);
                                if ((j13 & 32) != 0) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                d9VarA.o(z15);
                                if ((j13 & 64) != 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                d9VarA.p(z16);
                                v9VarY.C((e9) d9VarA.f());
                            }
                        } else {
                            str10 = str21;
                            str11 = str7;
                        }
                    } else {
                        str10 = str21;
                        str11 = str7;
                    }
                    j11 = g4Var.f35551f;
                    if (j11 != 0) {
                        v9VarY.y(j11);
                    }
                    j12 = g4Var.M;
                    v9VarY.S(j12);
                    str12 = str10;
                    str13 = str11;
                    if (e0().K(null, e0.U0)) {
                        e0();
                        v9VarY.G(com.google.android.gms.internal.measurement.b3.a());
                    }
                    if (e0().K(null, e0.V0) && (listQ = f0().Q(str4)) != null) {
                        v9VarY.R(listQ);
                    }
                    v1VarJ2 = a(str4).j(v1.c(100, str25));
                    if (v1VarJ2.i(u1Var)) {
                        try {
                            z2 = g4Var.J;
                            if (z2) {
                                pairB = this.E.B(g4Var, v1VarJ2);
                                if (TextUtils.isEmpty((CharSequence) pairB.first) && z2) {
                                    v9VarY.v((String) pairB.first);
                                    Object obj2 = pairB.second;
                                    if (obj2 != null) {
                                        v9VarY.w(((Boolean) obj2).booleanValue());
                                    }
                                    String str26 = str16;
                                    if (qVar2.f35689b.equals(str26) || ((String) pairB.first).equals("00000000-0000-0000-0000-000000000000") || (x0VarD0 = g0().D0(str4)) == null) {
                                        j12 = j12;
                                    } else {
                                        h1 h1Var3 = x0VarD0.f35812a.C;
                                        j1.l(h1Var3);
                                        h1Var3.x();
                                        if (x0VarD0.f35835y) {
                                            u(str4, false, null, null);
                                            Bundle bundle2 = new Bundle();
                                            h1 h1Var4 = x0VarD0.f35812a.C;
                                            j1.l(h1Var4);
                                            h1Var4.x();
                                            Long l10 = x0VarD0.f35836z;
                                            if (l10 != null) {
                                                bundle2.putLong("_pfo", Math.max(0L, l10.longValue()));
                                            }
                                            h1 h1Var5 = x0VarD0.f35812a.C;
                                            j1.l(h1Var5);
                                            h1Var5.x();
                                            Long l11 = x0VarD0.A;
                                            if (l11 != null) {
                                                bundle2.putLong("_uwa", l11.longValue());
                                            }
                                            bundle2.putLong("_r", 1L);
                                            aVar.w(str4, bundle2, str26);
                                        } else {
                                            j12 = j12;
                                        }
                                    }
                                } else {
                                    j12 = j12;
                                }
                            } else {
                                j12 = j12;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z3Var = this;
                            z3Var.g0().p0();
                            throw th;
                        }
                    } else {
                        j12 = j12;
                    }
                    j1Var.p().z();
                    String str27 = Build.MODEL;
                    v9VarY.m();
                    j1Var.p().z();
                    String str28 = Build.VERSION.RELEASE;
                    v9VarY.c();
                    ((w9) v9VarY.f17106b).s0(str28);
                    v9VarY.o((int) j1Var.p().B());
                    v9VarY.n(j1Var.p().D());
                    v9VarY.W(g4Var.S);
                    if (j1Var.a()) {
                        v9VarY.q();
                        if (!TextUtils.isEmpty(null)) {
                            v9VarY.c();
                            ((w9) v9VarY.f17106b).V0(null);
                            throw null;
                        }
                    }
                    x0VarD1 = g0().D0(str4);
                    if (x0VarD1 == null) {
                        x0VarD1 = new x0(j1Var, str4);
                        z3Var = this;
                        try {
                            x0VarD1.G(z3Var.o(v1VarJ2));
                            x0VarD1.L(g4Var.G);
                            x0VarD1.I(str12);
                            if (v1VarJ2.i(u1Var)) {
                                x0VarD1.J(z3Var.E.E(g4Var, v1VarJ2));
                            }
                            x0VarD1.e(0L);
                            x0VarD1.M(0L);
                            x0VarD1.N(0L);
                            x0VarD1.P(str13);
                            x0VarD1.R(j);
                            x0VarD1.S(str6);
                            x0VarD1.T(j10);
                            x0VarD1.a(j11);
                            x0VarD1.d(z17);
                            x0VarD1.c(j12);
                            i4 = 0;
                            z3Var.g0().E0(x0VarD1, false);
                        } catch (Throwable th3) {
                            th = th3;
                            z3Var.g0().p0();
                            throw th;
                        }
                    } else {
                        i4 = 0;
                        z3Var = this;
                    }
                    if (v1VarJ2.i(u1.ANALYTICS_STORAGE) && !TextUtils.isEmpty(x0VarD1.F())) {
                        String strF = x0VarD1.F();
                        w8.z.h(strF);
                        v9VarY.x(strF);
                    }
                    if (!TextUtils.isEmpty(x0VarD1.K())) {
                        String strK = x0VarD1.K();
                        w8.z.h(strK);
                        v9VarY.N(strK);
                    }
                    listW0 = z3Var.g0().w0(str4);
                    i10 = i4;
                    while (i10 < listW0.size()) {
                        ea eaVarE = fa.E();
                        String str29 = ((d4) listW0.get(i10)).f35440c;
                        eaVarE.c();
                        ((fa) eaVarE.f17106b).G(str29);
                        long j17 = ((d4) listW0.get(i10)).f35441d;
                        eaVarE.c();
                        ((fa) eaVarE.f17106b).F(j17);
                        z3Var.j0().W(eaVarE, ((d4) listW0.get(i10)).f35442e);
                        v9VarY.d0(eaVarE);
                        if ("_sid".equals(((d4) listW0.get(i10)).f35440c)) {
                            h1 h1Var6 = x0VarD1.f35812a.C;
                            j1.l(h1Var6);
                            h1Var6.x();
                            if (x0VarD1.f35833w != 0) {
                                b4VarJ0 = z3Var.j0();
                                if (TextUtils.isEmpty(str9)) {
                                    str15 = str9;
                                    jI0 = 0;
                                } else {
                                    str15 = str9;
                                    jI0 = b4VarJ0.i0(str15.getBytes(StandardCharsets.UTF_8));
                                }
                                h1 h1Var7 = x0VarD1.f35812a.C;
                                j1.l(h1Var7);
                                h1Var7.x();
                                if (jI0 != x0VarD1.f35833w) {
                                    v9VarY.c();
                                    ((w9) v9VarY.f17106b).d1();
                                }
                            } else {
                                str15 = str9;
                            }
                        } else {
                            str15 = str9;
                        }
                        i10++;
                        str9 = str15;
                    }
                    try {
                        mVarG2 = z3Var.g0();
                        w9 w9Var = (w9) v9VarY.f();
                        mVarG2.x();
                        mVarG2.y();
                        w8.z.e(w9Var.t());
                        byte[] bArrA = w9Var.a();
                        long jI1 = mVarG2.f35702b.j0().i0(bArrA);
                        ContentValues contentValues2 = new ContentValues();
                        String str30 = str;
                        contentValues2.put(str30, w9Var.t());
                        contentValues2.put("metadata_fingerprint", Long.valueOf(jI1));
                        contentValues2.put("metadata", bArrA);
                        try {
                            mVarG2.q0().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                            mVarG3 = z3Var.g0();
                            qVar3 = qVar2;
                            t tVar4 = qVar3.f35694g;
                            Objects.requireNonNull(tVar4);
                            it2 = tVar4.f35746a.keySet().iterator();
                            do {
                                if (!it2.hasNext()) {
                                    d1 d1VarF1 = z3Var.f0();
                                    String str31 = qVar3.f35688a;
                                    zP = d1VarF1.P(str31, qVar3.f35689b);
                                    j jVarF0 = z3Var.g0().F0(z3Var.d(), str31, false, false, false, false);
                                    if (!zP && jVarF0.f35589e < z3Var.e0().H(str31, e0.f35486p)) {
                                        break;
                                    }
                                    i11 = i4;
                                    break;
                                }
                            } while (!"_r".equals(it2.next()));
                            mVarG3.x();
                            mVarG3.y();
                            str14 = qVar3.f35688a;
                            w8.z.e(str14);
                            byte[] bArrA2 = mVarG3.f35702b.j0().Z(qVar3).a();
                            contentValues = new ContentValues();
                            contentValues.put(str30, str14);
                            contentValues.put(MediationMetaData.KEY_NAME, qVar3.f35689b);
                            contentValues.put("timestamp", Long.valueOf(qVar3.f35691d));
                            contentValues.put("metadata_fingerprint", Long.valueOf(jI1));
                            contentValues.put("data", bArrA2);
                            contentValues.put("realtime", Integer.valueOf(i11));
                            contentValues.put("elapsed_time", Long.valueOf(qVar3.f35692e));
                            try {
                                if (mVarG3.q0().insert("raw_events", null, contentValues) == -1) {
                                    ((j1) mVarG3.f20791a).c().B().f(t0.G(str14), "Failed to insert raw event (got -1). appId");
                                } else {
                                    z3Var.K = 0L;
                                }
                            } catch (SQLiteException e11) {
                                ((j1) mVarG3.f20791a).c().B().g("Error storing raw event. appId", t0.G(qVar3.f35688a), e11);
                            }
                            z3Var.g0().o0();
                            z3Var.g0().p0();
                            z3Var.N();
                            z3Var.c().F().f(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                            return;
                        } catch (SQLiteException e12) {
                            ((j1) mVarG2.f20791a).c().B().g("Error storing raw event metadata. appId", t0.G(w9Var.t()), e12);
                            throw e12;
                        }
                    } catch (IOException e13) {
                        z3Var.c().B().g("Data loss. Failed to insert raw event metadata. appId", t0.G(v9VarY.q()), e13);
                    }
                }
                g0().p0();
            }
            String strG = tVar3.g();
            str = "app_id";
            Bundle bundle3 = tVar3.f35746a;
            tVar = tVar3;
            if (z18) {
                double dDoubleValue = tVar.f().doubleValue() * 1000000.0d;
                if (dDoubleValue == 0.0d) {
                    dDoubleValue = bundle3.getLong("value") * 1000000.0d;
                }
                if (dDoubleValue > 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                    c().D().g("Data lost. Currency value is too big. appId", t0.G(str17), Double.valueOf(dDoubleValue));
                    g0().o0();
                } else {
                    jRound = Math.round(dDoubleValue);
                    if ("refund".equals(str23)) {
                        jRound = -jRound;
                    }
                }
                g0().p0();
            }
            z17 = z17;
            jRound = bundle3.getLong("value");
            if (!TextUtils.isEmpty(strG)) {
                String upperCase = strG.toUpperCase(Locale.US);
                if (upperCase.matches("[A-Z]{3}")) {
                    String strConcat = "_ltv_".concat(upperCase);
                    d4 d4VarV1 = g0().v0(str17, strConcat);
                    try {
                        if (d4VarV1 != null) {
                            Object obj3 = d4VarV1.f35442e;
                            if (obj3 instanceof Long) {
                                String str32 = uVarG.f35760c;
                                f().getClass();
                                str2 = str23;
                                d4Var = new d4(str17, str32, strConcat, System.currentTimeMillis(), Long.valueOf(((Long) obj3).longValue() + jRound));
                            }
                            if (g0().u0(d4Var)) {
                                aVar = aVar2;
                            } else {
                                c().B().h("Too many unique user properties are set. Ignoring user property. appId", t0.G(str17), j1Var2.m().c(d4Var.f35440c), d4Var.f35442e);
                                k0();
                                e4.R(aVar2, str17, 9, null, null, 0);
                                aVar = aVar2;
                            }
                        }
                        mVarG0.q0().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str17, str17, String.valueOf(iH)});
                    } catch (SQLiteException e14) {
                        ((j1) mVarG0.f20791a).c().B().g("Error pruning currencies. appId", t0.G(str17), e14);
                    }
                    long j18 = jRound;
                    str2 = str23;
                    mVarG0 = g0();
                    iH = e0().H(str17, e0.T) - 1;
                    w8.z.e(str17);
                    mVarG0.x();
                    mVarG0.y();
                    String str33 = uVarG.f35760c;
                    f().getClass();
                    d4Var = new d4(str17, str33, strConcat, System.currentTimeMillis(), Long.valueOf(j18));
                    if (g0().u0(d4Var)) {
                        c().B().h("Too many unique user properties are set. Ignoring user property. appId", t0.G(str17), j1Var2.m().c(d4Var.f35440c), d4Var.f35442e);
                        k0();
                        e4.R(aVar2, str17, 9, null, null, 0);
                        aVar = aVar2;
                    } else {
                        aVar = aVar2;
                    }
                }
                zY0 = e4.y0(str2);
                str3 = str2;
                zEquals = str20.equals(str3);
                k0();
                if (tVar == null) {
                    length = 0;
                } else {
                    it = tVar.f35746a.keySet().iterator();
                    length = 0;
                    while (it.hasNext()) {
                        objE = tVar.e(it.next());
                        if (objE instanceof Parcelable[]) {
                            length += (long) ((Parcelable[]) objE).length;
                        }
                    }
                }
                tVar2 = tVar;
                jVarG0 = g0().G0(d(), str17, length + 1, true, zY0, false, zEquals, false, false, false);
                long j19 = jVarG0.f35586b;
                e0();
                jIntValue = j19 - ((long) ((Integer) e0.f35478l.a(null)).intValue());
                if (jIntValue > 0) {
                    if (zY0) {
                        long j110 = jVarG0.f35585a;
                        e0();
                        jIntValue2 = j110 - ((long) ((Integer) e0.f35482n.a(null)).intValue());
                        if (jIntValue2 > 0) {
                            if (jIntValue2 % 1000 == 1) {
                                c().B().g("Data loss. Too many public events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35585a));
                            }
                            k0();
                            e4.R(aVar, str17, 16, "_ev", uVarG.f35758a, 0);
                            g0().o0();
                        }
                    }
                    if (zEquals) {
                        jMax = jVarG0.f35588d - ((long) Math.max(0, Math.min(1000000, e0().H(str17, e0.f35480m))));
                        if (jMax > 0) {
                            if (jMax == 1) {
                                c().B().g("Too many error events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35588d));
                            }
                            g0().o0();
                        }
                    }
                    bundleH = tVar2.h();
                    k0().Q(bundleH, "_o", uVarG.f35760c);
                    if (k0().d0(str17, g4Var.X)) {
                        k0().Q(bundleH, "_dbg", 1L);
                        k0().Q(bundleH, "_r", 1L);
                    }
                    if ("_s".equals(str3)) {
                        obj = d4VarV0.f35442e;
                        if (obj instanceof Long) {
                            k0().Q(bundleH, "_sno", obj);
                        }
                    }
                    mVarG1 = g0();
                    w8.z.e(str17);
                    mVarG1.x();
                    mVarG1.y();
                    jDelete = mVarG1.q0().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str17, String.valueOf(Math.max(0, Math.min(1000000, ((j1) mVarG1.f20791a).f35597d.H(str17, e0.f35488q))))});
                    if (jDelete > 0) {
                        c().D().g("Data lost. Too many events stored on disk, deleted. appId", t0.G(str17), Long.valueOf(jDelete));
                    }
                    j1Var = this.H;
                    qVar = new q(j1Var, uVarG.f35760c, str17, uVarG.f35758a, uVarG.f35761d, uVarG.f35762e, 0L, bundleH);
                    str4 = str17;
                    m mVarG5 = g0();
                    str5 = qVar.f35689b;
                    rVarZ = mVarG5.Z("events", str4, str5);
                    if (rVarZ == null) {
                        jQ = g0().Q(str4);
                        gVarE0 = e0();
                        gVarE0.getClass();
                        d0Var = e0.W;
                        if (jQ >= Math.max(Math.min(gVarE0.H(str4, d0Var), AbilitySource.FREE), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)) {
                        }
                        str4 = str4;
                        rVar = new r(str4, str5, 0L, 0L, 0L, qVar.f35691d, 0L, null, null, null, null);
                        qVar2 = qVar;
                    } else {
                        q qVarA2 = qVar.a(j1Var, rVarZ.f35708f);
                        r rVarA2 = rVarZ.a(qVarA2.f35691d);
                        qVar2 = qVarA2;
                        rVar = rVarA2;
                    }
                    g0().a0("events", rVar);
                    h().x();
                    l0();
                    String str210 = qVar2.f35688a;
                    w8.z.e(str210);
                    w8.z.b(str210.equals(str4));
                    v9VarY = w9.Y();
                    v9VarY.A();
                    v9VarY.l();
                    if (!TextUtils.isEmpty(str4)) {
                        v9VarY.r(str4);
                    }
                    str6 = g4Var.f35549d;
                    if (!TextUtils.isEmpty(str6)) {
                        v9VarY.p(str6);
                    }
                    str7 = g4Var.f35548c;
                    if (!TextUtils.isEmpty(str7)) {
                        v9VarY.s(str7);
                    }
                    str8 = g4Var.Q;
                    if (!TextUtils.isEmpty(str8)) {
                        v9VarY.V(str8);
                    }
                    j = g4Var.F;
                    if (j != -2147483648L) {
                        v9VarY.O((int) j);
                    }
                    j10 = g4Var.f35550e;
                    v9VarY.t(j10);
                    if (!TextUtils.isEmpty(str21)) {
                        v9VarY.K(str21);
                    }
                    w8.z.h(str4);
                    v1 v1VarA2 = a(str4);
                    str9 = str8;
                    String str211 = g4Var.O;
                    v1VarJ = v1VarA2.j(v1.c(100, str211));
                    v9VarY.U(v1VarJ.f());
                    r4.a();
                    zK = e0().K(str4, e0.O0);
                    u1Var = u1.AD_STORAGE;
                    if (zK) {
                        k0();
                        if (e4.a0((String) e0.f35489q0.a(null), str4)) {
                            v9VarY.B(g4Var.V);
                            str10 = str21;
                            str11 = str7;
                            j13 = g4Var.W;
                            if (!v1VarJ.i(u1Var)) {
                                j13 = (j13 & (-2)) | 32;
                            }
                            if (j13 == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            v9VarY.X(z8);
                            if (j13 != 0) {
                                d9 d9VarA2 = e9.A();
                                if ((j13 & 1) != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                d9VarA2.i(z10);
                                if ((j13 & 2) != 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                d9VarA2.j(z11);
                                if ((j13 & 4) != 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                d9VarA2.l(z12);
                                if ((j13 & 8) != 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                d9VarA2.m(z13);
                                if ((j13 & 16) != 0) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                d9VarA2.n(z14);
                                if ((j13 & 32) != 0) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                d9VarA2.o(z15);
                                if ((j13 & 64) != 0) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                d9VarA2.p(z16);
                                v9VarY.C((e9) d9VarA2.f());
                            }
                        } else {
                            str10 = str21;
                            str11 = str7;
                        }
                    } else {
                        str10 = str21;
                        str11 = str7;
                    }
                    j11 = g4Var.f35551f;
                    if (j11 != 0) {
                        v9VarY.y(j11);
                    }
                    j12 = g4Var.M;
                    v9VarY.S(j12);
                    str12 = str10;
                    str13 = str11;
                    if (e0().K(null, e0.U0)) {
                        e0();
                        v9VarY.G(com.google.android.gms.internal.measurement.b3.a());
                    }
                    if (e0().K(null, e0.V0)) {
                        v9VarY.R(listQ);
                    }
                    v1VarJ2 = a(str4).j(v1.c(100, str211));
                    if (v1VarJ2.i(u1Var)) {
                        z2 = g4Var.J;
                        if (z2) {
                            pairB = this.E.B(g4Var, v1VarJ2);
                            if (TextUtils.isEmpty((CharSequence) pairB.first)) {
                                j12 = j12;
                            } else {
                                j12 = j12;
                            }
                        } else {
                            j12 = j12;
                        }
                    } else {
                        j12 = j12;
                    }
                    j1Var.p().z();
                    String str212 = Build.MODEL;
                    v9VarY.m();
                    j1Var.p().z();
                    String str213 = Build.VERSION.RELEASE;
                    v9VarY.c();
                    ((w9) v9VarY.f17106b).s0(str213);
                    v9VarY.o((int) j1Var.p().B());
                    v9VarY.n(j1Var.p().D());
                    v9VarY.W(g4Var.S);
                    if (j1Var.a()) {
                        v9VarY.q();
                        if (!TextUtils.isEmpty(null)) {
                            v9VarY.c();
                            ((w9) v9VarY.f17106b).V0(null);
                            throw null;
                        }
                    }
                    x0VarD1 = g0().D0(str4);
                    if (x0VarD1 == null) {
                        x0VarD1 = new x0(j1Var, str4);
                        z3Var = this;
                        x0VarD1.G(z3Var.o(v1VarJ2));
                        x0VarD1.L(g4Var.G);
                        x0VarD1.I(str12);
                        if (v1VarJ2.i(u1Var)) {
                            x0VarD1.J(z3Var.E.E(g4Var, v1VarJ2));
                        }
                        x0VarD1.e(0L);
                        x0VarD1.M(0L);
                        x0VarD1.N(0L);
                        x0VarD1.P(str13);
                        x0VarD1.R(j);
                        x0VarD1.S(str6);
                        x0VarD1.T(j10);
                        x0VarD1.a(j11);
                        x0VarD1.d(z17);
                        x0VarD1.c(j12);
                        i4 = 0;
                        z3Var.g0().E0(x0VarD1, false);
                    } else {
                        i4 = 0;
                        z3Var = this;
                    }
                    if (v1VarJ2.i(u1.ANALYTICS_STORAGE)) {
                        String strF2 = x0VarD1.F();
                        w8.z.h(strF2);
                        v9VarY.x(strF2);
                    }
                    if (!TextUtils.isEmpty(x0VarD1.K())) {
                        String strK2 = x0VarD1.K();
                        w8.z.h(strK2);
                        v9VarY.N(strK2);
                    }
                    listW0 = z3Var.g0().w0(str4);
                    i10 = i4;
                    while (i10 < listW0.size()) {
                        ea eaVarE2 = fa.E();
                        String str214 = ((d4) listW0.get(i10)).f35440c;
                        eaVarE2.c();
                        ((fa) eaVarE2.f17106b).G(str214);
                        long j111 = ((d4) listW0.get(i10)).f35441d;
                        eaVarE2.c();
                        ((fa) eaVarE2.f17106b).F(j111);
                        z3Var.j0().W(eaVarE2, ((d4) listW0.get(i10)).f35442e);
                        v9VarY.d0(eaVarE2);
                        if ("_sid".equals(((d4) listW0.get(i10)).f35440c)) {
                            h1 h1Var8 = x0VarD1.f35812a.C;
                            j1.l(h1Var8);
                            h1Var8.x();
                            if (x0VarD1.f35833w != 0) {
                                b4VarJ0 = z3Var.j0();
                                if (TextUtils.isEmpty(str9)) {
                                    str15 = str9;
                                    jI0 = 0;
                                } else {
                                    str15 = str9;
                                    jI0 = b4VarJ0.i0(str15.getBytes(StandardCharsets.UTF_8));
                                }
                                h1 h1Var9 = x0VarD1.f35812a.C;
                                j1.l(h1Var9);
                                h1Var9.x();
                                if (jI0 != x0VarD1.f35833w) {
                                    v9VarY.c();
                                    ((w9) v9VarY.f17106b).d1();
                                }
                            } else {
                                str15 = str9;
                            }
                        } else {
                            str15 = str9;
                        }
                        i10++;
                        str9 = str15;
                    }
                    mVarG2 = z3Var.g0();
                    w9 w9Var2 = (w9) v9VarY.f();
                    mVarG2.x();
                    mVarG2.y();
                    w8.z.e(w9Var2.t());
                    byte[] bArrA3 = w9Var2.a();
                    long jI2 = mVarG2.f35702b.j0().i0(bArrA3);
                    ContentValues contentValues3 = new ContentValues();
                    String str34 = str;
                    contentValues3.put(str34, w9Var2.t());
                    contentValues3.put("metadata_fingerprint", Long.valueOf(jI2));
                    contentValues3.put("metadata", bArrA3);
                    mVarG2.q0().insertWithOnConflict("raw_events_metadata", null, contentValues3, 4);
                    mVarG3 = z3Var.g0();
                    qVar3 = qVar2;
                    t tVar5 = qVar3.f35694g;
                    Objects.requireNonNull(tVar5);
                    it2 = tVar5.f35746a.keySet().iterator();
                    do {
                        if (!it2.hasNext()) {
                            d1 d1VarF2 = z3Var.f0();
                            String str35 = qVar3.f35688a;
                            zP = d1VarF2.P(str35, qVar3.f35689b);
                            j jVarF1 = z3Var.g0().F0(z3Var.d(), str35, false, false, false, false);
                            if (!zP) {
                                i11 = i4;
                                break;
                            } else {
                                i11 = i4;
                                break;
                            }
                        }
                    } while (!"_r".equals(it2.next()));
                    mVarG3.x();
                    mVarG3.y();
                    str14 = qVar3.f35688a;
                    w8.z.e(str14);
                    byte[] bArrA4 = mVarG3.f35702b.j0().Z(qVar3).a();
                    contentValues = new ContentValues();
                    contentValues.put(str34, str14);
                    contentValues.put(MediationMetaData.KEY_NAME, qVar3.f35689b);
                    contentValues.put("timestamp", Long.valueOf(qVar3.f35691d));
                    contentValues.put("metadata_fingerprint", Long.valueOf(jI2));
                    contentValues.put("data", bArrA4);
                    contentValues.put("realtime", Integer.valueOf(i11));
                    contentValues.put("elapsed_time", Long.valueOf(qVar3.f35692e));
                    if (mVarG3.q0().insert("raw_events", null, contentValues) == -1) {
                        ((j1) mVarG3.f20791a).c().B().f(t0.G(str14), "Failed to insert raw event (got -1). appId");
                    } else {
                        z3Var.K = 0L;
                    }
                    z3Var.g0().o0();
                    z3Var.g0().p0();
                    z3Var.N();
                    z3Var.c().F().f(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                    return;
                }
                if (jIntValue % 1000 == 1) {
                    c().B().g("Data loss. Too many events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35586b));
                }
                g0().o0();
                g0().p0();
            }
            str16 = "_fx";
            str2 = str23;
            str21 = str21;
            aVar = aVar2;
            str20 = str20;
            tVar = tVar;
            zY0 = e4.y0(str2);
            str3 = str2;
            zEquals = str20.equals(str3);
            k0();
            if (tVar == null) {
                length = 0;
            } else {
                it = tVar.f35746a.keySet().iterator();
                length = 0;
                while (it.hasNext()) {
                    objE = tVar.e(it.next());
                    if (objE instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objE).length;
                    }
                }
            }
            tVar2 = tVar;
            jVarG0 = g0().G0(d(), str17, length + 1, true, zY0, false, zEquals, false, false, false);
            long j112 = jVarG0.f35586b;
            e0();
            jIntValue = j112 - ((long) ((Integer) e0.f35478l.a(null)).intValue());
            if (jIntValue > 0) {
                if (zY0) {
                    long j113 = jVarG0.f35585a;
                    e0();
                    jIntValue2 = j113 - ((long) ((Integer) e0.f35482n.a(null)).intValue());
                    if (jIntValue2 > 0) {
                        if (jIntValue2 % 1000 == 1) {
                            c().B().g("Data loss. Too many public events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35585a));
                        }
                        k0();
                        e4.R(aVar, str17, 16, "_ev", uVarG.f35758a, 0);
                        g0().o0();
                    }
                }
                if (zEquals) {
                    jMax = jVarG0.f35588d - ((long) Math.max(0, Math.min(1000000, e0().H(str17, e0.f35480m))));
                    if (jMax > 0) {
                        if (jMax == 1) {
                            c().B().g("Too many error events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35588d));
                        }
                        g0().o0();
                    }
                }
                bundleH = tVar2.h();
                k0().Q(bundleH, "_o", uVarG.f35760c);
                if (k0().d0(str17, g4Var.X)) {
                    k0().Q(bundleH, "_dbg", 1L);
                    k0().Q(bundleH, "_r", 1L);
                }
                if ("_s".equals(str3)) {
                    obj = d4VarV0.f35442e;
                    if (obj instanceof Long) {
                        k0().Q(bundleH, "_sno", obj);
                    }
                }
                mVarG1 = g0();
                w8.z.e(str17);
                mVarG1.x();
                mVarG1.y();
                jDelete = mVarG1.q0().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str17, String.valueOf(Math.max(0, Math.min(1000000, ((j1) mVarG1.f20791a).f35597d.H(str17, e0.f35488q))))});
                if (jDelete > 0) {
                    c().D().g("Data lost. Too many events stored on disk, deleted. appId", t0.G(str17), Long.valueOf(jDelete));
                }
                j1Var = this.H;
                qVar = new q(j1Var, uVarG.f35760c, str17, uVarG.f35758a, uVarG.f35761d, uVarG.f35762e, 0L, bundleH);
                str4 = str17;
                m mVarG6 = g0();
                str5 = qVar.f35689b;
                rVarZ = mVarG6.Z("events", str4, str5);
                if (rVarZ == null) {
                    jQ = g0().Q(str4);
                    gVarE0 = e0();
                    gVarE0.getClass();
                    d0Var = e0.W;
                    if (jQ >= Math.max(Math.min(gVarE0.H(str4, d0Var), AbilitySource.FREE), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)) {
                    }
                    str4 = str4;
                    rVar = new r(str4, str5, 0L, 0L, 0L, qVar.f35691d, 0L, null, null, null, null);
                    qVar2 = qVar;
                } else {
                    q qVarA3 = qVar.a(j1Var, rVarZ.f35708f);
                    r rVarA3 = rVarZ.a(qVarA3.f35691d);
                    qVar2 = qVarA3;
                    rVar = rVarA3;
                }
                g0().a0("events", rVar);
                h().x();
                l0();
                String str215 = qVar2.f35688a;
                w8.z.e(str215);
                w8.z.b(str215.equals(str4));
                v9VarY = w9.Y();
                v9VarY.A();
                v9VarY.l();
                if (!TextUtils.isEmpty(str4)) {
                    v9VarY.r(str4);
                }
                str6 = g4Var.f35549d;
                if (!TextUtils.isEmpty(str6)) {
                    v9VarY.p(str6);
                }
                str7 = g4Var.f35548c;
                if (!TextUtils.isEmpty(str7)) {
                    v9VarY.s(str7);
                }
                str8 = g4Var.Q;
                if (!TextUtils.isEmpty(str8)) {
                    v9VarY.V(str8);
                }
                j = g4Var.F;
                if (j != -2147483648L) {
                    v9VarY.O((int) j);
                }
                j10 = g4Var.f35550e;
                v9VarY.t(j10);
                if (!TextUtils.isEmpty(str21)) {
                    v9VarY.K(str21);
                }
                w8.z.h(str4);
                v1 v1VarA3 = a(str4);
                str9 = str8;
                String str216 = g4Var.O;
                v1VarJ = v1VarA3.j(v1.c(100, str216));
                v9VarY.U(v1VarJ.f());
                r4.a();
                zK = e0().K(str4, e0.O0);
                u1Var = u1.AD_STORAGE;
                if (zK) {
                    k0();
                    if (e4.a0((String) e0.f35489q0.a(null), str4)) {
                        v9VarY.B(g4Var.V);
                        str10 = str21;
                        str11 = str7;
                        j13 = g4Var.W;
                        if (!v1VarJ.i(u1Var)) {
                            j13 = (j13 & (-2)) | 32;
                        }
                        if (j13 == 1) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        v9VarY.X(z8);
                        if (j13 != 0) {
                            d9 d9VarA3 = e9.A();
                            if ((j13 & 1) != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            d9VarA3.i(z10);
                            if ((j13 & 2) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            d9VarA3.j(z11);
                            if ((j13 & 4) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            d9VarA3.l(z12);
                            if ((j13 & 8) != 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            d9VarA3.m(z13);
                            if ((j13 & 16) != 0) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            d9VarA3.n(z14);
                            if ((j13 & 32) != 0) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            d9VarA3.o(z15);
                            if ((j13 & 64) != 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            d9VarA3.p(z16);
                            v9VarY.C((e9) d9VarA3.f());
                        }
                    } else {
                        str10 = str21;
                        str11 = str7;
                    }
                } else {
                    str10 = str21;
                    str11 = str7;
                }
                j11 = g4Var.f35551f;
                if (j11 != 0) {
                    v9VarY.y(j11);
                }
                j12 = g4Var.M;
                v9VarY.S(j12);
                str12 = str10;
                str13 = str11;
                if (e0().K(null, e0.U0)) {
                    e0();
                    v9VarY.G(com.google.android.gms.internal.measurement.b3.a());
                }
                if (e0().K(null, e0.V0)) {
                    v9VarY.R(listQ);
                }
                v1VarJ2 = a(str4).j(v1.c(100, str216));
                if (v1VarJ2.i(u1Var)) {
                    z2 = g4Var.J;
                    if (z2) {
                        pairB = this.E.B(g4Var, v1VarJ2);
                        if (TextUtils.isEmpty((CharSequence) pairB.first)) {
                            j12 = j12;
                        } else {
                            j12 = j12;
                        }
                    } else {
                        j12 = j12;
                    }
                } else {
                    j12 = j12;
                }
                j1Var.p().z();
                String str217 = Build.MODEL;
                v9VarY.m();
                j1Var.p().z();
                String str218 = Build.VERSION.RELEASE;
                v9VarY.c();
                ((w9) v9VarY.f17106b).s0(str218);
                v9VarY.o((int) j1Var.p().B());
                v9VarY.n(j1Var.p().D());
                v9VarY.W(g4Var.S);
                if (j1Var.a()) {
                    v9VarY.q();
                    if (!TextUtils.isEmpty(null)) {
                        v9VarY.c();
                        ((w9) v9VarY.f17106b).V0(null);
                        throw null;
                    }
                }
                x0VarD1 = g0().D0(str4);
                if (x0VarD1 == null) {
                    x0VarD1 = new x0(j1Var, str4);
                    z3Var = this;
                    x0VarD1.G(z3Var.o(v1VarJ2));
                    x0VarD1.L(g4Var.G);
                    x0VarD1.I(str12);
                    if (v1VarJ2.i(u1Var)) {
                        x0VarD1.J(z3Var.E.E(g4Var, v1VarJ2));
                    }
                    x0VarD1.e(0L);
                    x0VarD1.M(0L);
                    x0VarD1.N(0L);
                    x0VarD1.P(str13);
                    x0VarD1.R(j);
                    x0VarD1.S(str6);
                    x0VarD1.T(j10);
                    x0VarD1.a(j11);
                    x0VarD1.d(z17);
                    x0VarD1.c(j12);
                    i4 = 0;
                    z3Var.g0().E0(x0VarD1, false);
                } else {
                    i4 = 0;
                    z3Var = this;
                }
                if (v1VarJ2.i(u1.ANALYTICS_STORAGE)) {
                    String strF3 = x0VarD1.F();
                    w8.z.h(strF3);
                    v9VarY.x(strF3);
                }
                if (!TextUtils.isEmpty(x0VarD1.K())) {
                    String strK3 = x0VarD1.K();
                    w8.z.h(strK3);
                    v9VarY.N(strK3);
                }
                listW0 = z3Var.g0().w0(str4);
                i10 = i4;
                while (i10 < listW0.size()) {
                    ea eaVarE3 = fa.E();
                    String str219 = ((d4) listW0.get(i10)).f35440c;
                    eaVarE3.c();
                    ((fa) eaVarE3.f17106b).G(str219);
                    long j114 = ((d4) listW0.get(i10)).f35441d;
                    eaVarE3.c();
                    ((fa) eaVarE3.f17106b).F(j114);
                    z3Var.j0().W(eaVarE3, ((d4) listW0.get(i10)).f35442e);
                    v9VarY.d0(eaVarE3);
                    if ("_sid".equals(((d4) listW0.get(i10)).f35440c)) {
                        h1 h1Var10 = x0VarD1.f35812a.C;
                        j1.l(h1Var10);
                        h1Var10.x();
                        if (x0VarD1.f35833w != 0) {
                            b4VarJ0 = z3Var.j0();
                            if (TextUtils.isEmpty(str9)) {
                                str15 = str9;
                                jI0 = 0;
                            } else {
                                str15 = str9;
                                jI0 = b4VarJ0.i0(str15.getBytes(StandardCharsets.UTF_8));
                            }
                            h1 h1Var11 = x0VarD1.f35812a.C;
                            j1.l(h1Var11);
                            h1Var11.x();
                            if (jI0 != x0VarD1.f35833w) {
                                v9VarY.c();
                                ((w9) v9VarY.f17106b).d1();
                            }
                        } else {
                            str15 = str9;
                        }
                    } else {
                        str15 = str9;
                    }
                    i10++;
                    str9 = str15;
                }
                mVarG2 = z3Var.g0();
                w9 w9Var3 = (w9) v9VarY.f();
                mVarG2.x();
                mVarG2.y();
                w8.z.e(w9Var3.t());
                byte[] bArrA5 = w9Var3.a();
                long jI3 = mVarG2.f35702b.j0().i0(bArrA5);
                ContentValues contentValues4 = new ContentValues();
                String str36 = str;
                contentValues4.put(str36, w9Var3.t());
                contentValues4.put("metadata_fingerprint", Long.valueOf(jI3));
                contentValues4.put("metadata", bArrA5);
                mVarG2.q0().insertWithOnConflict("raw_events_metadata", null, contentValues4, 4);
                mVarG3 = z3Var.g0();
                qVar3 = qVar2;
                t tVar6 = qVar3.f35694g;
                Objects.requireNonNull(tVar6);
                it2 = tVar6.f35746a.keySet().iterator();
                do {
                    if (!it2.hasNext()) {
                        d1 d1VarF3 = z3Var.f0();
                        String str37 = qVar3.f35688a;
                        zP = d1VarF3.P(str37, qVar3.f35689b);
                        j jVarF2 = z3Var.g0().F0(z3Var.d(), str37, false, false, false, false);
                        if (!zP) {
                            i11 = i4;
                            break;
                        } else {
                            i11 = i4;
                            break;
                        }
                    }
                } while (!"_r".equals(it2.next()));
                mVarG3.x();
                mVarG3.y();
                str14 = qVar3.f35688a;
                w8.z.e(str14);
                byte[] bArrA6 = mVarG3.f35702b.j0().Z(qVar3).a();
                contentValues = new ContentValues();
                contentValues.put(str36, str14);
                contentValues.put(MediationMetaData.KEY_NAME, qVar3.f35689b);
                contentValues.put("timestamp", Long.valueOf(qVar3.f35691d));
                contentValues.put("metadata_fingerprint", Long.valueOf(jI3));
                contentValues.put("data", bArrA6);
                contentValues.put("realtime", Integer.valueOf(i11));
                contentValues.put("elapsed_time", Long.valueOf(qVar3.f35692e));
                if (mVarG3.q0().insert("raw_events", null, contentValues) == -1) {
                    ((j1) mVarG3.f20791a).c().B().f(t0.G(str14), "Failed to insert raw event (got -1). appId");
                } else {
                    z3Var.K = 0L;
                }
                z3Var.g0().o0();
                z3Var.g0().p0();
                z3Var.N();
                z3Var.c().F().f(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                return;
            }
            if (jIntValue % 1000 == 1) {
                c().B().g("Data loss. Too many events logged. appId, count", t0.G(str17), Long.valueOf(jVarG0.f35586b));
            }
            g0().o0();
            g0().p0();
        } catch (Throwable th4) {
            th = th4;
            z3Var = this;
            z3Var.g0().p0();
            throw th;
        }
    }

    public final void l0() {
        if (!this.I.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final void m(x0 x0Var, v9 v9Var) {
        oj.a aVar;
        fa faVar;
        h hVar;
        h().x();
        l0();
        String strF0 = ((w9) v9Var.f17106b).F0();
        EnumMap enumMap = new EnumMap(u1.class);
        int length = strF0.length();
        int length2 = u1.values().length;
        h hVar2 = h.UNSET;
        int i4 = 0;
        if (length < length2 || strF0.charAt(0) != '1') {
            aVar = new oj.a(16, (byte) 0);
        } else {
            u1[] u1VarArrValues = u1.values();
            int length3 = u1VarArrValues.length;
            int i10 = 0;
            int i11 = 1;
            while (i10 < length3) {
                u1 u1Var = u1VarArrValues[i10];
                int i12 = i11 + 1;
                char cCharAt = strF0.charAt(i11);
                h[] hVarArrValues = h.values();
                int length4 = hVarArrValues.length;
                int i13 = i4;
                while (true) {
                    if (i13 >= length4) {
                        hVar = hVar2;
                        break;
                    }
                    hVar = hVarArrValues[i13];
                    if (hVar.f35557a == cCharAt) {
                        break;
                    } else {
                        i13++;
                    }
                }
                enumMap.put(u1Var, hVar);
                i10++;
                i11 = i12;
                i4 = 0;
            }
            aVar = new oj.a(enumMap);
        }
        String strE = x0Var.E();
        h().x();
        l0();
        v1 v1VarA = a(strE);
        EnumMap enumMap2 = v1VarA.f35782a;
        u1 u1Var2 = u1.AD_STORAGE;
        s1 s1Var = (s1) enumMap2.get(u1Var2);
        s1 s1Var2 = s1.UNINITIALIZED;
        if (s1Var == null) {
            s1Var = s1Var2;
        }
        int i14 = v1VarA.f35783b;
        int iOrdinal = s1Var.ordinal();
        h hVar3 = h.REMOTE_ENFORCED_DEFAULT;
        h hVar4 = h.FAILSAFE;
        if (iOrdinal == 1) {
            aVar.t(u1Var2, hVar3);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            aVar.r(u1Var2, i14);
        } else {
            aVar.t(u1Var2, hVar4);
        }
        u1 u1Var3 = u1.ANALYTICS_STORAGE;
        s1 s1Var3 = (s1) enumMap2.get(u1Var3);
        if (s1Var3 != null) {
            s1Var2 = s1Var3;
        }
        int iOrdinal2 = s1Var2.ordinal();
        if (iOrdinal2 == 1) {
            aVar.t(u1Var3, hVar3);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            aVar.r(u1Var3, i14);
        } else {
            aVar.t(u1Var3, hVar4);
        }
        String strE2 = x0Var.E();
        h().x();
        l0();
        o oVarQ0 = q0(strE2, o0(strE2), a(strE2), aVar);
        String str = oVarQ0.f35657d;
        Boolean bool = oVarQ0.f35656c;
        w8.z.h(bool);
        boolean zBooleanValue = bool.booleanValue();
        v9Var.c();
        ((w9) v9Var.f17106b).j1(zBooleanValue);
        if (!TextUtils.isEmpty(str)) {
            v9Var.c();
            ((w9) v9Var.f17106b).k1(str);
        }
        h().x();
        l0();
        Iterator it = Collections.unmodifiableList(((w9) v9Var.f17106b).Z1()).iterator();
        do {
            if (!it.hasNext()) {
                faVar = null;
                break;
            }
            faVar = (fa) it.next();
        } while (!"_npa".equals(faVar.v()));
        if (faVar != null) {
            EnumMap enumMap3 = (EnumMap) aVar.f28842b;
            u1 u1Var4 = u1.AD_PERSONALIZATION;
            h hVar5 = (h) enumMap3.get(u1Var4);
            if (hVar5 == null) {
                hVar5 = hVar2;
            }
            if (hVar5 == hVar2) {
                m mVar = this.f35878c;
                T(mVar);
                d4 d4VarV0 = mVar.v0(x0Var.E(), "_npa");
                h hVar6 = h.MANIFEST;
                h hVar7 = h.API;
                if (d4VarV0 != null) {
                    String str2 = d4VarV0.f35439b;
                    if ("tcf".equals(str2)) {
                        aVar.t(u1Var4, h.TCF);
                    } else if ("app".equals(str2)) {
                        aVar.t(u1Var4, hVar7);
                    } else {
                        aVar.t(u1Var4, hVar6);
                    }
                } else {
                    Boolean boolX = x0Var.x();
                    if (boolX == null || ((boolX.booleanValue() && faVar.z() != 1) || !(boolX.booleanValue() || faVar.z() == 0))) {
                        aVar.t(u1Var4, hVar7);
                    } else {
                        aVar.t(u1Var4, hVar6);
                    }
                }
            }
        } else {
            int iF = F(x0Var.E(), aVar);
            ea eaVarE = fa.E();
            eaVarE.c();
            ((fa) eaVarE.f17106b).G("_npa");
            f().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            eaVarE.c();
            ((fa) eaVarE.f17106b).F(jCurrentTimeMillis);
            eaVarE.c();
            ((fa) eaVarE.f17106b).J(iF);
            fa faVar2 = (fa) eaVarE.f();
            v9Var.c();
            ((w9) v9Var.f17106b).h0(faVar2);
            c().J.g("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(iF));
        }
        String string = aVar.toString();
        v9Var.c();
        ((w9) v9Var.f17106b).i1(string);
        String strE3 = x0Var.E();
        d1 d1Var = this.f35874a;
        d1Var.x();
        d1Var.E(strE3);
        n8 n8VarV = d1Var.V(strE3);
        boolean z2 = n8VarV == null || !n8VarV.w() || n8VarV.x();
        List listY = v9Var.Y();
        for (int i15 = 0; i15 < listY.size(); i15++) {
            if ("_tcf".equals(((o9) listY.get(i15)).y())) {
                n9 n9Var = (n9) ((o9) listY.get(i15)).k();
                List listI = n9Var.i();
                for (int i16 = 0; i16 < listI.size(); i16++) {
                    if ("_tcfd".equals(((r9) listI.get(i16)).u())) {
                        String strW = ((r9) listI.get(i16)).w();
                        if (z2 && strW.length() > 4) {
                            char[] charArray = strW.toCharArray();
                            int i17 = 1;
                            while (true) {
                                if (i17 >= 64) {
                                    i17 = 0;
                                    break;
                                } else if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i17)) {
                                    break;
                                } else {
                                    i17++;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i17 | 1);
                            strW = String.valueOf(charArray);
                        }
                        q9 q9VarF = r9.F();
                        q9VarF.i("_tcfd");
                        q9VarF.j(strW);
                        n9Var.c();
                        ((o9) n9Var.f17106b).K(i16, (r9) q9VarF.f());
                        break;
                    }
                }
                v9Var.a0(i15, n9Var);
                return;
            }
        }
    }

    public final void m0(g4 g4Var) {
        h().x();
        l0();
        String str = g4Var.f35544a;
        w8.z.e(str);
        v1 v1VarC = v1.c(g4Var.T, g4Var.O);
        a(str);
        c().J.g("Setting storage consent for package", str, v1VarC);
        h().x();
        l0();
        this.X.put(str, v1VarC);
        m mVar = this.f35878c;
        T(mVar);
        mVar.f0(str, v1VarC);
    }

    public final void n(x0 x0Var, v9 v9Var) {
        Serializable serializableR;
        h().x();
        l0();
        y8 y8VarY = b9.Y();
        j1 j1Var = x0Var.f35812a;
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.x();
        byte[] bArr = x0Var.H;
        if (bArr != null) {
            try {
                y8VarY = (y8) b4.k0(y8VarY, bArr);
            } catch (com.google.android.gms.internal.measurement.r1 unused) {
                c().E.f(t0.G(x0Var.E()), "Failed to parse locally stored ad campaign info. appId");
            }
        }
        Iterator it = v9Var.Y().iterator();
        while (it.hasNext()) {
            o9 o9Var = (o9) it.next();
            if (o9Var.y().equals("_cmp")) {
                r9 r9VarJ = b4.J(o9Var, "gclid");
                Serializable serializableR2 = r9VarJ == null ? null : b4.R(r9VarJ);
                if (serializableR2 == null) {
                    serializableR2 = "";
                }
                String str = (String) serializableR2;
                r9 r9VarJ2 = b4.J(o9Var, "gbraid");
                Serializable serializableR3 = r9VarJ2 == null ? null : b4.R(r9VarJ2);
                if (serializableR3 == null) {
                    serializableR3 = "";
                }
                String str2 = (String) serializableR3;
                r9 r9VarJ3 = b4.J(o9Var, "gad_source");
                Serializable serializableR4 = r9VarJ3 == null ? null : b4.R(r9VarJ3);
                if (serializableR4 == null) {
                    serializableR4 = "";
                }
                String str3 = (String) serializableR4;
                r9 r9VarJ4 = b4.J(o9Var, "deep_link_url");
                Serializable serializableR5 = r9VarJ4 == null ? null : b4.R(r9VarJ4);
                String str4 = (String) (serializableR5 != null ? serializableR5 : "");
                String[] strArrSplit = ((String) e0.f35454b1.a(null)).split(",");
                j0();
                HashMap map = new HashMap();
                for (r9 r9Var : o9Var.v()) {
                    Iterator it2 = it;
                    if (Arrays.asList(strArrSplit).contains(r9Var.u()) && (serializableR = b4.R(r9Var)) != null) {
                        map.put(r9Var.u(), serializableR);
                    }
                    it = it2;
                }
                Iterator it3 = it;
                if (!map.isEmpty()) {
                    r9 r9VarJ5 = b4.J(o9Var, "click_timestamp");
                    Serializable serializableR6 = r9VarJ5 == null ? null : b4.R(r9VarJ5);
                    long jLongValue = ((Long) (serializableR6 != null ? serializableR6 : 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = o9Var.A();
                    }
                    long j = jLongValue;
                    r9 r9VarJ6 = b4.J(o9Var, "_cis");
                    if ("referrer API v2".equals(r9VarJ6 == null ? null : b4.R(r9VarJ6))) {
                        if (j > ((b9) y8VarY.f17106b).V()) {
                            if (str.isEmpty()) {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).w();
                            } else {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).v(str);
                            }
                            if (str2.isEmpty()) {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).y();
                            } else {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).x(str2);
                            }
                            if (str3.isEmpty()) {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).A();
                            } else {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).z(str3);
                            }
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).B(j);
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).D().clear();
                            HashMap mapG = G(o9Var);
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).D().putAll(mapG);
                        }
                    } else if (j > ((b9) y8VarY.f17106b).N()) {
                        if (str.isEmpty()) {
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).b0();
                        } else {
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).a0(str);
                        }
                        if (str2.isEmpty()) {
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).d0();
                        } else {
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).c0(str2);
                        }
                        if (str3.isEmpty()) {
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).t();
                        } else {
                            y8VarY.c();
                            ((b9) y8VarY.f17106b).e0(str3);
                        }
                        if (e0().K(null, e0.f35451a1)) {
                            if (str4.isEmpty()) {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).F();
                            } else {
                                y8VarY.c();
                                ((b9) y8VarY.f17106b).E(str4);
                            }
                        }
                        y8VarY.c();
                        ((b9) y8VarY.f17106b).u(j);
                        y8VarY.c();
                        ((b9) y8VarY.f17106b).C().clear();
                        HashMap mapG2 = G(o9Var);
                        y8VarY.c();
                        ((b9) y8VarY.f17106b).C().putAll(mapG2);
                    }
                }
                it = it3;
            }
        }
        if (!((b9) y8VarY.f()).equals(b9.Z())) {
            b9 b9Var = (b9) y8VarY.f();
            v9Var.c();
            ((w9) v9Var.f17106b).o1(b9Var);
        }
        byte[] bArrA = ((b9) y8VarY.f()).a();
        h1 h1Var2 = j1Var.C;
        j1.l(h1Var2);
        h1Var2.x();
        x0Var.R |= x0Var.H != bArrA;
        x0Var.H = bArrA;
        if (x0Var.o()) {
            m mVar = this.f35878c;
            T(mVar);
            mVar.E0(x0Var, false);
        }
        if (e0().K(null, e0.f35451a1)) {
            for (int i4 = 0; i4 < v9Var.Z(); i4++) {
                o9 o9VarY1 = ((w9) v9Var.f17106b).Y1(i4);
                if ("_cmp".equals(o9VarY1.y())) {
                    n9 n9Var = (n9) o9VarY1.k();
                    List listI = n9Var.i();
                    for (int i10 = 0; i10 < listI.size(); i10++) {
                        if ("deep_link_url".equals(((r9) listI.get(i10)).u())) {
                            n9Var.o(i10);
                            v9Var.a0(i4, n9Var);
                            break;
                        }
                    }
                }
            }
        }
        if (e0().K(null, e0.Z0)) {
            m mVar2 = this.f35878c;
            T(mVar2);
            mVar2.t0(x0Var.E(), "_lgclid");
        }
    }

    public final void n0(g4 g4Var) {
        h().x();
        l0();
        String str = g4Var.f35544a;
        w8.z.e(str);
        o oVarB = o.b(g4Var.U);
        c().J.g("Setting DMA consent for package", str, oVarB);
        h().x();
        l0();
        s1 s1VarA = o.c(100, p0(str)).a();
        this.Y.put(str, oVarB);
        m mVar = this.f35878c;
        T(mVar);
        w8.z.h(str);
        w8.z.h(oVarB);
        mVar.x();
        mVar.y();
        v1 v1VarT = mVar.T(str);
        v1 v1Var = v1.f35781c;
        if (v1VarT == v1Var) {
            mVar.f0(str, v1Var);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", oVarB.f35655b);
        mVar.Y(contentValues);
        s1 s1VarA2 = o.c(100, p0(str)).a();
        h().x();
        l0();
        s1 s1Var = s1.GRANTED;
        s1 s1Var2 = s1.DENIED;
        boolean z2 = s1VarA == s1Var2 && s1VarA2 == s1Var;
        boolean z8 = s1VarA == s1Var && s1VarA2 == s1Var2;
        if (z2 || z8) {
            c().J.f(str, "Generated _dcu event for");
            Bundle bundle = new Bundle();
            m mVar2 = this.f35878c;
            T(mVar2);
            if (mVar2.F0(d(), str, false, false, false, false).f35590f < e0().H(str, e0.f35479l0)) {
                bundle.putLong("_r", 1L);
                m mVar3 = this.f35878c;
                T(mVar3);
                c().J.g("_dcu realtime event count", str, Long.valueOf(mVar3.F0(d(), str, false, false, true, false).f35590f));
            }
            this.f35885f0.w(str, bundle, "_dcu");
        }
    }

    public final String o(v1 v1Var) {
        if (!v1Var.i(u1.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        k0().x0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final o o0(String str) {
        h().x();
        l0();
        HashMap map = this.Y;
        o oVar = (o) map.get(str);
        if (oVar != null) {
            return oVar;
        }
        m mVar = this.f35878c;
        T(mVar);
        w8.z.h(str);
        mVar.x();
        mVar.y();
        o oVarB = o.b(mVar.X("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        map.put(str, oVarB);
        return oVarB;
    }

    public final void p(ArrayList arrayList) {
        w8.z.b(!arrayList.isEmpty());
        if (this.U != null) {
            c().f35750f.e("Set uploading progress before finishing the previous upload");
        } else {
            this.U = new ArrayList(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    public final Bundle p0(String str) {
        h().x();
        l0();
        d1 d1Var = this.f35874a;
        T(d1Var);
        if (d1Var.V(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        v1 v1VarA = a(str);
        Bundle bundle2 = new Bundle();
        Iterator it = v1VarA.f35782a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iOrdinal = ((s1) entry.getValue()).ordinal();
            String str2 = iOrdinal != 2 ? iOrdinal != 3 ? null : "granted" : "denied";
            if (str2 != null) {
                bundle2.putString(((u1) entry.getKey()).f35768a, str2);
            }
        }
        bundle.putAll(bundle2);
        o oVarQ0 = q0(str, o0(str), v1VarA, new oj.a(16, (byte) 0));
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : oVarQ0.f35658e.entrySet()) {
            int iOrdinal2 = ((s1) entry2.getValue()).ordinal();
            String str3 = iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : "granted" : "denied";
            if (str3 != null) {
                bundle3.putString(((u1) entry2.getKey()).f35768a, str3);
            }
        }
        Boolean bool = oVarQ0.f35656c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = oVarQ0.f35657d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        m mVar = this.f35878c;
        T(mVar);
        d4 d4VarV0 = mVar.v0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (d4VarV0 != null ? d4VarV0.f35442e.equals(1L) : F(str, new oj.a(16, (byte) 0))) ? "granted" : "denied");
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01ab A[Catch: all -> 0x0028, TryCatch #4 {all -> 0x0028, blocks: (B:3:0x000e, B:5:0x001b, B:8:0x002b, B:10:0x0031, B:11:0x003e, B:13:0x0046, B:14:0x004b, B:16:0x0056, B:17:0x0063, B:19:0x006e, B:20:0x007e, B:22:0x00a8, B:24:0x00ae, B:25:0x00b1, B:27:0x00ca, B:28:0x00df, B:30:0x00f0, B:32:0x00f6, B:35:0x010b, B:45:0x012a, B:47:0x012f, B:48:0x0132, B:49:0x0133, B:50:0x0138, B:55:0x017d, B:71:0x01a5, B:73:0x01ab, B:75:0x01b6, B:79:0x01c1, B:80:0x01c4, B:33:0x00fb, B:37:0x010f, B:42:0x0117), top: B:91:0x000e, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b6 A[Catch: all -> 0x0028, TRY_LEAVE, TryCatch #4 {all -> 0x0028, blocks: (B:3:0x000e, B:5:0x001b, B:8:0x002b, B:10:0x0031, B:11:0x003e, B:13:0x0046, B:14:0x004b, B:16:0x0056, B:17:0x0063, B:19:0x006e, B:20:0x007e, B:22:0x00a8, B:24:0x00ae, B:25:0x00b1, B:27:0x00ca, B:28:0x00df, B:30:0x00f0, B:32:0x00f6, B:35:0x010b, B:45:0x012a, B:47:0x012f, B:48:0x0132, B:49:0x0133, B:50:0x0138, B:55:0x017d, B:71:0x01a5, B:73:0x01ab, B:75:0x01b6, B:79:0x01c1, B:80:0x01c4, B:33:0x00fb, B:37:0x010f, B:42:0x0117), top: B:91:0x000e, inners: #1 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [x9.z3] */
    /* JADX WARN: Type inference failed for: r1v12, types: [long] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v25, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void q() {
        SQLiteException e10;
        x0 x0VarD0;
        h().x();
        l0();
        this.R = true;
        try {
            j1 j1Var = this.H;
            j1Var.getClass();
            Boolean bool = j1Var.o().f35412e;
            if (bool == null) {
                c().E.e("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                c().f35750f.e("Upload called in the client side when service should be used");
            } else if (this.K > 0) {
                N();
            } else {
                h().x();
                if (this.U != null) {
                    c().J.e("Uploading requested multiple times");
                } else {
                    w0 w0Var = this.f35876b;
                    T(w0Var);
                    if (w0Var.B()) {
                        f().getClass();
                        ?? CurrentTimeMillis = System.currentTimeMillis();
                        ?? r7 = 0;
                        cursorRawQuery = null;
                        Cursor cursorRawQuery = null;
                        string = null;
                        string = null;
                        String string = null;
                        int iH = e0().H(null, e0.h0);
                        e0();
                        long jLongValue = CurrentTimeMillis - ((Long) e0.f35461e.a(null)).longValue();
                        for (int i4 = 0; i4 < iH && I(jLongValue, null); i4++) {
                        }
                        r4.a();
                        h().x();
                        H();
                        long jA = this.E.D.a();
                        if (jA != 0) {
                            c().I.f(Long.valueOf(Math.abs(CurrentTimeMillis - jA)), "Uploading events. Elapsed time since last upload attempt (ms)");
                        }
                        m mVar = this.f35878c;
                        T(mVar);
                        String strG = mVar.G();
                        long j = -1;
                        if (TextUtils.isEmpty(strG)) {
                            try {
                                this.W = -1L;
                                m mVar2 = this.f35878c;
                                T(mVar2);
                                e0();
                                long jLongValue2 = CurrentTimeMillis - ((Long) e0.f35461e.a(null)).longValue();
                                mVar2.x();
                                mVar2.y();
                                try {
                                    CurrentTimeMillis = mVar2.q0().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jLongValue2)});
                                    try {
                                        if (CurrentTimeMillis.moveToFirst()) {
                                            string = CurrentTimeMillis.getString(0);
                                        } else {
                                            t0 t0Var = ((j1) mVar2.f20791a).f35599f;
                                            j1.l(t0Var);
                                            t0Var.J.e("No expired configs for apps with pending events");
                                        }
                                    } catch (SQLiteException e11) {
                                        e10 = e11;
                                        t0 t0Var2 = ((j1) mVar2.f20791a).f35599f;
                                        j1.l(t0Var2);
                                        t0Var2.f35750f.f(e10, "Error selecting expired configs");
                                        if (CurrentTimeMillis != 0) {
                                        }
                                        if (!TextUtils.isEmpty(string)) {
                                            m mVar3 = this.f35878c;
                                            T(mVar3);
                                            x0VarD0 = mVar3.D0(string);
                                            if (x0VarD0 != null) {
                                                A(x0VarD0);
                                            }
                                        }
                                        this.R = false;
                                        O();
                                    }
                                } catch (SQLiteException e12) {
                                    e10 = e12;
                                    CurrentTimeMillis = 0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (r7 != 0) {
                                        r7.close();
                                    }
                                    throw th;
                                }
                                CurrentTimeMillis.close();
                                if (!TextUtils.isEmpty(string)) {
                                    m mVar4 = this.f35878c;
                                    T(mVar4);
                                    x0VarD0 = mVar4.D0(string);
                                    if (x0VarD0 != null) {
                                        A(x0VarD0);
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                r7 = CurrentTimeMillis;
                            }
                        } else {
                            if (this.W == -1) {
                                m mVar5 = this.f35878c;
                                T(mVar5);
                                try {
                                    try {
                                        cursorRawQuery = mVar5.q0().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        if (cursorRawQuery.moveToFirst()) {
                                            j = cursorRawQuery.getLong(0);
                                        }
                                    } catch (Throwable th4) {
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        throw th4;
                                    }
                                } catch (SQLiteException e13) {
                                    t0 t0Var3 = ((j1) mVar5.f20791a).f35599f;
                                    j1.l(t0Var3);
                                    t0Var3.f35750f.f(e13, "Error querying raw events");
                                    if (cursorRawQuery != null) {
                                    }
                                    this.W = j;
                                    r(CurrentTimeMillis, strG);
                                    this.R = false;
                                    O();
                                }
                                cursorRawQuery.close();
                                this.W = j;
                            }
                            r(CurrentTimeMillis, strG);
                        }
                    } else {
                        c().J.e("Network not connected, ignoring upload request");
                        N();
                    }
                }
            }
            this.R = false;
            O();
        } catch (Throwable th5) {
            this.R = false;
            O();
            throw th5;
        }
    }

    public final o q0(String str, o oVar, v1 v1Var, oj.a aVar) {
        u1 u1VarK;
        s1 s1VarB;
        d1 d1Var = this.f35874a;
        T(d1Var);
        n8 n8VarV = d1Var.V(str);
        int i4 = 90;
        s1 s1Var = s1.DENIED;
        u1 u1Var = u1.AD_USER_DATA;
        if (n8VarV == null) {
            if (oVar.a() == s1Var) {
                i4 = oVar.f35654a;
                aVar.r(u1Var, i4);
            } else {
                aVar.t(u1Var, h.FAILSAFE);
            }
            return new o(Boolean.FALSE, i4, Boolean.TRUE, "-");
        }
        s1 s1VarA = oVar.a();
        s1 s1Var2 = s1.GRANTED;
        if (s1VarA == s1Var2 || s1VarA == s1Var) {
            i4 = oVar.f35654a;
            aVar.r(u1Var, i4);
        } else {
            s1 s1Var3 = s1.POLICY;
            s1 s1Var4 = s1.UNINITIALIZED;
            if (s1VarA != s1Var3 || (s1VarB = d1Var.B(str, u1Var)) == s1Var4) {
                d1Var.x();
                d1Var.E(str);
                n8 n8VarV2 = d1Var.V(str);
                if (n8VarV2 != null) {
                    Iterator it = n8VarV2.u().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            u1VarK = null;
                            break;
                        }
                        l8 l8Var = (l8) it.next();
                        if (u1Var == d1.K(l8Var.t())) {
                            u1VarK = d1.K(l8Var.u());
                            break;
                        }
                    }
                } else {
                    u1VarK = null;
                    break;
                }
                EnumMap enumMap = v1Var.f35782a;
                u1 u1Var2 = u1.AD_STORAGE;
                s1 s1Var5 = (s1) enumMap.get(u1Var2);
                if (s1Var5 != null) {
                    s1Var4 = s1Var5;
                }
                boolean z2 = s1Var4 == s1Var2 || s1Var4 == s1Var;
                if (u1VarK == u1Var2 && z2) {
                    aVar.t(u1Var, h.REMOTE_DELEGATION);
                    s1VarA = s1Var4;
                } else {
                    aVar.t(u1Var, h.REMOTE_DEFAULT);
                    s1VarA = true != d1Var.U(str, u1Var) ? s1Var : s1Var2;
                }
            } else {
                aVar.t(u1Var, h.REMOTE_ENFORCED_DEFAULT);
                s1VarA = s1VarB;
            }
        }
        d1Var.x();
        d1Var.E(str);
        n8 n8VarV3 = d1Var.V(str);
        boolean z8 = n8VarV3 == null || !n8VarV3.w() || n8VarV3.x();
        T(d1Var);
        d1Var.x();
        d1Var.E(str);
        TreeSet treeSet = new TreeSet();
        n8 n8VarV4 = d1Var.V(str);
        if (n8VarV4 != null) {
            Iterator it2 = n8VarV4.v().iterator();
            while (it2.hasNext()) {
                treeSet.add(((m8) it2.next()).t());
            }
        }
        if (s1VarA == s1Var || treeSet.isEmpty()) {
            return new o(Boolean.FALSE, i4, Boolean.valueOf(z8), "-");
        }
        return new o(Boolean.TRUE, i4, Boolean.valueOf(z8), z8 ? TextUtils.join("", treeSet) : "");
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0231  */
    /* JADX WARN: Code duplicated, block: B:115:0x024a  */
    /* JADX WARN: Code duplicated, block: B:117:0x025a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0266  */
    /* JADX WARN: Code duplicated, block: B:149:0x038c  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:179:0x0468 A[LOOP:10: B:155:0x03e6->B:179:0x0468, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:17:0x006f A[PHI: r0 r11 r22 r24
      0x006f: PHI (r0v114 java.util.List) = (r0v8 java.util.List), (r0v136 java.util.List) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r11v47 android.database.Cursor) = (r11v5 android.database.Cursor), (r11v49 android.database.Cursor) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r22v27 ??) = (r22v38 ??), (r22v39 ??) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x006f: PHI (r24v7 long) = (r24v2 long), (r24v8 long) binds: [B:108:0x0225, B:16:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:180:0x046e  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:195:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:197:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:203:0x0504  */
    /* JADX WARN: Code duplicated, block: B:206:0x0512  */
    /* JADX WARN: Code duplicated, block: B:208:0x052b  */
    /* JADX WARN: Code duplicated, block: B:210:0x052e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0534 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x0536  */
    /* JADX WARN: Code duplicated, block: B:214:0x0538  */
    /* JADX WARN: Code duplicated, block: B:215:0x053a  */
    /* JADX WARN: Code duplicated, block: B:216:0x053c  */
    /* JADX WARN: Code duplicated, block: B:217:0x0541  */
    /* JADX WARN: Code duplicated, block: B:220:0x0551  */
    /* JADX WARN: Code duplicated, block: B:222:0x0554  */
    /* JADX WARN: Code duplicated, block: B:223:0x0556  */
    /* JADX WARN: Code duplicated, block: B:228:0x058f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0593  */
    /* JADX WARN: Code duplicated, block: B:234:0x059c  */
    /* JADX WARN: Code duplicated, block: B:237:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:240:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:245:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:248:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:251:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:255:0x0600 A[EDGE_INSN: B:255:0x0600->B:256:0x0601 BREAK  A[LOOP:3: B:246:0x05d1->B:254:0x05fd]] */
    /* JADX WARN: Code duplicated, block: B:258:0x061c  */
    /* JADX WARN: Code duplicated, block: B:261:0x0628  */
    /* JADX WARN: Code duplicated, block: B:265:0x0657  */
    /* JADX WARN: Code duplicated, block: B:267:0x0698  */
    /* JADX WARN: Code duplicated, block: B:269:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:271:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:274:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:276:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:279:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:282:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:283:0x0702  */
    /* JADX WARN: Code duplicated, block: B:287:0x0721  */
    /* JADX WARN: Code duplicated, block: B:291:0x0749  */
    /* JADX WARN: Code duplicated, block: B:295:0x075e  */
    /* JADX WARN: Code duplicated, block: B:298:0x0771  */
    /* JADX WARN: Code duplicated, block: B:303:0x078f  */
    /* JADX WARN: Code duplicated, block: B:305:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:309:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:311:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:314:0x07db  */
    /* JADX WARN: Code duplicated, block: B:319:0x0808  */
    /* JADX WARN: Code duplicated, block: B:321:0x0817  */
    /* JADX WARN: Code duplicated, block: B:323:0x0828  */
    /* JADX WARN: Code duplicated, block: B:324:0x082a  */
    /* JADX WARN: Code duplicated, block: B:327:0x082f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x0831  */
    /* JADX WARN: Code duplicated, block: B:329:0x0833  */
    /* JADX WARN: Code duplicated, block: B:331:0x0837 A[PHI: r9
      0x0837: PHI (r9v8 boolean) = (r9v7 boolean), (r9v13 boolean) binds: [B:326:0x082d, B:328:0x0831] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:334:0x084b  */
    /* JADX WARN: Code duplicated, block: B:340:0x087b  */
    /* JADX WARN: Code duplicated, block: B:343:0x0893  */
    /* JADX WARN: Code duplicated, block: B:347:0x08a9 A[LOOP:7: B:345:0x08a3->B:347:0x08a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:350:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:351:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:354:0x0901  */
    /* JADX WARN: Code duplicated, block: B:357:0x093a A[LOOP:8: B:355:0x0934->B:357:0x093a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:360:0x098b  */
    /* JADX WARN: Code duplicated, block: B:362:0x09d9  */
    /* JADX WARN: Code duplicated, block: B:364:0x09e1  */
    /* JADX WARN: Code duplicated, block: B:366:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:369:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:371:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:374:0x0a0c A[LOOP:9: B:372:0x0a06->B:374:0x0a0c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:377:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:379:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:380:0x0a7d  */
    /* JADX WARN: Code duplicated, block: B:381:0x0a8d  */
    /* JADX WARN: Code duplicated, block: B:384:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:386:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:387:0x0ab5  */
    /* JADX WARN: Code duplicated, block: B:442:0x05c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:443:0x05cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:444:? A[LOOP:2: B:238:0x05ae->B:444:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x0600 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x07fc A[EDGE_INSN: B:447:0x07fc->B:317:0x07fc BREAK  A[LOOP:4: B:263:0x0653->B:316:0x07ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x07ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x0780 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x073b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x0753 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0860 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x0857 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:? A[LOOP:6: B:332:0x0845->B:459:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x0427 A[EDGE_INSN: B:463:0x0427->B:168:0x0427 BREAK  A[LOOP:10: B:155:0x03e6->B:179:0x0468], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x0557 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v26 */
    /* JADX WARN: Type inference failed for: r22v27 */
    /* JADX WARN: Type inference failed for: r22v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r22v30 */
    /* JADX WARN: Type inference failed for: r22v31 */
    /* JADX WARN: Type inference failed for: r22v32 */
    /* JADX WARN: Type inference failed for: r22v33 */
    /* JADX WARN: Type inference failed for: r22v34 */
    /* JADX WARN: Type inference failed for: r22v35 */
    /* JADX WARN: Type inference failed for: r22v36 */
    /* JADX WARN: Type inference failed for: r22v37 */
    /* JADX WARN: Type inference failed for: r22v38 */
    /* JADX WARN: Type inference failed for: r22v39 */
    /* JADX WARN: Type inference failed for: r22v40 */
    /* JADX WARN: Type inference failed for: r22v41 */
    /* JADX WARN: Type inference failed for: r22v42 */
    /* JADX WARN: Type inference failed for: r22v43 */
    /* JADX WARN: Type inference failed for: r22v44 */
    /* JADX WARN: Type inference failed for: r22v45 */
    /* JADX WARN: Type inference failed for: r33v0, types: [x9.z3] */
    /* JADX WARN: Type inference failed for: r8v66, types: [x9.q3] */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v88 */
    public final void r(long j, String str) throws Throwable {
        ?? r14;
        long j10;
        Cursor cursorQuery;
        ?? r22;
        List list;
        ?? r23;
        List<Pair> list2;
        com.google.android.gms.internal.measurement.s3 s3Var;
        d0 d0Var;
        boolean zK;
        u1 u1Var;
        int i4;
        List list3;
        v1 v1VarA;
        u1 u1Var2;
        int i10;
        List listSubList;
        t9 t9VarA;
        int size;
        ArrayList arrayList;
        int i11;
        boolean zI;
        boolean zI2;
        boolean zK2;
        w3 w3Var;
        v3 v3VarY;
        List list4;
        j1 j1Var;
        u9 u9Var;
        ArrayList arrayList2;
        q2 q2Var;
        boolean z2;
        Iterator it;
        String string;
        t9 t9VarB;
        String strM;
        ArrayList arrayList3;
        Iterator it2;
        String strI;
        u9 u9Var2;
        String str2;
        t9 t9Var;
        int i12;
        Intent intent;
        Context contextI;
        t9 t9VarA2;
        String strM2;
        boolean zIsEmpty;
        q2 q2Var2;
        q2 q2Var3;
        v3 v3Var;
        w0 w0Var;
        String strA0;
        v9 v9Var;
        String strZ;
        int i13;
        ArrayList arrayList4;
        Iterator it3;
        int i14;
        Long lValueOf;
        Long lValueOf2;
        boolean z8;
        boolean z10;
        boolean z11;
        List list5;
        boolean z12;
        o9 o9Var;
        r9 r9VarJ;
        r9 r9VarJ2;
        da daVarB;
        Iterator it4;
        String strZ2;
        int i15;
        w9 w9Var;
        w9 w9Var2;
        List list6;
        boolean zIsEmpty2;
        ArrayList arrayList5;
        j1 j1Var2;
        ArrayList arrayList6;
        ?? r15;
        j1 j1Var3;
        Cursor cursorQuery2;
        List list7;
        Iterator it5;
        boolean z13;
        v9 v9Var2;
        n8 n8VarV;
        ArrayList arrayList7;
        Iterator it6;
        int iT;
        Iterator it7;
        int i16;
        int i17;
        int iV;
        SQLiteDatabase sQLiteDatabaseQ0;
        long jCurrentTimeMillis;
        ?? r24;
        ?? r25;
        long jZ;
        long jZ2;
        String str3 = str;
        int iH = e0().H(str3, e0.f35469h);
        int i18 = 0;
        int iMax = Math.max(0, e0().H(str3, e0.f35471i));
        m mVarG0 = g0();
        j1 j1Var4 = (j1) mVarG0.f20791a;
        mVarG0.x();
        mVarG0.y();
        int i19 = 1;
        w8.z.b(iH > 0);
        ?? r11 = iMax > 0 ? 1 : 0;
        w8.z.b(r11);
        w8.z.e(str3);
        try {
            try {
                try {
                    j10 = -1;
                    try {
                        r22 = "rowid";
                        cursorQuery = mVarG0.q0().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str3}, null, null, "rowid", String.valueOf(iH));
                        try {
                            if (cursorQuery.moveToFirst()) {
                                ArrayList arrayList8 = new ArrayList();
                                int length = 0;
                                ?? r10 = mVarG0;
                                while (true) {
                                    long j11 = cursorQuery.getLong(i18);
                                    try {
                                        byte[] blob = cursorQuery.getBlob(i19);
                                        b4 b4VarJ0 = r10.f35702b.j0();
                                        try {
                                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            byte[] bArr = new byte[1024];
                                            r22 = r10;
                                            while (true) {
                                                try {
                                                    int i20 = gZIPInputStream.read(bArr);
                                                    if (i20 <= 0) {
                                                        break;
                                                    }
                                                    j1Var4 = j1Var4;
                                                    try {
                                                        byteArrayOutputStream.write(bArr, 0, i20);
                                                        j1Var4 = j1Var4;
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                    }
                                                } catch (IOException e11) {
                                                    e = e11;
                                                    j1Var4 = j1Var4;
                                                }
                                                try {
                                                    ((j1) b4VarJ0.f20791a).c().B().f(e, "Failed to ungzip content");
                                                    throw e;
                                                } catch (IOException e12) {
                                                    e = e12;
                                                    j1Var4.c().B().g("Failed to unzip queued bundle. appId", t0.G(str3), e);
                                                    r22 = r22;
                                                    try {
                                                        if (cursorQuery.moveToNext()) {
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                        cursorQuery.close();
                                                        list2 = arrayList8;
                                                        r23 = r22;
                                                    } catch (SQLiteException e13) {
                                                        e = e13;
                                                        j1Var4.c().B().g("Error querying bundles. appId", t0.G(str3), e);
                                                        list = Collections.EMPTY_LIST;
                                                        r25 = r22;
                                                        r24 = r22;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                            r24 = r25;
                                                        }
                                                        list2 = list;
                                                        r23 = r24;
                                                    }
                                                    if (list2.isEmpty()) {
                                                        return;
                                                    }
                                                    s3Var = com.google.android.gms.internal.measurement.s3.f17634b;
                                                    g gVarE0 = e0();
                                                    d0Var = e0.f35457c1;
                                                    zK = gVarE0.K(null, d0Var);
                                                    u1Var = u1.ANALYTICS_STORAGE;
                                                    if (zK) {
                                                        if (!e0().K(null, d0Var)) {
                                                            i4 = 34;
                                                            list6 = list2;
                                                        } else if (a(str3).i(u1Var)) {
                                                            i4 = 34;
                                                            arrayList5 = new ArrayList(list2.size());
                                                            m mVarG1 = g0();
                                                            j1Var2 = (j1) mVarG1.f20791a;
                                                            w8.z.e(str3);
                                                            mVarG1.x();
                                                            mVarG1.y();
                                                            arrayList6 = new ArrayList();
                                                            sQLiteDatabaseQ0 = mVarG1.q0();
                                                            j1Var2.f().getClass();
                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                            cursorQuery2 = sQLiteDatabaseQ0.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                j1Var3 = j1Var2;
                                                                while (true) {
                                                                    arrayList6.add((o9) ((n9) b4.k0(o9.J(), cursorQuery2.getBlob(0))).f());
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        cursorQuery2 = cursorQuery2;
                                                                        arrayList6 = arrayList6;
                                                                    }
                                                                }
                                                                cursorQuery2.close();
                                                                int iDelete = sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                                xs xsVarF = j1Var3.c().F();
                                                                StringBuilder sb2 = new StringBuilder(String.valueOf(iDelete).length() + 34);
                                                                sb2.append("Pruned ");
                                                                sb2.append(iDelete);
                                                                sb2.append(" NO_DATA mode events. appId");
                                                                xsVarF.f(str3, sb2.toString());
                                                            } else {
                                                                arrayList6 = arrayList6;
                                                                cursorQuery2.close();
                                                            }
                                                            list7 = arrayList6;
                                                            it5 = list2.iterator();
                                                            z13 = true;
                                                            while (it5.hasNext()) {
                                                                Pair pair = (Pair) it5.next();
                                                                v9Var2 = (v9) ((w9) pair.first).k();
                                                                if (z13) {
                                                                    List listY = v9Var2.Y();
                                                                    v9Var2.c();
                                                                    ((w9) v9Var2.f17106b).e0();
                                                                    v9Var2.c();
                                                                    ((w9) v9Var2.f17106b).d0(list7);
                                                                    v9Var2.c();
                                                                    ((w9) v9Var2.f17106b).d0(listY);
                                                                    z13 = false;
                                                                }
                                                                h9 h9VarU = k9.u();
                                                                n8VarV = f0().V(str3);
                                                                arrayList7 = new ArrayList();
                                                                if (n8VarV != null) {
                                                                    it6 = n8VarV.t().iterator();
                                                                    while (it6.hasNext()) {
                                                                        k8 k8Var = (k8) it6.next();
                                                                        Iterator it8 = it5;
                                                                        i9 i9VarT = j9.t();
                                                                        boolean z14 = z13;
                                                                        iT = k8Var.t() - 1;
                                                                        List list8 = list7;
                                                                        if (iT != 1) {
                                                                            it7 = it6;
                                                                            i16 = 3;
                                                                            i17 = 2;
                                                                        } else if (iT != 2) {
                                                                            it7 = it6;
                                                                            i16 = 3;
                                                                            if (iT != 3) {
                                                                                i17 = 4;
                                                                            } else if (iT != 4) {
                                                                                i17 = 1;
                                                                            } else {
                                                                                i17 = 5;
                                                                            }
                                                                        } else {
                                                                            it7 = it6;
                                                                            i16 = 3;
                                                                            i17 = 3;
                                                                        }
                                                                        i9VarT.i(i17);
                                                                        iV = k8Var.v() - 1;
                                                                        if (iV != 1) {
                                                                            i16 = 2;
                                                                        } else if (iV != 2) {
                                                                            i16 = 1;
                                                                        }
                                                                        i9VarT.j(i16);
                                                                        arrayList7.add((j9) i9VarT.f());
                                                                        it5 = it8;
                                                                        list7 = list8;
                                                                        z13 = z14;
                                                                        it6 = it7;
                                                                    }
                                                                }
                                                                Iterator it9 = it5;
                                                                boolean z15 = z13;
                                                                List list9 = list7;
                                                                h9VarU.i(arrayList7);
                                                                v9Var2.F(h9VarU);
                                                                arrayList5.add(Pair.create((w9) v9Var2.f(), (Long) pair.second));
                                                                it5 = it9;
                                                                list7 = list9;
                                                                z13 = z15;
                                                            }
                                                            list6 = arrayList5;
                                                        } else {
                                                            i4 = 34;
                                                            arrayList5 = new ArrayList(list2.size());
                                                            m mVarG2 = g0();
                                                            j1Var2 = (j1) mVarG2.f20791a;
                                                            w8.z.e(str3);
                                                            mVarG2.x();
                                                            mVarG2.y();
                                                            arrayList6 = new ArrayList();
                                                            try {
                                                                try {
                                                                    try {
                                                                        sQLiteDatabaseQ0 = mVarG2.q0();
                                                                        j1Var2.f().getClass();
                                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                                        cursorQuery2 = sQLiteDatabaseQ0.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                                                        try {
                                                                            try {
                                                                                if (cursorQuery2.moveToFirst()) {
                                                                                    j1Var3 = j1Var2;
                                                                                    while (true) {
                                                                                        try {
                                                                                            try {
                                                                                                arrayList6.add((o9) ((n9) b4.k0(o9.J(), cursorQuery2.getBlob(0))).f());
                                                                                            } catch (com.google.android.gms.internal.measurement.r1 e14) {
                                                                                                j1Var3.c().G.g("Failed to parse stored NO_DATA mode event, appId", t0.G(str3), e14);
                                                                                            }
                                                                                            try {
                                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                                    break;
                                                                                                }
                                                                                                cursorQuery2 = cursorQuery2;
                                                                                                arrayList6 = arrayList6;
                                                                                            } catch (SQLiteException e15) {
                                                                                                e = e15;
                                                                                                j1Var3.c().B().g("Error flushing NO_DATA mode events. appId", t0.G(str3), e);
                                                                                                list7 = Collections.EMPTY_LIST;
                                                                                                if (cursorQuery2 != null) {
                                                                                                    cursorQuery2.close();
                                                                                                }
                                                                                            }
                                                                                        } catch (SQLiteException e16) {
                                                                                            e = e16;
                                                                                            cursorQuery2 = cursorQuery2;
                                                                                            j1Var3.c().B().g("Error flushing NO_DATA mode events. appId", t0.G(str3), e);
                                                                                            list7 = Collections.EMPTY_LIST;
                                                                                            if (cursorQuery2 != null) {
                                                                                                cursorQuery2.close();
                                                                                            }
                                                                                            it5 = list2.iterator();
                                                                                            z13 = true;
                                                                                            while (it5.hasNext()) {
                                                                                                Pair pair2 = (Pair) it5.next();
                                                                                                v9Var2 = (v9) ((w9) pair2.first).k();
                                                                                                if (z13) {
                                                                                                    List listY2 = v9Var2.Y();
                                                                                                    v9Var2.c();
                                                                                                    ((w9) v9Var2.f17106b).e0();
                                                                                                    v9Var2.c();
                                                                                                    ((w9) v9Var2.f17106b).d0(list7);
                                                                                                    v9Var2.c();
                                                                                                    ((w9) v9Var2.f17106b).d0(listY2);
                                                                                                    z13 = false;
                                                                                                }
                                                                                                h9 h9VarU2 = k9.u();
                                                                                                n8VarV = f0().V(str3);
                                                                                                arrayList7 = new ArrayList();
                                                                                                if (n8VarV != null) {
                                                                                                    it6 = n8VarV.t().iterator();
                                                                                                    while (it6.hasNext()) {
                                                                                                        k8 k8Var2 = (k8) it6.next();
                                                                                                        Iterator it10 = it5;
                                                                                                        i9 i9VarT2 = j9.t();
                                                                                                        boolean z16 = z13;
                                                                                                        iT = k8Var2.t() - 1;
                                                                                                        List list10 = list7;
                                                                                                        if (iT != 1) {
                                                                                                            it7 = it6;
                                                                                                            i16 = 3;
                                                                                                            i17 = 2;
                                                                                                        } else if (iT != 2) {
                                                                                                            it7 = it6;
                                                                                                            i16 = 3;
                                                                                                            if (iT != 3) {
                                                                                                                i17 = 4;
                                                                                                            } else if (iT != 4) {
                                                                                                                i17 = 1;
                                                                                                            } else {
                                                                                                                i17 = 5;
                                                                                                            }
                                                                                                        } else {
                                                                                                            it7 = it6;
                                                                                                            i16 = 3;
                                                                                                            i17 = 3;
                                                                                                        }
                                                                                                        i9VarT2.i(i17);
                                                                                                        iV = k8Var2.v() - 1;
                                                                                                        if (iV != 1) {
                                                                                                            i16 = 2;
                                                                                                        } else if (iV != 2) {
                                                                                                            i16 = 1;
                                                                                                        }
                                                                                                        i9VarT2.j(i16);
                                                                                                        arrayList7.add((j9) i9VarT2.f());
                                                                                                        it5 = it10;
                                                                                                        list7 = list10;
                                                                                                        z13 = z16;
                                                                                                        it6 = it7;
                                                                                                    }
                                                                                                }
                                                                                                Iterator it11 = it5;
                                                                                                boolean z17 = z13;
                                                                                                List list11 = list7;
                                                                                                h9VarU2.i(arrayList7);
                                                                                                v9Var2.F(h9VarU2);
                                                                                                arrayList5.add(Pair.create((w9) v9Var2.f(), (Long) pair2.second));
                                                                                                it5 = it11;
                                                                                                list7 = list11;
                                                                                                z13 = z17;
                                                                                            }
                                                                                            list6 = arrayList5;
                                                                                            zIsEmpty2 = list6.isEmpty();
                                                                                            list3 = list6;
                                                                                            if (zIsEmpty2) {
                                                                                                return;
                                                                                            }
                                                                                            v1VarA = a(str3);
                                                                                            u1Var2 = u1.AD_STORAGE;
                                                                                            if (v1VarA.i(u1Var2)) {
                                                                                                i10 = 0;
                                                                                                listSubList = list3;
                                                                                                break;
                                                                                            }
                                                                                            it4 = list3.iterator();
                                                                                            while (true) {
                                                                                                if (it4.hasNext()) {
                                                                                                    strZ2 = null;
                                                                                                    break;
                                                                                                }
                                                                                                w9Var2 = (w9) ((Pair) it4.next()).first;
                                                                                                if (!w9Var2.z().isEmpty()) {
                                                                                                    strZ2 = w9Var2.z();
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                            if (strZ2 != null) {
                                                                                                i10 = 0;
                                                                                                listSubList = list3;
                                                                                                break;
                                                                                            }
                                                                                            i15 = 0;
                                                                                            while (true) {
                                                                                                if (i15 < list3.size()) {
                                                                                                    i10 = 0;
                                                                                                    listSubList = list3;
                                                                                                    break;
                                                                                                }
                                                                                                w9Var = (w9) ((Pair) list3.get(i15)).first;
                                                                                                if (!w9Var.z().isEmpty()) {
                                                                                                    i10 = 0;
                                                                                                    listSubList = list3.subList(0, i15);
                                                                                                    break;
                                                                                                }
                                                                                                i15++;
                                                                                            }
                                                                                            t9VarA = u9.A();
                                                                                            size = listSubList.size();
                                                                                            arrayList = new ArrayList(listSubList.size());
                                                                                            if (e0().y(str3)) {
                                                                                                i11 = i10;
                                                                                            } else {
                                                                                                i11 = i10;
                                                                                            }
                                                                                            zI = a(str3).i(u1Var2);
                                                                                            zI2 = a(str3).i(u1Var);
                                                                                            zK2 = e0().K(str3, e0.M0);
                                                                                            w3Var = this.F;
                                                                                            v3VarY = w3Var.y(str3);
                                                                                            list4 = listSubList;
                                                                                            while (true) {
                                                                                                j1Var = this.H;
                                                                                                if (i10 < size) {
                                                                                                    break;
                                                                                                }
                                                                                                v9Var = (v9) ((w9) ((Pair) list4.get(i10)).first).k();
                                                                                                int i21 = size;
                                                                                                arrayList.add((Long) ((Pair) list4.get(i10)).second);
                                                                                                e0().E();
                                                                                                v9Var.u();
                                                                                                v9Var.c();
                                                                                                ((w9) v9Var.f17106b).j0(j);
                                                                                                j1Var.getClass();
                                                                                                v9Var.L();
                                                                                                if (i11 == 0) {
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).W0();
                                                                                                }
                                                                                                if (!zI) {
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).D1();
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).F1();
                                                                                                }
                                                                                                if (!zI2) {
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).H1();
                                                                                                }
                                                                                                v(v9Var, str3);
                                                                                                if (!zK2) {
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).d1();
                                                                                                }
                                                                                                if (!zI2) {
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).P1();
                                                                                                }
                                                                                                strZ = ((w9) v9Var.f17106b).z();
                                                                                                if (TextUtils.isEmpty(strZ)) {
                                                                                                    i13 = i11;
                                                                                                } else {
                                                                                                    i13 = i11;
                                                                                                    if (strZ.equals("00000000-0000-0000-0000-000000000000")) {
                                                                                                        i14 = i10;
                                                                                                        z11 = zI2;
                                                                                                        list5 = list4;
                                                                                                        z12 = zK2;
                                                                                                    }
                                                                                                    if (v9Var.Z() != 0) {
                                                                                                        if (e0().K(str3, e0.C0)) {
                                                                                                            v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                                                                                                        }
                                                                                                        daVarB = v3VarY.b();
                                                                                                        if (daVarB != null) {
                                                                                                            v9Var.D(daVarB);
                                                                                                        }
                                                                                                        t9VarA.c();
                                                                                                        ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                                                                                                    }
                                                                                                    i10 = i14 + 1;
                                                                                                    i11 = i13;
                                                                                                    size = i21;
                                                                                                    list4 = list5;
                                                                                                    zI2 = z11;
                                                                                                    zK2 = z12;
                                                                                                }
                                                                                                arrayList4 = new ArrayList(v9Var.Y());
                                                                                                it3 = arrayList4.iterator();
                                                                                                i14 = i10;
                                                                                                lValueOf = null;
                                                                                                lValueOf2 = null;
                                                                                                z8 = false;
                                                                                                z10 = false;
                                                                                                while (it3.hasNext()) {
                                                                                                    zI2 = zI2;
                                                                                                    o9Var = (o9) it3.next();
                                                                                                    list4 = list4;
                                                                                                    zK2 = zK2;
                                                                                                    if ("_fx".equals(o9Var.y())) {
                                                                                                        it3.remove();
                                                                                                        z8 = true;
                                                                                                    } else if ("_f".equals(o9Var.y())) {
                                                                                                        j0();
                                                                                                        r9VarJ = b4.J(o9Var, "_pfo");
                                                                                                        if (r9VarJ != null) {
                                                                                                            lValueOf = Long.valueOf(r9VarJ.y());
                                                                                                        }
                                                                                                        j0();
                                                                                                        r9VarJ2 = b4.J(o9Var, "_uwa");
                                                                                                        if (r9VarJ2 != null) {
                                                                                                            lValueOf2 = Long.valueOf(r9VarJ2.y());
                                                                                                        }
                                                                                                    } else {
                                                                                                        list4 = list4;
                                                                                                        zI2 = zI2;
                                                                                                        zK2 = zK2;
                                                                                                    }
                                                                                                    z10 = true;
                                                                                                }
                                                                                                z11 = zI2;
                                                                                                list5 = list4;
                                                                                                z12 = zK2;
                                                                                                if (z8) {
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).e0();
                                                                                                    v9Var.c();
                                                                                                    ((w9) v9Var.f17106b).d0(arrayList4);
                                                                                                }
                                                                                                if (z10) {
                                                                                                    u(v9Var.q(), true, lValueOf, lValueOf2);
                                                                                                }
                                                                                                if (v9Var.Z() != 0) {
                                                                                                    if (e0().K(str3, e0.C0)) {
                                                                                                        v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                                                                                                    }
                                                                                                    daVarB = v3VarY.b();
                                                                                                    if (daVarB != null) {
                                                                                                        v9Var.D(daVarB);
                                                                                                    }
                                                                                                    t9VarA.c();
                                                                                                    ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                                                                                                }
                                                                                                i10 = i14 + 1;
                                                                                                i11 = i13;
                                                                                                size = i21;
                                                                                                list4 = list5;
                                                                                                zI2 = z11;
                                                                                                zK2 = z12;
                                                                                            }
                                                                                            if (((u9) t9VarA.f17106b).u() == 0) {
                                                                                                p(arrayList);
                                                                                                z(false, 204, null, null, str3, Collections.EMPTY_LIST, null);
                                                                                                return;
                                                                                            }
                                                                                            u9Var = (u9) t9VarA.f();
                                                                                            arrayList2 = new ArrayList();
                                                                                            q2Var = v3VarY.f35787c;
                                                                                            if (q2Var == q2.SGTM_CLIENT) {
                                                                                                z2 = true;
                                                                                            } else {
                                                                                                z2 = false;
                                                                                            }
                                                                                            if (q2Var == q2.SGTM) {
                                                                                                it = ((u9) t9VarA.f()).t().iterator();
                                                                                                while (true) {
                                                                                                    if (it.hasNext()) {
                                                                                                        if (((w9) it.next()).R()) {
                                                                                                            string = UUID.randomUUID().toString();
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        string = null;
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                u9 u9Var3 = (u9) t9VarA.f();
                                                                                                h().x();
                                                                                                l0();
                                                                                                t9VarB = u9.B(u9Var3);
                                                                                                if (!TextUtils.isEmpty(string)) {
                                                                                                    t9VarB.c();
                                                                                                    ((u9) t9VarB.f17106b).G(string);
                                                                                                }
                                                                                                strM = f0().M(str3);
                                                                                                if (!TextUtils.isEmpty(strM)) {
                                                                                                    t9VarB.j(strM);
                                                                                                }
                                                                                                arrayList3 = new ArrayList();
                                                                                                it2 = u9Var3.t().iterator();
                                                                                                while (it2.hasNext()) {
                                                                                                    v9 v9VarZ = w9.Z((w9) it2.next());
                                                                                                    v9VarZ.c();
                                                                                                    ((w9) v9VarZ.f17106b).W0();
                                                                                                    arrayList3.add((w9) v9VarZ.f());
                                                                                                }
                                                                                                t9VarB.c();
                                                                                                ((u9) t9VarB.f17106b).F();
                                                                                                t9VarB.c();
                                                                                                ((u9) t9VarB.f17106b).E(arrayList3);
                                                                                                xs xsVarF2 = c().F();
                                                                                                if (TextUtils.isEmpty(string)) {
                                                                                                    strI = "null";
                                                                                                } else {
                                                                                                    strI = t9VarB.i();
                                                                                                }
                                                                                                xsVarF2.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                                                                u9Var2 = (u9) t9VarB.f();
                                                                                                if (TextUtils.isEmpty(string)) {
                                                                                                    str2 = null;
                                                                                                } else {
                                                                                                    u9 u9Var4 = (u9) t9VarA.f();
                                                                                                    h().x();
                                                                                                    l0();
                                                                                                    t9VarA2 = u9.A();
                                                                                                    c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                                                                    t9VarA2.c();
                                                                                                    ((u9) t9VarA2.f17106b).G(string);
                                                                                                    for (w9 w9Var3 : u9Var4.t()) {
                                                                                                        v9 v9VarY = w9.Y();
                                                                                                        String strS = w9Var3.S();
                                                                                                        v9VarY.c();
                                                                                                        ((w9) v9VarY.f17106b).V0(strS);
                                                                                                        int iO0 = w9Var3.O0();
                                                                                                        v9VarY.c();
                                                                                                        ((w9) v9VarY.f17106b).n1(iO0);
                                                                                                        t9VarA2.c();
                                                                                                        ((u9) t9VarA2.f17106b).D((w9) v9VarY.f());
                                                                                                    }
                                                                                                    u9 u9Var5 = (u9) t9VarA2.f();
                                                                                                    strM2 = w3Var.f35702b.f0().M(str3);
                                                                                                    zIsEmpty = TextUtils.isEmpty(strM2);
                                                                                                    q2Var2 = q2.GOOGLE_SIGNAL;
                                                                                                    q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                                                                                                    if (zIsEmpty) {
                                                                                                        str2 = null;
                                                                                                        String str4 = (String) e0.f35492s.a(null);
                                                                                                        if (z2) {
                                                                                                            q2Var2 = q2Var3;
                                                                                                        }
                                                                                                        v3Var = new v3(str4, Collections.EMPTY_MAP, q2Var2, null);
                                                                                                    } else {
                                                                                                        Uri uri = Uri.parse((String) e0.f35492s.a(null));
                                                                                                        Uri.Builder builderBuildUpon = uri.buildUpon();
                                                                                                        String authority = uri.getAuthority();
                                                                                                        StringBuilder sb3 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority).length());
                                                                                                        sb3.append(strM2);
                                                                                                        sb3.append(".");
                                                                                                        sb3.append(authority);
                                                                                                        builderBuildUpon.authority(sb3.toString());
                                                                                                        String string2 = builderBuildUpon.build().toString();
                                                                                                        if (z2) {
                                                                                                            q2Var2 = q2Var3;
                                                                                                        }
                                                                                                        str2 = null;
                                                                                                        v3Var = new v3(string2, Collections.EMPTY_MAP, q2Var2, null);
                                                                                                    }
                                                                                                    arrayList2.add(Pair.create(u9Var5, v3Var));
                                                                                                }
                                                                                                if (z2) {
                                                                                                    t9Var = (t9) u9Var2.k();
                                                                                                    for (i12 = 0; i12 < u9Var2.u(); i12++) {
                                                                                                        v9 v9Var3 = (v9) u9Var2.v(i12).k();
                                                                                                        v9Var3.e0();
                                                                                                        v9Var3.E(j);
                                                                                                        t9Var.c();
                                                                                                        ((u9) t9Var.f17106b).C(i12, (w9) v9Var3.f());
                                                                                                    }
                                                                                                    arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                                                                                                    p(arrayList);
                                                                                                    z(false, 204, null, null, str, arrayList2, null);
                                                                                                    if (s(str, v3VarY.a())) {
                                                                                                        c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                                                                                                        intent = new Intent();
                                                                                                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                                                                        intent.setPackage(str);
                                                                                                        contextI = j1Var.i();
                                                                                                        if (Build.VERSION.SDK_INT < i4) {
                                                                                                            contextI.sendBroadcast(intent);
                                                                                                            return;
                                                                                                        } else {
                                                                                                            contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                                str3 = str;
                                                                                                u9Var = u9Var2;
                                                                                            } else if (z2) {
                                                                                                z2 = true;
                                                                                                it = ((u9) t9VarA.f()).t().iterator();
                                                                                                while (true) {
                                                                                                    if (it.hasNext()) {
                                                                                                        if (((w9) it.next()).R()) {
                                                                                                            string = UUID.randomUUID().toString();
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        string = null;
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                u9 u9Var6 = (u9) t9VarA.f();
                                                                                                h().x();
                                                                                                l0();
                                                                                                t9VarB = u9.B(u9Var6);
                                                                                                if (!TextUtils.isEmpty(string)) {
                                                                                                    t9VarB.c();
                                                                                                    ((u9) t9VarB.f17106b).G(string);
                                                                                                }
                                                                                                strM = f0().M(str3);
                                                                                                if (!TextUtils.isEmpty(strM)) {
                                                                                                    t9VarB.j(strM);
                                                                                                }
                                                                                                arrayList3 = new ArrayList();
                                                                                                it2 = u9Var6.t().iterator();
                                                                                                while (it2.hasNext()) {
                                                                                                    v9 v9VarZ2 = w9.Z((w9) it2.next());
                                                                                                    v9VarZ2.c();
                                                                                                    ((w9) v9VarZ2.f17106b).W0();
                                                                                                    arrayList3.add((w9) v9VarZ2.f());
                                                                                                }
                                                                                                t9VarB.c();
                                                                                                ((u9) t9VarB.f17106b).F();
                                                                                                t9VarB.c();
                                                                                                ((u9) t9VarB.f17106b).E(arrayList3);
                                                                                                xs xsVarF3 = c().F();
                                                                                                if (TextUtils.isEmpty(string)) {
                                                                                                    strI = "null";
                                                                                                } else {
                                                                                                    strI = t9VarB.i();
                                                                                                }
                                                                                                xsVarF3.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                                                                u9Var2 = (u9) t9VarB.f();
                                                                                                if (TextUtils.isEmpty(string)) {
                                                                                                    u9 u9Var7 = (u9) t9VarA.f();
                                                                                                    h().x();
                                                                                                    l0();
                                                                                                    t9VarA2 = u9.A();
                                                                                                    c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                                                                    t9VarA2.c();
                                                                                                    ((u9) t9VarA2.f17106b).G(string);
                                                                                                    while (r0.hasNext()) {
                                                                                                        v9 v9VarY2 = w9.Y();
                                                                                                        String strS2 = w9Var3.S();
                                                                                                        v9VarY2.c();
                                                                                                        ((w9) v9VarY2.f17106b).V0(strS2);
                                                                                                        int iO1 = w9Var3.O0();
                                                                                                        v9VarY2.c();
                                                                                                        ((w9) v9VarY2.f17106b).n1(iO1);
                                                                                                        t9VarA2.c();
                                                                                                        ((u9) t9VarA2.f17106b).D((w9) v9VarY2.f());
                                                                                                    }
                                                                                                    u9 u9Var8 = (u9) t9VarA2.f();
                                                                                                    strM2 = w3Var.f35702b.f0().M(str3);
                                                                                                    zIsEmpty = TextUtils.isEmpty(strM2);
                                                                                                    q2Var2 = q2.GOOGLE_SIGNAL;
                                                                                                    q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                                                                                                    if (zIsEmpty) {
                                                                                                        Uri uri2 = Uri.parse((String) e0.f35492s.a(null));
                                                                                                        Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                                                                        String authority2 = uri2.getAuthority();
                                                                                                        StringBuilder sb4 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority2).length());
                                                                                                        sb4.append(strM2);
                                                                                                        sb4.append(".");
                                                                                                        sb4.append(authority2);
                                                                                                        builderBuildUpon2.authority(sb4.toString());
                                                                                                        String string3 = builderBuildUpon2.build().toString();
                                                                                                        if (z2) {
                                                                                                            q2Var2 = q2Var3;
                                                                                                        }
                                                                                                        str2 = null;
                                                                                                        v3Var = new v3(string3, Collections.EMPTY_MAP, q2Var2, null);
                                                                                                    } else {
                                                                                                        str2 = null;
                                                                                                        String str5 = (String) e0.f35492s.a(null);
                                                                                                        if (z2) {
                                                                                                            q2Var2 = q2Var3;
                                                                                                        }
                                                                                                        v3Var = new v3(str5, Collections.EMPTY_MAP, q2Var2, null);
                                                                                                    }
                                                                                                    arrayList2.add(Pair.create(u9Var8, v3Var));
                                                                                                } else {
                                                                                                    str2 = null;
                                                                                                }
                                                                                                if (z2) {
                                                                                                    t9Var = (t9) u9Var2.k();
                                                                                                    while (i12 < u9Var2.u()) {
                                                                                                        v9 v9Var4 = (v9) u9Var2.v(i12).k();
                                                                                                        v9Var4.e0();
                                                                                                        v9Var4.E(j);
                                                                                                        t9Var.c();
                                                                                                        ((u9) t9Var.f17106b).C(i12, (w9) v9Var4.f());
                                                                                                    }
                                                                                                    arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                                                                                                    p(arrayList);
                                                                                                    z(false, 204, null, null, str, arrayList2, null);
                                                                                                    if (s(str, v3VarY.a())) {
                                                                                                        c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                                                                                                        intent = new Intent();
                                                                                                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                                                                        intent.setPackage(str);
                                                                                                        contextI = j1Var.i();
                                                                                                        if (Build.VERSION.SDK_INT < i4) {
                                                                                                            contextI.sendBroadcast(intent);
                                                                                                            return;
                                                                                                        } else {
                                                                                                            contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                                str3 = str;
                                                                                                u9Var = u9Var2;
                                                                                            } else {
                                                                                                str2 = null;
                                                                                            }
                                                                                            w0Var = this.f35876b;
                                                                                            T(w0Var);
                                                                                            if (w0Var.B()) {
                                                                                                if (Log.isLoggable(c().J(), 2)) {
                                                                                                    strA0 = j0().a0(u9Var);
                                                                                                } else {
                                                                                                    strA0 = str2;
                                                                                                }
                                                                                                j0();
                                                                                                byte[] bArrA = u9Var.a();
                                                                                                p(arrayList);
                                                                                                this.E.E.b(j);
                                                                                                c().F().h("Uploading data. app, uncompressed size, data", str3, Integer.valueOf(bArrA.length), strA0);
                                                                                                this.Q = true;
                                                                                                T(w0Var);
                                                                                                w0Var.F(str3, v3VarY, u9Var, new k9.e((z3) this, str3, arrayList2));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    cursorQuery2.close();
                                                                                    try {
                                                                                        int iDelete2 = sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                                                                        xs xsVarF4 = j1Var3.c().F();
                                                                                        StringBuilder sb5 = new StringBuilder(String.valueOf(iDelete2).length() + 34);
                                                                                        sb5.append("Pruned ");
                                                                                        sb5.append(iDelete2);
                                                                                        sb5.append(" NO_DATA mode events. appId");
                                                                                        xsVarF4.f(str3, sb5.toString());
                                                                                    } catch (SQLiteException e17) {
                                                                                        e = e17;
                                                                                        cursorQuery2 = null;
                                                                                        j1Var3.c().B().g("Error flushing NO_DATA mode events. appId", t0.G(str3), e);
                                                                                        list7 = Collections.EMPTY_LIST;
                                                                                        if (cursorQuery2 != null) {
                                                                                            cursorQuery2.close();
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    arrayList6 = arrayList6;
                                                                                    cursorQuery2.close();
                                                                                }
                                                                                list7 = arrayList6;
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                r23 = cursorQuery2;
                                                                                r15 = r23;
                                                                                if (r15 != 0) {
                                                                                    r15.close();
                                                                                }
                                                                                throw th;
                                                                            }
                                                                        } catch (SQLiteException e18) {
                                                                            e = e18;
                                                                            cursorQuery2 = cursorQuery2;
                                                                            j1Var3 = j1Var2;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        r15 = 0;
                                                                        if (r15 != 0) {
                                                                            r15.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (SQLiteException e19) {
                                                                    e = e19;
                                                                    j1Var3 = j1Var2;
                                                                }
                                                                it5 = list2.iterator();
                                                                z13 = true;
                                                                while (it5.hasNext()) {
                                                                    Pair pair3 = (Pair) it5.next();
                                                                    v9Var2 = (v9) ((w9) pair3.first).k();
                                                                    if (z13) {
                                                                        List listY3 = v9Var2.Y();
                                                                        v9Var2.c();
                                                                        ((w9) v9Var2.f17106b).e0();
                                                                        v9Var2.c();
                                                                        ((w9) v9Var2.f17106b).d0(list7);
                                                                        v9Var2.c();
                                                                        ((w9) v9Var2.f17106b).d0(listY3);
                                                                        z13 = false;
                                                                    }
                                                                    h9 h9VarU3 = k9.u();
                                                                    n8VarV = f0().V(str3);
                                                                    arrayList7 = new ArrayList();
                                                                    if (n8VarV != null) {
                                                                        it6 = n8VarV.t().iterator();
                                                                        while (it6.hasNext()) {
                                                                            k8 k8Var3 = (k8) it6.next();
                                                                            Iterator it12 = it5;
                                                                            i9 i9VarT3 = j9.t();
                                                                            boolean z18 = z13;
                                                                            iT = k8Var3.t() - 1;
                                                                            List list12 = list7;
                                                                            if (iT != 1) {
                                                                                it7 = it6;
                                                                                i16 = 3;
                                                                                i17 = 2;
                                                                            } else if (iT != 2) {
                                                                                it7 = it6;
                                                                                i16 = 3;
                                                                                if (iT != 3) {
                                                                                    i17 = 4;
                                                                                } else if (iT != 4) {
                                                                                    i17 = 1;
                                                                                } else {
                                                                                    i17 = 5;
                                                                                }
                                                                            } else {
                                                                                it7 = it6;
                                                                                i16 = 3;
                                                                                i17 = 3;
                                                                            }
                                                                            i9VarT3.i(i17);
                                                                            iV = k8Var3.v() - 1;
                                                                            if (iV != 1) {
                                                                                i16 = 2;
                                                                            } else if (iV != 2) {
                                                                                i16 = 1;
                                                                            }
                                                                            i9VarT3.j(i16);
                                                                            arrayList7.add((j9) i9VarT3.f());
                                                                            it5 = it12;
                                                                            list7 = list12;
                                                                            z13 = z18;
                                                                            it6 = it7;
                                                                        }
                                                                    }
                                                                    Iterator it13 = it5;
                                                                    boolean z19 = z13;
                                                                    List list13 = list7;
                                                                    h9VarU3.i(arrayList7);
                                                                    v9Var2.F(h9VarU3);
                                                                    arrayList5.add(Pair.create((w9) v9Var2.f(), (Long) pair3.second));
                                                                    it5 = it13;
                                                                    list7 = list13;
                                                                    z13 = z19;
                                                                }
                                                                list6 = arrayList5;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                            }
                                                        }
                                                        zIsEmpty2 = list6.isEmpty();
                                                        list3 = list6;
                                                        if (zIsEmpty2) {
                                                            return;
                                                        }
                                                    } else {
                                                        i4 = 34;
                                                        list3 = list2;
                                                    }
                                                    v1VarA = a(str3);
                                                    u1Var2 = u1.AD_STORAGE;
                                                    if (v1VarA.i(u1Var2)) {
                                                        i10 = 0;
                                                        listSubList = list3;
                                                        break;
                                                    }
                                                    it4 = list3.iterator();
                                                    while (true) {
                                                        if (it4.hasNext()) {
                                                            strZ2 = null;
                                                            break;
                                                        }
                                                        w9Var2 = (w9) ((Pair) it4.next()).first;
                                                        if (!w9Var2.z().isEmpty()) {
                                                            strZ2 = w9Var2.z();
                                                            break;
                                                        }
                                                    }
                                                    if (strZ2 != null) {
                                                        i10 = 0;
                                                        listSubList = list3;
                                                        break;
                                                    }
                                                    i15 = 0;
                                                    while (true) {
                                                        if (i15 < list3.size()) {
                                                            i10 = 0;
                                                            listSubList = list3;
                                                            break;
                                                        }
                                                        w9Var = (w9) ((Pair) list3.get(i15)).first;
                                                        if (!w9Var.z().isEmpty()) {
                                                            i10 = 0;
                                                            listSubList = list3.subList(0, i15);
                                                            break;
                                                        }
                                                        i15++;
                                                    }
                                                    t9VarA = u9.A();
                                                    size = listSubList.size();
                                                    arrayList = new ArrayList(listSubList.size());
                                                    if (e0().y(str3)) {
                                                        i11 = i10;
                                                    } else {
                                                        i11 = i10;
                                                    }
                                                    zI = a(str3).i(u1Var2);
                                                    zI2 = a(str3).i(u1Var);
                                                    zK2 = e0().K(str3, e0.M0);
                                                    w3Var = this.F;
                                                    v3VarY = w3Var.y(str3);
                                                    list4 = listSubList;
                                                    while (true) {
                                                        j1Var = this.H;
                                                        if (i10 < size) {
                                                            break;
                                                            break;
                                                        }
                                                        v9Var = (v9) ((w9) ((Pair) list4.get(i10)).first).k();
                                                        int i22 = size;
                                                        arrayList.add((Long) ((Pair) list4.get(i10)).second);
                                                        e0().E();
                                                        v9Var.u();
                                                        v9Var.c();
                                                        ((w9) v9Var.f17106b).j0(j);
                                                        j1Var.getClass();
                                                        v9Var.L();
                                                        if (i11 == 0) {
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).W0();
                                                        }
                                                        if (!zI) {
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).D1();
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).F1();
                                                        }
                                                        if (!zI2) {
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).H1();
                                                        }
                                                        v(v9Var, str3);
                                                        if (!zK2) {
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).d1();
                                                        }
                                                        if (!zI2) {
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).P1();
                                                        }
                                                        strZ = ((w9) v9Var.f17106b).z();
                                                        if (TextUtils.isEmpty(strZ)) {
                                                            i13 = i11;
                                                            if (strZ.equals("00000000-0000-0000-0000-000000000000")) {
                                                                i14 = i10;
                                                                z11 = zI2;
                                                                list5 = list4;
                                                                z12 = zK2;
                                                            }
                                                            if (v9Var.Z() != 0) {
                                                                if (e0().K(str3, e0.C0)) {
                                                                    v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                                                                }
                                                                daVarB = v3VarY.b();
                                                                if (daVarB != null) {
                                                                    v9Var.D(daVarB);
                                                                }
                                                                t9VarA.c();
                                                                ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                                                            }
                                                            i10 = i14 + 1;
                                                            i11 = i13;
                                                            size = i22;
                                                            list4 = list5;
                                                            zI2 = z11;
                                                            zK2 = z12;
                                                        } else {
                                                            i13 = i11;
                                                        }
                                                        arrayList4 = new ArrayList(v9Var.Y());
                                                        it3 = arrayList4.iterator();
                                                        i14 = i10;
                                                        lValueOf = null;
                                                        lValueOf2 = null;
                                                        z8 = false;
                                                        z10 = false;
                                                        while (it3.hasNext()) {
                                                            zI2 = zI2;
                                                            o9Var = (o9) it3.next();
                                                            list4 = list4;
                                                            zK2 = zK2;
                                                            if ("_fx".equals(o9Var.y())) {
                                                                it3.remove();
                                                                z8 = true;
                                                            } else if ("_f".equals(o9Var.y())) {
                                                                j0();
                                                                r9VarJ = b4.J(o9Var, "_pfo");
                                                                if (r9VarJ != null) {
                                                                    lValueOf = Long.valueOf(r9VarJ.y());
                                                                }
                                                                j0();
                                                                r9VarJ2 = b4.J(o9Var, "_uwa");
                                                                if (r9VarJ2 != null) {
                                                                    lValueOf2 = Long.valueOf(r9VarJ2.y());
                                                                }
                                                            } else {
                                                                list4 = list4;
                                                                zI2 = zI2;
                                                                zK2 = zK2;
                                                            }
                                                            z10 = true;
                                                        }
                                                        z11 = zI2;
                                                        list5 = list4;
                                                        z12 = zK2;
                                                        if (z8) {
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).e0();
                                                            v9Var.c();
                                                            ((w9) v9Var.f17106b).d0(arrayList4);
                                                        }
                                                        if (z10) {
                                                            u(v9Var.q(), true, lValueOf, lValueOf2);
                                                        }
                                                        if (v9Var.Z() != 0) {
                                                            if (e0().K(str3, e0.C0)) {
                                                                v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                                                            }
                                                            daVarB = v3VarY.b();
                                                            if (daVarB != null) {
                                                                v9Var.D(daVarB);
                                                            }
                                                            t9VarA.c();
                                                            ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                                                        }
                                                        i10 = i14 + 1;
                                                        i11 = i13;
                                                        size = i22;
                                                        list4 = list5;
                                                        zI2 = z11;
                                                        zK2 = z12;
                                                    }
                                                    if (((u9) t9VarA.f17106b).u() == 0) {
                                                        p(arrayList);
                                                        z(false, 204, null, null, str3, Collections.EMPTY_LIST, null);
                                                        return;
                                                    }
                                                    u9Var = (u9) t9VarA.f();
                                                    arrayList2 = new ArrayList();
                                                    q2Var = v3VarY.f35787c;
                                                    if (q2Var == q2.SGTM_CLIENT) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    if (q2Var == q2.SGTM) {
                                                        it = ((u9) t9VarA.f()).t().iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                if (((w9) it.next()).R()) {
                                                                    string = UUID.randomUUID().toString();
                                                                    break;
                                                                }
                                                            } else {
                                                                string = null;
                                                                break;
                                                            }
                                                        }
                                                        u9 u9Var9 = (u9) t9VarA.f();
                                                        h().x();
                                                        l0();
                                                        t9VarB = u9.B(u9Var9);
                                                        if (!TextUtils.isEmpty(string)) {
                                                            t9VarB.c();
                                                            ((u9) t9VarB.f17106b).G(string);
                                                        }
                                                        strM = f0().M(str3);
                                                        if (!TextUtils.isEmpty(strM)) {
                                                            t9VarB.j(strM);
                                                        }
                                                        arrayList3 = new ArrayList();
                                                        it2 = u9Var9.t().iterator();
                                                        while (it2.hasNext()) {
                                                            v9 v9VarZ3 = w9.Z((w9) it2.next());
                                                            v9VarZ3.c();
                                                            ((w9) v9VarZ3.f17106b).W0();
                                                            arrayList3.add((w9) v9VarZ3.f());
                                                        }
                                                        t9VarB.c();
                                                        ((u9) t9VarB.f17106b).F();
                                                        t9VarB.c();
                                                        ((u9) t9VarB.f17106b).E(arrayList3);
                                                        xs xsVarF5 = c().F();
                                                        if (TextUtils.isEmpty(string)) {
                                                            strI = "null";
                                                        } else {
                                                            strI = t9VarB.i();
                                                        }
                                                        xsVarF5.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                        u9Var2 = (u9) t9VarB.f();
                                                        if (TextUtils.isEmpty(string)) {
                                                            u9 u9Var10 = (u9) t9VarA.f();
                                                            h().x();
                                                            l0();
                                                            t9VarA2 = u9.A();
                                                            c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                            t9VarA2.c();
                                                            ((u9) t9VarA2.f17106b).G(string);
                                                            while (r0.hasNext()) {
                                                                v9 v9VarY3 = w9.Y();
                                                                String strS3 = w9Var3.S();
                                                                v9VarY3.c();
                                                                ((w9) v9VarY3.f17106b).V0(strS3);
                                                                int iO2 = w9Var3.O0();
                                                                v9VarY3.c();
                                                                ((w9) v9VarY3.f17106b).n1(iO2);
                                                                t9VarA2.c();
                                                                ((u9) t9VarA2.f17106b).D((w9) v9VarY3.f());
                                                            }
                                                            u9 u9Var11 = (u9) t9VarA2.f();
                                                            strM2 = w3Var.f35702b.f0().M(str3);
                                                            zIsEmpty = TextUtils.isEmpty(strM2);
                                                            q2Var2 = q2.GOOGLE_SIGNAL;
                                                            q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                                                            if (zIsEmpty) {
                                                                Uri uri3 = Uri.parse((String) e0.f35492s.a(null));
                                                                Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                                                String authority3 = uri3.getAuthority();
                                                                StringBuilder sb6 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority3).length());
                                                                sb6.append(strM2);
                                                                sb6.append(".");
                                                                sb6.append(authority3);
                                                                builderBuildUpon3.authority(sb6.toString());
                                                                String string4 = builderBuildUpon3.build().toString();
                                                                if (z2) {
                                                                    q2Var2 = q2Var3;
                                                                }
                                                                str2 = null;
                                                                v3Var = new v3(string4, Collections.EMPTY_MAP, q2Var2, null);
                                                            } else {
                                                                str2 = null;
                                                                String str6 = (String) e0.f35492s.a(null);
                                                                if (z2) {
                                                                    q2Var2 = q2Var3;
                                                                }
                                                                v3Var = new v3(str6, Collections.EMPTY_MAP, q2Var2, null);
                                                            }
                                                            arrayList2.add(Pair.create(u9Var11, v3Var));
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (z2) {
                                                            t9Var = (t9) u9Var2.k();
                                                            while (i12 < u9Var2.u()) {
                                                                v9 v9Var5 = (v9) u9Var2.v(i12).k();
                                                                v9Var5.e0();
                                                                v9Var5.E(j);
                                                                t9Var.c();
                                                                ((u9) t9Var.f17106b).C(i12, (w9) v9Var5.f());
                                                            }
                                                            arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                                                            p(arrayList);
                                                            z(false, 204, null, null, str, arrayList2, null);
                                                            if (s(str, v3VarY.a())) {
                                                                c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                                                                intent = new Intent();
                                                                intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                                intent.setPackage(str);
                                                                contextI = j1Var.i();
                                                                if (Build.VERSION.SDK_INT < i4) {
                                                                    contextI.sendBroadcast(intent);
                                                                    return;
                                                                } else {
                                                                    contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                                                    return;
                                                                }
                                                            }
                                                            return;
                                                        }
                                                        str3 = str;
                                                        u9Var = u9Var2;
                                                    } else if (z2) {
                                                        z2 = true;
                                                        it = ((u9) t9VarA.f()).t().iterator();
                                                        while (true) {
                                                            if (it.hasNext()) {
                                                                if (((w9) it.next()).R()) {
                                                                    string = UUID.randomUUID().toString();
                                                                    break;
                                                                }
                                                            } else {
                                                                string = null;
                                                                break;
                                                            }
                                                        }
                                                        u9 u9Var12 = (u9) t9VarA.f();
                                                        h().x();
                                                        l0();
                                                        t9VarB = u9.B(u9Var12);
                                                        if (!TextUtils.isEmpty(string)) {
                                                            t9VarB.c();
                                                            ((u9) t9VarB.f17106b).G(string);
                                                        }
                                                        strM = f0().M(str3);
                                                        if (!TextUtils.isEmpty(strM)) {
                                                            t9VarB.j(strM);
                                                        }
                                                        arrayList3 = new ArrayList();
                                                        it2 = u9Var12.t().iterator();
                                                        while (it2.hasNext()) {
                                                            v9 v9VarZ4 = w9.Z((w9) it2.next());
                                                            v9VarZ4.c();
                                                            ((w9) v9VarZ4.f17106b).W0();
                                                            arrayList3.add((w9) v9VarZ4.f());
                                                        }
                                                        t9VarB.c();
                                                        ((u9) t9VarB.f17106b).F();
                                                        t9VarB.c();
                                                        ((u9) t9VarB.f17106b).E(arrayList3);
                                                        xs xsVarF6 = c().F();
                                                        if (TextUtils.isEmpty(string)) {
                                                            strI = "null";
                                                        } else {
                                                            strI = t9VarB.i();
                                                        }
                                                        xsVarF6.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                        u9Var2 = (u9) t9VarB.f();
                                                        if (TextUtils.isEmpty(string)) {
                                                            u9 u9Var13 = (u9) t9VarA.f();
                                                            h().x();
                                                            l0();
                                                            t9VarA2 = u9.A();
                                                            c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                            t9VarA2.c();
                                                            ((u9) t9VarA2.f17106b).G(string);
                                                            while (r0.hasNext()) {
                                                                v9 v9VarY4 = w9.Y();
                                                                String strS4 = w9Var3.S();
                                                                v9VarY4.c();
                                                                ((w9) v9VarY4.f17106b).V0(strS4);
                                                                int iO3 = w9Var3.O0();
                                                                v9VarY4.c();
                                                                ((w9) v9VarY4.f17106b).n1(iO3);
                                                                t9VarA2.c();
                                                                ((u9) t9VarA2.f17106b).D((w9) v9VarY4.f());
                                                            }
                                                            u9 u9Var14 = (u9) t9VarA2.f();
                                                            strM2 = w3Var.f35702b.f0().M(str3);
                                                            zIsEmpty = TextUtils.isEmpty(strM2);
                                                            q2Var2 = q2.GOOGLE_SIGNAL;
                                                            q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                                                            if (zIsEmpty) {
                                                                Uri uri4 = Uri.parse((String) e0.f35492s.a(null));
                                                                Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                                                                String authority4 = uri4.getAuthority();
                                                                StringBuilder sb7 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority4).length());
                                                                sb7.append(strM2);
                                                                sb7.append(".");
                                                                sb7.append(authority4);
                                                                builderBuildUpon4.authority(sb7.toString());
                                                                String string5 = builderBuildUpon4.build().toString();
                                                                if (z2) {
                                                                    q2Var2 = q2Var3;
                                                                }
                                                                str2 = null;
                                                                v3Var = new v3(string5, Collections.EMPTY_MAP, q2Var2, null);
                                                            } else {
                                                                str2 = null;
                                                                String str7 = (String) e0.f35492s.a(null);
                                                                if (z2) {
                                                                    q2Var2 = q2Var3;
                                                                }
                                                                v3Var = new v3(str7, Collections.EMPTY_MAP, q2Var2, null);
                                                            }
                                                            arrayList2.add(Pair.create(u9Var14, v3Var));
                                                        } else {
                                                            str2 = null;
                                                        }
                                                        if (z2) {
                                                            t9Var = (t9) u9Var2.k();
                                                            while (i12 < u9Var2.u()) {
                                                                v9 v9Var6 = (v9) u9Var2.v(i12).k();
                                                                v9Var6.e0();
                                                                v9Var6.E(j);
                                                                t9Var.c();
                                                                ((u9) t9Var.f17106b).C(i12, (w9) v9Var6.f());
                                                            }
                                                            arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                                                            p(arrayList);
                                                            z(false, 204, null, null, str, arrayList2, null);
                                                            if (s(str, v3VarY.a())) {
                                                                c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                                                                intent = new Intent();
                                                                intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                                intent.setPackage(str);
                                                                contextI = j1Var.i();
                                                                if (Build.VERSION.SDK_INT < i4) {
                                                                    contextI.sendBroadcast(intent);
                                                                    return;
                                                                } else {
                                                                    contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                                                    return;
                                                                }
                                                            }
                                                            return;
                                                        }
                                                        str3 = str;
                                                        u9Var = u9Var2;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    w0Var = this.f35876b;
                                                    T(w0Var);
                                                    if (w0Var.B()) {
                                                        if (Log.isLoggable(c().J(), 2)) {
                                                            strA0 = j0().a0(u9Var);
                                                        } else {
                                                            strA0 = str2;
                                                        }
                                                        j0();
                                                        byte[] bArrA2 = u9Var.a();
                                                        p(arrayList);
                                                        this.E.E.b(j);
                                                        c().F().h("Uploading data. app, uncompressed size, data", str3, Integer.valueOf(bArrA2.length), strA0);
                                                        this.Q = true;
                                                        T(w0Var);
                                                        w0Var.F(str3, v3VarY, u9Var, new k9.e((z3) this, str3, arrayList2));
                                                    }
                                                }
                                            }
                                            gZIPInputStream.close();
                                            byteArrayInputStream.close();
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            if (!arrayList8.isEmpty() && byteArray.length + length > iMax) {
                                                break;
                                            }
                                            try {
                                                v9 v9Var7 = (v9) b4.k0(w9.Y(), byteArray);
                                                if (!arrayList8.isEmpty()) {
                                                    w9 w9Var4 = (w9) ((Pair) arrayList8.get(0)).first;
                                                    w9 w9Var5 = (w9) v9Var7.f();
                                                    if (!w9Var4.y0().equals(w9Var5.y0()) || !w9Var4.F0().equals(w9Var5.F0()) || w9Var4.H0() != w9Var5.H0() || !w9Var4.J0().equals(w9Var5.J0())) {
                                                        break;
                                                    }
                                                    Iterator it14 = w9Var4.Z1().iterator();
                                                    while (true) {
                                                        if (!it14.hasNext()) {
                                                            jZ = -1;
                                                            break;
                                                        }
                                                        fa faVar = (fa) it14.next();
                                                        Iterator it15 = it14;
                                                        if ("_npa".equals(faVar.v())) {
                                                            jZ = faVar.z();
                                                            break;
                                                        }
                                                        it14 = it15;
                                                    }
                                                    Iterator it16 = w9Var5.Z1().iterator();
                                                    while (true) {
                                                        if (!it16.hasNext()) {
                                                            jZ2 = -1;
                                                            break;
                                                        }
                                                        fa faVar2 = (fa) it16.next();
                                                        if ("_npa".equals(faVar2.v())) {
                                                            jZ2 = faVar2.z();
                                                            break;
                                                        }
                                                    }
                                                    if (jZ != jZ2) {
                                                        break;
                                                    }
                                                }
                                                if (!cursorQuery.isNull(2)) {
                                                    int i23 = cursorQuery.getInt(2);
                                                    v9Var7.c();
                                                    ((w9) v9Var7.f17106b).X0(i23);
                                                }
                                                length += byteArray.length;
                                                arrayList8.add(Pair.create((w9) v9Var7.f(), Long.valueOf(j11)));
                                            } catch (IOException e20) {
                                                j1Var4.c().B().g("Failed to merge queued bundle. appId", t0.G(str3), e20);
                                            }
                                            j1Var4 = j1Var4;
                                            r22 = r22;
                                            if (cursorQuery.moveToNext() || length > iMax) {
                                                break;
                                                break;
                                            }
                                            r10 = r22;
                                            j1Var4 = j1Var4;
                                            i18 = 0;
                                            i19 = 1;
                                        } catch (IOException e21) {
                                            e = e21;
                                            r22 = r10;
                                        }
                                    } catch (IOException e22) {
                                        e = e22;
                                        r22 = r10;
                                        j1Var4 = j1Var4;
                                    }
                                }
                                cursorQuery.close();
                                list2 = arrayList8;
                                r23 = r22;
                            } else {
                                list = Collections.EMPTY_LIST;
                                r25 = "rowid";
                                cursorQuery.close();
                                r24 = r25;
                                list2 = list;
                                r23 = r24;
                            }
                        } catch (SQLiteException e23) {
                            e = e23;
                            j1Var4 = j1Var4;
                        }
                    } catch (SQLiteException e24) {
                        e = e24;
                        cursorQuery = null;
                        j1Var4.c().B().g("Error querying bundles. appId", t0.G(str3), e);
                        list = Collections.EMPTY_LIST;
                        r25 = r22;
                        r24 = r22;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            r24 = r25;
                        }
                        list2 = list;
                        r23 = r24;
                        if (list2.isEmpty()) {
                            return;
                        }
                        s3Var = com.google.android.gms.internal.measurement.s3.f17634b;
                        g gVarE1 = e0();
                        d0Var = e0.f35457c1;
                        zK = gVarE1.K(null, d0Var);
                        u1Var = u1.ANALYTICS_STORAGE;
                        if (zK) {
                            if (!e0().K(null, d0Var)) {
                                i4 = 34;
                                list6 = list2;
                            } else if (a(str3).i(u1Var)) {
                                i4 = 34;
                                arrayList5 = new ArrayList(list2.size());
                                m mVarG3 = g0();
                                j1Var2 = (j1) mVarG3.f20791a;
                                w8.z.e(str3);
                                mVarG3.x();
                                mVarG3.y();
                                arrayList6 = new ArrayList();
                                sQLiteDatabaseQ0 = mVarG3.q0();
                                j1Var2.f().getClass();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                cursorQuery2 = sQLiteDatabaseQ0.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                if (cursorQuery2.moveToFirst()) {
                                    j1Var3 = j1Var2;
                                    while (true) {
                                        arrayList6.add((o9) ((n9) b4.k0(o9.J(), cursorQuery2.getBlob(0))).f());
                                        if (!cursorQuery2.moveToNext()) {
                                            break;
                                            break;
                                        } else {
                                            cursorQuery2 = cursorQuery2;
                                            arrayList6 = arrayList6;
                                        }
                                    }
                                    cursorQuery2.close();
                                    int iDelete3 = sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                    xs xsVarF7 = j1Var3.c().F();
                                    StringBuilder sb8 = new StringBuilder(String.valueOf(iDelete3).length() + 34);
                                    sb8.append("Pruned ");
                                    sb8.append(iDelete3);
                                    sb8.append(" NO_DATA mode events. appId");
                                    xsVarF7.f(str3, sb8.toString());
                                } else {
                                    arrayList6 = arrayList6;
                                    cursorQuery2.close();
                                }
                                list7 = arrayList6;
                                it5 = list2.iterator();
                                z13 = true;
                                while (it5.hasNext()) {
                                    Pair pair4 = (Pair) it5.next();
                                    v9Var2 = (v9) ((w9) pair4.first).k();
                                    if (z13) {
                                        List listY4 = v9Var2.Y();
                                        v9Var2.c();
                                        ((w9) v9Var2.f17106b).e0();
                                        v9Var2.c();
                                        ((w9) v9Var2.f17106b).d0(list7);
                                        v9Var2.c();
                                        ((w9) v9Var2.f17106b).d0(listY4);
                                        z13 = false;
                                    }
                                    h9 h9VarU4 = k9.u();
                                    n8VarV = f0().V(str3);
                                    arrayList7 = new ArrayList();
                                    if (n8VarV != null) {
                                        it6 = n8VarV.t().iterator();
                                        while (it6.hasNext()) {
                                            k8 k8Var4 = (k8) it6.next();
                                            Iterator it17 = it5;
                                            i9 i9VarT4 = j9.t();
                                            boolean z110 = z13;
                                            iT = k8Var4.t() - 1;
                                            List list14 = list7;
                                            if (iT != 1) {
                                                it7 = it6;
                                                i16 = 3;
                                                i17 = 2;
                                            } else if (iT != 2) {
                                                it7 = it6;
                                                i16 = 3;
                                                if (iT != 3) {
                                                    i17 = 4;
                                                } else if (iT != 4) {
                                                    i17 = 1;
                                                } else {
                                                    i17 = 5;
                                                }
                                            } else {
                                                it7 = it6;
                                                i16 = 3;
                                                i17 = 3;
                                            }
                                            i9VarT4.i(i17);
                                            iV = k8Var4.v() - 1;
                                            if (iV != 1) {
                                                i16 = 2;
                                            } else if (iV != 2) {
                                                i16 = 1;
                                            }
                                            i9VarT4.j(i16);
                                            arrayList7.add((j9) i9VarT4.f());
                                            it5 = it17;
                                            list7 = list14;
                                            z13 = z110;
                                            it6 = it7;
                                        }
                                    }
                                    Iterator it18 = it5;
                                    boolean z111 = z13;
                                    List list15 = list7;
                                    h9VarU4.i(arrayList7);
                                    v9Var2.F(h9VarU4);
                                    arrayList5.add(Pair.create((w9) v9Var2.f(), (Long) pair4.second));
                                    it5 = it18;
                                    list7 = list15;
                                    z13 = z111;
                                }
                                list6 = arrayList5;
                            } else {
                                i4 = 34;
                                arrayList5 = new ArrayList(list2.size());
                                m mVarG4 = g0();
                                j1Var2 = (j1) mVarG4.f20791a;
                                w8.z.e(str3);
                                mVarG4.x();
                                mVarG4.y();
                                arrayList6 = new ArrayList();
                                sQLiteDatabaseQ0 = mVarG4.q0();
                                j1Var2.f().getClass();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                cursorQuery2 = sQLiteDatabaseQ0.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                if (cursorQuery2.moveToFirst()) {
                                    j1Var3 = j1Var2;
                                    while (true) {
                                        arrayList6.add((o9) ((n9) b4.k0(o9.J(), cursorQuery2.getBlob(0))).f());
                                        if (!cursorQuery2.moveToNext()) {
                                            break;
                                            break;
                                        } else {
                                            cursorQuery2 = cursorQuery2;
                                            arrayList6 = arrayList6;
                                        }
                                    }
                                    cursorQuery2.close();
                                    int iDelete4 = sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                                    xs xsVarF8 = j1Var3.c().F();
                                    StringBuilder sb9 = new StringBuilder(String.valueOf(iDelete4).length() + 34);
                                    sb9.append("Pruned ");
                                    sb9.append(iDelete4);
                                    sb9.append(" NO_DATA mode events. appId");
                                    xsVarF8.f(str3, sb9.toString());
                                } else {
                                    arrayList6 = arrayList6;
                                    cursorQuery2.close();
                                }
                                list7 = arrayList6;
                                it5 = list2.iterator();
                                z13 = true;
                                while (it5.hasNext()) {
                                    Pair pair5 = (Pair) it5.next();
                                    v9Var2 = (v9) ((w9) pair5.first).k();
                                    if (z13) {
                                        List listY5 = v9Var2.Y();
                                        v9Var2.c();
                                        ((w9) v9Var2.f17106b).e0();
                                        v9Var2.c();
                                        ((w9) v9Var2.f17106b).d0(list7);
                                        v9Var2.c();
                                        ((w9) v9Var2.f17106b).d0(listY5);
                                        z13 = false;
                                    }
                                    h9 h9VarU5 = k9.u();
                                    n8VarV = f0().V(str3);
                                    arrayList7 = new ArrayList();
                                    if (n8VarV != null) {
                                        it6 = n8VarV.t().iterator();
                                        while (it6.hasNext()) {
                                            k8 k8Var5 = (k8) it6.next();
                                            Iterator it19 = it5;
                                            i9 i9VarT5 = j9.t();
                                            boolean z112 = z13;
                                            iT = k8Var5.t() - 1;
                                            List list16 = list7;
                                            if (iT != 1) {
                                                it7 = it6;
                                                i16 = 3;
                                                i17 = 2;
                                            } else if (iT != 2) {
                                                it7 = it6;
                                                i16 = 3;
                                                if (iT != 3) {
                                                    i17 = 4;
                                                } else if (iT != 4) {
                                                    i17 = 1;
                                                } else {
                                                    i17 = 5;
                                                }
                                            } else {
                                                it7 = it6;
                                                i16 = 3;
                                                i17 = 3;
                                            }
                                            i9VarT5.i(i17);
                                            iV = k8Var5.v() - 1;
                                            if (iV != 1) {
                                                i16 = 2;
                                            } else if (iV != 2) {
                                                i16 = 1;
                                            }
                                            i9VarT5.j(i16);
                                            arrayList7.add((j9) i9VarT5.f());
                                            it5 = it19;
                                            list7 = list16;
                                            z13 = z112;
                                            it6 = it7;
                                        }
                                    }
                                    Iterator it110 = it5;
                                    boolean z113 = z13;
                                    List list17 = list7;
                                    h9VarU5.i(arrayList7);
                                    v9Var2.F(h9VarU5);
                                    arrayList5.add(Pair.create((w9) v9Var2.f(), (Long) pair5.second));
                                    it5 = it110;
                                    list7 = list17;
                                    z13 = z113;
                                }
                                list6 = arrayList5;
                            }
                            zIsEmpty2 = list6.isEmpty();
                            list3 = list6;
                            if (zIsEmpty2) {
                                return;
                            }
                        } else {
                            i4 = 34;
                            list3 = list2;
                        }
                        v1VarA = a(str3);
                        u1Var2 = u1.AD_STORAGE;
                        if (v1VarA.i(u1Var2)) {
                            i10 = 0;
                            listSubList = list3;
                            break;
                        }
                        it4 = list3.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                strZ2 = null;
                                break;
                            }
                            w9Var2 = (w9) ((Pair) it4.next()).first;
                            if (!w9Var2.z().isEmpty()) {
                                strZ2 = w9Var2.z();
                                break;
                            }
                        }
                        if (strZ2 != null) {
                            i10 = 0;
                            listSubList = list3;
                            break;
                        }
                        i15 = 0;
                        while (true) {
                            if (i15 < list3.size()) {
                                i10 = 0;
                                listSubList = list3;
                                break;
                            }
                            w9Var = (w9) ((Pair) list3.get(i15)).first;
                            if (!w9Var.z().isEmpty()) {
                                i10 = 0;
                                listSubList = list3.subList(0, i15);
                                break;
                            }
                            i15++;
                        }
                        t9VarA = u9.A();
                        size = listSubList.size();
                        arrayList = new ArrayList(listSubList.size());
                        if (e0().y(str3)) {
                            i11 = i10;
                        } else {
                            i11 = i10;
                        }
                        zI = a(str3).i(u1Var2);
                        zI2 = a(str3).i(u1Var);
                        zK2 = e0().K(str3, e0.M0);
                        w3Var = this.F;
                        v3VarY = w3Var.y(str3);
                        list4 = listSubList;
                        while (true) {
                            j1Var = this.H;
                            if (i10 < size) {
                                break;
                                break;
                            }
                            v9Var = (v9) ((w9) ((Pair) list4.get(i10)).first).k();
                            int i24 = size;
                            arrayList.add((Long) ((Pair) list4.get(i10)).second);
                            e0().E();
                            v9Var.u();
                            v9Var.c();
                            ((w9) v9Var.f17106b).j0(j);
                            j1Var.getClass();
                            v9Var.L();
                            if (i11 == 0) {
                                v9Var.c();
                                ((w9) v9Var.f17106b).W0();
                            }
                            if (!zI) {
                                v9Var.c();
                                ((w9) v9Var.f17106b).D1();
                                v9Var.c();
                                ((w9) v9Var.f17106b).F1();
                            }
                            if (!zI2) {
                                v9Var.c();
                                ((w9) v9Var.f17106b).H1();
                            }
                            v(v9Var, str3);
                            if (!zK2) {
                                v9Var.c();
                                ((w9) v9Var.f17106b).d1();
                            }
                            if (!zI2) {
                                v9Var.c();
                                ((w9) v9Var.f17106b).P1();
                            }
                            strZ = ((w9) v9Var.f17106b).z();
                            if (TextUtils.isEmpty(strZ)) {
                                i13 = i11;
                                if (strZ.equals("00000000-0000-0000-0000-000000000000")) {
                                    i14 = i10;
                                    z11 = zI2;
                                    list5 = list4;
                                    z12 = zK2;
                                }
                                if (v9Var.Z() != 0) {
                                    if (e0().K(str3, e0.C0)) {
                                        v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                                    }
                                    daVarB = v3VarY.b();
                                    if (daVarB != null) {
                                        v9Var.D(daVarB);
                                    }
                                    t9VarA.c();
                                    ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                                }
                                i10 = i14 + 1;
                                i11 = i13;
                                size = i24;
                                list4 = list5;
                                zI2 = z11;
                                zK2 = z12;
                            } else {
                                i13 = i11;
                            }
                            arrayList4 = new ArrayList(v9Var.Y());
                            it3 = arrayList4.iterator();
                            i14 = i10;
                            lValueOf = null;
                            lValueOf2 = null;
                            z8 = false;
                            z10 = false;
                            while (it3.hasNext()) {
                                zI2 = zI2;
                                o9Var = (o9) it3.next();
                                list4 = list4;
                                zK2 = zK2;
                                if ("_fx".equals(o9Var.y())) {
                                    it3.remove();
                                    z8 = true;
                                } else if ("_f".equals(o9Var.y())) {
                                    j0();
                                    r9VarJ = b4.J(o9Var, "_pfo");
                                    if (r9VarJ != null) {
                                        lValueOf = Long.valueOf(r9VarJ.y());
                                    }
                                    j0();
                                    r9VarJ2 = b4.J(o9Var, "_uwa");
                                    if (r9VarJ2 != null) {
                                        lValueOf2 = Long.valueOf(r9VarJ2.y());
                                    }
                                } else {
                                    list4 = list4;
                                    zI2 = zI2;
                                    zK2 = zK2;
                                }
                                z10 = true;
                            }
                            z11 = zI2;
                            list5 = list4;
                            z12 = zK2;
                            if (z8) {
                                v9Var.c();
                                ((w9) v9Var.f17106b).e0();
                                v9Var.c();
                                ((w9) v9Var.f17106b).d0(arrayList4);
                            }
                            if (z10) {
                                u(v9Var.q(), true, lValueOf, lValueOf2);
                            }
                            if (v9Var.Z() != 0) {
                                if (e0().K(str3, e0.C0)) {
                                    v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                                }
                                daVarB = v3VarY.b();
                                if (daVarB != null) {
                                    v9Var.D(daVarB);
                                }
                                t9VarA.c();
                                ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                            }
                            i10 = i14 + 1;
                            i11 = i13;
                            size = i24;
                            list4 = list5;
                            zI2 = z11;
                            zK2 = z12;
                        }
                        if (((u9) t9VarA.f17106b).u() == 0) {
                            p(arrayList);
                            z(false, 204, null, null, str3, Collections.EMPTY_LIST, null);
                            return;
                        }
                        u9Var = (u9) t9VarA.f();
                        arrayList2 = new ArrayList();
                        q2Var = v3VarY.f35787c;
                        if (q2Var == q2.SGTM_CLIENT) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (q2Var == q2.SGTM) {
                            it = ((u9) t9VarA.f()).t().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((w9) it.next()).R()) {
                                        string = UUID.randomUUID().toString();
                                        break;
                                    }
                                } else {
                                    string = null;
                                    break;
                                }
                            }
                            u9 u9Var15 = (u9) t9VarA.f();
                            h().x();
                            l0();
                            t9VarB = u9.B(u9Var15);
                            if (!TextUtils.isEmpty(string)) {
                                t9VarB.c();
                                ((u9) t9VarB.f17106b).G(string);
                            }
                            strM = f0().M(str3);
                            if (!TextUtils.isEmpty(strM)) {
                                t9VarB.j(strM);
                            }
                            arrayList3 = new ArrayList();
                            it2 = u9Var15.t().iterator();
                            while (it2.hasNext()) {
                                v9 v9VarZ5 = w9.Z((w9) it2.next());
                                v9VarZ5.c();
                                ((w9) v9VarZ5.f17106b).W0();
                                arrayList3.add((w9) v9VarZ5.f());
                            }
                            t9VarB.c();
                            ((u9) t9VarB.f17106b).F();
                            t9VarB.c();
                            ((u9) t9VarB.f17106b).E(arrayList3);
                            xs xsVarF9 = c().F();
                            if (TextUtils.isEmpty(string)) {
                                strI = "null";
                            } else {
                                strI = t9VarB.i();
                            }
                            xsVarF9.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                            u9Var2 = (u9) t9VarB.f();
                            if (TextUtils.isEmpty(string)) {
                                u9 u9Var16 = (u9) t9VarA.f();
                                h().x();
                                l0();
                                t9VarA2 = u9.A();
                                c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                t9VarA2.c();
                                ((u9) t9VarA2.f17106b).G(string);
                                while (r0.hasNext()) {
                                    v9 v9VarY5 = w9.Y();
                                    String strS5 = w9Var3.S();
                                    v9VarY5.c();
                                    ((w9) v9VarY5.f17106b).V0(strS5);
                                    int iO4 = w9Var3.O0();
                                    v9VarY5.c();
                                    ((w9) v9VarY5.f17106b).n1(iO4);
                                    t9VarA2.c();
                                    ((u9) t9VarA2.f17106b).D((w9) v9VarY5.f());
                                }
                                u9 u9Var17 = (u9) t9VarA2.f();
                                strM2 = w3Var.f35702b.f0().M(str3);
                                zIsEmpty = TextUtils.isEmpty(strM2);
                                q2Var2 = q2.GOOGLE_SIGNAL;
                                q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                                if (zIsEmpty) {
                                    Uri uri5 = Uri.parse((String) e0.f35492s.a(null));
                                    Uri.Builder builderBuildUpon5 = uri5.buildUpon();
                                    String authority5 = uri5.getAuthority();
                                    StringBuilder sb10 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority5).length());
                                    sb10.append(strM2);
                                    sb10.append(".");
                                    sb10.append(authority5);
                                    builderBuildUpon5.authority(sb10.toString());
                                    String string6 = builderBuildUpon5.build().toString();
                                    if (z2) {
                                        q2Var2 = q2Var3;
                                    }
                                    str2 = null;
                                    v3Var = new v3(string6, Collections.EMPTY_MAP, q2Var2, null);
                                } else {
                                    str2 = null;
                                    String str8 = (String) e0.f35492s.a(null);
                                    if (z2) {
                                        q2Var2 = q2Var3;
                                    }
                                    v3Var = new v3(str8, Collections.EMPTY_MAP, q2Var2, null);
                                }
                                arrayList2.add(Pair.create(u9Var17, v3Var));
                            } else {
                                str2 = null;
                            }
                            if (z2) {
                                t9Var = (t9) u9Var2.k();
                                while (i12 < u9Var2.u()) {
                                    v9 v9Var8 = (v9) u9Var2.v(i12).k();
                                    v9Var8.e0();
                                    v9Var8.E(j);
                                    t9Var.c();
                                    ((u9) t9Var.f17106b).C(i12, (w9) v9Var8.f());
                                }
                                arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                                p(arrayList);
                                z(false, 204, null, null, str, arrayList2, null);
                                if (s(str, v3VarY.a())) {
                                    c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                                    intent = new Intent();
                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    intent.setPackage(str);
                                    contextI = j1Var.i();
                                    if (Build.VERSION.SDK_INT < i4) {
                                        contextI.sendBroadcast(intent);
                                        return;
                                    } else {
                                        contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                        return;
                                    }
                                }
                                return;
                            }
                            str3 = str;
                            u9Var = u9Var2;
                        } else if (z2) {
                            z2 = true;
                            it = ((u9) t9VarA.f()).t().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((w9) it.next()).R()) {
                                        string = UUID.randomUUID().toString();
                                        break;
                                    }
                                } else {
                                    string = null;
                                    break;
                                }
                            }
                            u9 u9Var18 = (u9) t9VarA.f();
                            h().x();
                            l0();
                            t9VarB = u9.B(u9Var18);
                            if (!TextUtils.isEmpty(string)) {
                                t9VarB.c();
                                ((u9) t9VarB.f17106b).G(string);
                            }
                            strM = f0().M(str3);
                            if (!TextUtils.isEmpty(strM)) {
                                t9VarB.j(strM);
                            }
                            arrayList3 = new ArrayList();
                            it2 = u9Var18.t().iterator();
                            while (it2.hasNext()) {
                                v9 v9VarZ6 = w9.Z((w9) it2.next());
                                v9VarZ6.c();
                                ((w9) v9VarZ6.f17106b).W0();
                                arrayList3.add((w9) v9VarZ6.f());
                            }
                            t9VarB.c();
                            ((u9) t9VarB.f17106b).F();
                            t9VarB.c();
                            ((u9) t9VarB.f17106b).E(arrayList3);
                            xs xsVarF10 = c().F();
                            if (TextUtils.isEmpty(string)) {
                                strI = "null";
                            } else {
                                strI = t9VarB.i();
                            }
                            xsVarF10.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                            u9Var2 = (u9) t9VarB.f();
                            if (TextUtils.isEmpty(string)) {
                                u9 u9Var19 = (u9) t9VarA.f();
                                h().x();
                                l0();
                                t9VarA2 = u9.A();
                                c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                t9VarA2.c();
                                ((u9) t9VarA2.f17106b).G(string);
                                while (r0.hasNext()) {
                                    v9 v9VarY6 = w9.Y();
                                    String strS6 = w9Var3.S();
                                    v9VarY6.c();
                                    ((w9) v9VarY6.f17106b).V0(strS6);
                                    int iO5 = w9Var3.O0();
                                    v9VarY6.c();
                                    ((w9) v9VarY6.f17106b).n1(iO5);
                                    t9VarA2.c();
                                    ((u9) t9VarA2.f17106b).D((w9) v9VarY6.f());
                                }
                                u9 u9Var110 = (u9) t9VarA2.f();
                                strM2 = w3Var.f35702b.f0().M(str3);
                                zIsEmpty = TextUtils.isEmpty(strM2);
                                q2Var2 = q2.GOOGLE_SIGNAL;
                                q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                                if (zIsEmpty) {
                                    Uri uri6 = Uri.parse((String) e0.f35492s.a(null));
                                    Uri.Builder builderBuildUpon6 = uri6.buildUpon();
                                    String authority6 = uri6.getAuthority();
                                    StringBuilder sb11 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority6).length());
                                    sb11.append(strM2);
                                    sb11.append(".");
                                    sb11.append(authority6);
                                    builderBuildUpon6.authority(sb11.toString());
                                    String string7 = builderBuildUpon6.build().toString();
                                    if (z2) {
                                        q2Var2 = q2Var3;
                                    }
                                    str2 = null;
                                    v3Var = new v3(string7, Collections.EMPTY_MAP, q2Var2, null);
                                } else {
                                    str2 = null;
                                    String str9 = (String) e0.f35492s.a(null);
                                    if (z2) {
                                        q2Var2 = q2Var3;
                                    }
                                    v3Var = new v3(str9, Collections.EMPTY_MAP, q2Var2, null);
                                }
                                arrayList2.add(Pair.create(u9Var110, v3Var));
                            } else {
                                str2 = null;
                            }
                            if (z2) {
                                t9Var = (t9) u9Var2.k();
                                while (i12 < u9Var2.u()) {
                                    v9 v9Var9 = (v9) u9Var2.v(i12).k();
                                    v9Var9.e0();
                                    v9Var9.E(j);
                                    t9Var.c();
                                    ((u9) t9Var.f17106b).C(i12, (w9) v9Var9.f());
                                }
                                arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                                p(arrayList);
                                z(false, 204, null, null, str, arrayList2, null);
                                if (s(str, v3VarY.a())) {
                                    c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                                    intent = new Intent();
                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    intent.setPackage(str);
                                    contextI = j1Var.i();
                                    if (Build.VERSION.SDK_INT < i4) {
                                        contextI.sendBroadcast(intent);
                                        return;
                                    } else {
                                        contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                        return;
                                    }
                                }
                                return;
                            }
                            str3 = str;
                            u9Var = u9Var2;
                        } else {
                            str2 = null;
                        }
                        w0Var = this.f35876b;
                        T(w0Var);
                        if (w0Var.B()) {
                            if (Log.isLoggable(c().J(), 2)) {
                                strA0 = j0().a0(u9Var);
                            } else {
                                strA0 = str2;
                            }
                            j0();
                            byte[] bArrA3 = u9Var.a();
                            p(arrayList);
                            this.E.E.b(j);
                            c().F().h("Uploading data. app, uncompressed size, data", str3, Integer.valueOf(bArrA3.length), strA0);
                            this.Q = true;
                            T(w0Var);
                            w0Var.F(str3, v3VarY, u9Var, new k9.e((z3) this, str3, arrayList2));
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r14 = 0;
                    if (r14 != 0) {
                        r14.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e25) {
                e = e25;
                j10 = -1;
            }
            if (list2.isEmpty()) {
                return;
            }
            s3Var = com.google.android.gms.internal.measurement.s3.f17634b;
            g gVarE2 = e0();
            d0Var = e0.f35457c1;
            zK = gVarE2.K(null, d0Var);
            u1Var = u1.ANALYTICS_STORAGE;
            if (zK) {
                if (!e0().K(null, d0Var)) {
                    i4 = 34;
                    list6 = list2;
                } else if (a(str3).i(u1Var) || !f0().D(str3)) {
                    i4 = 34;
                    arrayList5 = new ArrayList(list2.size());
                    m mVarG5 = g0();
                    j1Var2 = (j1) mVarG5.f20791a;
                    w8.z.e(str3);
                    mVarG5.x();
                    mVarG5.y();
                    arrayList6 = new ArrayList();
                    sQLiteDatabaseQ0 = mVarG5.q0();
                    j1Var2.f().getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    cursorQuery2 = sQLiteDatabaseQ0.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                    if (cursorQuery2.moveToFirst()) {
                        j1Var3 = j1Var2;
                        while (true) {
                            arrayList6.add((o9) ((n9) b4.k0(o9.J(), cursorQuery2.getBlob(0))).f());
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            } else {
                                cursorQuery2 = cursorQuery2;
                                arrayList6 = arrayList6;
                            }
                        }
                        cursorQuery2.close();
                        int iDelete5 = sQLiteDatabaseQ0.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str3, String.valueOf(jCurrentTimeMillis)});
                        xs xsVarF11 = j1Var3.c().F();
                        StringBuilder sb12 = new StringBuilder(String.valueOf(iDelete5).length() + 34);
                        sb12.append("Pruned ");
                        sb12.append(iDelete5);
                        sb12.append(" NO_DATA mode events. appId");
                        xsVarF11.f(str3, sb12.toString());
                    } else {
                        arrayList6 = arrayList6;
                        cursorQuery2.close();
                    }
                    list7 = arrayList6;
                    it5 = list2.iterator();
                    z13 = true;
                    while (it5.hasNext()) {
                        Pair pair6 = (Pair) it5.next();
                        v9Var2 = (v9) ((w9) pair6.first).k();
                        if (z13 && !list7.isEmpty()) {
                            List listY6 = v9Var2.Y();
                            v9Var2.c();
                            ((w9) v9Var2.f17106b).e0();
                            v9Var2.c();
                            ((w9) v9Var2.f17106b).d0(list7);
                            v9Var2.c();
                            ((w9) v9Var2.f17106b).d0(listY6);
                            z13 = false;
                        }
                        h9 h9VarU6 = k9.u();
                        n8VarV = f0().V(str3);
                        arrayList7 = new ArrayList();
                        if (n8VarV != null) {
                            it6 = n8VarV.t().iterator();
                            while (it6.hasNext()) {
                                k8 k8Var6 = (k8) it6.next();
                                Iterator it111 = it5;
                                i9 i9VarT6 = j9.t();
                                boolean z114 = z13;
                                iT = k8Var6.t() - 1;
                                List list18 = list7;
                                if (iT != 1) {
                                    it7 = it6;
                                    i16 = 3;
                                    i17 = 2;
                                } else if (iT != 2) {
                                    it7 = it6;
                                    i16 = 3;
                                    if (iT != 3) {
                                        i17 = 4;
                                    } else if (iT != 4) {
                                        i17 = 1;
                                    } else {
                                        i17 = 5;
                                    }
                                } else {
                                    it7 = it6;
                                    i16 = 3;
                                    i17 = 3;
                                }
                                i9VarT6.i(i17);
                                iV = k8Var6.v() - 1;
                                if (iV != 1) {
                                    i16 = 2;
                                } else if (iV != 2) {
                                    i16 = 1;
                                }
                                i9VarT6.j(i16);
                                arrayList7.add((j9) i9VarT6.f());
                                it5 = it111;
                                list7 = list18;
                                z13 = z114;
                                it6 = it7;
                            }
                        }
                        Iterator it112 = it5;
                        boolean z115 = z13;
                        List list19 = list7;
                        h9VarU6.i(arrayList7);
                        v9Var2.F(h9VarU6);
                        arrayList5.add(Pair.create((w9) v9Var2.f(), (Long) pair6.second));
                        it5 = it112;
                        list7 = list19;
                        z13 = z115;
                    }
                    list6 = arrayList5;
                } else {
                    List listAsList = Arrays.asList(((String) e0.f35460d1.a(null)).split(","));
                    for (Pair pair7 : list2) {
                        try {
                            g0().H(((Long) pair7.second).longValue());
                            for (o9 o9Var2 : ((w9) pair7.first).T1()) {
                                if (listAsList.contains(o9Var2.y())) {
                                    if (o9Var2.y().equals("_f") || o9Var2.y().equals("_v")) {
                                        n9 n9Var = (n9) o9Var2.k();
                                        j0();
                                        b4.G(n9Var, "_dac", 1L);
                                        o9Var2 = (o9) n9Var.f();
                                    }
                                    m mVarG6 = g0();
                                    mVarG6.x();
                                    mVarG6.y();
                                    w8.z.e(str3);
                                    j1 j1Var5 = (j1) mVarG6.f20791a;
                                    try {
                                        j1Var5.c().F().f(o9Var2, "Caching events in NO_DATA mode");
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put("app_id", str3);
                                        o9 o9Var3 = o9Var2;
                                        contentValues.put(MediationMetaData.KEY_NAME, o9Var3.y());
                                        contentValues.put("data", o9Var3.a());
                                        contentValues.put("timestamp_millis", Long.valueOf(o9Var3.A()));
                                        try {
                                            if (mVarG6.q0().insert("no_data_mode_events", null, contentValues) == j10) {
                                                j1Var5.c().B().f(t0.G(str3), "Failed to insert NO_DATA mode event (got -1). appId");
                                            }
                                        } catch (SQLiteException e26) {
                                            ((j1) mVarG6.f20791a).c().B().g("Error storing NO_DATA mode event. appId", t0.G(str3), e26);
                                        }
                                    } catch (SQLiteException unused) {
                                        c().G.f(str3, "Failed handling NO_DATA mode bundles. appId");
                                    }
                                }
                            }
                        } catch (SQLiteException unused2) {
                        }
                    }
                    i4 = 34;
                    list6 = Collections.EMPTY_LIST;
                }
                zIsEmpty2 = list6.isEmpty();
                list3 = list6;
                if (zIsEmpty2) {
                    return;
                }
            } else {
                i4 = 34;
                list3 = list2;
            }
            v1VarA = a(str3);
            u1Var2 = u1.AD_STORAGE;
            if (v1VarA.i(u1Var2)) {
                i10 = 0;
                listSubList = list3;
                break;
            }
            it4 = list3.iterator();
            while (true) {
                if (it4.hasNext()) {
                    strZ2 = null;
                    break;
                }
                w9Var2 = (w9) ((Pair) it4.next()).first;
                if (!w9Var2.z().isEmpty()) {
                    strZ2 = w9Var2.z();
                    break;
                }
            }
            if (strZ2 != null) {
                i10 = 0;
                listSubList = list3;
                break;
            }
            i15 = 0;
            while (true) {
                if (i15 < list3.size()) {
                    i10 = 0;
                    listSubList = list3;
                    break;
                }
                w9Var = (w9) ((Pair) list3.get(i15)).first;
                if (!w9Var.z().isEmpty() && !w9Var.z().equals(strZ2)) {
                    i10 = 0;
                    listSubList = list3.subList(0, i15);
                    break;
                }
                i15++;
            }
            t9VarA = u9.A();
            size = listSubList.size();
            arrayList = new ArrayList(listSubList.size());
            if (e0().y(str3) || !a(str3).i(u1Var2)) {
                i11 = i10;
            } else {
                i11 = 1;
            }
            zI = a(str3).i(u1Var2);
            zI2 = a(str3).i(u1Var);
            zK2 = e0().K(str3, e0.M0);
            w3Var = this.F;
            v3VarY = w3Var.y(str3);
            list4 = listSubList;
            while (true) {
                j1Var = this.H;
                if (i10 < size) {
                    break;
                    break;
                }
                v9Var = (v9) ((w9) ((Pair) list4.get(i10)).first).k();
                int i25 = size;
                arrayList.add((Long) ((Pair) list4.get(i10)).second);
                e0().E();
                v9Var.u();
                v9Var.c();
                ((w9) v9Var.f17106b).j0(j);
                j1Var.getClass();
                v9Var.L();
                if (i11 == 0) {
                    v9Var.c();
                    ((w9) v9Var.f17106b).W0();
                }
                if (!zI) {
                    v9Var.c();
                    ((w9) v9Var.f17106b).D1();
                    v9Var.c();
                    ((w9) v9Var.f17106b).F1();
                }
                if (!zI2) {
                    v9Var.c();
                    ((w9) v9Var.f17106b).H1();
                }
                v(v9Var, str3);
                if (!zK2) {
                    v9Var.c();
                    ((w9) v9Var.f17106b).d1();
                }
                if (!zI2) {
                    v9Var.c();
                    ((w9) v9Var.f17106b).P1();
                }
                strZ = ((w9) v9Var.f17106b).z();
                if (TextUtils.isEmpty(strZ)) {
                    i13 = i11;
                    if (strZ.equals("00000000-0000-0000-0000-000000000000")) {
                        i14 = i10;
                        z11 = zI2;
                        list5 = list4;
                        z12 = zK2;
                    }
                    if (v9Var.Z() != 0) {
                        if (e0().K(str3, e0.C0)) {
                            v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                        }
                        daVarB = v3VarY.b();
                        if (daVarB != null) {
                            v9Var.D(daVarB);
                        }
                        t9VarA.c();
                        ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                    }
                    i10 = i14 + 1;
                    i11 = i13;
                    size = i25;
                    list4 = list5;
                    zI2 = z11;
                    zK2 = z12;
                } else {
                    i13 = i11;
                }
                arrayList4 = new ArrayList(v9Var.Y());
                it3 = arrayList4.iterator();
                i14 = i10;
                lValueOf = null;
                lValueOf2 = null;
                z8 = false;
                z10 = false;
                while (it3.hasNext()) {
                    zI2 = zI2;
                    o9Var = (o9) it3.next();
                    list4 = list4;
                    zK2 = zK2;
                    if ("_fx".equals(o9Var.y())) {
                        it3.remove();
                        z8 = true;
                    } else if ("_f".equals(o9Var.y())) {
                        j0();
                        r9VarJ = b4.J(o9Var, "_pfo");
                        if (r9VarJ != null) {
                            lValueOf = Long.valueOf(r9VarJ.y());
                        }
                        j0();
                        r9VarJ2 = b4.J(o9Var, "_uwa");
                        if (r9VarJ2 != null) {
                            lValueOf2 = Long.valueOf(r9VarJ2.y());
                        }
                    } else {
                        list4 = list4;
                        zI2 = zI2;
                        zK2 = zK2;
                    }
                    z10 = true;
                }
                z11 = zI2;
                list5 = list4;
                z12 = zK2;
                if (z8) {
                    v9Var.c();
                    ((w9) v9Var.f17106b).e0();
                    v9Var.c();
                    ((w9) v9Var.f17106b).d0(arrayList4);
                }
                if (z10) {
                    u(v9Var.q(), true, lValueOf, lValueOf2);
                }
                if (v9Var.Z() != 0) {
                    if (e0().K(str3, e0.C0)) {
                        v9Var.T(j0().i0(((w9) v9Var.f()).a()));
                    }
                    daVarB = v3VarY.b();
                    if (daVarB != null) {
                        v9Var.D(daVarB);
                    }
                    t9VarA.c();
                    ((u9) t9VarA.f17106b).D((w9) v9Var.f());
                }
                i10 = i14 + 1;
                i11 = i13;
                size = i25;
                list4 = list5;
                zI2 = z11;
                zK2 = z12;
            }
            if (((u9) t9VarA.f17106b).u() == 0) {
                p(arrayList);
                z(false, 204, null, null, str3, Collections.EMPTY_LIST, null);
                return;
            }
            u9Var = (u9) t9VarA.f();
            arrayList2 = new ArrayList();
            q2Var = v3VarY.f35787c;
            if (q2Var == q2.SGTM_CLIENT) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (q2Var == q2.SGTM) {
                it = ((u9) t9VarA.f()).t().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((w9) it.next()).R()) {
                            string = UUID.randomUUID().toString();
                            break;
                        }
                    } else {
                        string = null;
                        break;
                    }
                }
                u9 u9Var111 = (u9) t9VarA.f();
                h().x();
                l0();
                t9VarB = u9.B(u9Var111);
                if (!TextUtils.isEmpty(string)) {
                    t9VarB.c();
                    ((u9) t9VarB.f17106b).G(string);
                }
                strM = f0().M(str3);
                if (!TextUtils.isEmpty(strM)) {
                    t9VarB.j(strM);
                }
                arrayList3 = new ArrayList();
                it2 = u9Var111.t().iterator();
                while (it2.hasNext()) {
                    v9 v9VarZ7 = w9.Z((w9) it2.next());
                    v9VarZ7.c();
                    ((w9) v9VarZ7.f17106b).W0();
                    arrayList3.add((w9) v9VarZ7.f());
                }
                t9VarB.c();
                ((u9) t9VarB.f17106b).F();
                t9VarB.c();
                ((u9) t9VarB.f17106b).E(arrayList3);
                xs xsVarF12 = c().F();
                if (TextUtils.isEmpty(string)) {
                    strI = "null";
                } else {
                    strI = t9VarB.i();
                }
                xsVarF12.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                u9Var2 = (u9) t9VarB.f();
                if (TextUtils.isEmpty(string)) {
                    u9 u9Var112 = (u9) t9VarA.f();
                    h().x();
                    l0();
                    t9VarA2 = u9.A();
                    c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                    t9VarA2.c();
                    ((u9) t9VarA2.f17106b).G(string);
                    while (r0.hasNext()) {
                        v9 v9VarY7 = w9.Y();
                        String strS7 = w9Var3.S();
                        v9VarY7.c();
                        ((w9) v9VarY7.f17106b).V0(strS7);
                        int iO6 = w9Var3.O0();
                        v9VarY7.c();
                        ((w9) v9VarY7.f17106b).n1(iO6);
                        t9VarA2.c();
                        ((u9) t9VarA2.f17106b).D((w9) v9VarY7.f());
                    }
                    u9 u9Var113 = (u9) t9VarA2.f();
                    strM2 = w3Var.f35702b.f0().M(str3);
                    zIsEmpty = TextUtils.isEmpty(strM2);
                    q2Var2 = q2.GOOGLE_SIGNAL;
                    q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                    if (zIsEmpty) {
                        Uri uri7 = Uri.parse((String) e0.f35492s.a(null));
                        Uri.Builder builderBuildUpon7 = uri7.buildUpon();
                        String authority7 = uri7.getAuthority();
                        StringBuilder sb13 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority7).length());
                        sb13.append(strM2);
                        sb13.append(".");
                        sb13.append(authority7);
                        builderBuildUpon7.authority(sb13.toString());
                        String string8 = builderBuildUpon7.build().toString();
                        if (z2) {
                            q2Var2 = q2Var3;
                        }
                        str2 = null;
                        v3Var = new v3(string8, Collections.EMPTY_MAP, q2Var2, null);
                    } else {
                        str2 = null;
                        String str10 = (String) e0.f35492s.a(null);
                        if (z2) {
                            q2Var2 = q2Var3;
                        }
                        v3Var = new v3(str10, Collections.EMPTY_MAP, q2Var2, null);
                    }
                    arrayList2.add(Pair.create(u9Var113, v3Var));
                } else {
                    str2 = null;
                }
                if (z2) {
                    t9Var = (t9) u9Var2.k();
                    while (i12 < u9Var2.u()) {
                        v9 v9Var10 = (v9) u9Var2.v(i12).k();
                        v9Var10.e0();
                        v9Var10.E(j);
                        t9Var.c();
                        ((u9) t9Var.f17106b).C(i12, (w9) v9Var10.f());
                    }
                    arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                    p(arrayList);
                    z(false, 204, null, null, str, arrayList2, null);
                    if (s(str, v3VarY.a())) {
                        c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                        intent = new Intent();
                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        intent.setPackage(str);
                        contextI = j1Var.i();
                        if (Build.VERSION.SDK_INT < i4) {
                            contextI.sendBroadcast(intent);
                            return;
                        } else {
                            contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                            return;
                        }
                    }
                    return;
                }
                str3 = str;
                u9Var = u9Var2;
            } else if (z2) {
                z2 = true;
                it = ((u9) t9VarA.f()).t().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((w9) it.next()).R()) {
                            string = UUID.randomUUID().toString();
                            break;
                        }
                    } else {
                        string = null;
                        break;
                    }
                }
                u9 u9Var114 = (u9) t9VarA.f();
                h().x();
                l0();
                t9VarB = u9.B(u9Var114);
                if (!TextUtils.isEmpty(string)) {
                    t9VarB.c();
                    ((u9) t9VarB.f17106b).G(string);
                }
                strM = f0().M(str3);
                if (!TextUtils.isEmpty(strM)) {
                    t9VarB.j(strM);
                }
                arrayList3 = new ArrayList();
                it2 = u9Var114.t().iterator();
                while (it2.hasNext()) {
                    v9 v9VarZ8 = w9.Z((w9) it2.next());
                    v9VarZ8.c();
                    ((w9) v9VarZ8.f17106b).W0();
                    arrayList3.add((w9) v9VarZ8.f());
                }
                t9VarB.c();
                ((u9) t9VarB.f17106b).F();
                t9VarB.c();
                ((u9) t9VarB.f17106b).E(arrayList3);
                xs xsVarF13 = c().F();
                if (TextUtils.isEmpty(string)) {
                    strI = "null";
                } else {
                    strI = t9VarB.i();
                }
                xsVarF13.f(strI, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                u9Var2 = (u9) t9VarB.f();
                if (TextUtils.isEmpty(string)) {
                    u9 u9Var115 = (u9) t9VarA.f();
                    h().x();
                    l0();
                    t9VarA2 = u9.A();
                    c().F().f(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                    t9VarA2.c();
                    ((u9) t9VarA2.f17106b).G(string);
                    while (r0.hasNext()) {
                        v9 v9VarY8 = w9.Y();
                        String strS8 = w9Var3.S();
                        v9VarY8.c();
                        ((w9) v9VarY8.f17106b).V0(strS8);
                        int iO7 = w9Var3.O0();
                        v9VarY8.c();
                        ((w9) v9VarY8.f17106b).n1(iO7);
                        t9VarA2.c();
                        ((u9) t9VarA2.f17106b).D((w9) v9VarY8.f());
                    }
                    u9 u9Var116 = (u9) t9VarA2.f();
                    strM2 = w3Var.f35702b.f0().M(str3);
                    zIsEmpty = TextUtils.isEmpty(strM2);
                    q2Var2 = q2.GOOGLE_SIGNAL;
                    q2Var3 = q2.GOOGLE_SIGNAL_PENDING;
                    if (zIsEmpty) {
                        Uri uri8 = Uri.parse((String) e0.f35492s.a(null));
                        Uri.Builder builderBuildUpon8 = uri8.buildUpon();
                        String authority8 = uri8.getAuthority();
                        StringBuilder sb14 = new StringBuilder(String.valueOf(strM2).length() + 1 + String.valueOf(authority8).length());
                        sb14.append(strM2);
                        sb14.append(".");
                        sb14.append(authority8);
                        builderBuildUpon8.authority(sb14.toString());
                        String string9 = builderBuildUpon8.build().toString();
                        if (z2) {
                            q2Var2 = q2Var3;
                        }
                        str2 = null;
                        v3Var = new v3(string9, Collections.EMPTY_MAP, q2Var2, null);
                    } else {
                        str2 = null;
                        String str11 = (String) e0.f35492s.a(null);
                        if (z2) {
                            q2Var2 = q2Var3;
                        }
                        v3Var = new v3(str11, Collections.EMPTY_MAP, q2Var2, null);
                    }
                    arrayList2.add(Pair.create(u9Var116, v3Var));
                } else {
                    str2 = null;
                }
                if (z2) {
                    t9Var = (t9) u9Var2.k();
                    while (i12 < u9Var2.u()) {
                        v9 v9Var11 = (v9) u9Var2.v(i12).k();
                        v9Var11.e0();
                        v9Var11.E(j);
                        t9Var.c();
                        ((u9) t9Var.f17106b).C(i12, (w9) v9Var11.f());
                    }
                    arrayList2.add(Pair.create((u9) t9Var.f(), v3VarY));
                    p(arrayList);
                    z(false, 204, null, null, str, arrayList2, null);
                    if (s(str, v3VarY.a())) {
                        c().F().f(str, "[sgtm] Sending sgtm batches available notification to app");
                        intent = new Intent();
                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        intent.setPackage(str);
                        contextI = j1Var.i();
                        if (Build.VERSION.SDK_INT < i4) {
                            contextI.sendBroadcast(intent);
                            return;
                        } else {
                            contextI.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                            return;
                        }
                    }
                    return;
                }
                str3 = str;
                u9Var = u9Var2;
            } else {
                str2 = null;
            }
            w0Var = this.f35876b;
            T(w0Var);
            if (w0Var.B()) {
                if (Log.isLoggable(c().J(), 2)) {
                    strA0 = j0().a0(u9Var);
                } else {
                    strA0 = str2;
                }
                j0();
                byte[] bArrA4 = u9Var.a();
                p(arrayList);
                this.E.E.b(j);
                c().F().h("Uploading data. app, uncompressed size, data", str3, Integer.valueOf(bArrA4.length), strA0);
                this.Q = true;
                T(w0Var);
                w0Var.F(str3, v3VarY, u9Var, new k9.e((z3) this, str3, arrayList2));
            }
        } catch (Throwable th6) {
            th = th6;
            r14 = r11;
        }
    }

    public final boolean s(String str, String str2) {
        m mVar = this.f35878c;
        T(mVar);
        x0 x0VarD0 = mVar.D0(str);
        HashMap map = this.f35875a0;
        if (x0VarD0 != null && k0().d0(str, x0VarD0.D())) {
            map.remove(str2);
            return true;
        }
        y3 y3Var = (y3) map.get(str2);
        if (y3Var != null) {
            y3Var.f35859a.f().getClass();
            if (System.currentTimeMillis() < y3Var.f35861c) {
                return false;
            }
        }
        return true;
    }

    public final void t(String str) {
        h().x();
        l0();
        this.R = true;
        try {
            j1 j1Var = this.H;
            j1Var.getClass();
            Boolean bool = j1Var.o().f35412e;
            if (bool == null) {
                c().E.e("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                c().f35750f.e("Upload called in the client side when service should be used");
            } else if (this.K > 0) {
                N();
            } else {
                w0 w0Var = this.f35876b;
                T(w0Var);
                if (w0Var.B()) {
                    m mVar = this.f35878c;
                    T(mVar);
                    if (mVar.E(str)) {
                        m mVar2 = this.f35878c;
                        T(mVar2);
                        w8.z.e(str);
                        mVar2.x();
                        mVar2.y();
                        List listD = mVar2.D(str, s3.e(q2.GOOGLE_SIGNAL), 1);
                        a4 a4Var = listD.isEmpty() ? null : (a4) listD.get(0);
                        if (a4Var != null) {
                            u9 u9Var = a4Var.f35366b;
                            c().J.h("[sgtm] Uploading data from upload queue. appId, type, url", str, a4Var.f35369e, a4Var.f35367c);
                            byte[] bArrA = u9Var.a();
                            if (Log.isLoggable(c().J(), 2)) {
                                b4 b4Var = this.C;
                                T(b4Var);
                                c().J.h("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrA.length), b4Var.a0(u9Var));
                            }
                            v3 v3Var = new v3(a4Var.f35367c, a4Var.f35368d, a4Var.f35369e, null);
                            this.Q = true;
                            w0 w0Var2 = this.f35876b;
                            T(w0Var2);
                            w0Var2.F(str, v3Var, u9Var, new ze.f(this, str, a4Var));
                        }
                    } else {
                        c().J.f(str, "[sgtm] Upload queue has no batches for appId");
                    }
                } else {
                    c().J.e("Network not connected, ignoring upload request");
                    N();
                }
            }
        } finally {
            this.R = false;
            O();
        }
    }

    public final void u(String str, boolean z2, Long l10, Long l11) {
        m mVar = this.f35878c;
        T(mVar);
        x0 x0VarD0 = mVar.D0(str);
        if (x0VarD0 != null) {
            j1 j1Var = x0VarD0.f35812a;
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.x();
            x0VarD0.R |= x0VarD0.f35835y != z2;
            x0VarD0.f35835y = z2;
            h1 h1Var2 = j1Var.C;
            j1.l(h1Var2);
            h1Var2.x();
            x0VarD0.R |= !Objects.equals(x0VarD0.f35836z, l10);
            x0VarD0.f35836z = l10;
            h1 h1Var3 = j1Var.C;
            j1.l(h1Var3);
            h1Var3.x();
            x0VarD0.R |= !Objects.equals(x0VarD0.A, l11);
            x0VarD0.A = l11;
            if (x0VarD0.o()) {
                m mVar2 = this.f35878c;
                T(mVar2);
                mVar2.E0(x0VarD0, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0121  */
    public final void v(v9 v9Var, String str) {
        int iL0;
        int iIndexOf;
        d1 d1Var = this.f35874a;
        T(d1Var);
        d1Var.x();
        d1Var.E(str);
        q.e eVar = d1Var.f35430e;
        Set set = (Set) eVar.get(str);
        if (set != null) {
            v9Var.c();
            ((w9) v9Var.f17106b).e1(set);
        }
        T(d1Var);
        d1Var.x();
        d1Var.E(str);
        if (eVar.get(str) != null && (((Set) eVar.get(str)).contains("device_model") || ((Set) eVar.get(str)).contains("device_info"))) {
            v9Var.c();
            ((w9) v9Var.f17106b).u1();
        }
        T(d1Var);
        if (d1Var.S(str)) {
            String strN2 = ((w9) v9Var.f17106b).n2();
            if (!TextUtils.isEmpty(strN2) && (iIndexOf = strN2.indexOf(".")) != -1) {
                String strSubstring = strN2.substring(0, iIndexOf);
                v9Var.c();
                ((w9) v9Var.f17106b).s0(strSubstring);
            }
        }
        T(d1Var);
        d1Var.x();
        d1Var.E(str);
        if (eVar.get(str) != null && ((Set) eVar.get(str)).contains("user_id") && (iL0 = b4.l0(v9Var, "_id")) != -1) {
            v9Var.c();
            ((w9) v9Var.f17106b).i0(iL0);
        }
        T(d1Var);
        d1Var.x();
        d1Var.E(str);
        if (eVar.get(str) != null && ((Set) eVar.get(str)).contains("google_signals")) {
            v9Var.c();
            ((w9) v9Var.f17106b).W0();
        }
        T(d1Var);
        if (d1Var.T(str)) {
            v9Var.c();
            ((w9) v9Var.f17106b).H1();
            if (a(str).i(u1.ANALYTICS_STORAGE)) {
                HashMap map = this.Z;
                x3 x3Var = (x3) map.get(str);
                if (x3Var != null) {
                    long jG = e0().G(str, e0.f35474j0) + x3Var.f35841b;
                    f().getClass();
                    if (jG < SystemClock.elapsedRealtime()) {
                        x3Var = new x3(this, k0().v0());
                        map.put(str, x3Var);
                    }
                } else {
                    x3Var = new x3(this, k0().v0());
                    map.put(str, x3Var);
                }
                String str2 = x3Var.f35840a;
                v9Var.c();
                ((w9) v9Var.f17106b).f1(str2);
            }
        }
        T(d1Var);
        d1Var.x();
        d1Var.E(str);
        if (eVar.get(str) == null || !((Set) eVar.get(str)).contains("enhanced_user_id")) {
            return;
        }
        v9Var.c();
        ((w9) v9Var.f17106b).d1();
    }

    public final void w(v9 v9Var, nr nrVar) {
        String strV0;
        String strV1;
        for (int i4 = 0; i4 < v9Var.Z(); i4++) {
            n9 n9Var = (n9) ((w9) v9Var.f17106b).Y1(i4).k();
            Iterator it = n9Var.i().iterator();
            while (it.hasNext()) {
                if ("_c".equals(((r9) it.next()).u())) {
                    if (((w9) nrVar.f10974b).K0() >= e0().H(((w9) nrVar.f10974b).t(), e0.f35477k0)) {
                        int iH = e0().H(((w9) nrVar.f10974b).t(), e0.f35503x0);
                        LinkedList linkedList = this.M;
                        b4 b4Var = this.C;
                        if (iH > 0) {
                            m mVar = this.f35878c;
                            T(mVar);
                            if (mVar.F0(d(), ((w9) nrVar.f10974b).t(), false, false, false, true).f35591g > iH) {
                                q9 q9VarF = r9.F();
                                q9VarF.i("_tnr");
                                q9VarF.l(1L);
                                n9Var.m((r9) q9VarF.f());
                            } else {
                                if (e0().K(((w9) nrVar.f10974b).t(), e0.Q0)) {
                                    strV1 = k0().v0();
                                    q9 q9VarF2 = r9.F();
                                    q9VarF2.i("_tu");
                                    q9VarF2.j(strV1);
                                    n9Var.m((r9) q9VarF2.f());
                                } else {
                                    strV1 = null;
                                }
                                q9 q9VarF3 = r9.F();
                                q9VarF3.i("_tr");
                                q9VarF3.l(1L);
                                n9Var.m((r9) q9VarF3.f());
                                T(b4Var);
                                o3 o3VarY = b4Var.Y(((w9) nrVar.f10974b).t(), v9Var, n9Var, strV1);
                                if (o3VarY != null) {
                                    c().J.g("Generated trigger URI. appId, uri", ((w9) nrVar.f10974b).t(), o3VarY.f35667a);
                                    m mVar2 = this.f35878c;
                                    T(mVar2);
                                    mVar2.U(((w9) nrVar.f10974b).t(), o3VarY);
                                    if (!linkedList.contains(((w9) nrVar.f10974b).t())) {
                                        linkedList.add(((w9) nrVar.f10974b).t());
                                    }
                                }
                            }
                        } else {
                            if (e0().K(((w9) nrVar.f10974b).t(), e0.Q0)) {
                                strV0 = k0().v0();
                                q9 q9VarF4 = r9.F();
                                q9VarF4.i("_tu");
                                q9VarF4.j(strV0);
                                n9Var.m((r9) q9VarF4.f());
                            } else {
                                strV0 = null;
                            }
                            q9 q9VarF5 = r9.F();
                            q9VarF5.i("_tr");
                            q9VarF5.l(1L);
                            n9Var.m((r9) q9VarF5.f());
                            T(b4Var);
                            o3 o3VarY2 = b4Var.Y(((w9) nrVar.f10974b).t(), v9Var, n9Var, strV0);
                            if (o3VarY2 != null) {
                                c().J.g("Generated trigger URI. appId, uri", ((w9) nrVar.f10974b).t(), o3VarY2.f35667a);
                                m mVar3 = this.f35878c;
                                T(mVar3);
                                mVar3.U(((w9) nrVar.f10974b).t(), o3VarY2);
                                if (!linkedList.contains(((w9) nrVar.f10974b).t())) {
                                    linkedList.add(((w9) nrVar.f10974b).t());
                                }
                            }
                        }
                    }
                    o9 o9Var = (o9) n9Var.f();
                    v9Var.c();
                    ((w9) v9Var.f17106b).b0(i4, o9Var);
                    break;
                }
            }
        }
    }

    public final void x(String str, q9 q9Var, Bundle bundle, String str2) {
        int iD;
        List listM = e0().K(str2, e0.f35451a1) ? b9.b.m("_o", "_sn", "_sc", "_si", "deep_link_url") : b9.b.m("_o", "_sn", "_sc", "_si");
        if (e4.c0(((r9) q9Var.f17106b).u()) || e4.c0(str)) {
            iD = e0().D(str2, true);
        } else {
            g gVarE0 = e0();
            gVarE0.getClass();
            iD = Math.max(Math.min(gVarE0.H(str2, e0.g0), UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE), 100);
        }
        long j = iD;
        long jCodePointCount = ((r9) q9Var.f17106b).w().codePointCount(0, ((r9) q9Var.f17106b).w().length());
        k0();
        String strU = ((r9) q9Var.f17106b).u();
        e0();
        String strF = e4.F(strU, true, 40);
        if (jCodePointCount <= j || listM.contains(((r9) q9Var.f17106b).u())) {
            return;
        }
        if ("_ev".equals(((r9) q9Var.f17106b).u())) {
            k0();
            bundle.putString("_ev", e4.F(((r9) q9Var.f17106b).w(), true, e0().D(str2, true)));
            return;
        }
        c().G.g("Param value is too long; discarded. Name, value length", strF, Long.valueOf(jCodePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strF);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(((r9) q9Var.f17106b).u());
    }

    public final boolean y(n9 n9Var) {
        ArrayList arrayList = new ArrayList(n9Var.i());
        int i4 = -1;
        int i10 = -1;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if ("value".equals(((r9) arrayList.get(i11)).u())) {
                i4 = i11;
            } else if (InAppPurchaseMetaData.KEY_CURRENCY.equals(((r9) arrayList.get(i11)).u())) {
                i10 = i11;
            }
        }
        if (i4 == -1) {
            if (!e0().K(null, e0.f35466f1) || !"_iap".equals(n9Var.p())) {
                return true;
            }
            E(n9Var, "_c");
            D(n9Var, 18, "value");
            return false;
        }
        if (!((r9) arrayList.get(i4)).x() && !((r9) arrayList.get(i4)).B()) {
            c().G.e("Value must be specified with a numeric type.");
            n9Var.o(i4);
            E(n9Var, "_c");
            D(n9Var, 18, "value");
            return false;
        }
        if (i10 != -1) {
            String strW = ((r9) arrayList.get(i10)).w();
            if (strW.length() == 3) {
                int iCharCount = 0;
                while (iCharCount < strW.length()) {
                    int iCodePointAt = strW.codePointAt(iCharCount);
                    if (Character.isLetter(iCodePointAt)) {
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return true;
            }
        }
        c().G.e("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
        n9Var.o(i4);
        E(n9Var, "_c");
        D(n9Var, 19, InAppPurchaseMetaData.KEY_CURRENCY);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0169 A[EDGE_INSN: B:108:0x0169->B:55:0x0169 BREAK  A[LOOP:0: B:36:0x010b->B:110:0x010b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5 A[Catch: all -> 0x0018, PHI: r0
      0x00a5: PHI (r0v2 int) = (r0v0 int), (r0v36 int) binds: [B:12:0x003b, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x0018, blocks: (B:4:0x0015, B:8:0x001d, B:10:0x002a, B:11:0x0034, B:19:0x0048, B:24:0x0098, B:23:0x0086, B:25:0x00a5, B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef, B:98:0x027c), top: B:104:0x0015, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00de A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ef A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0115 A[Catch: all -> 0x0166, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0135 A[Catch: all -> 0x0166, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x014a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0174 A[Catch: all -> 0x0166, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x019e A[Catch: all -> 0x0166, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01ce A[Catch: all -> 0x0166, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01f2 A[Catch: all -> 0x0166, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0208 A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #0 {all -> 0x0166, blocks: (B:35:0x0102, B:36:0x010b, B:39:0x0115, B:42:0x0129, B:44:0x0135, B:45:0x0137, B:49:0x014e, B:51:0x0158, B:55:0x0169, B:56:0x016e, B:58:0x0174, B:60:0x0187, B:62:0x019e, B:63:0x01a0, B:65:0x01b2, B:67:0x01ce, B:69:0x01f2, B:70:0x0201, B:72:0x0208, B:73:0x0210, B:76:0x021f, B:78:0x0223, B:81:0x022a, B:82:0x022b), top: B:103:0x0102, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0246 A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0251 A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0257 A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0260 A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x026a A[Catch: all -> 0x0018, SQLiteException -> 0x00cd, TryCatch #3 {SQLiteException -> 0x00cd, blocks: (B:27:0x00ba, B:30:0x00d0, B:32:0x00de, B:34:0x00fa, B:83:0x0233, B:85:0x0246, B:87:0x0251, B:95:0x0270, B:89:0x0257, B:91:0x0260, B:93:0x0266, B:94:0x026a, B:96:0x0273, B:97:0x027b, B:33:0x00ef), top: B:107:0x00ba, outer: #1 }] */
    public final void z(boolean z2, int i4, Throwable th2, byte[] bArr, String str, List list, Map map) {
        byte[] bArr2;
        Integer numValueOf;
        HashMap map2;
        Iterator it;
        boolean zHasNext;
        q2 q2Var;
        Iterator it2;
        List listD;
        int size;
        int i10;
        m mVar;
        Long l10;
        long j;
        u9 u9Var;
        v3 v3Var;
        Map map3;
        u9 u9Var2;
        v3 v3Var2;
        q2 q2Var2;
        q2 q2Var3;
        Map map4;
        long jB;
        int i11 = i4;
        w0 w0Var = this.f35876b;
        h().x();
        l0();
        if (bArr == null) {
            try {
                bArr2 = new byte[0];
            } catch (Throwable th3) {
                this.Q = false;
                O();
                throw th3;
            }
        } else {
            bArr2 = bArr;
        }
        if (e0().K(null, e0.f35463e1)) {
            b4 b4Var = this.C;
            T(b4Var);
            b4Var.E(map);
        }
        ArrayList arrayList = this.U;
        w8.z.h(arrayList);
        this.U = null;
        if (z2) {
            if (i11 == 200) {
                if (th2 != null) {
                    xs xsVar = c().J;
                    numValueOf = Integer.valueOf(i11);
                    xsVar.g("Network upload successful with code, uploadAttempted", numValueOf, Boolean.valueOf(z2));
                    if (z2) {
                        z0 z0Var = this.E.D;
                        f().getClass();
                        z0Var.b(System.currentTimeMillis());
                    }
                    this.E.E.b(0L);
                    N();
                    if (z2) {
                        c().J.g("Successful upload. Got network response. code, size", numValueOf, Integer.valueOf(bArr2.length));
                    } else {
                        c().J.e("Purged empty bundles");
                    }
                    m mVar2 = this.f35878c;
                    T(mVar2);
                    mVar2.n0();
                    map2 = new HashMap();
                    it = list.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        q2Var = q2.SGTM_CLIENT;
                        if (!zHasNext) {
                            break;
                            break;
                        }
                        Pair pair = (Pair) it.next();
                        u9Var2 = (u9) pair.first;
                        v3Var2 = (v3) pair.second;
                        q2Var2 = v3Var2.f35787c;
                        q2Var3 = v3Var2.f35787c;
                        if (q2Var2 != q2Var) {
                            m mVar3 = this.f35878c;
                            T(mVar3);
                            String str2 = v3Var2.f35785a;
                            map4 = v3Var2.f35786b;
                            if (map4 == null) {
                                map4 = Collections.EMPTY_MAP;
                            }
                            jB = mVar3.B(str, u9Var2, str2, map4, q2Var3, null);
                            if (q2Var3 == q2.GOOGLE_SIGNAL_PENDING) {
                                map2.put(u9Var2.x(), Long.valueOf(jB));
                            }
                        }
                    }
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        Pair pair2 = (Pair) it2.next();
                        u9Var = (u9) pair2.first;
                        v3Var = (v3) pair2.second;
                        if (v3Var.f35787c == q2Var) {
                            Long l11 = (Long) map2.get(u9Var.x());
                            m mVar4 = this.f35878c;
                            T(mVar4);
                            q2 q2Var4 = q2Var;
                            String str3 = v3Var.f35785a;
                            map3 = v3Var.f35786b;
                            if (map3 == null) {
                                map3 = Collections.EMPTY_MAP;
                            }
                            mVar4.B(str, u9Var, str3, map3, v3Var.f35787c, l11);
                            q2Var = q2Var4;
                        }
                    }
                    m mVar5 = this.f35878c;
                    T(mVar5);
                    listD = mVar5.D(str, s3.e(q2Var), 1);
                    if (!listD.isEmpty()) {
                        j = ((a4) listD.get(0)).f35370f;
                        f().getClass();
                        if (System.currentTimeMillis() > ((Long) e0.F.a(null)).longValue() + j) {
                            c().E.g("[sgtm] client batches are queued too long. appId, creationTime", str, Long.valueOf(j));
                        }
                    }
                    size = arrayList.size();
                    i10 = 0;
                    while (i10 < size) {
                        int i12 = i10 + 1;
                        l10 = (Long) arrayList.get(i10);
                        m mVar6 = this.f35878c;
                        T(mVar6);
                        mVar6.H(l10.longValue());
                        i10 = i12;
                    }
                    m mVar7 = this.f35878c;
                    T(mVar7);
                    mVar7.o0();
                    m mVar8 = this.f35878c;
                    T(mVar8);
                    mVar8.p0();
                    this.V = null;
                    T(w0Var);
                    if (w0Var.B()) {
                        mVar = this.f35878c;
                        T(mVar);
                        if (mVar.E(str)) {
                            t(str);
                        } else {
                            T(w0Var);
                            if (w0Var.B()) {
                                this.W = -1L;
                                N();
                            } else {
                                this.W = -1L;
                                N();
                            }
                        }
                    } else {
                        T(w0Var);
                        if (w0Var.B()) {
                            this.W = -1L;
                            N();
                        } else {
                            this.W = -1L;
                            N();
                        }
                    }
                    this.K = 0L;
                }
            } else if (i11 == 204) {
                i11 = 204;
                if (th2 != null) {
                    xs xsVar2 = c().J;
                    numValueOf = Integer.valueOf(i11);
                    xsVar2.g("Network upload successful with code, uploadAttempted", numValueOf, Boolean.valueOf(z2));
                    if (z2) {
                        z0 z0Var2 = this.E.D;
                        f().getClass();
                        z0Var2.b(System.currentTimeMillis());
                    }
                    this.E.E.b(0L);
                    N();
                    if (z2) {
                        c().J.g("Successful upload. Got network response. code, size", numValueOf, Integer.valueOf(bArr2.length));
                    } else {
                        c().J.e("Purged empty bundles");
                    }
                    m mVar9 = this.f35878c;
                    T(mVar9);
                    mVar9.n0();
                    map2 = new HashMap();
                    it = list.iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        q2Var = q2.SGTM_CLIENT;
                        if (!zHasNext) {
                            break;
                            break;
                        }
                        Pair pair3 = (Pair) it.next();
                        u9Var2 = (u9) pair3.first;
                        v3Var2 = (v3) pair3.second;
                        q2Var2 = v3Var2.f35787c;
                        q2Var3 = v3Var2.f35787c;
                        if (q2Var2 != q2Var) {
                            m mVar10 = this.f35878c;
                            T(mVar10);
                            String str4 = v3Var2.f35785a;
                            map4 = v3Var2.f35786b;
                            if (map4 == null) {
                                map4 = Collections.EMPTY_MAP;
                            }
                            jB = mVar10.B(str, u9Var2, str4, map4, q2Var3, null);
                            if (q2Var3 == q2.GOOGLE_SIGNAL_PENDING) {
                                map2.put(u9Var2.x(), Long.valueOf(jB));
                            }
                        }
                    }
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        Pair pair4 = (Pair) it2.next();
                        u9Var = (u9) pair4.first;
                        v3Var = (v3) pair4.second;
                        if (v3Var.f35787c == q2Var) {
                            Long l12 = (Long) map2.get(u9Var.x());
                            m mVar11 = this.f35878c;
                            T(mVar11);
                            q2 q2Var5 = q2Var;
                            String str5 = v3Var.f35785a;
                            map3 = v3Var.f35786b;
                            if (map3 == null) {
                                map3 = Collections.EMPTY_MAP;
                            }
                            mVar11.B(str, u9Var, str5, map3, v3Var.f35787c, l12);
                            q2Var = q2Var5;
                        }
                    }
                    m mVar12 = this.f35878c;
                    T(mVar12);
                    listD = mVar12.D(str, s3.e(q2Var), 1);
                    if (!listD.isEmpty()) {
                        j = ((a4) listD.get(0)).f35370f;
                        f().getClass();
                        if (System.currentTimeMillis() > ((Long) e0.F.a(null)).longValue() + j) {
                            c().E.g("[sgtm] client batches are queued too long. appId, creationTime", str, Long.valueOf(j));
                        }
                    }
                    size = arrayList.size();
                    i10 = 0;
                    while (i10 < size) {
                        int i13 = i10 + 1;
                        l10 = (Long) arrayList.get(i10);
                        m mVar13 = this.f35878c;
                        T(mVar13);
                        mVar13.H(l10.longValue());
                        i10 = i13;
                    }
                    m mVar14 = this.f35878c;
                    T(mVar14);
                    mVar14.o0();
                    m mVar15 = this.f35878c;
                    T(mVar15);
                    mVar15.p0();
                    this.V = null;
                    T(w0Var);
                    if (w0Var.B()) {
                        mVar = this.f35878c;
                        T(mVar);
                        if (mVar.E(str)) {
                            t(str);
                        } else {
                            T(w0Var);
                            if (w0Var.B()) {
                                this.W = -1L;
                                N();
                            } else {
                                this.W = -1L;
                                N();
                            }
                        }
                    } else {
                        T(w0Var);
                        if (w0Var.B()) {
                            this.W = -1L;
                            N();
                        } else {
                            this.W = -1L;
                            N();
                        }
                    }
                    this.K = 0L;
                }
            }
            String str6 = new String(bArr2, StandardCharsets.UTF_8);
            c().G.h("Network upload failed. Will retry later. code, error", Integer.valueOf(i11), th2, str6.substring(0, Math.min(32, str6.length())));
            z0 z0Var3 = this.E.E;
            f().getClass();
            z0Var3.b(System.currentTimeMillis());
            if (i11 == 503 || i11 == 429) {
                z0 z0Var4 = this.E.C;
                f().getClass();
                z0Var4.b(System.currentTimeMillis());
            }
            m mVar16 = this.f35878c;
            T(mVar16);
            mVar16.K(arrayList);
            N();
        } else {
            xs xsVar3 = c().J;
            numValueOf = Integer.valueOf(i11);
            xsVar3.g("Network upload successful with code, uploadAttempted", numValueOf, Boolean.valueOf(z2));
            if (z2) {
                try {
                    z0 z0Var5 = this.E.D;
                    f().getClass();
                    z0Var5.b(System.currentTimeMillis());
                } catch (SQLiteException e10) {
                    c().f35750f.f(e10, "Database error while trying to delete uploaded bundles");
                    f().getClass();
                    this.K = SystemClock.elapsedRealtime();
                    c().J.f(Long.valueOf(this.K), "Disable upload, time");
                }
            }
            this.E.E.b(0L);
            N();
            if (z2) {
                c().J.g("Successful upload. Got network response. code, size", numValueOf, Integer.valueOf(bArr2.length));
            } else {
                c().J.e("Purged empty bundles");
            }
            m mVar17 = this.f35878c;
            T(mVar17);
            mVar17.n0();
            try {
                map2 = new HashMap();
                it = list.iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    q2Var = q2.SGTM_CLIENT;
                    if (!zHasNext) {
                        break;
                    }
                    Pair pair5 = (Pair) it.next();
                    u9Var2 = (u9) pair5.first;
                    v3Var2 = (v3) pair5.second;
                    q2Var2 = v3Var2.f35787c;
                    q2Var3 = v3Var2.f35787c;
                    if (q2Var2 != q2Var) {
                        m mVar18 = this.f35878c;
                        T(mVar18);
                        String str7 = v3Var2.f35785a;
                        map4 = v3Var2.f35786b;
                        if (map4 == null) {
                            map4 = Collections.EMPTY_MAP;
                        }
                        jB = mVar18.B(str, u9Var2, str7, map4, q2Var3, null);
                        if (q2Var3 == q2.GOOGLE_SIGNAL_PENDING && jB != -1 && !u9Var2.x().isEmpty()) {
                            map2.put(u9Var2.x(), Long.valueOf(jB));
                        }
                    }
                }
                it2 = list.iterator();
                while (it2.hasNext()) {
                    Pair pair6 = (Pair) it2.next();
                    u9Var = (u9) pair6.first;
                    v3Var = (v3) pair6.second;
                    if (v3Var.f35787c == q2Var) {
                        Long l13 = (Long) map2.get(u9Var.x());
                        m mVar19 = this.f35878c;
                        T(mVar19);
                        q2 q2Var6 = q2Var;
                        String str8 = v3Var.f35785a;
                        map3 = v3Var.f35786b;
                        if (map3 == null) {
                            map3 = Collections.EMPTY_MAP;
                        }
                        mVar19.B(str, u9Var, str8, map3, v3Var.f35787c, l13);
                        q2Var = q2Var6;
                    }
                }
                m mVar110 = this.f35878c;
                T(mVar110);
                listD = mVar110.D(str, s3.e(q2Var), 1);
                if (!listD.isEmpty()) {
                    j = ((a4) listD.get(0)).f35370f;
                    f().getClass();
                    if (System.currentTimeMillis() > ((Long) e0.F.a(null)).longValue() + j) {
                        c().E.g("[sgtm] client batches are queued too long. appId, creationTime", str, Long.valueOf(j));
                    }
                }
                size = arrayList.size();
                i10 = 0;
                while (i10 < size) {
                    int i14 = i10 + 1;
                    l10 = (Long) arrayList.get(i10);
                    try {
                        m mVar111 = this.f35878c;
                        T(mVar111);
                        mVar111.H(l10.longValue());
                    } catch (SQLiteException e11) {
                        ArrayList arrayList2 = this.V;
                        if (arrayList2 == null || !arrayList2.contains(l10)) {
                            throw e11;
                        }
                    }
                    i10 = i14;
                }
                m mVar112 = this.f35878c;
                T(mVar112);
                mVar112.o0();
                m mVar113 = this.f35878c;
                T(mVar113);
                mVar113.p0();
                this.V = null;
                T(w0Var);
                if (w0Var.B()) {
                    mVar = this.f35878c;
                    T(mVar);
                    if (mVar.E(str)) {
                        t(str);
                    } else {
                        T(w0Var);
                        if (w0Var.B() || !M()) {
                            this.W = -1L;
                            N();
                        } else {
                            q();
                        }
                    }
                } else {
                    T(w0Var);
                    if (w0Var.B()) {
                        this.W = -1L;
                        N();
                    } else {
                        this.W = -1L;
                        N();
                    }
                }
                this.K = 0L;
            } catch (Throwable th4) {
                m mVar20 = this.f35878c;
                T(mVar20);
                mVar20.p0();
                throw th4;
            }
        }
        this.Q = false;
        O();
    }
}
