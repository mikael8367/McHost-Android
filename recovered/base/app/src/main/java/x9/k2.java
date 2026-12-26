package x9;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.e6;
import com.google.android.gms.internal.ads.nu1;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.measurement.z6;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends g0 {
    public final AtomicReference C;
    public final Object D;
    public boolean E;
    public int F;
    public z1 G;
    public z1 H;
    public PriorityQueue I;
    public v1 J;
    public final AtomicLong K;
    public long L;
    public final n6.a M;
    public boolean N;
    public z1 O;
    public j2 P;
    public z1 Q;
    public final n6.a R;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ic.i f35610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u0.m f35611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f35612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35613f;

    public k2(j1 j1Var) {
        super(j1Var);
        this.f35612e = new CopyOnWriteArraySet();
        this.D = new Object();
        this.E = false;
        this.F = 1;
        this.N = true;
        this.R = new n6.a(this, 18);
        this.C = new AtomicReference();
        this.J = v1.f35781c;
        this.L = -1L;
        this.K = new AtomicLong(0L);
        this.M = new n6.a(j1Var, 20);
    }

    @Override // x9.g0
    public final boolean A() {
        return false;
    }

    public final void B(String str, Bundle bundle, String str2) {
        long jElapsedRealtime;
        j1 j1Var = (j1) this.f20791a;
        j1Var.G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j1Var.f35597d.K(null, e0.f35463e1)) {
            j1Var.G.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        D(str, str2, bundle, true, true, jCurrentTimeMillis, jElapsedRealtime);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r6 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        if (r7 > 500) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D(java.lang.String r20, java.lang.String r21, android.os.Bundle r22, boolean r23, boolean r24, long r25, long r27) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x9.k2.D(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r14v11 ??, still in use, count: 1, list:
          (r14v11 ?? I:??[OBJECT, ARRAY]) from 0x0528: INVOKE (r2v10 ?? I:int) = (r14v11 ?? I:??[OBJECT, ARRAY]) VIRTUAL call: x9.l3.c():int A[MD:():int (m)] (LINE:1321)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public final void E() {
        /*
            Method dump skipped, instruction units count: 1402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x9.k2.E():void");
    }

    public final void F(String str, Bundle bundle, String str2) {
        long jElapsedRealtime;
        x();
        j1 j1Var = (j1) this.f20791a;
        j1Var.G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j1Var.f35597d.K(null, e0.f35463e1)) {
            j1Var.G.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        G(jCurrentTimeMillis, jElapsedRealtime, bundle, str, str2);
    }

    public final void G(long j, long j10, Bundle bundle, String str, String str2) {
        x();
        boolean z2 = true;
        if (this.f35611d != null && !e4.c0(str2)) {
            z2 = false;
        }
        H(str, str2, j, j10, bundle, true, z2, true);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    public final void H(String str, String str2, long j, long j10, Bundle bundle, boolean z2, boolean z8, boolean z10) {
        String str3;
        a1 a1Var;
        n6.a aVar;
        boolean z11;
        u2 u2Var;
        a1 a1Var2;
        long j11;
        boolean zA;
        Bundle[] bundleArr;
        long j12;
        int i4;
        long j13;
        long j14;
        boolean zF;
        Bundle[] bundleArr2;
        int i10;
        int length;
        w8.z.e(str);
        w8.z.h(bundle);
        x();
        y();
        j1 j1Var = (j1) this.f20791a;
        boolean zA2 = j1Var.a();
        k3 k3Var = j1Var.D;
        g gVar = j1Var.f35597d;
        Context context = j1Var.f35593a;
        e4 e4Var = j1Var.E;
        t0 t0Var = j1Var.f35599f;
        if (!zA2) {
            j1.l(t0Var);
            t0Var.I.e("Event not sent since app measurement is disabled");
            return;
        }
        List list = j1Var.q().G;
        if (list != null && !list.contains(str2)) {
            j1.l(t0Var);
            t0Var.I.g("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f35613f) {
            this.f35613f = true;
            try {
                try {
                    (!j1Var.f35595b ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, context.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, context);
                } catch (Exception e10) {
                    j1.l(t0Var);
                    t0Var.E.f(e10, "Failed to invoke Tag Manager's initialize() method");
                }
            } catch (ClassNotFoundException unused) {
                j1.l(t0Var);
                t0Var.H.e("Tag Manager is not found and thus will not be used");
            }
        }
        p0 p0Var = j1Var.F;
        a1 a1Var3 = j1Var.f35598e;
        b9.a aVar2 = j1Var.G;
        if (!gVar.K(null, e0.Z0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            aVar2.getClass();
            str3 = null;
            K(System.currentTimeMillis(), string, "auto", "_lgclid");
        } else {
            str3 = null;
        }
        if (!z2 || e4.F[0].equals(str2)) {
            a1Var = a1Var3;
        } else {
            j1.j(e4Var);
            j1.j(a1Var3);
            a1Var = a1Var3;
            e4Var.M(bundle, a1Var.U.o());
        }
        n6.a aVar3 = this.R;
        if (z10 || "_iap".equals(str2)) {
            aVar = aVar3;
        } else {
            j1.j(e4Var);
            int i11 = 2;
            if (e4Var.B0("event", str2)) {
                aVar = aVar3;
                if (e4Var.D0("event", w1.f35790a, ((j1) e4Var.f20791a).f35597d.K(str3, e0.f35466f1) ? w1.f35792c : w1.f35791b, str2)) {
                    i10 = 40;
                    if (e4Var.E0("event", 40, str2)) {
                        i11 = 0;
                    }
                } else {
                    i11 = 13;
                }
                if (i11 != 0) {
                    j1.l(t0Var);
                    t0Var.D.f(p0Var.a(str2), "Invalid public event name. Event will not be logged (FE)");
                    j1.j(e4Var);
                    String strF = e4.F(str2, true, i10);
                    if (str2 != null) {
                        length = str2.length();
                    } else {
                        length = 0;
                    }
                    e4.R(aVar, null, i11, "_ev", strF, length);
                    return;
                }
            } else {
                aVar = aVar3;
            }
            i10 = 40;
            if (i11 != 0) {
                j1.l(t0Var);
                t0Var.D.f(p0Var.a(str2), "Invalid public event name. Event will not be logged (FE)");
                j1.j(e4Var);
                String strF2 = e4.F(str2, true, i10);
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                e4.R(aVar, null, i11, "_ev", strF2, length);
                return;
            }
        }
        u2 u2Var2 = j1Var.H;
        j1.k(u2Var2);
        r2 r2VarB = u2Var2.B(false);
        if (r2VarB != null && !bundle.containsKey("_sc")) {
            r2VarB.f35722d = true;
        }
        e4.u0(r2VarB, bundle, z2 && !z10);
        boolean zEquals = "am".equals(str);
        boolean zC0 = e4.c0(str2);
        if (!z2 || this.f35611d == null || zC0) {
            z11 = zEquals;
        } else {
            if (!zEquals) {
                j1.l(t0Var);
                t0Var.I.g("Passing event to registered event handler (FE)", p0Var.a(str2), p0Var.e(bundle));
                w8.z.h(this.f35611d);
                u0.m mVar = this.f35611d;
                mVar.getClass();
                try {
                    ((z6) mVar.f33225a).D0(j, bundle, str, str2);
                } catch (RemoteException e11) {
                    j1 j1Var2 = ((AppMeasurementDynamiteService) mVar.f33226b).f18181a;
                    if (j1Var2 != null) {
                        t0 t0Var2 = j1Var2.f35599f;
                        j1.l(t0Var2);
                        t0Var2.E.f(e11, "Event interceptor threw exception");
                    }
                }
                return;
            }
            z11 = true;
        }
        if (j1Var.e()) {
            j1.j(e4Var);
            j1 j1Var3 = (j1) e4Var.f20791a;
            int iF0 = e4Var.F0(str2);
            if (iF0 != 0) {
                j1.l(t0Var);
                t0Var.D.f(p0Var.a(str2), "Invalid event name. Event will not be logged (FE)");
                String strF3 = e4.F(str2, true, 40);
                int length2 = str2 != null ? str2.length() : 0;
                j1.j(e4Var);
                e4.R(aVar, null, iF0, "_ev", strF3, length2);
                return;
            }
            boolean z12 = z11;
            Bundle bundleJ = e4Var.J(str2, bundle, b9.b.m("_o", "_sn", "_sc", "_si"), z10);
            w8.z.h(bundleJ);
            j1.k(u2Var2);
            if (u2Var2.B(false) == null || !"_ae".equals(str2)) {
                u2Var = u2Var2;
                a1Var2 = a1Var;
                j11 = 0;
            } else {
                j1.k(k3Var);
                e6 e6Var = k3Var.f35617f;
                ((j1) ((k3) e6Var.f7566d).f20791a).G.getClass();
                j11 = 0;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                u2Var = u2Var2;
                a1Var2 = a1Var;
                long j15 = jElapsedRealtime - e6Var.f7564b;
                e6Var.f7564b = jElapsedRealtime;
                if (j15 > 0) {
                    e4Var.k0(bundleJ, j15);
                }
            }
            if (!"auto".equals(str) && "_ssr".equals(str2)) {
                String string2 = bundleJ.getString("_ffr");
                if (b9.c.b(string2)) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                a1 a1Var4 = j1Var3.f35598e;
                j1.j(a1Var4);
                if (Objects.equals(string2, a1Var4.R.n())) {
                    t0 t0Var3 = j1Var3.f35599f;
                    j1.l(t0Var3);
                    t0Var3.I.e("Not logging duplicate session_start_with_rollout event");
                    return;
                } else {
                    a1 a1Var5 = j1Var3.f35598e;
                    j1.j(a1Var5);
                    a1Var5.R.o(string2);
                }
            } else if ("_ae".equals(str2)) {
                a1 a1Var6 = j1Var3.f35598e;
                j1.j(a1Var6);
                String strN = a1Var6.R.n();
                if (!TextUtils.isEmpty(strN)) {
                    bundleJ.putString("_ffr", strN);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleJ);
            if (gVar.K(null, e0.S0)) {
                j1.k(k3Var);
                k3Var.x();
                zA = k3Var.f35615d;
            } else {
                j1.j(a1Var2);
                zA = a1Var2.O.a();
            }
            j1.j(a1Var2);
            if (a1Var2.L.a() > j11 && a1Var2.H(j) && zA) {
                j1.l(t0Var);
                t0Var.J.e("Current session is expired, remove the session number, ID, and engagement time");
                aVar2.getClass();
                bundleArr = null;
                j12 = j11;
                i4 = 0;
                a1 a1Var7 = a1Var2;
                j13 = j;
                K(System.currentTimeMillis(), null, "auto", "_sid");
                aVar2.getClass();
                K(System.currentTimeMillis(), null, "auto", "_sno");
                aVar2.getClass();
                K(System.currentTimeMillis(), null, "auto", "_se");
                a1Var7.M.b(j12);
            } else {
                bundleArr = null;
                j12 = j11;
                i4 = 0;
                j13 = j;
            }
            if (bundleJ.getLong("extend_session", j12) == 1) {
                j1.l(t0Var);
                t0Var.J.e("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                j1.k(k3Var);
                j14 = j10;
                k3Var.f35616e.q(j13, j14);
            } else {
                j14 = j10;
            }
            ArrayList arrayList2 = new ArrayList(bundleJ.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i12 = i4; i12 < size; i12++) {
                String str4 = (String) arrayList2.get(i12);
                if (str4 != null) {
                    j1.j(e4Var);
                    Object obj = bundleJ.get(str4);
                    if (obj instanceof Bundle) {
                        Bundle[] bundleArr3 = new Bundle[1];
                        bundleArr3[i4] = (Bundle) obj;
                        bundleArr2 = bundleArr3;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr2 = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr2 = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr2 = bundleArr;
                    }
                    if (bundleArr2 != null) {
                        bundleJ.putParcelableArray(str4, bundleArr2);
                    }
                }
            }
            int i13 = i4;
            while (i13 < arrayList.size()) {
                ArrayList arrayList4 = arrayList;
                Bundle bundleE0 = (Bundle) arrayList4.get(i13);
                String str5 = i13 != 0 ? "_ep" : str2;
                bundleE0.putString("_o", str);
                if (z8) {
                    bundleE0 = e4Var.e0(bundleE0);
                }
                Bundle bundle2 = bundleE0;
                u uVar = new u(str5, new t(bundleE0), str, j13, j14);
                c3 c3VarO = j1Var.o();
                c3VarO.getClass();
                c3VarO.x();
                c3VarO.y();
                c3VarO.L();
                o0 o0VarN = ((j1) c3VarO.f20791a).n();
                o0VarN.getClass();
                Parcel parcelObtain = Parcel.obtain();
                v.a(uVar, parcelObtain, i4);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    t0 t0Var4 = ((j1) o0VarN.f20791a).f35599f;
                    j1.l(t0Var4);
                    t0Var4.C.e("Event is too long for local database. Sending event directly to service");
                    zF = false;
                } else {
                    zF = o0VarN.F(0, bArrMarshall);
                }
                c3VarO.N(new nu1(c3VarO, c3VarO.P(true), zF, uVar, 3));
                if (!z12) {
                    Iterator it = this.f35612e.iterator();
                    while (it.hasNext()) {
                        ((x1) it.next()).a(j, new Bundle(bundle2), str, str2);
                    }
                }
                i13++;
                j13 = j;
                j14 = j10;
                arrayList = arrayList4;
                i4 = 0;
            }
            j1.k(u2Var);
            if (u2Var.B(false) == null || !"_ae".equals(str2)) {
                return;
            }
            j1.k(k3Var);
            aVar2.getClass();
            k3Var.f35617f.e(SystemClock.elapsedRealtime(), true, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public final void J(String str, String str2, Object obj, boolean z2, long j) {
        int iH0;
        int length;
        j1 j1Var = (j1) this.f20791a;
        if (z2) {
            e4 e4Var = j1Var.E;
            j1.j(e4Var);
            iH0 = e4Var.H0(str2);
        } else {
            e4 e4Var2 = j1Var.E;
            j1.j(e4Var2);
            if (!e4Var2.B0("user property", str2)) {
                iH0 = 6;
            } else if (e4Var2.D0("user property", w1.f35800l, null, str2)) {
                ((j1) e4Var2.f20791a).getClass();
                if (e4Var2.E0("user property", 24, str2)) {
                    iH0 = 0;
                } else {
                    iH0 = 6;
                }
            } else {
                iH0 = 15;
            }
        }
        n6.a aVar = this.R;
        if (iH0 != 0) {
            j1.j(j1Var.E);
            String strF = e4.F(str2, true, 24);
            length = str2 != null ? str2.length() : 0;
            j1.j(j1Var.E);
            e4.R(aVar, null, iH0, "_ev", strF, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.H(new m1(this, str3, str2, null, j, 1));
            return;
        }
        e4 e4Var3 = j1Var.E;
        j1.j(e4Var3);
        int iO = e4Var3.O(obj, str2);
        if (iO != 0) {
            j1.j(e4Var3);
            String strF2 = e4.F(str2, true, 24);
            length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
            j1.j(j1Var.E);
            e4.R(aVar, null, iO, "_ev", strF2, length);
            return;
        }
        j1.j(e4Var3);
        Object objP = e4Var3.P(obj, str2);
        if (objP != null) {
            h1 h1Var2 = j1Var.C;
            j1.l(h1Var2);
            h1Var2.H(new m1(this, str3, str2, objP, j, 1));
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    public final void K(long j, Object obj, String str, String str2) {
        String str3;
        boolean zF;
        Object objValueOf = obj;
        j1 j1Var = (j1) this.f20791a;
        w8.z.e(str);
        w8.z.e(str2);
        x();
        y();
        if ("allow_personalized_ads".equals(str2)) {
            String str4 = "_npa";
            if (objValueOf instanceof String) {
                String str5 = (String) objValueOf;
                if (!TextUtils.isEmpty(str5)) {
                    long j10 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    objValueOf = Long.valueOf(j10);
                    a1 a1Var = j1Var.f35598e;
                    j1.j(a1Var);
                    a1Var.I.o(j10 == 1 ? AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE : "false");
                } else if (objValueOf == null) {
                    a1 a1Var2 = j1Var.f35598e;
                    j1.j(a1Var2);
                    a1Var2.I.o("unset");
                } else {
                    str4 = str2;
                }
            } else if (objValueOf == null) {
                a1 a1Var3 = j1Var.f35598e;
                j1.j(a1Var3);
                a1Var3.I.o("unset");
            } else {
                str4 = str2;
            }
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.g("Setting user property(FE)", "non_personalized_ads(_npa)", objValueOf);
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj2 = objValueOf;
        if (!j1Var.a()) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.J.e("User property not set since app measurement is disabled");
            return;
        }
        if (j1Var.e()) {
            c4 c4Var = new c4(j, obj2, str3, str);
            c3 c3VarO = j1Var.o();
            c3VarO.x();
            c3VarO.y();
            c3VarO.L();
            o0 o0VarN = ((j1) c3VarO.f20791a).n();
            o0VarN.getClass();
            Parcel parcelObtain = Parcel.obtain();
            v.b(c4Var, parcelObtain);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                t0 t0Var3 = ((j1) o0VarN.f20791a).f35599f;
                j1.l(t0Var3);
                t0Var3.C.e("User property too long for local database. Sending directly to service");
                zF = false;
            } else {
                zF = o0VarN.F(1, bArrMarshall);
            }
            c3VarO.N(new nu1(c3VarO, c3VarO.P(true), zF, c4Var, 2));
        }
    }

    public final void L() {
        x();
        y();
        j1 j1Var = (j1) this.f20791a;
        if (j1Var.e()) {
            g gVar = j1Var.f35597d;
            ((j1) gVar.f20791a).getClass();
            Boolean boolM = gVar.M("google_analytics_deferred_deep_link_enabled");
            if (boolM != null && boolM.booleanValue()) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.I.e("Deferred Deep Link feature enabled.");
                h1 h1Var = j1Var.C;
                j1.l(h1Var);
                h1Var.H(new y1(this, 2));
            }
            c3 c3VarO = j1Var.o();
            c3VarO.x();
            c3VarO.y();
            g4 g4VarP = c3VarO.P(true);
            c3VarO.L();
            j1 j1Var2 = (j1) c3VarO.f20791a;
            j1Var2.f35597d.K(null, e0.W0);
            j1Var2.n().F(3, new byte[0]);
            c3VarO.N(new y2(c3VarO, g4VarP, 0));
            this.N = false;
            a1 a1Var = j1Var.f35598e;
            j1.j(a1Var);
            a1Var.x();
            String string = a1Var.B().getString("previous_os_version", null);
            ((j1) a1Var.f20791a).p().z();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = a1Var.B().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            j1Var.p().z();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            F("auto", bundle, "_ou");
        }
    }

    public final void M(Bundle bundle, long j) {
        j1 j1Var = (j1) this.f20791a;
        w8.z.h(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.e("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        w1.e(bundle2, "app_id", String.class, null);
        w1.e(bundle2, "origin", String.class, null);
        w1.e(bundle2, MediationMetaData.KEY_NAME, String.class, null);
        w1.e(bundle2, "value", Object.class, null);
        w1.e(bundle2, "trigger_event_name", String.class, null);
        w1.e(bundle2, "trigger_timeout", Long.class, 0L);
        w1.e(bundle2, "timed_out_event_name", String.class, null);
        w1.e(bundle2, "timed_out_event_params", Bundle.class, null);
        w1.e(bundle2, "triggered_event_name", String.class, null);
        w1.e(bundle2, "triggered_event_params", Bundle.class, null);
        w1.e(bundle2, "time_to_live", Long.class, 0L);
        w1.e(bundle2, "expired_event_name", String.class, null);
        w1.e(bundle2, "expired_event_params", Bundle.class, null);
        w8.z.e(bundle2.getString(MediationMetaData.KEY_NAME));
        w8.z.e(bundle2.getString("origin"));
        w8.z.h(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString(MediationMetaData.KEY_NAME);
        Object obj = bundle2.get("value");
        e4 e4Var = j1Var.E;
        p0 p0Var = j1Var.F;
        t0 t0Var2 = j1Var.f35599f;
        j1.j(e4Var);
        if (e4Var.H0(string) != 0) {
            j1.l(t0Var2);
            t0Var2.f35750f.f(p0Var.c(string), "Invalid conditional user property name");
            return;
        }
        j1.j(e4Var);
        if (e4Var.O(obj, string) != 0) {
            j1.l(t0Var2);
            t0Var2.f35750f.g("Invalid conditional user property value", p0Var.c(string), obj);
            return;
        }
        Object objP = e4Var.P(obj, string);
        if (objP == null) {
            j1.l(t0Var2);
            t0Var2.f35750f.g("Unable to normalize conditional user property value", p0Var.c(string), obj);
            return;
        }
        w1.c(bundle2, objP);
        long j10 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j10 > 15552000000L || j10 < 1)) {
            j1.l(t0Var2);
            t0Var2.f35750f.g("Invalid conditional user property timeout", p0Var.c(string), Long.valueOf(j10));
            return;
        }
        long j11 = bundle2.getLong("time_to_live");
        if (j11 > 15552000000L || j11 < 1) {
            j1.l(t0Var2);
            t0Var2.f35750f.g("Invalid conditional user property time to live", p0Var.c(string), Long.valueOf(j11));
        } else {
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.H(new e2(this, bundle2, 0));
        }
    }

    public final void N(String str, Bundle bundle, String str2) {
        j1 j1Var = (j1) this.f20791a;
        j1Var.G.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        w8.z.e(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(MediationMetaData.KEY_NAME, str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.H(new f2(0, this, bundle2));
    }

    public final String O() {
        j1 j1Var = (j1) this.f20791a;
        try {
            return w1.b(j1Var.f35593a, j1Var.L);
        } catch (IllegalStateException e10) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.f(e10, "getGoogleAppId failed with exception");
            return null;
        }
    }

    public final void P(v1 v1Var, long j, boolean z2) {
        int i4 = v1Var.f35783b;
        x();
        y();
        j1 j1Var = (j1) this.f20791a;
        a1 a1Var = j1Var.f35598e;
        t0 t0Var = j1Var.f35599f;
        j1.j(a1Var);
        v1 v1VarF = a1Var.F();
        if (j <= this.L && v1.l(v1VarF.f35783b, i4)) {
            j1.l(t0Var);
            t0Var.H.f(v1Var, "Dropped out-of-date consent setting, proposed settings");
            return;
        }
        a1 a1Var2 = j1Var.f35598e;
        j1.j(a1Var2);
        a1Var2.x();
        if (!v1.l(i4, a1Var2.B().getInt("consent_source", 100))) {
            j1.l(t0Var);
            t0Var.H.f(Integer.valueOf(i4), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = a1Var2.B().edit();
        editorEdit.putString("consent_settings", v1Var.g());
        editorEdit.putInt("consent_source", i4);
        editorEdit.apply();
        j1.l(t0Var);
        t0Var.J.f(v1Var, "Setting storage consent(FE)");
        this.L = j;
        if (j1Var.o().J()) {
            c3 c3VarO = j1Var.o();
            c3VarO.x();
            c3VarO.y();
            c3VarO.N(new a3(c3VarO, 2));
        } else {
            c3 c3VarO2 = j1Var.o();
            c3VarO2.x();
            c3VarO2.y();
            if (c3VarO2.H()) {
                c3VarO2.N(new y2(c3VarO2, c3VarO2.P(false), 1));
            }
        }
        if (z2) {
            j1Var.o().B(new AtomicReference());
        }
    }

    public final void Q(Boolean bool, boolean z2) {
        x();
        y();
        j1 j1Var = (j1) this.f20791a;
        t0 t0Var = j1Var.f35599f;
        j1.l(t0Var);
        t0Var.I.f(bool, "Setting app measurement enabled (FE)");
        a1 a1Var = j1Var.f35598e;
        j1.j(a1Var);
        a1Var.x();
        SharedPreferences.Editor editorEdit = a1Var.B().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z2) {
            a1Var.x();
            SharedPreferences.Editor editorEdit2 = a1Var.B().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.x();
        if (j1Var.V || !(bool == null || bool.booleanValue())) {
            R();
        }
    }

    public final void R() {
        x();
        j1 j1Var = (j1) this.f20791a;
        a1 a1Var = j1Var.f35598e;
        t0 t0Var = j1Var.f35599f;
        b9.a aVar = j1Var.G;
        j1.j(a1Var);
        String strN = a1Var.I.n();
        if (strN != null) {
            if ("unset".equals(strN)) {
                aVar.getClass();
                K(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE.equals(strN) ? 0L : 1L);
                aVar.getClass();
                K(System.currentTimeMillis(), lValueOf, "app", "_npa");
            }
        }
        if (!j1Var.a() || !this.N) {
            j1.l(t0Var);
            t0Var.I.e("Updating Scion state (FE)");
            c3 c3VarO = j1Var.o();
            c3VarO.x();
            c3VarO.y();
            c3VarO.N(new x2(c3VarO, c3VarO.P(true), 2));
            return;
        }
        j1.l(t0Var);
        t0Var.I.e("Recording app launch after enabling measurement for the first time (FE)");
        L();
        k3 k3Var = j1Var.D;
        j1.k(k3Var);
        k3Var.f35616e.n();
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.H(new y1(this, 1));
    }

    public final void S() {
        j1 j1Var = (j1) this.f20791a;
        if (!(j1Var.f35593a.getApplicationContext() instanceof Application) || this.f35610c == null) {
            return;
        }
        ((Application) j1Var.f35593a.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f35610c);
    }

    public final void T(Bundle bundle, int i4, long j) {
        Boolean bool;
        String string;
        s1 s1Var;
        Boolean bool2;
        j1 j1Var = (j1) this.f20791a;
        y();
        v1 v1Var = v1.f35781c;
        u1[] u1VarArr = t1.STORAGE.f35754a;
        int length = u1VarArr.length;
        int i10 = 0;
        while (true) {
            bool = null;
            if (i10 >= length) {
                string = null;
                break;
            }
            String str = u1VarArr[i10].f35768a;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    bool2 = Boolean.TRUE;
                } else {
                    bool2 = string.equals("denied") ? Boolean.FALSE : null;
                }
                if (bool2 == null) {
                    break;
                }
            }
            i10++;
        }
        if (string != null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.G.f(string, "Ignoring invalid consent setting");
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.G.e("Valid consent values are 'granted', 'denied'");
        }
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        boolean zE = h1Var.E();
        v1 v1VarB = v1.b(i4, bundle);
        Iterator it = v1VarB.f35782a.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            s1Var = s1.UNINITIALIZED;
            if (!zHasNext) {
                break;
            } else if (((s1) it.next()) != s1Var) {
                V(v1VarB, zE);
                break;
            }
        }
        o oVarC = o.c(i4, bundle);
        Iterator it2 = oVarC.f35658e.values().iterator();
        while (it2.hasNext()) {
            if (((s1) it2.next()) != s1Var) {
                U(oVarC, zE);
                break;
            }
        }
        if (bundle != null) {
            int iOrdinal = v1.d(bundle.getString("ad_personalization")).ordinal();
            if (iOrdinal == 2) {
                bool = Boolean.FALSE;
            } else if (iOrdinal == 3) {
                bool = Boolean.TRUE;
            }
        }
        if (bool != null) {
            String str2 = i4 == -30 ? "tcf" : "app";
            if (zE) {
                K(j, bool.toString(), str2, "allow_personalized_ads");
            } else {
                J(str2, "allow_personalized_ads", bool.toString(), false, j);
            }
        }
    }

    public final void U(o oVar, boolean z2) {
        u8.j jVar = new u8.j(5, this, oVar, false);
        if (z2) {
            x();
            jVar.run();
        } else {
            h1 h1Var = ((j1) this.f20791a).C;
            j1.l(h1Var);
            h1Var.H(jVar);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:69:0x0115
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void V(x9.v1 r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x9.k2.V(x9.v1, boolean):void");
    }

    public final void W() {
        r4.a();
        j1 j1Var = (j1) this.f20791a;
        g gVar = j1Var.f35597d;
        h1 h1Var = j1Var.C;
        t0 t0Var = j1Var.f35599f;
        if (gVar.K(null, e0.P0)) {
            j1.l(h1Var);
            if (h1Var.E()) {
                j1.l(t0Var);
                t0Var.f35750f.e("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            if (kj.d.l()) {
                j1.l(t0Var);
                t0Var.f35750f.e("Cannot get trigger URIs from main thread");
                return;
            }
            y();
            j1.l(t0Var);
            t0Var.J.e("Getting trigger URIs (FE)");
            AtomicReference atomicReference = new AtomicReference();
            j1.l(h1Var);
            h1Var.J(atomicReference, 10000L, "get trigger URIs", new g2(this, atomicReference, 2, false));
            List list = (List) atomicReference.get();
            if (list == null) {
                j1.l(t0Var);
                t0Var.D.e("Timed out waiting for get trigger URIs");
            } else {
                j1.l(h1Var);
                h1Var.H(new f2(3, this, list));
            }
        }
    }

    public final PriorityQueue X() {
        if (this.I == null) {
            this.I = new PriorityQueue(Comparator.comparing(i2.f35581a, a2.f.f77c));
        }
        return this.I;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y() {
        o3 o3Var;
        x();
        if (X().isEmpty() || this.E || (o3Var = (o3) X().poll()) == null) {
            return;
        }
        j1 j1Var = (j1) this.f20791a;
        e4 e4Var = j1Var.E;
        j1.j(e4Var);
        if (e4Var.f35519f == null) {
            e4Var.f35519f = v4.a.b(((j1) e4Var.f20791a).f35593a);
        }
        v4.a aVar = e4Var.f35519f;
        if (aVar != null) {
            this.E = true;
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            xs xsVar = t0Var.J;
            String str = o3Var.f35667a;
            xsVar.f(str, "Registering trigger URI");
            ListenableFuture listenableFutureF = aVar.f(Uri.parse(str));
            if (listenableFutureF != null) {
                listenableFutureF.a(new pa.k0((int) (0 == true ? 1 : 0), (Object) listenableFutureF, (Object) new u0.m((Object) this, (Object) o3Var, false)), new c6.b(this, 3));
            } else {
                this.E = false;
                X().add(o3Var);
            }
        }
    }

    public final void Z(v1 v1Var) {
        x();
        boolean z2 = (v1Var.i(u1.ANALYTICS_STORAGE) && v1Var.i(u1.AD_STORAGE)) || ((j1) this.f20791a).o().H();
        j1 j1Var = (j1) this.f20791a;
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        h1Var.x();
        if (z2 != j1Var.V) {
            h1 h1Var2 = j1Var.C;
            j1.l(h1Var2);
            h1Var2.x();
            j1Var.V = z2;
            a1 a1Var = ((j1) this.f20791a).f35598e;
            j1.j(a1Var);
            a1Var.x();
            Boolean boolValueOf = a1Var.B().contains("measurement_enabled_from_api") ? Boolean.valueOf(a1Var.B().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z2 || boolValueOf == null || boolValueOf.booleanValue()) {
                Q(Boolean.valueOf(z2), false);
            }
        }
    }
}
