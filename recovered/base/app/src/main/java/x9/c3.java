package x9;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.nu1;
import com.google.android.gms.internal.ads.xs;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c3 extends g0 {
    public ScheduledExecutorService C;
    public final com.google.android.gms.internal.ads.h3 D;
    public final ArrayList E;
    public final z2 F;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f35410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f35411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Boolean f35412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z2 f35413f;

    public c3(j1 j1Var) {
        super(j1Var);
        this.E = new ArrayList();
        this.D = new com.google.android.gms.internal.ads.h3(j1Var.G);
        this.f35410c = new b3(this);
        this.f35413f = new z2(this, j1Var, 0);
        this.F = new z2(this, j1Var, 1);
    }

    @Override // x9.g0
    public final boolean A() {
        return false;
    }

    public final void B(AtomicReference atomicReference) {
        x();
        y();
        N(new androidx.room.n0(this, atomicReference, P(false)));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    public final void D(Bundle bundle) {
        boolean z2;
        boolean zF;
        x();
        y();
        t tVar = new t(bundle);
        L();
        j1 j1Var = (j1) this.f20791a;
        if (j1Var.f35597d.K(null, e0.W0)) {
            o0 o0VarN = j1Var.n();
            j1 j1Var2 = (j1) o0VarN.f20791a;
            e4 e4Var = j1Var2.E;
            t0 t0Var = j1Var2.f35599f;
            j1.j(e4Var);
            byte[] bArrH0 = e4.h0(tVar);
            if (bArrH0 == null) {
                j1.l(t0Var);
                t0Var.C.e("Null default event parameters; not writing to database");
            } else {
                if (bArrH0.length > 131072) {
                    j1.l(t0Var);
                    t0Var.C.e("Default event parameters too long for local database. Sending directly to service");
                } else {
                    zF = o0VarN.F(4, bArrH0);
                }
                if (zF) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            zF = false;
            if (zF) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        N(new a2(this, P(false), z2, tVar, bundle));
    }

    public final void E() {
        x();
        y();
        if (Q()) {
            return;
        }
        if (F()) {
            b3 b3Var = this.f35410c;
            c3 c3Var = b3Var.f35395c;
            c3Var.x();
            Context context = ((j1) c3Var.f20791a).f35593a;
            synchronized (b3Var) {
                try {
                    if (b3Var.f35393a) {
                        t0 t0Var = ((j1) b3Var.f35395c.f20791a).f35599f;
                        j1.l(t0Var);
                        t0Var.J.e("Connection attempt already in progress");
                        return;
                    } else {
                        if (b3Var.f35394b != null && (b3Var.f35394b.r() || b3Var.f35394b.q())) {
                            t0 t0Var2 = ((j1) b3Var.f35395c.f20791a).f35599f;
                            j1.l(t0Var2);
                            t0Var2.J.e("Already awaiting connection attempt");
                            return;
                        }
                        b3Var.f35394b = new q0(context, Looper.getMainLooper(), 93, b3Var, b3Var);
                        t0 t0Var3 = ((j1) b3Var.f35395c.f20791a).f35599f;
                        j1.l(t0Var3);
                        t0Var3.J.e("Connecting to remote service");
                        b3Var.f35393a = true;
                        w8.z.h(b3Var.f35394b);
                        b3Var.f35394b.c();
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        j1 j1Var = (j1) this.f20791a;
        if (j1Var.f35597d.A()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = j1Var.f35593a.getPackageManager().queryIntentServices(new Intent().setClassName(j1Var.f35593a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            t0 t0Var4 = j1Var.f35599f;
            j1.l(t0Var4);
            t0Var4.f35750f.e("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(j1Var.f35593a, "com.google.android.gms.measurement.AppMeasurementService"));
        b3 b3Var2 = this.f35410c;
        c3 c3Var2 = b3Var2.f35395c;
        c3Var2.x();
        Context context2 = ((j1) c3Var2.f20791a).f35593a;
        a9.b bVarB = a9.b.b();
        synchronized (b3Var2) {
            try {
                if (b3Var2.f35393a) {
                    t0 t0Var5 = ((j1) b3Var2.f35395c.f20791a).f35599f;
                    j1.l(t0Var5);
                    t0Var5.J.e("Connection attempt already in progress");
                } else {
                    c3 c3Var3 = b3Var2.f35395c;
                    t0 t0Var6 = ((j1) c3Var3.f20791a).f35599f;
                    j1.l(t0Var6);
                    t0Var6.J.e("Using local app measurement service");
                    b3Var2.f35393a = true;
                    bVarB.a(context2, intent, c3Var3.f35410c, 129);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final boolean F() {
        x();
        y();
        if (this.f35412e == null) {
            x();
            y();
            j1 j1Var = (j1) this.f20791a;
            a1 a1Var = j1Var.f35598e;
            j1.j(a1Var);
            a1Var.x();
            boolean z2 = false;
            Boolean boolValueOf = !a1Var.B().contains("use_service") ? null : Boolean.valueOf(a1Var.B().getBoolean("use_service", false));
            boolean z8 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                m0 m0VarQ = ((j1) this.f20791a).q();
                m0VarQ.y();
                if (m0VarQ.J == 1) {
                    z2 = true;
                } else {
                    t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.J.e("Checking service availability");
                    e4 e4Var = j1Var.E;
                    j1.j(e4Var);
                    int iD = v8.f.f34210b.d(((j1) e4Var.f20791a).f35593a, 12451000);
                    if (iD == 0) {
                        t0 t0Var2 = j1Var.f35599f;
                        j1.l(t0Var2);
                        t0Var2.J.e("Service available");
                    } else if (iD == 1) {
                        t0 t0Var3 = j1Var.f35599f;
                        j1.l(t0Var3);
                        t0Var3.J.e("Service missing");
                    } else if (iD != 2) {
                        if (iD == 3) {
                            t0 t0Var4 = j1Var.f35599f;
                            j1.l(t0Var4);
                            t0Var4.E.e("Service disabled");
                        } else if (iD == 9) {
                            t0 t0Var5 = j1Var.f35599f;
                            j1.l(t0Var5);
                            t0Var5.E.e("Service invalid");
                        } else if (iD != 18) {
                            t0 t0Var6 = j1Var.f35599f;
                            j1.l(t0Var6);
                            t0Var6.E.f(Integer.valueOf(iD), "Unexpected service status");
                        } else {
                            t0 t0Var7 = j1Var.f35599f;
                            j1.l(t0Var7);
                            t0Var7.E.e("Service updating");
                        }
                        z8 = false;
                    } else {
                        t0 t0Var8 = j1Var.f35599f;
                        j1.l(t0Var8);
                        t0Var8.I.e("Service container out of date");
                        e4 e4Var2 = j1Var.E;
                        j1.j(e4Var2);
                        if (e4Var2.j0() >= 17443) {
                            z2 = boolValueOf == null;
                            z8 = false;
                        }
                    }
                    z2 = true;
                }
                if (!z2 && j1Var.f35597d.A()) {
                    t0 t0Var9 = j1Var.f35599f;
                    j1.l(t0Var9);
                    t0Var9.f35750f.e("No way to upload. Consider using the full version of Analytics");
                } else if (z8) {
                    a1 a1Var2 = j1Var.f35598e;
                    j1.j(a1Var2);
                    a1Var2.x();
                    SharedPreferences.Editor editorEdit = a1Var2.B().edit();
                    editorEdit.putBoolean("use_service", z2);
                    editorEdit.apply();
                }
                z8 = z2;
            }
            this.f35412e = Boolean.valueOf(z8);
        }
        return this.f35412e.booleanValue();
    }

    public final void G() {
        x();
        y();
        b3 b3Var = this.f35410c;
        if (b3Var.f35394b != null && (b3Var.f35394b.q() || b3Var.f35394b.r())) {
            b3Var.f35394b.e();
        }
        b3Var.f35394b = null;
        try {
            a9.b.b().c(((j1) this.f20791a).f35593a, b3Var);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f35411d = null;
    }

    public final boolean H() {
        x();
        y();
        if (!F()) {
            return true;
        }
        e4 e4Var = ((j1) this.f20791a).E;
        j1.j(e4Var);
        return e4Var.j0() >= ((Integer) e0.J0.a(null)).intValue();
    }

    public final boolean J() {
        x();
        y();
        if (!F()) {
            return true;
        }
        e4 e4Var = ((j1) this.f20791a).E;
        j1.j(e4Var);
        return e4Var.j0() >= 241200;
    }

    public final void K(ComponentName componentName) {
        x();
        if (this.f35411d != null) {
            this.f35411d = null;
            t0 t0Var = ((j1) this.f20791a).f35599f;
            j1.l(t0Var);
            t0Var.J.f(componentName, "Disconnected from device MeasurementService");
            x();
            E();
        }
    }

    public final void L() {
        ((j1) this.f20791a).getClass();
    }

    public final void M() {
        x();
        com.google.android.gms.internal.ads.h3 h3Var = this.D;
        ((b9.a) h3Var.f8520b).getClass();
        h3Var.f8519a = SystemClock.elapsedRealtime();
        ((j1) this.f20791a).getClass();
        this.f35413f.b(((Long) e0.Y.a(null)).longValue());
    }

    public final void N(Runnable runnable) {
        x();
        if (Q()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.E;
        long size = arrayList.size();
        j1 j1Var = (j1) this.f20791a;
        j1Var.getClass();
        if (size >= 1000) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.F.b(60000L);
            E();
        }
    }

    public final void O() {
        x();
        j1 j1Var = (j1) this.f20791a;
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        xs xsVar = t0Var.J;
        ArrayList arrayList = this.E;
        xsVar.f(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            try {
                ((Runnable) obj).run();
            } catch (RuntimeException e10) {
                t0 t0Var2 = j1Var.f35599f;
                j1.l(t0Var2);
                t0Var2.f35750f.f(e10, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.F.c();
    }

    public final g4 P(boolean z2) {
        long jAbs;
        Pair pair;
        j1 j1Var = (j1) this.f20791a;
        j1Var.getClass();
        m0 m0VarQ = j1Var.q();
        String strJ = null;
        if (z2) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            j1 j1Var2 = (j1) t0Var.f20791a;
            a1 a1Var = j1Var2.f35598e;
            j1.j(a1Var);
            if (a1Var.f35355e != null) {
                a1 a1Var2 = j1Var2.f35598e;
                j1.j(a1Var2);
                nr nrVar = a1Var2.f35355e;
                a1 a1Var3 = (a1) nrVar.f10977e;
                a1Var3.x();
                a1Var3.x();
                long j = ((a1) nrVar.f10977e).B().getLong((String) nrVar.f10974b, 0L);
                if (j == 0) {
                    nrVar.d();
                    jAbs = 0;
                } else {
                    ((j1) a1Var3.f20791a).G.getClass();
                    jAbs = Math.abs(j - System.currentTimeMillis());
                }
                long j10 = nrVar.f10973a;
                if (jAbs < j10) {
                    pair = null;
                } else if (jAbs > j10 + j10) {
                    nrVar.d();
                    pair = null;
                } else {
                    String string = a1Var3.B().getString((String) nrVar.f10976d, null);
                    long j11 = a1Var3.B().getLong((String) nrVar.f10975c, 0L);
                    nrVar.d();
                    pair = (string == null || j11 <= 0) ? a1.V : new Pair(string, Long.valueOf(j11));
                }
                if (pair != null && pair != a1.V) {
                    String strValueOf = String.valueOf(pair.second);
                    String str = (String) pair.first;
                    strJ = a4.a.j(new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length()), strValueOf, ":", str);
                }
            }
        }
        return m0VarQ.B(strJ);
    }

    public final boolean Q() {
        x();
        y();
        return this.f35411d != null;
    }

    /* JADX WARN: Code duplicated, block: B:259:0x0444 A[Catch: all -> 0x0480, TRY_ENTER, TryCatch #56 {all -> 0x0480, blocks: (B:269:0x0470, B:259:0x0444, B:261:0x044a, B:262:0x044d, B:279:0x0491, B:208:0x037b, B:210:0x0385, B:215:0x0396), top: B:399:0x0470 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x045c  */
    /* JADX WARN: Code duplicated, block: B:272:0x0477  */
    /* JADX WARN: Code duplicated, block: B:274:0x047c A[PHI: r5 r7 r24 r25 r27 r37 r38
      0x047c: PHI (r5v15 android.database.sqlite.SQLiteDatabase) = 
      (r5v12 android.database.sqlite.SQLiteDatabase)
      (r5v13 android.database.sqlite.SQLiteDatabase)
      (r5v16 android.database.sqlite.SQLiteDatabase)
     binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]
      0x047c: PHI (r7v5 int) = (r7v3 int), (r7v3 int), (r7v6 int) binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]
      0x047c: PHI (r24v9 int) = (r24v6 int), (r24v7 int), (r24v10 int) binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]
      0x047c: PHI (r25v9 java.lang.String) = (r25v6 java.lang.String), (r25v7 java.lang.String), (r25v10 java.lang.String) binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]
      0x047c: PHI (r27v9 java.lang.String) = (r27v6 java.lang.String), (r27v7 java.lang.String), (r27v10 java.lang.String) binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]
      0x047c: PHI (r37v9 int) = (r37v6 int), (r37v7 int), (r37v10 int) binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]
      0x047c: PHI (r38v9 java.lang.String) = (r38v6 java.lang.String), (r38v7 java.lang.String), (r38v10 java.lang.String) binds: [B:265:0x045f, B:282:0x04a3, B:273:0x047a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:281:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:286:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:288:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:293:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:294:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:301:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:303:0x0507  */
    /* JADX WARN: Code duplicated, block: B:305:0x050f  */
    /* JADX WARN: Code duplicated, block: B:306:0x0597  */
    /* JADX WARN: Code duplicated, block: B:317:0x05c2 A[Catch: RemoteException -> 0x05f0, TRY_LEAVE, TryCatch #45 {RemoteException -> 0x05f0, blocks: (B:315:0x05b7, B:317:0x05c2), top: B:385:0x05b7 }] */
    /* JADX WARN: Code duplicated, block: B:320:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:338:0x062c  */
    /* JADX WARN: Code duplicated, block: B:340:0x0630  */
    /* JADX WARN: Code duplicated, block: B:342:0x0651  */
    /* JADX WARN: Code duplicated, block: B:348:0x0670  */
    /* JADX WARN: Code duplicated, block: B:354:0x0688  */
    /* JADX WARN: Code duplicated, block: B:362:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:383:0x065d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x0674 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x059d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x04a6 A[SYNTHETIC] */
    public final void R(h0 h0Var, x8.a aVar, g4 g4Var) throws Throwable {
        ArrayList arrayList;
        j1 j1Var;
        Context context;
        t0 t0Var;
        int i4;
        SQLiteDatabase sQLiteDatabaseE;
        int i10;
        int i11;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j;
        String str;
        String[] strArr;
        int i12;
        long j10;
        String string;
        d0 d0Var;
        t tVarCreateFromParcel;
        int i13;
        e eVarCreateFromParcel;
        c4 c4VarCreateFromParcel;
        int size;
        int size2;
        int i14;
        n0 n0Var;
        x8.a aVar2;
        d0 d0Var2;
        j1 j1Var2;
        Context context2;
        t0 t0Var2;
        long jElapsedRealtime;
        long j11;
        long jCurrentTimeMillis;
        String str2;
        x();
        y();
        L();
        j1 j1Var3 = (j1) this.f20791a;
        j1Var3.getClass();
        Context context3 = j1Var3.f35593a;
        g gVar = j1Var3.f35597d;
        t0 t0Var3 = j1Var3.f35599f;
        b9.a aVar3 = j1Var3.G;
        int i15 = 100;
        g4 g4Var2 = g4Var;
        int i16 = 0;
        for (int i17 = 100; i16 < 1001 && i17 == i15; i17 = size) {
            ArrayList arrayList2 = new ArrayList();
            o0 o0VarN = j1Var3.n();
            int i18 = i15;
            String str3 = "entry";
            String str4 = HandleInvocationsFromAdViewer.KEY_AD_TYPE;
            String str5 = "rowid";
            b9.a aVar4 = aVar3;
            j1 j1Var4 = (j1) o0VarN.f20791a;
            o0VarN.x();
            int i19 = i16;
            if (o0VarN.f35661d) {
                j1Var = j1Var3;
                context = context3;
                t0Var = t0Var3;
            } else {
                arrayList = new ArrayList();
                j1Var = j1Var3;
                if (((j1) o0VarN.f20791a).f35593a.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i20 = 5;
                    context = context3;
                    t0Var = t0Var3;
                    int i21 = 0;
                    int i22 = 5;
                    while (true) {
                        if (i21 < i20) {
                            try {
                                sQLiteDatabaseE = o0VarN.E();
                                if (sQLiteDatabaseE == null) {
                                    try {
                                        try {
                                            o0VarN.f35661d = true;
                                        } catch (SQLiteDatabaseLockedException unused) {
                                            i10 = i21;
                                            i11 = 5;
                                            str4 = str4;
                                            cursorQuery = null;
                                            try {
                                                SystemClock.sleep(i22);
                                                i22 += 20;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                if (sQLiteDatabaseE != null) {
                                                    sQLiteDatabaseE.close();
                                                }
                                                i21 = i10 + 1;
                                                i20 = i11;
                                                str4 = str4;
                                                str3 = str3;
                                                str5 = str5;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseE != null) {
                                                    sQLiteDatabaseE.close();
                                                }
                                                throw th;
                                            }
                                        } catch (SQLiteFullException e10) {
                                            e = e10;
                                            i10 = i21;
                                            i11 = 5;
                                            str4 = str4;
                                            cursorQuery = null;
                                            t0 t0Var4 = j1Var4.f35599f;
                                            j1.l(t0Var4);
                                            t0Var4.f35750f.f(e, "Error reading entries from local database");
                                            o0VarN.f35661d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseE != null) {
                                                sQLiteDatabaseE.close();
                                            }
                                            i21 = i10 + 1;
                                            i20 = i11;
                                            str4 = str4;
                                            str3 = str3;
                                            str5 = str5;
                                        } catch (SQLiteException e11) {
                                            e = e11;
                                            i10 = i21;
                                            i11 = 5;
                                            str4 = str4;
                                            cursorQuery = null;
                                            if (sQLiteDatabaseE != null) {
                                                sQLiteDatabaseE.endTransaction();
                                            }
                                            t0 t0Var5 = j1Var4.f35599f;
                                            j1.l(t0Var5);
                                            t0Var5.f35750f.f(e, "Error reading entries from local database");
                                            o0VarN.f35661d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseE != null) {
                                                sQLiteDatabaseE.close();
                                            }
                                            i21 = i10 + 1;
                                            i20 = i11;
                                            str4 = str4;
                                            str3 = str3;
                                            str5 = str5;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                        cursor = null;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseE != null) {
                                            sQLiteDatabaseE.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    sQLiteDatabaseE.beginTransaction();
                                    try {
                                        cursorQuery2 = sQLiteDatabaseE.query("messages", new String[]{str5}, "type=?", new String[]{"3"}, null, null, "rowid desc", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                                        try {
                                            long j12 = -1;
                                            if (cursorQuery2.moveToFirst()) {
                                                i10 = i21;
                                                try {
                                                    j = cursorQuery2.getLong(0);
                                                    try {
                                                        cursorQuery2.close();
                                                    } catch (SQLiteDatabaseLockedException unused2) {
                                                        i11 = 5;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        SystemClock.sleep(i22);
                                                        i22 += 20;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.close();
                                                        }
                                                        i21 = i10 + 1;
                                                        i20 = i11;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    } catch (SQLiteFullException e12) {
                                                        e = e12;
                                                        i11 = 5;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        t0 t0Var6 = j1Var4.f35599f;
                                                        j1.l(t0Var6);
                                                        t0Var6.f35750f.f(e, "Error reading entries from local database");
                                                        o0VarN.f35661d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.close();
                                                        }
                                                        i21 = i10 + 1;
                                                        i20 = i11;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    } catch (SQLiteException e13) {
                                                        e = e13;
                                                        i11 = 5;
                                                        str4 = str4;
                                                        cursorQuery = null;
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.endTransaction();
                                                        }
                                                        t0 t0Var7 = j1Var4.f35599f;
                                                        j1.l(t0Var7);
                                                        t0Var7.f35750f.f(e, "Error reading entries from local database");
                                                        o0VarN.f35661d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.close();
                                                        }
                                                        i21 = i10 + 1;
                                                        i20 = i11;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i11 = 5;
                                                    if (cursorQuery2 != null) {
                                                        try {
                                                            cursorQuery2.close();
                                                        } catch (SQLiteDatabaseLockedException unused3) {
                                                            cursorQuery = null;
                                                            SystemClock.sleep(i22);
                                                            i22 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseE != null) {
                                                                sQLiteDatabaseE.close();
                                                            }
                                                            i21 = i10 + 1;
                                                            i20 = i11;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        } catch (SQLiteFullException e14) {
                                                            e = e14;
                                                            cursorQuery = null;
                                                            t0 t0Var8 = j1Var4.f35599f;
                                                            j1.l(t0Var8);
                                                            t0Var8.f35750f.f(e, "Error reading entries from local database");
                                                            o0VarN.f35661d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseE != null) {
                                                                sQLiteDatabaseE.close();
                                                            }
                                                            i21 = i10 + 1;
                                                            i20 = i11;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        } catch (SQLiteException e15) {
                                                            e = e15;
                                                            cursorQuery = null;
                                                            if (sQLiteDatabaseE != null) {
                                                                sQLiteDatabaseE.endTransaction();
                                                            }
                                                            t0 t0Var9 = j1Var4.f35599f;
                                                            j1.l(t0Var9);
                                                            t0Var9.f35750f.f(e, "Error reading entries from local database");
                                                            o0VarN.f35661d = true;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseE != null) {
                                                                sQLiteDatabaseE.close();
                                                            }
                                                            i21 = i10 + 1;
                                                            i20 = i11;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            cursor = null;
                                                            if (cursor != null) {
                                                                cursor.close();
                                                            }
                                                            if (sQLiteDatabaseE != null) {
                                                                sQLiteDatabaseE.close();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                i10 = i21;
                                                cursorQuery2.close();
                                                j = -1;
                                            }
                                            if (j != -1) {
                                                str = "rowid<?";
                                                strArr = new String[]{String.valueOf(j)};
                                            } else {
                                                str = null;
                                                strArr = null;
                                            }
                                            try {
                                                String[] strArr2 = {str5, str4, str3};
                                                g gVar2 = j1Var4.f35597d;
                                                d0 d0Var3 = e0.W0;
                                                str5 = str5;
                                                try {
                                                    try {
                                                        int i23 = 4;
                                                        int i24 = 3;
                                                        if (gVar2.K(null, d0Var3)) {
                                                            i12 = 5;
                                                            try {
                                                                strArr2 = new String[]{str5, str4, str3, "app_version", "app_version_int"};
                                                            } catch (SQLiteDatabaseLockedException unused4) {
                                                                i11 = 5;
                                                                str4 = str4;
                                                                cursorQuery = null;
                                                                SystemClock.sleep(i22);
                                                                i22 += 20;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.close();
                                                                }
                                                                i21 = i10 + 1;
                                                                i20 = i11;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteFullException e16) {
                                                                e = e16;
                                                                i11 = 5;
                                                                str4 = str4;
                                                                cursorQuery = null;
                                                                t0 t0Var10 = j1Var4.f35599f;
                                                                j1.l(t0Var10);
                                                                t0Var10.f35750f.f(e, "Error reading entries from local database");
                                                                o0VarN.f35661d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.close();
                                                                }
                                                                i21 = i10 + 1;
                                                                i20 = i11;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteException e17) {
                                                                e = e17;
                                                                i11 = 5;
                                                                str4 = str4;
                                                                cursorQuery = null;
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.endTransaction();
                                                                }
                                                                t0 t0Var11 = j1Var4.f35599f;
                                                                j1.l(t0Var11);
                                                                t0Var11.f35750f.f(e, "Error reading entries from local database");
                                                                o0VarN.f35661d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.close();
                                                                }
                                                                i21 = i10 + 1;
                                                                i20 = i11;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            }
                                                        } else {
                                                            i12 = 5;
                                                        }
                                                        try {
                                                            cursorQuery = sQLiteDatabaseE.query("messages", strArr2, str, strArr, null, null, "rowid asc", Integer.toString(i18));
                                                            while (cursorQuery.moveToNext()) {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            j12 = cursorQuery.getLong(0);
                                                                            try {
                                                                                int i25 = cursorQuery.getInt(1);
                                                                                str4 = str4;
                                                                                try {
                                                                                    byte[] blob = cursorQuery.getBlob(2);
                                                                                    str3 = str3;
                                                                                    try {
                                                                                        if (j1Var4.f35597d.K(null, d0Var3)) {
                                                                                            try {
                                                                                                string = cursorQuery.getString(i24);
                                                                                                j10 = cursorQuery.getLong(i23);
                                                                                            } catch (SQLiteDatabaseLockedException unused5) {
                                                                                                cursorQuery = cursorQuery;
                                                                                                sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                i11 = 5;
                                                                                                SystemClock.sleep(i22);
                                                                                                i22 += 20;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseE != null) {
                                                                                                    sQLiteDatabaseE.close();
                                                                                                }
                                                                                                i21 = i10 + 1;
                                                                                                i20 = i11;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                str5 = str5;
                                                                                            } catch (SQLiteFullException e18) {
                                                                                                e = e18;
                                                                                                cursorQuery = cursorQuery;
                                                                                                sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                i11 = 5;
                                                                                                t0 t0Var12 = j1Var4.f35599f;
                                                                                                j1.l(t0Var12);
                                                                                                t0Var12.f35750f.f(e, "Error reading entries from local database");
                                                                                                o0VarN.f35661d = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseE != null) {
                                                                                                    sQLiteDatabaseE.close();
                                                                                                }
                                                                                                i21 = i10 + 1;
                                                                                                i20 = i11;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                str5 = str5;
                                                                                            } catch (SQLiteException e19) {
                                                                                                e = e19;
                                                                                                cursorQuery = cursorQuery;
                                                                                                sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                i11 = 5;
                                                                                                if (sQLiteDatabaseE != null) {
                                                                                                    sQLiteDatabaseE.endTransaction();
                                                                                                }
                                                                                                t0 t0Var13 = j1Var4.f35599f;
                                                                                                j1.l(t0Var13);
                                                                                                t0Var13.f35750f.f(e, "Error reading entries from local database");
                                                                                                o0VarN.f35661d = true;
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseE != null) {
                                                                                                    sQLiteDatabaseE.close();
                                                                                                }
                                                                                                i21 = i10 + 1;
                                                                                                i20 = i11;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                str5 = str5;
                                                                                            }
                                                                                        } else {
                                                                                            j10 = 0;
                                                                                            string = null;
                                                                                        }
                                                                                        if (i25 == 0) {
                                                                                            d0Var = d0Var3;
                                                                                            try {
                                                                                                try {
                                                                                                    Parcel parcelObtain = Parcel.obtain();
                                                                                                    try {
                                                                                                        try {
                                                                                                            parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                                            parcelObtain.setDataPosition(0);
                                                                                                            u uVarCreateFromParcel = u.CREATOR.createFromParcel(parcelObtain);
                                                                                                            parcelObtain.recycle();
                                                                                                            if (uVarCreateFromParcel != null) {
                                                                                                                arrayList.add(new n0(uVarCreateFromParcel, string, j10));
                                                                                                            }
                                                                                                        } catch (x8.c unused6) {
                                                                                                            t0 t0Var14 = j1Var4.f35599f;
                                                                                                            j1.l(t0Var14);
                                                                                                            t0Var14.f35750f.e("Failed to load event from local database");
                                                                                                            parcelObtain.recycle();
                                                                                                        }
                                                                                                    } catch (Throwable th6) {
                                                                                                        parcelObtain.recycle();
                                                                                                        throw th6;
                                                                                                    }
                                                                                                } catch (SQLiteDatabaseLockedException unused7) {
                                                                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                    i11 = 5;
                                                                                                    SystemClock.sleep(i22);
                                                                                                    i22 += 20;
                                                                                                    if (cursorQuery != null) {
                                                                                                        cursorQuery.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseE != null) {
                                                                                                        sQLiteDatabaseE.close();
                                                                                                    }
                                                                                                    i21 = i10 + 1;
                                                                                                    i20 = i11;
                                                                                                    str4 = str4;
                                                                                                    str3 = str3;
                                                                                                    str5 = str5;
                                                                                                } catch (SQLiteFullException e20) {
                                                                                                    e = e20;
                                                                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                    i11 = 5;
                                                                                                    t0 t0Var15 = j1Var4.f35599f;
                                                                                                    j1.l(t0Var15);
                                                                                                    t0Var15.f35750f.f(e, "Error reading entries from local database");
                                                                                                    o0VarN.f35661d = true;
                                                                                                    if (cursorQuery != null) {
                                                                                                        cursorQuery.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseE != null) {
                                                                                                        sQLiteDatabaseE.close();
                                                                                                    }
                                                                                                    i21 = i10 + 1;
                                                                                                    i20 = i11;
                                                                                                    str4 = str4;
                                                                                                    str3 = str3;
                                                                                                    str5 = str5;
                                                                                                } catch (SQLiteException e21) {
                                                                                                    e = e21;
                                                                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                    i11 = 5;
                                                                                                    if (sQLiteDatabaseE != null && sQLiteDatabaseE.inTransaction()) {
                                                                                                        sQLiteDatabaseE.endTransaction();
                                                                                                    }
                                                                                                    t0 t0Var16 = j1Var4.f35599f;
                                                                                                    j1.l(t0Var16);
                                                                                                    t0Var16.f35750f.f(e, "Error reading entries from local database");
                                                                                                    o0VarN.f35661d = true;
                                                                                                    if (cursorQuery != null) {
                                                                                                        cursorQuery.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseE != null) {
                                                                                                        sQLiteDatabaseE.close();
                                                                                                    }
                                                                                                    i21 = i10 + 1;
                                                                                                    i20 = i11;
                                                                                                    str4 = str4;
                                                                                                    str3 = str3;
                                                                                                    str5 = str5;
                                                                                                }
                                                                                            } catch (Throwable th7) {
                                                                                                th = th7;
                                                                                                sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                cursor = cursorQuery;
                                                                                                if (cursor != null) {
                                                                                                    cursor.close();
                                                                                                }
                                                                                                if (sQLiteDatabaseE != null) {
                                                                                                    sQLiteDatabaseE.close();
                                                                                                }
                                                                                                throw th;
                                                                                            }
                                                                                        } else {
                                                                                            d0Var = d0Var3;
                                                                                            if (i25 == 1) {
                                                                                                Parcel parcelObtain2 = Parcel.obtain();
                                                                                                try {
                                                                                                    try {
                                                                                                        parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                                        parcelObtain2.setDataPosition(0);
                                                                                                        c4VarCreateFromParcel = c4.CREATOR.createFromParcel(parcelObtain2);
                                                                                                        parcelObtain2.recycle();
                                                                                                    } catch (x8.c unused8) {
                                                                                                        t0 t0Var17 = j1Var4.f35599f;
                                                                                                        j1.l(t0Var17);
                                                                                                        t0Var17.f35750f.e("Failed to load user property from local database");
                                                                                                        parcelObtain2.recycle();
                                                                                                        c4VarCreateFromParcel = null;
                                                                                                    }
                                                                                                    if (c4VarCreateFromParcel != null) {
                                                                                                        arrayList.add(new n0(c4VarCreateFromParcel, string, j10));
                                                                                                    }
                                                                                                } catch (Throwable th8) {
                                                                                                    parcelObtain2.recycle();
                                                                                                    throw th8;
                                                                                                }
                                                                                            } else {
                                                                                                if (i25 == 2) {
                                                                                                    Parcel parcelObtain3 = Parcel.obtain();
                                                                                                    try {
                                                                                                        try {
                                                                                                            parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                                            parcelObtain3.setDataPosition(0);
                                                                                                            eVarCreateFromParcel = e.CREATOR.createFromParcel(parcelObtain3);
                                                                                                            parcelObtain3.recycle();
                                                                                                        } catch (x8.c unused9) {
                                                                                                            t0 t0Var18 = j1Var4.f35599f;
                                                                                                            j1.l(t0Var18);
                                                                                                            t0Var18.f35750f.e("Failed to load conditional user property from local database");
                                                                                                            parcelObtain3.recycle();
                                                                                                            eVarCreateFromParcel = null;
                                                                                                        }
                                                                                                        if (eVarCreateFromParcel != null) {
                                                                                                            arrayList.add(new n0(eVarCreateFromParcel, string, j10));
                                                                                                        }
                                                                                                    } catch (Throwable th9) {
                                                                                                        parcelObtain3.recycle();
                                                                                                        throw th9;
                                                                                                    }
                                                                                                } else if (i25 == 4) {
                                                                                                    try {
                                                                                                        Parcel parcelObtain4 = Parcel.obtain();
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                                                                    parcelObtain4.setDataPosition(0);
                                                                                                                    tVarCreateFromParcel = t.CREATOR.createFromParcel(parcelObtain4);
                                                                                                                    try {
                                                                                                                        parcelObtain4.recycle();
                                                                                                                    } catch (SQLiteDatabaseLockedException unused10) {
                                                                                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                                        i11 = 5;
                                                                                                                        SystemClock.sleep(i22);
                                                                                                                        i22 += 20;
                                                                                                                        if (cursorQuery != null) {
                                                                                                                            cursorQuery.close();
                                                                                                                        }
                                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                                            sQLiteDatabaseE.close();
                                                                                                                        }
                                                                                                                        i21 = i10 + 1;
                                                                                                                        i20 = i11;
                                                                                                                        str4 = str4;
                                                                                                                        str3 = str3;
                                                                                                                        str5 = str5;
                                                                                                                    } catch (SQLiteFullException e22) {
                                                                                                                        e = e22;
                                                                                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                                        i11 = 5;
                                                                                                                        t0 t0Var19 = j1Var4.f35599f;
                                                                                                                        j1.l(t0Var19);
                                                                                                                        t0Var19.f35750f.f(e, "Error reading entries from local database");
                                                                                                                        o0VarN.f35661d = true;
                                                                                                                        if (cursorQuery != null) {
                                                                                                                            cursorQuery.close();
                                                                                                                        }
                                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                                            sQLiteDatabaseE.close();
                                                                                                                        }
                                                                                                                        i21 = i10 + 1;
                                                                                                                        i20 = i11;
                                                                                                                        str4 = str4;
                                                                                                                        str3 = str3;
                                                                                                                        str5 = str5;
                                                                                                                    } catch (SQLiteException e23) {
                                                                                                                        e = e23;
                                                                                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                                        i11 = 5;
                                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                                            sQLiteDatabaseE.endTransaction();
                                                                                                                        }
                                                                                                                        t0 t0Var110 = j1Var4.f35599f;
                                                                                                                        j1.l(t0Var110);
                                                                                                                        t0Var110.f35750f.f(e, "Error reading entries from local database");
                                                                                                                        o0VarN.f35661d = true;
                                                                                                                        if (cursorQuery != null) {
                                                                                                                            cursorQuery.close();
                                                                                                                        }
                                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                                            sQLiteDatabaseE.close();
                                                                                                                        }
                                                                                                                        i21 = i10 + 1;
                                                                                                                        i20 = i11;
                                                                                                                        str4 = str4;
                                                                                                                        str3 = str3;
                                                                                                                        str5 = str5;
                                                                                                                    }
                                                                                                                } catch (x8.c unused11) {
                                                                                                                    t0 t0Var20 = j1Var4.f35599f;
                                                                                                                    j1.l(t0Var20);
                                                                                                                    t0Var20.f35750f.e("Failed to load default event parameters from local database");
                                                                                                                    parcelObtain4.recycle();
                                                                                                                    tVarCreateFromParcel = null;
                                                                                                                }
                                                                                                                if (tVarCreateFromParcel != null) {
                                                                                                                    arrayList.add(new n0(tVarCreateFromParcel, string, j10));
                                                                                                                }
                                                                                                                i13 = 3;
                                                                                                            } catch (Throwable th10) {
                                                                                                                th = th10;
                                                                                                                parcelObtain4.recycle();
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (x8.c unused12) {
                                                                                                        } catch (Throwable th11) {
                                                                                                            th = th11;
                                                                                                        }
                                                                                                    } catch (SQLiteDatabaseLockedException unused13) {
                                                                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                        i11 = 5;
                                                                                                        SystemClock.sleep(i22);
                                                                                                        i22 += 20;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                            sQLiteDatabaseE.close();
                                                                                                        }
                                                                                                        i21 = i10 + 1;
                                                                                                        i20 = i11;
                                                                                                        str4 = str4;
                                                                                                        str3 = str3;
                                                                                                        str5 = str5;
                                                                                                    } catch (SQLiteFullException e24) {
                                                                                                        e = e24;
                                                                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                        i11 = 5;
                                                                                                        t0 t0Var111 = j1Var4.f35599f;
                                                                                                        j1.l(t0Var111);
                                                                                                        t0Var111.f35750f.f(e, "Error reading entries from local database");
                                                                                                        o0VarN.f35661d = true;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                            sQLiteDatabaseE.close();
                                                                                                        }
                                                                                                        i21 = i10 + 1;
                                                                                                        i20 = i11;
                                                                                                        str4 = str4;
                                                                                                        str3 = str3;
                                                                                                        str5 = str5;
                                                                                                    } catch (SQLiteException e25) {
                                                                                                        e = e25;
                                                                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                                        i11 = 5;
                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                            sQLiteDatabaseE.endTransaction();
                                                                                                        }
                                                                                                        t0 t0Var112 = j1Var4.f35599f;
                                                                                                        j1.l(t0Var112);
                                                                                                        t0Var112.f35750f.f(e, "Error reading entries from local database");
                                                                                                        o0VarN.f35661d = true;
                                                                                                        if (cursorQuery != null) {
                                                                                                            cursorQuery.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseE != null) {
                                                                                                            sQLiteDatabaseE.close();
                                                                                                        }
                                                                                                        i21 = i10 + 1;
                                                                                                        i20 = i11;
                                                                                                        str4 = str4;
                                                                                                        str3 = str3;
                                                                                                        str5 = str5;
                                                                                                    }
                                                                                                } else {
                                                                                                    i13 = 3;
                                                                                                    if (i25 == 3) {
                                                                                                        t0 t0Var21 = j1Var4.f35599f;
                                                                                                        j1.l(t0Var21);
                                                                                                        t0Var21.J.e("Skipping app launch break");
                                                                                                    } else {
                                                                                                        t0 t0Var22 = j1Var4.f35599f;
                                                                                                        j1.l(t0Var22);
                                                                                                        t0Var22.f35750f.e("Unknown record type in local database");
                                                                                                    }
                                                                                                }
                                                                                                i24 = i13;
                                                                                                str4 = str4;
                                                                                                str3 = str3;
                                                                                                cursorQuery = cursorQuery;
                                                                                                d0Var3 = d0Var;
                                                                                                i23 = 4;
                                                                                            }
                                                                                        }
                                                                                        i13 = 3;
                                                                                        i24 = i13;
                                                                                        str4 = str4;
                                                                                        str3 = str3;
                                                                                        cursorQuery = cursorQuery;
                                                                                        d0Var3 = d0Var;
                                                                                        i23 = 4;
                                                                                    } catch (SQLiteDatabaseLockedException unused14) {
                                                                                        cursorQuery = cursorQuery;
                                                                                    } catch (SQLiteFullException e26) {
                                                                                        e = e26;
                                                                                        cursorQuery = cursorQuery;
                                                                                    } catch (SQLiteException e27) {
                                                                                        e = e27;
                                                                                        cursorQuery = cursorQuery;
                                                                                    }
                                                                                } catch (SQLiteDatabaseLockedException unused15) {
                                                                                    str3 = str3;
                                                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                    i11 = 5;
                                                                                    SystemClock.sleep(i22);
                                                                                    i22 += 20;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseE != null) {
                                                                                        sQLiteDatabaseE.close();
                                                                                    }
                                                                                    i21 = i10 + 1;
                                                                                    i20 = i11;
                                                                                    str4 = str4;
                                                                                    str3 = str3;
                                                                                    str5 = str5;
                                                                                } catch (SQLiteFullException e28) {
                                                                                    e = e28;
                                                                                    str3 = str3;
                                                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                    i11 = 5;
                                                                                    t0 t0Var113 = j1Var4.f35599f;
                                                                                    j1.l(t0Var113);
                                                                                    t0Var113.f35750f.f(e, "Error reading entries from local database");
                                                                                    o0VarN.f35661d = true;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseE != null) {
                                                                                        sQLiteDatabaseE.close();
                                                                                    }
                                                                                    i21 = i10 + 1;
                                                                                    i20 = i11;
                                                                                    str4 = str4;
                                                                                    str3 = str3;
                                                                                    str5 = str5;
                                                                                } catch (SQLiteException e29) {
                                                                                    e = e29;
                                                                                    str3 = str3;
                                                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                                                    i11 = 5;
                                                                                    if (sQLiteDatabaseE != null) {
                                                                                        sQLiteDatabaseE.endTransaction();
                                                                                    }
                                                                                    t0 t0Var114 = j1Var4.f35599f;
                                                                                    j1.l(t0Var114);
                                                                                    t0Var114.f35750f.f(e, "Error reading entries from local database");
                                                                                    o0VarN.f35661d = true;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabaseE != null) {
                                                                                        sQLiteDatabaseE.close();
                                                                                    }
                                                                                    i21 = i10 + 1;
                                                                                    i20 = i11;
                                                                                    str4 = str4;
                                                                                    str3 = str3;
                                                                                    str5 = str5;
                                                                                }
                                                                            } catch (SQLiteDatabaseLockedException unused16) {
                                                                                str4 = str4;
                                                                            } catch (SQLiteFullException e30) {
                                                                                e = e30;
                                                                                str4 = str4;
                                                                            } catch (SQLiteException e31) {
                                                                                e = e31;
                                                                                str4 = str4;
                                                                            }
                                                                        } catch (SQLiteDatabaseLockedException unused17) {
                                                                            cursorQuery = cursorQuery;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                        } catch (SQLiteFullException e32) {
                                                                            e = e32;
                                                                            cursorQuery = cursorQuery;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                        } catch (SQLiteException e33) {
                                                                            e = e33;
                                                                            cursorQuery = cursorQuery;
                                                                            str4 = str4;
                                                                            str3 = str3;
                                                                        }
                                                                    } catch (SQLiteDatabaseLockedException unused18) {
                                                                        cursorQuery = cursorQuery;
                                                                        str4 = str4;
                                                                        str3 = str3;
                                                                    } catch (SQLiteFullException e34) {
                                                                        e = e34;
                                                                        cursorQuery = cursorQuery;
                                                                        str4 = str4;
                                                                        str3 = str3;
                                                                    } catch (SQLiteException e35) {
                                                                        e = e35;
                                                                        cursorQuery = cursorQuery;
                                                                        str4 = str4;
                                                                        str3 = str3;
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    cursorQuery = cursorQuery;
                                                                }
                                                            }
                                                            cursorQuery = cursorQuery;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            i4 = 0;
                                                            sQLiteDatabaseE = sQLiteDatabaseE;
                                                            try {
                                                                if (sQLiteDatabaseE.delete("messages", "rowid <= ?", new String[]{Long.toString(j12)}) < arrayList.size()) {
                                                                    t0 t0Var23 = j1Var4.f35599f;
                                                                    j1.l(t0Var23);
                                                                    t0Var23.f35750f.e("Fewer entries removed from local database than expected");
                                                                }
                                                                sQLiteDatabaseE.setTransactionSuccessful();
                                                                sQLiteDatabaseE.endTransaction();
                                                                cursorQuery.close();
                                                                sQLiteDatabaseE.close();
                                                            } catch (SQLiteDatabaseLockedException unused19) {
                                                                i11 = 5;
                                                                SystemClock.sleep(i22);
                                                                i22 += 20;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.close();
                                                                }
                                                                i21 = i10 + 1;
                                                                i20 = i11;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteFullException e36) {
                                                                e = e36;
                                                                i11 = 5;
                                                                t0 t0Var115 = j1Var4.f35599f;
                                                                j1.l(t0Var115);
                                                                t0Var115.f35750f.f(e, "Error reading entries from local database");
                                                                o0VarN.f35661d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.close();
                                                                }
                                                                i21 = i10 + 1;
                                                                i20 = i11;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            } catch (SQLiteException e37) {
                                                                e = e37;
                                                                i11 = 5;
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.endTransaction();
                                                                }
                                                                t0 t0Var116 = j1Var4.f35599f;
                                                                j1.l(t0Var116);
                                                                t0Var116.f35750f.f(e, "Error reading entries from local database");
                                                                o0VarN.f35661d = true;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                if (sQLiteDatabaseE != null) {
                                                                    sQLiteDatabaseE.close();
                                                                }
                                                                i21 = i10 + 1;
                                                                i20 = i11;
                                                                str4 = str4;
                                                                str3 = str3;
                                                                str5 = str5;
                                                            }
                                                        } catch (SQLiteDatabaseLockedException unused20) {
                                                            str3 = str3;
                                                            sQLiteDatabaseE = sQLiteDatabaseE;
                                                            str4 = str4;
                                                            i11 = i12;
                                                            cursorQuery = null;
                                                            SystemClock.sleep(i22);
                                                            i22 += 20;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            if (sQLiteDatabaseE != null) {
                                                                sQLiteDatabaseE.close();
                                                            }
                                                            i21 = i10 + 1;
                                                            i20 = i11;
                                                            str4 = str4;
                                                            str3 = str3;
                                                            str5 = str5;
                                                        }
                                                    } catch (SQLiteFullException e38) {
                                                        e = e38;
                                                        str3 = str3;
                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                        str4 = str4;
                                                        i11 = 5;
                                                        cursorQuery = null;
                                                        t0 t0Var117 = j1Var4.f35599f;
                                                        j1.l(t0Var117);
                                                        t0Var117.f35750f.f(e, "Error reading entries from local database");
                                                        o0VarN.f35661d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.close();
                                                        }
                                                        i21 = i10 + 1;
                                                        i20 = i11;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    } catch (SQLiteException e39) {
                                                        e = e39;
                                                        str3 = str3;
                                                        sQLiteDatabaseE = sQLiteDatabaseE;
                                                        str4 = str4;
                                                        i11 = 5;
                                                        cursorQuery = null;
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.endTransaction();
                                                        }
                                                        t0 t0Var118 = j1Var4.f35599f;
                                                        j1.l(t0Var118);
                                                        t0Var118.f35750f.f(e, "Error reading entries from local database");
                                                        o0VarN.f35661d = true;
                                                        if (cursorQuery != null) {
                                                            cursorQuery.close();
                                                        }
                                                        if (sQLiteDatabaseE != null) {
                                                            sQLiteDatabaseE.close();
                                                        }
                                                        i21 = i10 + 1;
                                                        i20 = i11;
                                                        str4 = str4;
                                                        str3 = str3;
                                                        str5 = str5;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused21) {
                                                    str3 = str3;
                                                    sQLiteDatabaseE = sQLiteDatabaseE;
                                                    str4 = str4;
                                                    i11 = 5;
                                                    cursorQuery = null;
                                                    SystemClock.sleep(i22);
                                                    i22 += 20;
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    if (sQLiteDatabaseE != null) {
                                                        sQLiteDatabaseE.close();
                                                    }
                                                    i21 = i10 + 1;
                                                    i20 = i11;
                                                    str4 = str4;
                                                    str3 = str3;
                                                    str5 = str5;
                                                }
                                            } catch (SQLiteDatabaseLockedException unused22) {
                                                str5 = str5;
                                            } catch (SQLiteFullException e40) {
                                                e = e40;
                                                str5 = str5;
                                            } catch (SQLiteException e41) {
                                                e = e41;
                                                str5 = str5;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            i10 = i21;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        i10 = i21;
                                        i11 = 5;
                                        cursorQuery2 = null;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused23) {
                                str5 = str5;
                                i10 = i21;
                                str4 = str4;
                                str3 = str3;
                                i11 = 5;
                                sQLiteDatabaseE = null;
                            } catch (SQLiteFullException e42) {
                                e = e42;
                                str5 = str5;
                                i10 = i21;
                                str4 = str4;
                                str3 = str3;
                                i11 = 5;
                                sQLiteDatabaseE = null;
                            } catch (SQLiteException e43) {
                                e = e43;
                                str5 = str5;
                                i10 = i21;
                                str4 = str4;
                                str3 = str3;
                                i11 = 5;
                                sQLiteDatabaseE = null;
                            } catch (Throwable th15) {
                                th = th15;
                                sQLiteDatabaseE = null;
                            }
                        } else {
                            i4 = 0;
                            t0 t0Var24 = j1Var4.f35599f;
                            j1.l(t0Var24);
                            t0Var24.E.e("Failed to read events from database in reasonable time");
                            arrayList = null;
                        }
                        i21 = i10 + 1;
                        i20 = i11;
                        str4 = str4;
                        str3 = str3;
                        str5 = str5;
                    }
                } else {
                    context = context3;
                    t0Var = t0Var3;
                    i4 = 0;
                }
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                    size = arrayList.size();
                } else {
                    size = i4;
                }
                if (aVar != null && size < i18) {
                    arrayList2.add(new n0(aVar, g4Var2.f35548c, g4Var2.F));
                }
                i14 = i4;
                for (size2 = arrayList2.size(); i14 < size2; size2 = size2) {
                    n0Var = (n0) arrayList2.get(i14);
                    aVar2 = n0Var.f35644a;
                    d0Var2 = e0.W0;
                    if (gVar.K(null, d0Var2)) {
                        str2 = n0Var.f35645b;
                        if (!TextUtils.isEmpty(str2)) {
                            g4Var2 = new g4(g4Var2.f35544a, g4Var2.f35546b, str2, n0Var.f35646c, g4Var2.f35549d, g4Var2.f35550e, g4Var2.f35551f, g4Var2.C, g4Var2.D, g4Var2.E, g4Var2.G, g4Var2.H, g4Var2.I, g4Var2.J, g4Var2.K, g4Var2.L, g4Var2.M, g4Var2.N, g4Var2.O, g4Var2.P, g4Var2.Q, g4Var2.R, g4Var2.S, g4Var2.T, g4Var2.U, g4Var2.V, g4Var2.W, g4Var2.X, g4Var2.Y, g4Var2.Z, g4Var2.f35545a0, g4Var2.f35547b0);
                        }
                    }
                    if (aVar2 instanceof u) {
                        try {
                            aVar4.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            try {
                                aVar4.getClass();
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                                try {
                                    try {
                                        h0Var.V0((u) aVar2, g4Var2);
                                        j1.l(t0Var);
                                        t0Var2 = t0Var;
                                        try {
                                            t0Var2.J.e("Logging telemetry for logEvent from database");
                                            if (ze.f.f37294e == null) {
                                                j1Var2 = j1Var;
                                                context2 = context;
                                                try {
                                                    ze.f.f37294e = new ze.f(context2, j1Var2);
                                                } catch (RemoteException e44) {
                                                    e = e44;
                                                    j11 = jCurrentTimeMillis;
                                                    j1.l(t0Var2);
                                                    t0Var2.f35750f.f(e, "Failed to send event to the service");
                                                    if (j11 != 0) {
                                                        if (ze.f.f37294e == null) {
                                                            ze.f.f37294e = new ze.f(context2, j1Var2);
                                                        }
                                                        ze.f fVar = ze.f.f37294e;
                                                        aVar4.getClass();
                                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                        aVar4.getClass();
                                                        fVar.A(13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), j11, jCurrentTimeMillis2);
                                                    }
                                                }
                                            } else {
                                                j1Var2 = j1Var;
                                                context2 = context;
                                            }
                                            ze.f fVar2 = ze.f.f37294e;
                                            aVar4.getClass();
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            aVar4.getClass();
                                            fVar2.A(0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis3);
                                        } catch (RemoteException e45) {
                                            e = e45;
                                            j1Var2 = j1Var;
                                            context2 = context;
                                        }
                                    } catch (RemoteException e46) {
                                        e = e46;
                                        j1Var2 = j1Var;
                                        context2 = context;
                                        t0Var2 = t0Var;
                                        j11 = jCurrentTimeMillis;
                                        j1.l(t0Var2);
                                        t0Var2.f35750f.f(e, "Failed to send event to the service");
                                        if (j11 != 0) {
                                            if (ze.f.f37294e == null) {
                                                ze.f.f37294e = new ze.f(context2, j1Var2);
                                            }
                                            ze.f fVar3 = ze.f.f37294e;
                                            aVar4.getClass();
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            aVar4.getClass();
                                            fVar3.A(13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), j11, jCurrentTimeMillis4);
                                        }
                                        i14++;
                                        t0Var = t0Var2;
                                        j1Var = j1Var2;
                                        context = context2;
                                    }
                                } catch (RemoteException e47) {
                                    e = e47;
                                }
                            } catch (RemoteException e48) {
                                e = e48;
                                j1Var2 = j1Var;
                                context2 = context;
                                t0Var2 = t0Var;
                                jElapsedRealtime = 0;
                            }
                        } catch (RemoteException e49) {
                            e = e49;
                            j1Var2 = j1Var;
                            context2 = context;
                            t0Var2 = t0Var;
                            jElapsedRealtime = 0;
                            j11 = 0;
                        }
                    } else {
                        j1Var2 = j1Var;
                        context2 = context;
                        t0Var2 = t0Var;
                        if (aVar2 instanceof c4) {
                            try {
                                h0Var.N0((c4) aVar2, g4Var2);
                            } catch (RemoteException e50) {
                                j1.l(t0Var2);
                                t0Var2.f35750f.f(e50, "Failed to send user property to the service");
                            }
                        } else {
                            if (aVar2 instanceof e) {
                                try {
                                    h0Var.B2((e) aVar2, g4Var2);
                                } catch (RemoteException e51) {
                                    j1.l(t0Var2);
                                    t0Var2.f35750f.f(e51, "Failed to send conditional user property to the service");
                                }
                            } else if (gVar.K(null, d0Var2) || !(aVar2 instanceof t)) {
                                j1.l(t0Var2);
                                t0Var2.f35750f.e("Discarding data. Unrecognized parcel type.");
                            } else {
                                try {
                                    h0Var.I2(((t) aVar2).h(), g4Var2);
                                } catch (RemoteException e52) {
                                    j1.l(t0Var2);
                                    t0Var2.f35750f.f(e52, "Failed to send default event parameters to the service");
                                }
                            }
                            i14++;
                            t0Var = t0Var2;
                            j1Var = j1Var2;
                            context = context2;
                        }
                    }
                    i14++;
                    t0Var = t0Var2;
                    j1Var = j1Var2;
                    context = context2;
                }
                t0Var3 = t0Var;
                j1Var3 = j1Var;
                context3 = context;
                aVar3 = aVar4;
                i15 = 100;
                i16 = i19 + 1;
            }
            i4 = 0;
            arrayList = null;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = i4;
            }
            if (aVar != null) {
                arrayList2.add(new n0(aVar, g4Var2.f35548c, g4Var2.F));
            }
            i14 = i4;
            while (i14 < size2) {
                n0Var = (n0) arrayList2.get(i14);
                aVar2 = n0Var.f35644a;
                d0Var2 = e0.W0;
                if (gVar.K(null, d0Var2)) {
                    str2 = n0Var.f35645b;
                    if (!TextUtils.isEmpty(str2)) {
                        g4Var2 = new g4(g4Var2.f35544a, g4Var2.f35546b, str2, n0Var.f35646c, g4Var2.f35549d, g4Var2.f35550e, g4Var2.f35551f, g4Var2.C, g4Var2.D, g4Var2.E, g4Var2.G, g4Var2.H, g4Var2.I, g4Var2.J, g4Var2.K, g4Var2.L, g4Var2.M, g4Var2.N, g4Var2.O, g4Var2.P, g4Var2.Q, g4Var2.R, g4Var2.S, g4Var2.T, g4Var2.U, g4Var2.V, g4Var2.W, g4Var2.X, g4Var2.Y, g4Var2.Z, g4Var2.f35545a0, g4Var2.f35547b0);
                    }
                }
                if (aVar2 instanceof u) {
                    aVar4.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    aVar4.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    h0Var.V0((u) aVar2, g4Var2);
                    j1.l(t0Var);
                    t0Var2 = t0Var;
                    t0Var2.J.e("Logging telemetry for logEvent from database");
                    if (ze.f.f37294e == null) {
                        j1Var2 = j1Var;
                        context2 = context;
                        ze.f.f37294e = new ze.f(context2, j1Var2);
                    } else {
                        j1Var2 = j1Var;
                        context2 = context;
                    }
                    ze.f fVar4 = ze.f.f37294e;
                    aVar4.getClass();
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    aVar4.getClass();
                    fVar4.A(0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis, jCurrentTimeMillis5);
                } else {
                    j1Var2 = j1Var;
                    context2 = context;
                    t0Var2 = t0Var;
                    if (aVar2 instanceof c4) {
                        h0Var.N0((c4) aVar2, g4Var2);
                    } else {
                        if (aVar2 instanceof e) {
                            h0Var.B2((e) aVar2, g4Var2);
                        } else if (gVar.K(null, d0Var2)) {
                            j1.l(t0Var2);
                            t0Var2.f35750f.e("Discarding data. Unrecognized parcel type.");
                        } else {
                            j1.l(t0Var2);
                            t0Var2.f35750f.e("Discarding data. Unrecognized parcel type.");
                        }
                        i14++;
                        t0Var = t0Var2;
                        j1Var = j1Var2;
                        context = context2;
                    }
                }
                i14++;
                t0Var = t0Var2;
                j1Var = j1Var2;
                context = context2;
            }
            t0Var3 = t0Var;
            j1Var3 = j1Var;
            context3 = context;
            aVar3 = aVar4;
            i15 = 100;
            i16 = i19 + 1;
        }
    }

    public final void S(e eVar) {
        boolean zF;
        x();
        y();
        j1 j1Var = (j1) this.f20791a;
        j1Var.getClass();
        o0 o0VarN = j1Var.n();
        j1 j1Var2 = (j1) o0VarN.f20791a;
        j1.j(j1Var2.E);
        byte[] bArrH0 = e4.h0(eVar);
        if (bArrH0.length > 131072) {
            t0 t0Var = j1Var2.f35599f;
            j1.l(t0Var);
            t0Var.C.e("Conditional user property too long for local database. Sending directly to service");
            zF = false;
        } else {
            zF = o0VarN.F(2, bArrH0);
        }
        N(new nu1(this, P(true), zF, new e(eVar)));
    }
}
