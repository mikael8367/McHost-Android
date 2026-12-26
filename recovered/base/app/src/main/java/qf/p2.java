package qf;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import cf.hj;
import cf.sj;
import cf.th;
import com.android.billingclient.api.AccountIdentifiers;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p2 implements PurchasesUpdatedListener, s {
    public static final List A = th.F("premium_week", "premium_month");
    public static final LinkedHashSet B = wf.d0.H(wf.l.W(new String[]{"server_time_1h", "server_time_5h", "server_time_10h", "server_slot", "premium_week", "premium_month"}), ef.i.f20983a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j7 f30903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vf.k f30904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile String f30905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.w0 f30906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.h1 f30907f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public kg.c f30908g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f30909h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile d3 f30910i;
    public final dh.b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SharedPreferences f30911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final zg.d f30912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ConcurrentHashMap f30913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile String f30914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile String f30915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile w3 f30916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile String f30917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile Purchase f30918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile k1 f30919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile WeakReference f30920t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f30921u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final xg.h1 f30922v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final xg.s0 f30923w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final xg.w0 f30924x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BillingClient f30925y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Object f30926z;

    public p2(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        this.f30902a = context;
        this.f30903b = new j7(23);
        this.f30904c = cf.j5.z(new t1(this, 0));
        this.f30906e = xg.k.b(1, 8, 4);
        this.f30907f = xg.k.c(null);
        this.j = new dh.b();
        this.f30911k = context.getSharedPreferences("premium_billing", 0);
        ug.c2 c2VarE = ug.e0.e();
        bh.e eVar = ug.p0.f33590a;
        this.f30912l = ug.e0.b(sj.q(c2VarE, zg.n.f37547a.f34468e));
        this.f30913m = new ConcurrentHashMap();
        this.f30919s = k1.f30764a;
        xg.h1 h1VarC = xg.k.c(new o3(c3.f30563a, null, null, null, null, null, null, null));
        this.f30922v = h1VarC;
        this.f30923w = new xg.s0(h1VarC);
        this.f30924x = xg.k.b(0, 2, 5);
        BillingClient billingClientBuild = BillingClient.newBuilder(context).setListener(this).enableAutoServiceReconnection().enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).build();
        kotlin.jvm.internal.m.e(billingClientBuild, "build(...)");
        this.f30925y = billingClientBuild;
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new u1(this));
        }
        this.f30926z = new Object();
    }

    public static BillingResult c(int i4, String str) {
        BillingResult billingResultBuild = BillingResult.newBuilder().setResponseCode(i4).setDebugMessage(str).build();
        kotlin.jvm.internal.m.e(billingResultBuild, "build(...)");
        return billingResultBuild;
    }

    public final p3 A() {
        String string = this.f30911k.getString("trial_record", null);
        if (string != null) {
            List listH0 = sg.k.H0(string, new String[]{"|"});
            if (listH0.size() == 4) {
                String str = (String) listH0.get(0);
                Long lC0 = sg.r.c0((String) listH0.get(1));
                if (lC0 != null) {
                    long jLongValue = lC0.longValue();
                    Integer numA0 = sg.r.a0((String) listH0.get(2));
                    if (numA0 != null) {
                        return new p3(numA0.intValue(), jLongValue, str, (String) listH0.get(3));
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r13 == r2) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable B(java.lang.String r12, cg.c r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.B(java.lang.String, cg.c):java.io.Serializable");
    }

    public final void C(String str, List list) {
        Object obj;
        Object obj2;
        Object obj3;
        Purchase purchase;
        k1 k1Var;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            sg.i iVar = q2.f30958a;
            AccountIdentifiers accountIdentifiers = ((Purchase) next).getAccountIdentifiers();
            if (q2.a(accountIdentifiers != null ? accountIdentifiers.getObfuscatedAccountId() : null, str)) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i10);
            i10++;
            Purchase purchase2 = (Purchase) obj2;
            if (purchase2.getPurchaseState() == 1 && !purchase2.isSuspended()) {
                break;
            }
        }
        Purchase purchase3 = (Purchase) obj2;
        int size2 = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                obj3 = null;
                break;
            }
            obj3 = arrayList.get(i11);
            i11++;
            Purchase purchase4 = (Purchase) obj3;
            if (purchase4.getPurchaseState() == 1 && purchase4.isSuspended()) {
                break;
            }
        }
        Purchase purchase5 = (Purchase) obj3;
        int size3 = arrayList.size();
        while (i4 < size3) {
            Object obj4 = arrayList.get(i4);
            i4++;
            if (((Purchase) obj4).getPurchaseState() == 2) {
                obj = obj4;
                break;
            }
        }
        Purchase purchase6 = (Purchase) obj;
        if (purchase3 == null) {
            purchase = purchase5 == null ? purchase6 : purchase5;
        } else {
            purchase = purchase3;
        }
        this.f30918r = purchase;
        if (purchase3 != null) {
            k1Var = k1.f30765b;
        } else if (purchase5 != null) {
            k1Var = k1.f30767d;
        } else {
            k1Var = purchase6 != null ? k1.f30766c : k1.f30764a;
        }
        this.f30919s = k1Var;
        if (!list.isEmpty()) {
            j();
        }
        q();
    }

    public final String D(String str) {
        String string = this.f30911k.getString("verified_plan", null);
        if (string != null) {
            List listH0 = sg.k.H0(string, new String[]{"|"});
            String str2 = (String) wf.m.n0(1, listH0);
            if (str2 != null && listH0.size() == 2 && kotlin.jvm.internal.m.a(listH0.get(0), str) && (str2.equals("P1M") || str2.equals("P1Y"))) {
                return str2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006e, code lost:
    
        if (r7 == r1) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, cg.c r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof qf.v1
            if (r0 == 0) goto L13
            r0 = r7
            qf.v1 r0 = (qf.v1) r0
            int r1 = r0.f31055d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31055d = r1
            goto L18
        L13:
            qf.v1 r0 = new qf.v1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f31053b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f31055d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            java.lang.String r6 = r0.f31052a
            cf.n5.y(r7)
            goto L71
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.String r6 = r0.f31052a
            cf.n5.y(r7)     // Catch: java.lang.Throwable -> L3a
            goto L4a
        L3a:
            r7 = move-exception
            goto L4d
        L3c:
            cf.n5.y(r7)
            r0.f31052a = r6     // Catch: java.lang.Throwable -> L3a
            r0.f31055d = r4     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r7 = r5.b(r6, r0)     // Catch: java.lang.Throwable -> L3a
            if (r7 != r1) goto L4a
            goto L70
        L4a:
            com.android.billingclient.api.BillingResult r7 = (com.android.billingclient.api.BillingResult) r7     // Catch: java.lang.Throwable -> L3a
            goto L51
        L4d:
            vf.h r7 = cf.n5.i(r7)
        L51:
            boolean r2 = r7 instanceof vf.h
            if (r2 == 0) goto L56
            r7 = 0
        L56:
            com.android.billingclient.api.BillingResult r7 = (com.android.billingclient.api.BillingResult) r7
            if (r7 != 0) goto L5d
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L5d:
            int r7 = r7.getResponseCode()
            if (r7 != 0) goto L66
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L66:
            r0.f31052a = r6
            r0.f31055d = r3
            java.io.Serializable r7 = r5.z(r0)
            if (r7 != r1) goto L71
        L70:
            return r1
        L71:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L78
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L78:
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L81
        L7f:
            r4 = r1
            goto L9d
        L81:
            java.util.Iterator r7 = r7.iterator()
        L85:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r7.next()
            qf.j1 r0 = (qf.j1) r0
            java.lang.String r2 = r0.f30739a
            boolean r2 = r2.equals(r6)
            if (r2 == 0) goto L85
            boolean r0 = r0.f30743e
            if (r0 == 0) goto L85
        L9d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.a(java.lang.String, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, cg.c cVar) throws Throwable {
        w1 w1Var;
        String str2;
        p2 p2Var;
        if (cVar instanceof w1) {
            w1Var = (w1) cVar;
            int i4 = w1Var.f31086e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                w1Var.f31086e = i4 - Integer.MIN_VALUE;
            } else {
                w1Var = new w1(this, cVar);
            }
        } else {
            w1Var = new w1(this, cVar);
        }
        Object objF = w1Var.f31084c;
        bg.a aVar = bg.a.f2840a;
        int i10 = w1Var.f31086e;
        if (i10 == 0) {
            cf.n5.y(objF);
            w1Var.f31082a = str;
            w1Var.f31083b = this;
            w1Var.f31086e = 1;
            objF = f(w1Var);
            if (objF != aVar) {
                str2 = str;
                p2Var = this;
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objF);
            return objF;
        }
        p2Var = (p2) w1Var.f31083b;
        str2 = w1Var.f31082a;
        cf.n5.y(objF);
        BillingResult billingResult = (BillingResult) objF;
        p2Var.getClass();
        if (billingResult.getResponseCode() == 0) {
            billingResult = null;
        }
        if (billingResult != null) {
            return billingResult;
        }
        AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(str2).build();
        kotlin.jvm.internal.m.e(acknowledgePurchaseParamsBuild, "build(...)");
        w1Var.f31082a = null;
        w1Var.f31083b = acknowledgePurchaseParamsBuild;
        w1Var.f31086e = 2;
        ug.m mVar = new ug.m(1, hj.l(w1Var));
        mVar.s();
        this.f30925y.acknowledgePurchase(acknowledgePurchaseParamsBuild, new x1(mVar, 0));
        Object objR = mVar.r();
        return objR == aVar ? aVar : objR;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, cg.c cVar) throws Throwable {
        y1 y1Var;
        String str3;
        String str4;
        Object obj;
        Object obj2;
        Purchase purchase;
        AccountIdentifiers accountIdentifiers;
        String obfuscatedAccountId;
        if (cVar instanceof y1) {
            y1Var = (y1) cVar;
            int i4 = y1Var.f31143e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                y1Var.f31143e = i4 - Integer.MIN_VALUE;
            } else {
                y1Var = new y1(this, cVar);
            }
        } else {
            y1Var = new y1(this, cVar);
        }
        Object objF = y1Var.f31141c;
        Object obj3 = bg.a.f2840a;
        int i10 = y1Var.f31143e;
        if (i10 == 0) {
            cf.n5.y(objF);
            y1Var.f31139a = str;
            y1Var.f31140b = str2;
            y1Var.f31143e = 1;
            objF = f(y1Var);
            if (objF != obj3) {
            }
            return obj3;
        }
        if (i10 == 1) {
            str2 = y1Var.f31140b;
            str = y1Var.f31139a;
            cf.n5.y(objF);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = y1Var.f31140b;
            str3 = y1Var.f31139a;
            cf.n5.y(objF);
        }
        vf.g gVar = (vf.g) objF;
        obj = gVar.f34445a;
        obj2 = gVar.f34446b;
        if (((BillingResult) obj).getResponseCode() == 0) {
            C(str4, (List) obj2);
            for (Object obj4 : (Iterable) obj2) {
                purchase = (Purchase) obj4;
                if (kotlin.jvm.internal.m.a(purchase.getPurchaseToken(), str3)) {
                    sg.i iVar = q2.f30958a;
                    accountIdentifiers = purchase.getAccountIdentifiers();
                    if (accountIdentifiers != null) {
                        obfuscatedAccountId = accountIdentifiers.getObfuscatedAccountId();
                    } else {
                        obfuscatedAccountId = null;
                    }
                    if (q2.a(obfuscatedAccountId, str4)) {
                        return obj4;
                    }
                }
            }
        }
        return null;
        if (((BillingResult) objF).getResponseCode() == 0) {
            y1Var.f31139a = str;
            y1Var.f31140b = str2;
            y1Var.f31143e = 2;
            objF = s(y1Var);
            if (objF != obj3) {
                String str5 = str2;
                str3 = str;
                str4 = str5;
                vf.g gVar2 = (vf.g) objF;
                obj = gVar2.f34445a;
                obj2 = gVar2.f34446b;
                if (((BillingResult) obj).getResponseCode() == 0) {
                    C(str4, (List) obj2);
                    while (r10.hasNext()) {
                        purchase = (Purchase) obj4;
                        if (kotlin.jvm.internal.m.a(purchase.getPurchaseToken(), str3)) {
                            sg.i iVar2 = q2.f30958a;
                            accountIdentifiers = purchase.getAccountIdentifiers();
                            if (accountIdentifiers != null) {
                                obfuscatedAccountId = accountIdentifiers.getObfuscatedAccountId();
                            } else {
                                obfuscatedAccountId = null;
                            }
                            if (q2.a(obfuscatedAccountId, str4)) {
                                return obj4;
                            }
                        }
                    }
                }
            }
            return obj3;
        }
        return null;
    }

    public final p3 e() {
        Purchase purchase;
        String purchaseToken;
        p3 p3VarA = A();
        if (p3VarA == null || (purchase = this.f30918r) == null || (purchaseToken = purchase.getPurchaseToken()) == null || !kotlin.jvm.internal.m.a(p3VarA.f30927a, q2.h(purchaseToken))) {
            return null;
        }
        return p3VarA;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:33:0x0082, B:35:0x0086), top: B:42:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(cg.c cVar) throws Throwable {
        z1 z1Var;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        BillingResult billingResultC;
        BillingResult billingResultC2;
        if (cVar instanceof z1) {
            z1Var = (z1) cVar;
            int i10 = z1Var.f31165e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                z1Var.f31165e = i10 - Integer.MIN_VALUE;
            } else {
                z1Var = new z1(this, cVar);
            }
        } else {
            z1Var = new z1(this, cVar);
        }
        Object obj = z1Var.f31163c;
        bg.a aVar = bg.a.f2840a;
        int i11 = z1Var.f31165e;
        ag.c cVar2 = null;
        try {
            if (i11 == 0) {
                cf.n5.y(obj);
                mutex = this.j;
                z1Var.f31161a = mutex;
                z1Var.f31162b = 0;
                z1Var.f31165e = 1;
                if (mutex.I(z1Var) != aVar) {
                    i4 = 0;
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = z1Var.f31161a;
                try {
                    cf.n5.y(obj);
                    billingResultC2 = (BillingResult) obj;
                    if (billingResultC2 == null) {
                        billingResultC2 = c(-1, "Billing connection timed out.");
                    }
                    Mutex mutex3 = mutex2;
                    billingResultC = billingResultC2;
                    mutex = mutex3;
                    mutex.Q(null);
                    return billingResultC;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = z1Var.f31162b;
            Mutex mutex4 = z1Var.f31161a;
            cf.n5.y(obj);
            mutex = mutex4;
            if (!this.f30925y.isReady()) {
                af.t3 t3Var = new af.t3(this, cVar2, 18);
                z1Var.f31161a = mutex;
                z1Var.f31162b = i4;
                z1Var.f31165e = 2;
                Object objR = ug.e0.R(20000L, t3Var, z1Var);
                if (objR != aVar) {
                    mutex2 = mutex;
                    obj = objR;
                    billingResultC2 = (BillingResult) obj;
                    if (billingResultC2 == null) {
                        billingResultC2 = c(-1, "Billing connection timed out.");
                    }
                    Mutex mutex5 = mutex2;
                    billingResultC = billingResultC2;
                    mutex = mutex5;
                }
                return aVar;
            }
            billingResultC = c(0, "Billing client is ready.");
            mutex.Q(null);
            return billingResultC;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    public final String g() {
        String string;
        String string2;
        Set set = ef.k.f21006a;
        String str = this.f30914n;
        String str2 = this.f30915o;
        if (str != null && (string2 = sg.k.V0(str).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        if (str2 == null || (string = sg.k.V0(str2).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x028b  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:119:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:128:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:130:0x0300  */
    /* JADX WARN: Code duplicated, block: B:131:0x0303  */
    /* JADX WARN: Code duplicated, block: B:133:0x0307  */
    /* JADX WARN: Code duplicated, block: B:134:0x030a  */
    /* JADX WARN: Code duplicated, block: B:136:0x030e  */
    /* JADX WARN: Code duplicated, block: B:139:0x0314  */
    /* JADX WARN: Code duplicated, block: B:146:0x0324  */
    /* JADX WARN: Code duplicated, block: B:153:0x0335  */
    /* JADX WARN: Code duplicated, block: B:155:0x0338  */
    /* JADX WARN: Code duplicated, block: B:158:0x0352  */
    /* JADX WARN: Code duplicated, block: B:161:0x036f  */
    /* JADX WARN: Code duplicated, block: B:165:0x037d  */
    /* JADX WARN: Code duplicated, block: B:168:0x0392  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:173:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:177:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:179:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:185:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:189:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:191:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:195:0x041a  */
    /* JADX WARN: Code duplicated, block: B:198:0x0428  */
    /* JADX WARN: Code duplicated, block: B:200:0x042b  */
    /* JADX WARN: Code duplicated, block: B:202:0x043e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0445  */
    /* JADX WARN: Code duplicated, block: B:206:0x044d  */
    /* JADX WARN: Code duplicated, block: B:209:0x045b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0471  */
    /* JADX WARN: Code duplicated, block: B:217:0x047f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0492  */
    /* JADX WARN: Code duplicated, block: B:220:0x0498  */
    /* JADX WARN: Code duplicated, block: B:222:0x049e  */
    /* JADX WARN: Code duplicated, block: B:226:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:230:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:231:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:238:0x04de  */
    /* JADX WARN: Code duplicated, block: B:239:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:241:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:245:0x0518  */
    /* JADX WARN: Code duplicated, block: B:248:0x052d  */
    /* JADX WARN: Code duplicated, block: B:251:0x054a  */
    /* JADX WARN: Code duplicated, block: B:253:0x054d  */
    /* JADX WARN: Code duplicated, block: B:255:0x055a  */
    /* JADX WARN: Code duplicated, block: B:257:0x0562  */
    /* JADX WARN: Code duplicated, block: B:259:0x0573  */
    /* JADX WARN: Code duplicated, block: B:261:0x057c  */
    /* JADX WARN: Code duplicated, block: B:263:0x046c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x046a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:? A[LOOP:0: B:207:0x0455->B:265:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x04d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x04da A[EDGE_INSN: B:268:0x04da->B:236:0x04da BREAK  A[LOOP:1: B:224:0x04a4->B:269:0x04a4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x04a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x04a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x01bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:? A[LOOP:4: B:58:0x01af->B:278:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x0216 A[EDGE_INSN: B:283:0x0216->B:76:0x0216 BREAK  A[LOOP:6: B:70:0x01fe->B:74:0x0210], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:? A[LOOP:7: B:82:0x0227->B:286:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x010a A[LOOP:2: B:40:0x0104->B:42:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x016d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0177  */
    /* JADX WARN: Code duplicated, block: B:48:0x0183  */
    /* JADX WARN: Code duplicated, block: B:50:0x0192  */
    /* JADX WARN: Code duplicated, block: B:54:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:57:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01de  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:71:0x0200  */
    /* JADX WARN: Code duplicated, block: B:74:0x0210 A[LOOP:6: B:70:0x01fe->B:74:0x0210, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x021a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0220 A[EDGE_INSN: B:80:0x0220->B:86:0x0237 BREAK  A[LOOP:7: B:82:0x0227->B:286:?]] */
    /* JADX WARN: Code duplicated, block: B:81:0x0222  */
    /* JADX WARN: Code duplicated, block: B:83:0x0229  */
    /* JADX WARN: Code duplicated, block: B:88:0x023d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0241  */
    /* JADX WARN: Code duplicated, block: B:93:0x0249  */
    /* JADX WARN: Code duplicated, block: B:94:0x024c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0260  */
    public final Object h(Activity activity, String str, String str2, gf.x0 x0Var, cg.c cVar) throws Throwable {
        a2 a2Var;
        String str3;
        String str4;
        kg.c cVar2;
        Activity activity2;
        p2 p2Var;
        String str5;
        Activity activity3;
        kg.c cVar3;
        vf.g gVar;
        boolean z2;
        ArrayList arrayList;
        Iterator it;
        df.y1 y1Var;
        String requestedPeriod;
        String accountKey;
        Activity activity4;
        kg.c cVar4;
        df.y1 y1Var2;
        ArrayList arrayList2;
        int size;
        int i4;
        ArrayList arrayList3;
        int size2;
        int i10;
        int size3;
        int i11;
        ArrayList arrayList4;
        Object obj;
        j1 j1Var;
        boolean z8;
        String str6;
        String str7;
        boolean zBooleanValue;
        boolean z10;
        String str8;
        i1 i1VarE;
        int size4;
        int i12;
        Object obj2;
        boolean z11;
        m mVar;
        String str9;
        Object obj3;
        int size5;
        int i13;
        Object obj4;
        Object obj5;
        h1 h1Var;
        String str10;
        String str11;
        String str12;
        Object obj6;
        Object obj7;
        h1 h1Var2;
        String str13;
        kg.c cVar5;
        String str14;
        String str15;
        String str16;
        Activity activity5;
        Integer num;
        int iIntValue;
        e3 e3Var;
        BillingResult billingResult;
        ProductDetails productDetails;
        Iterator it2;
        Object obj8;
        d3 d3Var;
        BillingFlowParams.ProductDetailsParams.Builder productDetails2;
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails;
        Iterator<T> it3;
        Object next;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2;
        String offerToken;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails3;
        ProductDetails.PricingPhase pricingPhase;
        String billingPeriod;
        BillingFlowParams.Builder productDetailsParamsList;
        BillingResult billingResultLaunchBillingFlow;
        Object next2;
        p2 p2Var2 = this;
        d1 d1Var = d1.f30579a;
        f1 f1Var = f1.f30632a;
        e1 e1Var = e1.f30607a;
        if (cVar instanceof a2) {
            a2Var = (a2) cVar;
            int i14 = a2Var.E;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                a2Var.E = i14 - Integer.MIN_VALUE;
            } else {
                a2Var = new a2(p2Var2, cVar);
            }
        } else {
            a2Var = new a2(p2Var2, cVar);
        }
        a2 a2Var2 = a2Var;
        Object objS = a2Var2.C;
        bg.a aVar = bg.a.f2840a;
        int i15 = a2Var2.E;
        if (i15 == 0) {
            cf.n5.y(objS);
            a2Var2.f30499a = activity;
            str3 = str;
            a2Var2.f30500b = str3;
            str4 = str2;
            a2Var2.f30501c = str4;
            cVar2 = x0Var;
            a2Var2.f30502d = cVar2;
            a2Var2.f30503e = p2Var2;
            a2Var2.E = 1;
            Object objF = p2Var2.f(a2Var2);
            if (objF != aVar) {
                activity2 = activity;
                objS = objF;
                p2Var = p2Var2;
            }
            return aVar;
        }
        if (i15 == 1) {
            p2 p2Var3 = a2Var2.f30503e;
            kg.c cVar6 = a2Var2.f30502d;
            String str17 = a2Var2.f30501c;
            String str18 = a2Var2.f30500b;
            activity2 = a2Var2.f30499a;
            cf.n5.y(objS);
            p2Var = p2Var3;
            str3 = str18;
            cVar2 = cVar6;
            str4 = str17;
        } else if (i15 == 2) {
            kg.c cVar7 = a2Var2.f30502d;
            String str19 = a2Var2.f30501c;
            String str20 = a2Var2.f30500b;
            activity3 = a2Var2.f30499a;
            cf.n5.y(objS);
            cVar3 = cVar7;
            str3 = str20;
            str5 = str19;
            gVar = (vf.g) objS;
            if (((BillingResult) gVar.f34445a).getResponseCode() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                p2Var2.C(str3, (List) gVar.f34446b);
            }
            sg.i iVar = q2.f30958a;
            Iterable iterable = (Iterable) gVar.f34446b;
            arrayList = new ArrayList(wf.n.T(iterable, 10));
            it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(t.B((Purchase) it.next()));
            }
            int i16 = 0;
            requestedPeriod = str5;
            accountKey = str3;
            activity4 = activity3;
            cVar4 = cVar3;
            y1Var = new df.y1(1, p2Var2, p2.class, "currentPlanPeriod", "currentPlanPeriod(Ljava/lang/String;)Ljava/lang/String;", i16, 16);
            y1Var2 = new df.y1(1, this, p2.class, "serverAcknowledgedToken", "serverAcknowledgedToken(Ljava/lang/String;)Z", i16, 17);
            kotlin.jvm.internal.m.f(accountKey, "accountKey");
            kotlin.jvm.internal.m.f(requestedPeriod, "requestedPeriod");
            if (z2) {
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i4 = 0;
                while (i4 < size) {
                    obj5 = arrayList.get(i4);
                    i4++;
                    int i17 = size;
                    if (((j1) obj5).f30741c) {
                        arrayList2.add(obj5);
                    }
                    size = i17;
                }
                if (arrayList2.isEmpty()) {
                    arrayList3 = new ArrayList();
                    size2 = arrayList2.size();
                    i10 = 0;
                    while (i10 < size2) {
                        obj3 = arrayList2.get(i10);
                        i10++;
                        int i18 = size2;
                        sg.i iVar2 = q2.f30958a;
                        if (q2.a(((j1) obj3).f30745g, accountKey)) {
                            arrayList3.add(obj3);
                        }
                        size2 = i18;
                    }
                    size3 = arrayList3.size();
                    i11 = 0;
                    while (true) {
                        if (i11 < size3) {
                            arrayList4 = arrayList3;
                            obj = null;
                            break;
                        }
                        obj = arrayList3.get(i11);
                        i11++;
                        arrayList4 = arrayList3;
                        if (!((j1) obj).f30744f) {
                            break;
                        }
                        arrayList3 = arrayList4;
                    }
                    j1Var = (j1) obj;
                    if (j1Var == null) {
                        if (arrayList2.isEmpty()) {
                            size4 = arrayList2.size();
                            i12 = 0;
                            while (true) {
                                if (i12 < size4) {
                                    z11 = false;
                                    break;
                                }
                                obj2 = arrayList2.get(i12);
                                i12++;
                                if (((j1) obj2).f30744f) {
                                    z11 = true;
                                    break;
                                }
                            }
                        } else {
                            z11 = false;
                            break;
                        }
                        if (z11) {
                            mVar = m.f30816e;
                        } else {
                            mVar = m.f30815d;
                        }
                        c1 c1Var = new c1(z11, false, mVar, false);
                        if (z11) {
                            str9 = "suspended";
                        } else {
                            str9 = "notOwn";
                        }
                        i1VarE = new i1(c1Var, str9, Boolean.valueOf(!arrayList4.isEmpty()), 56);
                    } else {
                        z8 = j1Var.f30743e;
                        str6 = j1Var.f30739a;
                        str7 = (String) y1Var.invoke(str6);
                        zBooleanValue = ((Boolean) y1Var2.invoke(str6)).booleanValue();
                        if (str7 == null && !str7.equals(requestedPeriod) && (requestedPeriod.equals("P1M") || requestedPeriod.equals("P1Y"))) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z8 && !zBooleanValue) {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, true, m.f30812a, z10), "notAcknowledged");
                        } else if (str7 == null) {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30814c, false), "planUnknown");
                        } else if (str7.equals(requestedPeriod)) {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30813b, false), "samePlan");
                        } else if (z10) {
                            g1 g1Var = new g1(str6, str7);
                            if (z8) {
                                str8 = "acknowledged";
                            } else {
                                str8 = "serverAcknowledged";
                            }
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, g1Var, str8);
                        } else {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30814c, false), "requestUnknown");
                        }
                    }
                } else if (arrayList.isEmpty()) {
                    i1VarE = new i1(d1Var, "noPurchase", null, 60);
                } else {
                    size5 = arrayList.size();
                    i13 = 0;
                    while (true) {
                        if (i13 < size5) {
                            obj4 = arrayList.get(i13);
                            i13++;
                            if (((j1) obj4).f30742d) {
                                i1VarE = new i1(f1Var, "pending", null, 60);
                            }
                        } else {
                            i1VarE = new i1(d1Var, "noPurchase", null, 60);
                        }
                    }
                }
            } else {
                i1VarE = new i1(e1Var, "checkFailed", null, 60);
            }
            h1Var = i1VarE.f30705a;
            if (kotlin.jvm.internal.m.a(h1Var, d1Var)) {
                str10 = "Buy";
            } else if (kotlin.jvm.internal.m.a(h1Var, f1Var)) {
                str10 = "Pending";
            } else if (kotlin.jvm.internal.m.a(h1Var, e1Var)) {
                str10 = "CheckFailed";
            } else if (h1Var instanceof c1) {
                str10 = "AlreadySubscribed";
            } else {
                if (h1Var instanceof g1) {
                    throw new bb.m(false);
                }
                str10 = "Switch";
            }
            str11 = i1VarE.f30708d;
            if (str11 == null) {
                str11 = "unknown";
            } else {
                if (!str11.equals("P1M") && !str11.equals("P1Y")) {
                    str11 = null;
                }
                if (str11 == null) {
                    str11 = "unknown";
                }
            }
            if (!requestedPeriod.equals("P1M") || requestedPeriod.equals("P1Y")) {
                str12 = requestedPeriod;
            } else {
                str12 = null;
            }
            if (str12 == null) {
                str12 = "other";
            }
            StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Plan tap: decision=", str10, " reason=");
            sbO.append(i1VarE.f30706b);
            sbO.append(" own=");
            obj6 = i1VarE.f30707c;
            if (obj6 == null) {
                obj6 = "n/a";
            }
            sbO.append(obj6);
            sbO.append(" period=");
            sbO.append(str11);
            sbO.append(" requested=");
            sbO.append(str12);
            sbO.append(" localAck=");
            obj7 = i1VarE.f30709e;
            if (obj7 == null) {
                obj7 = "n/a";
            }
            sbO.append(obj7);
            sbO.append(" serverAck=");
            Boolean bool = i1VarE.f30710f;
            sbO.append(bool != null ? bool : "n/a");
            Log.i("McHostBilling", sbO.toString());
            h1Var2 = i1VarE.f30705a;
            if (kotlin.jvm.internal.m.a(h1Var2, e1Var)) {
                num = new Integer(((BillingResult) gVar.f34445a).getResponseCode());
                if (num.intValue() == 0) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 2;
                }
                return new w2(iIntValue, "Owned subscriptions could not be checked: " + ((BillingResult) gVar.f34445a).getDebugMessage());
            }
            if (kotlin.jvm.internal.m.a(h1Var2, f1Var)) {
                return y2.f31144a;
            }
            if (h1Var2 instanceof c1) {
                c1 c1Var2 = (c1) h1Var2;
                return new v2(c1Var2.f30556a, c1Var2.f30557b, c1Var2.f30558c, c1Var2.f30559d);
            }
            if (h1Var2 instanceof g1) {
                str13 = ((g1) h1Var2).f30654a;
            } else {
                if (kotlin.jvm.internal.m.a(h1Var2, d1Var)) {
                    throw new bb.m(false);
                }
                str13 = null;
            }
            a2Var2.f30499a = activity4;
            a2Var2.f30500b = accountKey;
            a2Var2.f30501c = requestedPeriod;
            cVar5 = cVar4;
            a2Var2.f30502d = cVar5;
            a2Var2.f30503e = null;
            a2Var2.f30504f = str13;
            a2Var2.E = 3;
            p2Var2 = this;
            objS = p2Var2.r(a2Var2);
            if (objS == aVar) {
                return aVar;
            }
            str14 = str13;
            str15 = requestedPeriod;
            str16 = accountKey;
            activity5 = activity4;
        } else {
            if (i15 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str14 = a2Var2.f30504f;
            cVar5 = a2Var2.f30502d;
            str15 = a2Var2.f30501c;
            str16 = a2Var2.f30500b;
            activity5 = a2Var2.f30499a;
            cf.n5.y(objS);
        }
        e3Var = (e3) objS;
        billingResult = e3Var.f30611a;
        if (billingResult.getResponseCode() == 0) {
            billingResult = null;
        }
        if (billingResult != null) {
            int responseCode = billingResult.getResponseCode();
            String debugMessage = billingResult.getDebugMessage();
            kotlin.jvm.internal.m.e(debugMessage, "getDebugMessage(...)");
            return new w2(responseCode, debugMessage);
        }
        productDetails = e3Var.f30612b;
        if (productDetails == null) {
            return new w2(4, "Subscription premium_monthly was not returned by Google Play.");
        }
        it2 = p2Var2.n(productDetails).iterator();
        while (true) {
            if (it2.hasNext()) {
                obj8 = null;
                break;
            }
            next2 = it2.next();
            if (((d3) next2).f30583a.equals(str15)) {
                obj8 = next2;
                break;
            }
        }
        d3Var = (d3) obj8;
        if (d3Var == null) {
            return new w2(4, a4.a.f('.', "Subscription premium_monthly has no active offer for ", str15));
        }
        p2Var2.f30908g = cVar5;
        p2Var2.f30910i = d3Var;
        productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
        kotlin.jvm.internal.m.e(productDetails2, "setProductDetails(...)");
        if (str14 == null) {
            productDetails2.setOfferToken(d3Var.f30587e);
        } else {
            subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
            if (subscriptionOfferDetails == null) {
                subscriptionOfferDetails = wf.t.f35060a;
            }
            it3 = subscriptionOfferDetails.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                subscriptionOfferDetails3 = (ProductDetails.SubscriptionOfferDetails) next;
                if (subscriptionOfferDetails3.getOfferId() == null) {
                    List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails3.getPricingPhases().getPricingPhaseList();
                    kotlin.jvm.internal.m.e(pricingPhaseList, "getPricingPhaseList(...)");
                    pricingPhase = (ProductDetails.PricingPhase) wf.m.u0(pricingPhaseList);
                    if (pricingPhase != null) {
                        billingPeriod = pricingPhase.getBillingPeriod();
                    } else {
                        billingPeriod = null;
                    }
                    if (kotlin.jvm.internal.m.a(billingPeriod, str15)) {
                        break;
                    }
                }
            }
            subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next;
            if (subscriptionOfferDetails2 != null) {
                offerToken = subscriptionOfferDetails2.getOfferToken();
            } else {
                offerToken = null;
            }
            if (offerToken == null) {
                offerToken = d3Var.f30587e;
            }
            productDetails2.setOfferToken(offerToken);
            productDetails2.setSubscriptionProductReplacementParams(BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams.newBuilder().setOldProductId("premium_monthly").setReplacementMode(3).build());
        }
        productDetailsParamsList = BillingFlowParams.newBuilder().setProductDetailsParamsList(th.E(productDetails2.build()));
        kotlin.jvm.internal.m.e(productDetailsParamsList, "setProductDetailsParamsList(...)");
        if (str14 != null) {
            productDetailsParamsList.setSubscriptionUpdateParams(BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(str14).build());
        }
        if (!sg.k.s0(str16)) {
            productDetailsParamsList.setObfuscatedAccountId(str16);
        }
        p2Var2.f30905d = str14;
        p2Var2.f30909h = true;
        billingResultLaunchBillingFlow = p2Var2.f30925y.launchBillingFlow(activity5, productDetailsParamsList.build());
        kotlin.jvm.internal.m.e(billingResultLaunchBillingFlow, "launchBillingFlow(...)");
        if (billingResultLaunchBillingFlow.getResponseCode() == 0) {
            return x2.f31118a;
        }
        p2Var2.f30909h = false;
        p2Var2.f30905d = null;
        if (billingResultLaunchBillingFlow.getResponseCode() == 7) {
            return new v2(false, false, m.f30817f, false);
        }
        int responseCode2 = billingResultLaunchBillingFlow.getResponseCode();
        String debugMessage2 = billingResultLaunchBillingFlow.getDebugMessage();
        kotlin.jvm.internal.m.e(debugMessage2, "getDebugMessage(...)");
        return new w2(responseCode2, debugMessage2);
        BillingResult billingResult2 = (BillingResult) objS;
        p2Var.getClass();
        if (billingResult2.getResponseCode() == 0) {
            billingResult2 = null;
        }
        if (billingResult2 != null) {
            int responseCode3 = billingResult2.getResponseCode();
            String debugMessage3 = billingResult2.getDebugMessage();
            kotlin.jvm.internal.m.e(debugMessage3, "getDebugMessage(...)");
            return new w2(responseCode3, debugMessage3);
        }
        a2Var2.f30499a = activity2;
        a2Var2.f30500b = str3;
        a2Var2.f30501c = str4;
        a2Var2.f30502d = cVar2;
        a2Var2.f30503e = null;
        a2Var2.E = 2;
        objS = p2Var2.s(a2Var2);
        if (objS != aVar) {
            str5 = str4;
            activity3 = activity2;
            cVar3 = cVar2;
            gVar = (vf.g) objS;
            if (((BillingResult) gVar.f34445a).getResponseCode() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                p2Var2.C(str3, (List) gVar.f34446b);
            }
            sg.i iVar3 = q2.f30958a;
            Iterable iterable2 = (Iterable) gVar.f34446b;
            arrayList = new ArrayList(wf.n.T(iterable2, 10));
            it = iterable2.iterator();
            while (it.hasNext()) {
                arrayList.add(t.B((Purchase) it.next()));
            }
            int i19 = 0;
            requestedPeriod = str5;
            accountKey = str3;
            activity4 = activity3;
            cVar4 = cVar3;
            y1Var = new df.y1(1, p2Var2, p2.class, "currentPlanPeriod", "currentPlanPeriod(Ljava/lang/String;)Ljava/lang/String;", i19, 16);
            y1Var2 = new df.y1(1, this, p2.class, "serverAcknowledgedToken", "serverAcknowledgedToken(Ljava/lang/String;)Z", i19, 17);
            kotlin.jvm.internal.m.f(accountKey, "accountKey");
            kotlin.jvm.internal.m.f(requestedPeriod, "requestedPeriod");
            if (z2) {
                i1VarE = new i1(e1Var, "checkFailed", null, 60);
            } else {
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i4 = 0;
                while (i4 < size) {
                    obj5 = arrayList.get(i4);
                    i4++;
                    int i110 = size;
                    if (((j1) obj5).f30741c) {
                        arrayList2.add(obj5);
                    }
                    size = i110;
                }
                if (arrayList2.isEmpty()) {
                    arrayList3 = new ArrayList();
                    size2 = arrayList2.size();
                    i10 = 0;
                    while (i10 < size2) {
                        obj3 = arrayList2.get(i10);
                        i10++;
                        int i111 = size2;
                        sg.i iVar4 = q2.f30958a;
                        if (q2.a(((j1) obj3).f30745g, accountKey)) {
                            arrayList3.add(obj3);
                        }
                        size2 = i111;
                    }
                    size3 = arrayList3.size();
                    i11 = 0;
                    while (true) {
                        if (i11 < size3) {
                            arrayList4 = arrayList3;
                            obj = null;
                            break;
                        }
                        obj = arrayList3.get(i11);
                        i11++;
                        arrayList4 = arrayList3;
                        if (!((j1) obj).f30744f) {
                            break;
                            break;
                        }
                        arrayList3 = arrayList4;
                    }
                    j1Var = (j1) obj;
                    if (j1Var == null) {
                        if (arrayList2.isEmpty()) {
                            size4 = arrayList2.size();
                            i12 = 0;
                            while (true) {
                                if (i12 < size4) {
                                    z11 = false;
                                    break;
                                }
                                obj2 = arrayList2.get(i12);
                                i12++;
                                if (((j1) obj2).f30744f) {
                                    z11 = true;
                                    break;
                                }
                            }
                        } else {
                            z11 = false;
                            break;
                        }
                        if (z11) {
                            mVar = m.f30816e;
                        } else {
                            mVar = m.f30815d;
                        }
                        c1 c1Var3 = new c1(z11, false, mVar, false);
                        if (z11) {
                            str9 = "suspended";
                        } else {
                            str9 = "notOwn";
                        }
                        i1VarE = new i1(c1Var3, str9, Boolean.valueOf(!arrayList4.isEmpty()), 56);
                    } else {
                        z8 = j1Var.f30743e;
                        str6 = j1Var.f30739a;
                        str7 = (String) y1Var.invoke(str6);
                        zBooleanValue = ((Boolean) y1Var2.invoke(str6)).booleanValue();
                        if (str7 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (z8) {
                            if (str7 == null) {
                                i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30814c, false), "planUnknown");
                            } else if (str7.equals(requestedPeriod)) {
                                i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30813b, false), "samePlan");
                            } else if (z10) {
                                i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30814c, false), "requestUnknown");
                            } else {
                                g1 g1Var2 = new g1(str6, str7);
                                if (z8) {
                                    str8 = "acknowledged";
                                } else {
                                    str8 = "serverAcknowledged";
                                }
                                i1VarE = q2.e(str7, j1Var, zBooleanValue, g1Var2, str8);
                            }
                        } else if (str7 == null) {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30814c, false), "planUnknown");
                        } else if (str7.equals(requestedPeriod)) {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30813b, false), "samePlan");
                        } else if (z10) {
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, new c1(false, false, m.f30814c, false), "requestUnknown");
                        } else {
                            g1 g1Var3 = new g1(str6, str7);
                            if (z8) {
                                str8 = "acknowledged";
                            } else {
                                str8 = "serverAcknowledged";
                            }
                            i1VarE = q2.e(str7, j1Var, zBooleanValue, g1Var3, str8);
                        }
                    }
                } else if (arrayList.isEmpty()) {
                    i1VarE = new i1(d1Var, "noPurchase", null, 60);
                } else {
                    size5 = arrayList.size();
                    i13 = 0;
                    while (true) {
                        if (i13 < size5) {
                            obj4 = arrayList.get(i13);
                            i13++;
                            if (((j1) obj4).f30742d) {
                                i1VarE = new i1(f1Var, "pending", null, 60);
                            }
                        } else {
                            i1VarE = new i1(d1Var, "noPurchase", null, 60);
                        }
                    }
                }
            }
            h1Var = i1VarE.f30705a;
            if (kotlin.jvm.internal.m.a(h1Var, d1Var)) {
                str10 = "Buy";
            } else if (kotlin.jvm.internal.m.a(h1Var, f1Var)) {
                str10 = "Pending";
            } else if (kotlin.jvm.internal.m.a(h1Var, e1Var)) {
                str10 = "CheckFailed";
            } else if (h1Var instanceof c1) {
                str10 = "AlreadySubscribed";
            } else {
                if (h1Var instanceof g1) {
                    throw new bb.m(false);
                }
                str10 = "Switch";
            }
            str11 = i1VarE.f30708d;
            if (str11 == null) {
                str11 = "unknown";
            } else {
                if (!str11.equals("P1M")) {
                    str11 = null;
                }
                if (str11 == null) {
                    str11 = "unknown";
                }
            }
            if (requestedPeriod.equals("P1M")) {
                str12 = requestedPeriod;
            } else {
                str12 = requestedPeriod;
            }
            if (str12 == null) {
                str12 = "other";
            }
            StringBuilder sbO2 = com.google.android.recaptcha.internal.a.o("Plan tap: decision=", str10, " reason=");
            sbO2.append(i1VarE.f30706b);
            sbO2.append(" own=");
            obj6 = i1VarE.f30707c;
            if (obj6 == null) {
                obj6 = "n/a";
            }
            sbO2.append(obj6);
            sbO2.append(" period=");
            sbO2.append(str11);
            sbO2.append(" requested=");
            sbO2.append(str12);
            sbO2.append(" localAck=");
            obj7 = i1VarE.f30709e;
            if (obj7 == null) {
                obj7 = "n/a";
            }
            sbO2.append(obj7);
            sbO2.append(" serverAck=");
            Boolean bool2 = i1VarE.f30710f;
            sbO2.append(bool2 != null ? bool2 : "n/a");
            Log.i("McHostBilling", sbO2.toString());
            h1Var2 = i1VarE.f30705a;
            if (kotlin.jvm.internal.m.a(h1Var2, e1Var)) {
                num = new Integer(((BillingResult) gVar.f34445a).getResponseCode());
                if (num.intValue() == 0) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 2;
                }
                return new w2(iIntValue, "Owned subscriptions could not be checked: " + ((BillingResult) gVar.f34445a).getDebugMessage());
            }
            if (kotlin.jvm.internal.m.a(h1Var2, f1Var)) {
                return y2.f31144a;
            }
            if (h1Var2 instanceof c1) {
                c1 c1Var4 = (c1) h1Var2;
                return new v2(c1Var4.f30556a, c1Var4.f30557b, c1Var4.f30558c, c1Var4.f30559d);
            }
            if (h1Var2 instanceof g1) {
                str13 = ((g1) h1Var2).f30654a;
            } else {
                if (kotlin.jvm.internal.m.a(h1Var2, d1Var)) {
                    throw new bb.m(false);
                }
                str13 = null;
            }
            a2Var2.f30499a = activity4;
            a2Var2.f30500b = accountKey;
            a2Var2.f30501c = requestedPeriod;
            cVar5 = cVar4;
            a2Var2.f30502d = cVar5;
            a2Var2.f30503e = null;
            a2Var2.f30504f = str13;
            a2Var2.E = 3;
            p2Var2 = this;
            objS = p2Var2.r(a2Var2);
            if (objS == aVar) {
                return aVar;
            }
            str14 = str13;
            str15 = requestedPeriod;
            str16 = accountKey;
            activity5 = activity4;
            e3Var = (e3) objS;
            billingResult = e3Var.f30611a;
            if (billingResult.getResponseCode() == 0) {
                billingResult = null;
            }
            if (billingResult != null) {
                int responseCode4 = billingResult.getResponseCode();
                String debugMessage4 = billingResult.getDebugMessage();
                kotlin.jvm.internal.m.e(debugMessage4, "getDebugMessage(...)");
                return new w2(responseCode4, debugMessage4);
            }
            productDetails = e3Var.f30612b;
            if (productDetails == null) {
                return new w2(4, "Subscription premium_monthly was not returned by Google Play.");
            }
            it2 = p2Var2.n(productDetails).iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj8 = null;
                    break;
                }
                next2 = it2.next();
                if (((d3) next2).f30583a.equals(str15)) {
                    obj8 = next2;
                    break;
                }
            }
            d3Var = (d3) obj8;
            if (d3Var == null) {
                return new w2(4, a4.a.f('.', "Subscription premium_monthly has no active offer for ", str15));
            }
            p2Var2.f30908g = cVar5;
            p2Var2.f30910i = d3Var;
            productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
            kotlin.jvm.internal.m.e(productDetails2, "setProductDetails(...)");
            if (str14 == null) {
                productDetails2.setOfferToken(d3Var.f30587e);
            } else {
                subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
                if (subscriptionOfferDetails == null) {
                    subscriptionOfferDetails = wf.t.f35060a;
                }
                it3 = subscriptionOfferDetails.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    subscriptionOfferDetails3 = (ProductDetails.SubscriptionOfferDetails) next;
                    if (subscriptionOfferDetails3.getOfferId() == null) {
                        List<ProductDetails.PricingPhase> pricingPhaseList2 = subscriptionOfferDetails3.getPricingPhases().getPricingPhaseList();
                        kotlin.jvm.internal.m.e(pricingPhaseList2, "getPricingPhaseList(...)");
                        pricingPhase = (ProductDetails.PricingPhase) wf.m.u0(pricingPhaseList2);
                        if (pricingPhase != null) {
                            billingPeriod = pricingPhase.getBillingPeriod();
                        } else {
                            billingPeriod = null;
                        }
                        if (kotlin.jvm.internal.m.a(billingPeriod, str15)) {
                            break;
                            break;
                        }
                    }
                }
                subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) next;
                if (subscriptionOfferDetails2 != null) {
                    offerToken = subscriptionOfferDetails2.getOfferToken();
                } else {
                    offerToken = null;
                }
                if (offerToken == null) {
                    offerToken = d3Var.f30587e;
                }
                productDetails2.setOfferToken(offerToken);
                productDetails2.setSubscriptionProductReplacementParams(BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams.newBuilder().setOldProductId("premium_monthly").setReplacementMode(3).build());
            }
            productDetailsParamsList = BillingFlowParams.newBuilder().setProductDetailsParamsList(th.E(productDetails2.build()));
            kotlin.jvm.internal.m.e(productDetailsParamsList, "setProductDetailsParamsList(...)");
            if (str14 != null) {
                productDetailsParamsList.setSubscriptionUpdateParams(BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(str14).build());
            }
            if (!sg.k.s0(str16)) {
                productDetailsParamsList.setObfuscatedAccountId(str16);
            }
            p2Var2.f30905d = str14;
            p2Var2.f30909h = true;
            billingResultLaunchBillingFlow = p2Var2.f30925y.launchBillingFlow(activity5, productDetailsParamsList.build());
            kotlin.jvm.internal.m.e(billingResultLaunchBillingFlow, "launchBillingFlow(...)");
            if (billingResultLaunchBillingFlow.getResponseCode() == 0) {
                return x2.f31118a;
            }
            p2Var2.f30909h = false;
            p2Var2.f30905d = null;
            if (billingResultLaunchBillingFlow.getResponseCode() == 7) {
                return new v2(false, false, m.f30817f, false);
            }
            int responseCode5 = billingResultLaunchBillingFlow.getResponseCode();
            String debugMessage5 = billingResultLaunchBillingFlow.getDebugMessage();
            kotlin.jvm.internal.m.e(debugMessage5, "getDebugMessage(...)");
            return new w2(responseCode5, debugMessage5);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(Activity activity, String str, String str2, cg.c cVar) throws Throwable {
        b2 b2Var;
        Object next;
        if (cVar instanceof b2) {
            b2Var = (b2) cVar;
            int i4 = b2Var.f30539f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                b2Var.f30539f = i4 - Integer.MIN_VALUE;
            } else {
                b2Var = new b2(this, cVar);
            }
        } else {
            b2Var = new b2(this, cVar);
        }
        Object objX = b2Var.f30537d;
        Object obj = bg.a.f2840a;
        int i10 = b2Var.f30539f;
        if (i10 == 0) {
            cf.n5.y(objX);
            b2Var.f30534a = activity;
            b2Var.f30535b = str;
            b2Var.f30536c = str2;
            b2Var.f30539f = 1;
            objX = x(b2Var);
            if (objX == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = b2Var.f30536c;
            str = b2Var.f30535b;
            activity = b2Var.f30534a;
            cf.n5.y(objX);
        }
        Iterator it = ((Iterable) objX).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.m.a(((ProductDetails) next).getProductId(), str));
        ProductDetails productDetails = (ProductDetails) next;
        if (productDetails == null) {
            return c(4, "Not available in Google Play yet");
        }
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
        if (oneTimePurchaseOfferDetails == null) {
            return c(4, "No purchase option is available");
        }
        BillingFlowParams.ProductDetailsParams.Builder productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
        kotlin.jvm.internal.m.e(productDetails2, "setProductDetails(...)");
        String offerToken = oneTimePurchaseOfferDetails.getOfferToken();
        if (offerToken != null) {
            String str3 = sg.k.s0(offerToken) ? null : offerToken;
            if (str3 != null) {
                productDetails2.setOfferToken(str3);
            }
        }
        this.f30909h = false;
        BillingResult billingResultLaunchBillingFlow = this.f30925y.launchBillingFlow(activity, BillingFlowParams.newBuilder().setObfuscatedAccountId(t.b(str2)).setProductDetailsParamsList(th.E(productDetails2.build())).build());
        kotlin.jvm.internal.m.e(billingResultLaunchBillingFlow, "launchBillingFlow(...)");
        return billingResultLaunchBillingFlow;
    }

    public final void j() {
        SharedPreferences sharedPreferences = this.f30911k;
        if (sharedPreferences.getBoolean("play_subscriber", false)) {
            return;
        }
        sharedPreferences.edit().putBoolean("play_subscriber", true).apply();
        k();
    }

    public final void k() {
        if (this.f30911k.getBoolean("play_subscriber", false)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.f30921u;
            if (j == 0 || jElapsedRealtime - j >= 1800000) {
                WeakReference weakReference = this.f30920t;
                if ((weakReference != null ? (Activity) weakReference.get() : null) == null) {
                    return;
                }
                this.f30921u = jElapsedRealtime;
                ug.e0.D(this.f30912l, null, null, new c2(this, null), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(cg.c cVar) throws Throwable {
        d2 d2Var;
        if (cVar instanceof d2) {
            d2Var = (d2) cVar;
            int i4 = d2Var.f30582c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d2Var.f30582c = i4 - Integer.MIN_VALUE;
            } else {
                d2Var = new d2(this, cVar);
            }
        } else {
            d2Var = new d2(this, cVar);
        }
        Object objF = d2Var.f30580a;
        Object obj = bg.a.f2840a;
        int i10 = d2Var.f30582c;
        if (i10 == 0) {
            cf.n5.y(objF);
            d2Var.f30582c = 1;
            objF = f(d2Var);
            if (objF != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objF);
            return objF;
        }
        cf.n5.y(objF);
        if (((BillingResult) objF).getResponseCode() != 0) {
            return null;
        }
        d2Var.f30582c = 2;
        ug.m mVar = new ug.m(1, hj.l(d2Var));
        mVar.s();
        this.f30925y.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(), new x1(mVar, 2));
        Object objR = mVar.r();
        return objR == obj ? obj : objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(cg.c cVar) throws Throwable {
        e2 e2Var;
        if (cVar instanceof e2) {
            e2Var = (e2) cVar;
            int i4 = e2Var.f30610c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                e2Var.f30610c = i4 - Integer.MIN_VALUE;
            } else {
                e2Var = new e2(this, cVar);
            }
        } else {
            e2Var = new e2(this, cVar);
        }
        Object objF = e2Var.f30608a;
        Object obj = bg.a.f2840a;
        int i10 = e2Var.f30610c;
        if (i10 == 0) {
            cf.n5.y(objF);
            e2Var.f30610c = 1;
            objF = f(e2Var);
            if (objF != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objF);
            return objF;
        }
        cf.n5.y(objF);
        if (((BillingResult) objF).getResponseCode() != 0) {
            return wf.t.f35060a;
        }
        e2Var.f30610c = 2;
        ug.m mVar = new ug.m(1, hj.l(e2Var));
        mVar.s();
        this.f30925y.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType("inapp").build(), new x1(mVar, 3));
        Object objR = mVar.r();
        return objR == obj ? obj : objR;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    public final List n(ProductDetails productDetails) {
        int i4;
        Object obj;
        Object next;
        Object next2;
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        if (subscriptionOfferDetails == null) {
            subscriptionOfferDetails = wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = subscriptionOfferDetails.iterator();
        while (true) {
            i4 = 0;
            obj = null;
            d3 d3Var = null;
            if (!it.hasNext()) {
                break;
            }
            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = (ProductDetails.SubscriptionOfferDetails) it.next();
            List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails2.getPricingPhases().getPricingPhaseList();
            kotlin.jvm.internal.m.e(pricingPhaseList, "getPricingPhaseList(...)");
            ProductDetails.PricingPhase pricingPhase = (ProductDetails.PricingPhase) wf.m.u0(pricingPhaseList);
            if (pricingPhase != null) {
                Iterator<T> it2 = pricingPhaseList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    ProductDetails.PricingPhase pricingPhase2 = (ProductDetails.PricingPhase) next2;
                    if (pricingPhase2.getPriceAmountMicros() == 0 && !pricingPhase2.equals(pricingPhase)) {
                        break;
                    }
                }
                ProductDetails.PricingPhase pricingPhase3 = (ProductDetails.PricingPhase) next2;
                String billingPeriod = pricingPhase.getBillingPeriod();
                kotlin.jvm.internal.m.e(billingPeriod, "getBillingPeriod(...)");
                String formattedPrice = pricingPhase.getFormattedPrice();
                kotlin.jvm.internal.m.e(formattedPrice, "getFormattedPrice(...)");
                long priceAmountMicros = pricingPhase.getPriceAmountMicros();
                if (pricingPhase3 != null) {
                    String billingPeriod2 = pricingPhase3.getBillingPeriod();
                    kotlin.jvm.internal.m.e(billingPeriod2, "getBillingPeriod(...)");
                    Pattern patternCompile = Pattern.compile("P(\\d+)([DWMY])");
                    kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                    Matcher matcher = patternCompile.matcher(billingPeriod2);
                    kotlin.jvm.internal.m.e(matcher, "matcher(...)");
                    sg.g gVar = matcher.matches() ? new sg.g(matcher, billingPeriod2) : null;
                    if (gVar != null) {
                        i4 = Integer.parseInt((String) ((sg.f) gVar.a()).get(1));
                        String str = (String) ((sg.f) gVar.a()).get(2);
                        int iHashCode = str.hashCode();
                        if (iHashCode != 68) {
                            if (iHashCode != 77) {
                                if (iHashCode == 87 && str.equals("W")) {
                                    i4 *= 7;
                                } else {
                                    i4 *= 365;
                                }
                            } else if (str.equals("M")) {
                                i4 *= 30;
                            } else {
                                i4 *= 365;
                            }
                        } else if (!str.equals("D")) {
                            i4 *= 365;
                        }
                    }
                    int billingCycleCount = pricingPhase3.getBillingCycleCount();
                    i4 *= billingCycleCount >= 1 ? billingCycleCount : 1;
                }
                String offerToken = subscriptionOfferDetails2.getOfferToken();
                kotlin.jvm.internal.m.e(offerToken, "getOfferToken(...)");
                String priceCurrencyCode = pricingPhase.getPriceCurrencyCode();
                kotlin.jvm.internal.m.e(priceCurrencyCode, "getPriceCurrencyCode(...)");
                d3Var = new d3(billingPeriod, formattedPrice, priceAmountMicros, i4, offerToken, priceCurrencyCode);
            }
            if (d3Var != null) {
                arrayList.add(d3Var);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            String str2 = ((d3) obj2).f30583a;
            Object arrayList2 = linkedHashMap.get(str2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str2, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((List) ((Map.Entry) it3.next()).getValue()).iterator();
            if (it4.hasNext()) {
                next = it4.next();
                if (it4.hasNext()) {
                    int i11 = ((d3) next).f30586d;
                    do {
                        Object next3 = it4.next();
                        int i12 = ((d3) next3).f30586d;
                        if (i11 < i12) {
                            next = next3;
                            i11 = i12;
                        }
                    } while (it4.hasNext());
                }
            } else {
                next = null;
            }
            d3 d3Var2 = (d3) next;
            if (d3Var2 != null) {
                arrayList3.add(d3Var2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i4 < size2) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            d3 d3Var3 = (d3) obj3;
            if (d3Var3.f30583a.equals("P1M") || d3Var3.f30583a.equals("P1Y")) {
                arrayList4.add(obj3);
            }
        }
        List<d3> listH0 = wf.m.H0(arrayList4, new v(2));
        for (d3 d3Var4 : listH0) {
            this.f30913m.put(d3Var4.f30583a, d3Var4.f30584b);
        }
        for (Object obj4 : listH0) {
            if (!sg.k.s0(((d3) obj4).f30588f)) {
                obj = obj4;
                break;
            }
        }
        d3 d3Var5 = (d3) obj;
        if (d3Var5 != null) {
            this.f30915o = d3Var5.f30588f;
        }
        return listH0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r6 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(cg.c r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof qf.f2
            if (r0 == 0) goto L13
            r0 = r6
            qf.f2 r0 = (qf.f2) r0
            int r1 = r0.f30635c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30635c = r1
            goto L18
        L13:
            qf.f2 r0 = new qf.f2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f30633a
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30635c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r6)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            cf.n5.y(r6)
            goto L42
        L36:
            cf.n5.y(r6)
            r0.f30635c = r4
            java.lang.Object r6 = r5.f(r0)
            if (r6 != r1) goto L42
            goto L53
        L42:
            com.android.billingclient.api.BillingResult r6 = (com.android.billingclient.api.BillingResult) r6
            int r6 = r6.getResponseCode()
            if (r6 == 0) goto L4b
            goto L62
        L4b:
            r0.f30635c = r3
            java.lang.Object r6 = r5.r(r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            qf.e3 r6 = (qf.e3) r6
            com.android.billingclient.api.ProductDetails r6 = r6.f30612b
            if (r6 == 0) goto L5f
            java.util.List r6 = r5.n(r6)
            goto L60
        L5f:
            r6 = 0
        L60:
            if (r6 != 0) goto L64
        L62:
            wf.t r6 = wf.t.f35060a
        L64:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.o(cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00bc A[PHI: r0
      0x00bc: PHI (r0v70 java.lang.String) = (r0v67 java.lang.String), (r0v76 java.lang.String) binds: [B:69:0x00d8, B:55:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0149  */
    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public final void onPurchasesUpdated(BillingResult billingResult, List list) throws NoSuchAlgorithmException {
        boolean z2;
        List list2;
        kg.c cVar;
        kg.c cVar2;
        ArrayList arrayList;
        p3 p3Var;
        Object objI;
        Object objI2;
        List listD;
        String str;
        Object objI3;
        String str2;
        Object objI4;
        String str3 = "getPurchaseToken(...)";
        wf.t tVar = wf.t.f35060a;
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        int responseCode = billingResult.getResponseCode();
        sg.i iVar = q2.f30958a;
        List list3 = list == null ? tVar : list;
        ArrayList arrayList2 = new ArrayList(wf.n.T(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Purchase) it.next()).getProducts());
        }
        if (responseCode != 0 || arrayList2.isEmpty()) {
            z2 = true;
        } else {
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        List list4 = (List) obj;
                        if (!list4.isEmpty()) {
                            if (!list4.isEmpty()) {
                                Iterator it2 = list4.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        continue;
                                    } else if (!B.contains((String) it2.next())) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            z2 = false;
        }
        boolean z8 = this.f30909h && z2;
        if (z2) {
            this.f30909h = false;
        }
        if (responseCode != 0 && !z8) {
            xg.h1 h1Var = this.f30907f;
            if (responseCode == 1) {
                str = "Purchase cancelled";
                Context context = c.f30553c;
                if (context != null) {
                    try {
                        objI4 = context.getString(R.string.pay_cancelled);
                    } catch (Throwable th2) {
                        objI4 = cf.n5.i(th2);
                    }
                    if (objI4 instanceof vf.h) {
                        objI4 = null;
                    }
                    str2 = (String) objI4;
                    if (str2 != null) {
                        str = str2;
                    }
                }
            } else {
                Context context2 = c.f30553c;
                if (context2 != null) {
                    try {
                        objI3 = context2.getString(R.string.pay_failed);
                    } catch (Throwable th3) {
                        objI3 = cf.n5.i(th3);
                    }
                    if (objI3 instanceof vf.h) {
                        objI3 = null;
                    }
                    str2 = (String) objI3;
                    if (str2 != null) {
                        str = str2;
                    }
                }
                str = "Purchase could not be completed. Try again.";
            }
            h1Var.getClass();
            h1Var.k(null, str);
        }
        List list5 = list == null ? tVar : list;
        Context context3 = this.f30902a;
        if (responseCode != 0) {
            list2 = tVar;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list5) {
                Purchase purchase = (Purchase) obj2;
                if (purchase.getProducts().contains("premium_monthly")) {
                    arrayList3.add(obj2);
                    break;
                    break;
                }
                List<String> products = purchase.getProducts();
                kotlin.jvm.internal.m.e(products, "getProducts(...)");
                if (!products.isEmpty()) {
                    Iterator<T> it3 = products.iterator();
                    while (it3.hasNext()) {
                        if (B.contains((String) it3.next())) {
                            arrayList3.add(obj2);
                            break;
                        }
                    }
                }
            }
            if (arrayList3.isEmpty()) {
                list2 = tVar;
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    s5 s5Var = (s5) this.f30904c.getValue();
                    s5Var.getClass();
                    synchronized (s5.f31010b) {
                        listD = s5Var.d();
                    }
                    ArrayList arrayList4 = new ArrayList(wf.n.T(listD, 10));
                    Iterator it4 = listD.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((b1) it4.next()).f30528a);
                    }
                    objI2 = wf.m.S0(arrayList4);
                } catch (Throwable th4) {
                    objI2 = cf.n5.i(th4);
                }
                Object obj3 = wf.v.f35062a;
                if (objI2 instanceof vf.h) {
                    objI2 = obj3;
                }
                Set set = (Set) objI2;
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList3.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj4 = arrayList3.get(i10);
                    i10++;
                    Purchase purchase2 = (Purchase) obj4;
                    wf.t tVar2 = tVar;
                    if (purchase2.getPurchaseState() == 1 && !set.contains(purchase2.getPurchaseToken())) {
                        arrayList5.add(obj4);
                    }
                    tVar = tVar2;
                }
                list2 = tVar;
                int size3 = arrayList5.size();
                int i11 = 0;
                while (i11 < size3) {
                    int i12 = i11 + 1;
                    Purchase purchase3 = (Purchase) arrayList5.get(i11);
                    boolean zContains = purchase3.getProducts().contains("premium_monthly");
                    boolean z10 = !zContains;
                    try {
                        s5 s5Var2 = (s5) this.f30904c.getValue();
                        String purchaseToken = purchase3.getPurchaseToken();
                        kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                        List<String> products2 = purchase3.getProducts();
                        kotlin.jvm.internal.m.e(products2, "getProducts(...)");
                        String str4 = (String) wf.m.m0(products2);
                        if (str4 == null) {
                            str4 = "";
                        }
                        s5Var2.c(new b1(purchaseToken, z10, str4, jCurrentTimeMillis, false, false));
                    } catch (Throwable th5) {
                        cf.n5.i(th5);
                    }
                    if (zContains && !purchase3.isAcknowledged()) {
                        d4 d4Var = d4.f30589a;
                        String purchaseToken2 = purchase3.getPurchaseToken();
                        kotlin.jvm.internal.m.e(purchaseToken2, "getPurchaseToken(...)");
                        d4.d(context3, purchaseToken2, purchase3.getPurchaseTime());
                    }
                    i11 = i12;
                }
                d4.f30589a.a(context3, 20L);
            }
        }
        List list6 = list == null ? list2 : list;
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : list6) {
            List<String> products3 = ((Purchase) obj5).getProducts();
            kotlin.jvm.internal.m.e(products3, "getProducts(...)");
            if (!products3.isEmpty()) {
                Iterator<T> it5 = products3.iterator();
                while (it5.hasNext()) {
                    if (B.contains((String) it5.next())) {
                        arrayList6.add(obj5);
                        break;
                    }
                }
            }
        }
        int size4 = arrayList6.size();
        int i13 = 0;
        while (i13 < size4) {
            int i14 = i13 + 1;
            Purchase purchase4 = (Purchase) arrayList6.get(i13);
            if (purchase4.getPurchaseState() == 1) {
                this.f30906e.e(purchase4);
            } else {
                xg.h1 h1Var2 = this.f30907f;
                String str5 = "Payment pending. Your purchase will be added after confirmation.";
                Context context4 = c.f30553c;
                if (context4 != null) {
                    try {
                        objI = context4.getString(R.string.pay_pending);
                    } catch (Throwable th6) {
                        objI = cf.n5.i(th6);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    String str6 = (String) objI;
                    if (str6 != null) {
                        str5 = str6;
                    }
                }
                h1Var2.getClass();
                h1Var2.k(null, str5);
            }
            i13 = i14;
        }
        if (list != null) {
            list2 = list;
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj6 : list2) {
            if (((Purchase) obj6).getProducts().contains("premium_monthly")) {
                arrayList7.add(obj6);
            }
        }
        if (responseCode == 7 && z8) {
            kg.c cVar3 = this.f30908g;
            if (cVar3 != null) {
                cVar3.invoke(r2.f30984a);
            }
        } else if (responseCode == 0) {
            ArrayList arrayList8 = new ArrayList();
            int size5 = arrayList7.size();
            int i15 = 0;
            while (i15 < size5) {
                Object obj7 = arrayList7.get(i15);
                i15++;
                if (((Purchase) obj7).getPurchaseState() == 1) {
                    arrayList8.add(obj7);
                }
            }
            boolean z11 = true;
            String str7 = this.f30905d;
            int size6 = arrayList8.size();
            int i16 = 0;
            while (i16 < size6) {
                Object obj8 = arrayList8.get(i16);
                i16++;
                Purchase purchase5 = (Purchase) obj8;
                boolean z12 = (str7 == null || kotlin.jvm.internal.m.a(purchase5.getPurchaseToken(), str7)) ? false : z11;
                String str8 = z12 ? str7 : null;
                this.f30917q = purchase5.getPurchaseToken();
                d3 d3Var = this.f30910i;
                if (d3Var == null) {
                    arrayList = arrayList8;
                    str7 = str7;
                } else {
                    this.f30910i = null;
                    sg.i iVar2 = q2.f30958a;
                    String purchaseToken3 = purchase5.getPurchaseToken();
                    kotlin.jvm.internal.m.e(purchaseToken3, str3);
                    String newTokenHash = q2.h(purchaseToken3);
                    if (str8 != null) {
                        p3 p3VarA = A();
                        String oldTokenHash = q2.h(str8);
                        arrayList = arrayList8;
                        String str9 = d3Var.f30583a;
                        long purchaseTime = purchase5.getPurchaseTime();
                        kotlin.jvm.internal.m.f(oldTokenHash, "oldTokenHash");
                        kotlin.jvm.internal.m.f(newTokenHash, "newTokenHash");
                        p3Var = (p3VarA == null || !kotlin.jvm.internal.m.a(p3VarA.f30927a, oldTokenHash)) ? new p3(0, purchaseTime, newTokenHash, str9) : new p3(p3VarA.f30929c, p3VarA.f30928b, newTokenHash, str9);
                    } else {
                        arrayList = arrayList8;
                        p3Var = new p3(d3Var.f30586d, purchase5.getPurchaseTime(), newTokenHash, d3Var.f30583a);
                    }
                    p3 p3Var2 = p3Var;
                    this.f30911k.edit().putString("trial_record", wf.m.s0(th.F(p3Var2.f30927a, Long.valueOf(p3Var2.f30928b), Integer.valueOf(p3Var2.f30929c), p3Var2.f30930d), "|", null, null, null, 62)).apply();
                    this.f30913m.put(d3Var.f30583a, d3Var.f30584b);
                    this.f30918r = purchase5;
                    this.f30919s = k1.f30765b;
                    j();
                    q();
                }
                kg.c cVar4 = this.f30908g;
                if (cVar4 != null) {
                    cVar4.invoke(new t2(purchase5, z12));
                }
                arrayList8 = arrayList;
                size6 = size6;
                str7 = str7;
                str3 = str3;
                z11 = true;
            }
            ArrayList arrayList9 = arrayList8;
            if (!arrayList9.isEmpty()) {
                this.f30905d = null;
            }
            if (arrayList9.isEmpty() && !arrayList7.isEmpty()) {
                int size7 = arrayList7.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size7) {
                        Object obj9 = arrayList7.get(i17);
                        i17++;
                        if (((Purchase) obj9).getPurchaseState() == 2) {
                            this.f30919s = k1.f30766c;
                            this.f30918r = (Purchase) wf.m.k0(arrayList7);
                            j();
                            q();
                            if (z8 && (cVar2 = this.f30908g) != null) {
                                cVar2.invoke(new s2(new i3(q2.c()), responseCode, "pending"));
                            }
                        }
                    } else if (arrayList9.isEmpty()) {
                        cVar.invoke(new s2(q2.g(6), responseCode, "no Premium purchase returned"));
                    }
                }
            } else if (arrayList9.isEmpty() && z8 && (cVar = this.f30908g) != null) {
                cVar.invoke(new s2(q2.g(6), responseCode, "no Premium purchase returned"));
            }
        } else if (z8) {
            Log.i("McHostBilling", "Premium purchase ended: status=" + responseCode + ' ' + billingResult.getDebugMessage());
            kg.c cVar5 = this.f30908g;
            if (cVar5 != null) {
                j3 j3VarG = q2.g(responseCode);
                String debugMessage = billingResult.getDebugMessage();
                kotlin.jvm.internal.m.e(debugMessage, "getDebugMessage(...)");
                cVar5.invoke(new s2(j3VarG, responseCode, debugMessage));
            }
        }
        if (z2) {
            if (z8 && responseCode == 0) {
                return;
            }
            this.f30910i = null;
            this.f30905d = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        if (r7 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(cg.c r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof qf.g2
            if (r0 == 0) goto L13
            r0 = r7
            qf.g2 r0 = (qf.g2) r0
            int r1 = r0.f30658c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30658c = r1
            goto L18
        L13:
            qf.g2 r0 = new qf.g2
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f30656a
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30658c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            cf.n5.y(r7)
            goto L6e
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L33:
            cf.n5.y(r7)
            goto L43
        L37:
            cf.n5.y(r7)
            r0.f30658c = r5
            java.lang.Object r7 = r6.o(r0)
            if (r7 != r1) goto L43
            goto L6d
        L43:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L49:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r7.next()
            r5 = r2
            qf.d3 r5 = (qf.d3) r5
            boolean r5 = r5.b()
            if (r5 != 0) goto L49
            goto L5e
        L5d:
            r2 = r3
        L5e:
            qf.d3 r2 = (qf.d3) r2
            if (r2 == 0) goto L65
            java.lang.String r7 = r2.f30584b
            return r7
        L65:
            r0.f30658c = r4
            java.lang.Object r7 = r6.r(r0)
            if (r7 != r1) goto L6e
        L6d:
            return r1
        L6e:
            qf.e3 r7 = (qf.e3) r7
            com.android.billingclient.api.ProductDetails r7 = r7.f30612b
            if (r7 == 0) goto L9b
            java.util.List r7 = r7.getSubscriptionOfferDetails()
            if (r7 == 0) goto L9b
            java.lang.Object r7 = wf.m.m0(r7)
            com.android.billingclient.api.ProductDetails$SubscriptionOfferDetails r7 = (com.android.billingclient.api.ProductDetails.SubscriptionOfferDetails) r7
            if (r7 == 0) goto L9b
            com.android.billingclient.api.ProductDetails$PricingPhases r7 = r7.getPricingPhases()
            if (r7 == 0) goto L9b
            java.util.List r7 = r7.getPricingPhaseList()
            if (r7 == 0) goto L9b
            java.lang.Object r7 = wf.m.u0(r7)
            com.android.billingclient.api.ProductDetails$PricingPhase r7 = (com.android.billingclient.api.ProductDetails.PricingPhase) r7
            if (r7 == 0) goto L9b
            java.lang.String r7 = r7.getFormattedPrice()
            return r7
        L9b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.p(cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0185  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    public final void q() {
        Boolean boolValueOf;
        c3 c3Var;
        Integer numValueOf;
        Long lValueOf;
        String str;
        String str2;
        boolean z2;
        w3 w3Var = this.f30916p;
        Purchase purchase = this.f30918r;
        k1 play = this.f30919s;
        long jCurrentTimeMillis = System.currentTimeMillis();
        p3 p3VarE = e();
        if (purchase == null || play != k1.f30765b) {
            boolValueOf = null;
        } else {
            sg.i iVar = q2.f30958a;
            String str3 = p3VarE != null ? p3VarE.f30927a : null;
            String orderId = purchase.getOrderId();
            if (p3VarE == null || str3 == null || !kotlin.jvm.internal.m.a(p3VarE.f30927a, str3)) {
                boolValueOf = null;
            } else {
                if (p3VarE.f30929c <= 0 || (orderId != null && q2.f30958a.a(orderId))) {
                    z2 = false;
                } else if (jCurrentTimeMillis < (((long) p3VarE.f30929c) * 86400000) + p3VarE.f30928b) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
        }
        String str4 = w3Var != null ? w3Var.f31090b : null;
        if (str4 == null) {
            str4 = "";
        }
        xg.h1 h1Var = this.f30922v;
        sg.i iVar2 = q2.f30958a;
        Boolean boolValueOf2 = w3Var != null ? Boolean.valueOf(w3Var.f31089a) : null;
        boolean z8 = purchase != null && kotlin.jvm.internal.m.a(purchase.getPurchaseToken(), this.f30917q);
        boolean zA = kotlin.jvm.internal.m.a(w3Var != null ? w3Var.f31093e : null, "google_play");
        kotlin.jvm.internal.m.f(play, "play");
        Boolean bool = Boolean.TRUE;
        if (kotlin.jvm.internal.m.a(boolValueOf2, bool) && str4.equals("SUBSCRIPTION_STATE_IN_GRACE_PERIOD")) {
            c3Var = c3.f30565c;
        } else {
            k1 k1Var = k1.f30767d;
            if (play == k1Var && kotlin.jvm.internal.m.a(boolValueOf2, bool) && !zA) {
                c3Var = c3.f30567e;
            } else {
                k1 k1Var2 = k1.f30766c;
                if (play == k1Var2 && kotlin.jvm.internal.m.a(boolValueOf2, bool) && !zA) {
                    c3Var = c3.f30568f;
                } else if (kotlin.jvm.internal.m.a(boolValueOf2, bool)) {
                    c3Var = c3.f30564b;
                } else if (play == k1Var && kotlin.jvm.internal.m.a(boolValueOf2, Boolean.FALSE) && str4.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                    c3Var = c3.f30566d;
                } else if (play == k1Var) {
                    c3Var = c3.f30567e;
                } else if (play == k1Var2) {
                    c3Var = c3.f30568f;
                } else {
                    k1 k1Var3 = k1.f30765b;
                    if (play == k1Var3 && kotlin.jvm.internal.m.a(boolValueOf2, Boolean.FALSE) && !z8) {
                        c3Var = c3.C;
                    } else if (play == k1Var3) {
                        c3Var = c3.f30564b;
                    } else {
                        Boolean bool2 = Boolean.FALSE;
                        if (kotlin.jvm.internal.m.a(boolValueOf2, bool2) && str4.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                            c3Var = c3.f30566d;
                        } else if (kotlin.jvm.internal.m.a(boolValueOf2, bool2) && str4.equals("SUBSCRIPTION_STATE_PENDING")) {
                            c3Var = c3.f30568f;
                        } else {
                            c3Var = (kotlin.jvm.internal.m.a(boolValueOf2, bool2) && str4.equals("SUBSCRIPTION_STATE_PAUSED")) ? c3.f30567e : c3.f30563a;
                        }
                    }
                }
            }
        }
        String str5 = (play != k1.f30764a || sg.r.Y(str4, "SUBSCRIPTION_STATE_", false)) ? "premium_monthly" : null;
        Boolean boolValueOf3 = purchase != null ? Boolean.valueOf(purchase.isAutoRenewing()) : null;
        if (p3VarE == null) {
            numValueOf = null;
        } else {
            p3 p3Var = kotlin.jvm.internal.m.a(boolValueOf, bool) ? p3VarE : null;
            if (p3Var != null) {
                long j = (((long) p3Var.f30929c) * 86400000) + p3Var.f30928b;
                numValueOf = Integer.valueOf(j <= jCurrentTimeMillis ? 0 : (int) (((j - jCurrentTimeMillis) + 86399999) / 86400000));
            } else {
                numValueOf = null;
            }
        }
        if (p3VarE == null) {
            lValueOf = null;
        } else {
            p3 p3Var2 = kotlin.jvm.internal.m.a(boolValueOf, bool) ? p3VarE : null;
            if (p3Var2 != null) {
                lValueOf = Long.valueOf((((long) p3Var2.f30929c) * 86400000) + p3Var2.f30928b);
            } else {
                lValueOf = null;
            }
        }
        if (p3VarE == null || (strD = p3VarE.f30930d) == null) {
            if (purchase != 0) {
                Purchase purchase2 = play == k1.f30765b ? purchase : null;
                if (purchase2 != null) {
                    String purchaseToken = purchase2.getPurchaseToken();
                    kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                    String strD = D(q2.h(purchaseToken));
                    str = strD;
                }
            }
            str = null;
        } else {
            str = strD;
        }
        o3 o3Var = new o3(c3Var, str5, boolValueOf3, boolValueOf, numValueOf, lValueOf, str, (p3VarE == null || (str2 = p3VarE.f30930d) == null) ? null : (String) this.f30913m.get(str2));
        h1Var.getClass();
        h1Var.k(null, o3Var);
    }

    public final Object r(cg.c cVar) {
        QueryProductDetailsParams.Product productBuild = QueryProductDetailsParams.Product.newBuilder().setProductId("premium_monthly").setProductType("subs").build();
        kotlin.jvm.internal.m.e(productBuild, "build(...)");
        QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(th.E(productBuild)).build();
        kotlin.jvm.internal.m.e(queryProductDetailsParamsBuild, "build(...)");
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        this.f30925y.queryProductDetailsAsync(queryProductDetailsParamsBuild, new x1(mVar, 4));
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(cg.c cVar) {
        h2 h2Var;
        if (cVar instanceof h2) {
            h2Var = (h2) cVar;
            int i4 = h2Var.f30681c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                h2Var.f30681c = i4 - Integer.MIN_VALUE;
            } else {
                h2Var = new h2(this, cVar);
            }
        } else {
            h2Var = new h2(this, cVar);
        }
        Object objT = h2Var.f30679a;
        bg.a aVar = bg.a.f2840a;
        int i10 = h2Var.f30681c;
        if (i10 == 0) {
            cf.n5.y(objT);
            h2Var.f30681c = 1;
            objT = t(true, h2Var);
            if (objT != aVar) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objT);
            return objT;
        }
        cf.n5.y(objT);
        vf.g gVar = (vf.g) objT;
        if (((BillingResult) gVar.f34445a).getResponseCode() == 0) {
            return gVar;
        }
        h2Var.f30681c = 2;
        Object objT2 = t(false, h2Var);
        return objT2 == aVar ? aVar : objT2;
    }

    public final Object t(boolean z2, h2 h2Var) {
        ug.m mVar = new ug.m(1, hj.l(h2Var));
        mVar.s();
        QueryPurchasesParams.Builder productType = QueryPurchasesParams.newBuilder().setProductType("subs");
        kotlin.jvm.internal.m.e(productType, "setProductType(...)");
        if (z2) {
            productType.includeSuspendedSubscriptions(true);
        }
        this.f30925y.queryPurchasesAsync(productType.build(), new x1(mVar, 5));
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        if (o(r0) == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(java.lang.String r8, cg.c r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof qf.i2
            if (r0 == 0) goto L13
            r0 = r9
            qf.i2 r0 = (qf.i2) r0
            int r1 = r0.f30714d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30714d = r1
            goto L18
        L13:
            qf.i2 r0 = new qf.i2
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f30712b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30714d
            r3 = 3
            r4 = 2
            r5 = 1
            vf.r r6 = vf.r.f34459a
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            cf.n5.y(r9)
            goto L9a
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            java.lang.String r8 = r0.f30711a
            cf.n5.y(r9)
            goto L66
        L3e:
            java.lang.String r8 = r0.f30711a
            cf.n5.y(r9)
            goto L52
        L44:
            cf.n5.y(r9)
            r0.f30711a = r8
            r0.f30714d = r5
            java.lang.Object r9 = r7.f(r0)
            if (r9 != r1) goto L52
            goto L99
        L52:
            com.android.billingclient.api.BillingResult r9 = (com.android.billingclient.api.BillingResult) r9
            int r9 = r9.getResponseCode()
            if (r9 == 0) goto L5b
            goto L72
        L5b:
            r0.f30711a = r8
            r0.f30714d = r4
            java.lang.Object r9 = r7.s(r0)
            if (r9 != r1) goto L66
            goto L99
        L66:
            vf.g r9 = (vf.g) r9
            java.lang.Object r2 = r9.f34445a
            com.android.billingclient.api.BillingResult r2 = (com.android.billingclient.api.BillingResult) r2
            int r2 = r2.getResponseCode()
            if (r2 == 0) goto L73
        L72:
            return r6
        L73:
            java.lang.Object r9 = r9.f34446b
            java.util.List r9 = (java.util.List) r9
            r7.C(r8, r9)
            qf.p3 r8 = r7.e()
            r9 = 0
            if (r8 == 0) goto L84
            java.lang.String r8 = r8.f30930d
            goto L85
        L84:
            r8 = r9
        L85:
            if (r8 == 0) goto L9a
            java.util.concurrent.ConcurrentHashMap r2 = r7.f30913m
            java.lang.Object r8 = r2.get(r8)
            if (r8 != 0) goto L9a
            r0.f30711a = r9
            r0.f30714d = r3
            java.lang.Object r8 = r7.o(r0)
            if (r8 != r1) goto L9a
        L99:
            return r1
        L9a:
            r7.q()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.u(java.lang.String, cg.c):java.lang.Object");
    }

    public final void v(w3 result, String str) {
        kotlin.jvm.internal.m.f(result, "result");
        if (str != null && str.equals(this.f30917q)) {
            this.f30917q = null;
        }
        this.f30916p = result;
        if (str != null) {
            try {
                ((s5) this.f30904c.getValue()).b(q2.h(str));
            } catch (Throwable th2) {
                cf.n5.i(th2);
            }
        }
        if (str != null && result.f31089a && result.f31097i != null) {
            this.f30911k.edit().putString("verified_plan", q2.h(str) + '|' + result.f31097i).apply();
        }
        if (str != null && kotlin.jvm.internal.m.a(result.f31096h, Boolean.TRUE)) {
            synchronized (this.f30926z) {
                sg.i iVar = q2.f30958a;
                this.f30911k.edit().putString("server_ack_hashes", q2.i(this.f30911k.getString("server_ack_hashes", null), q2.h(str))).commit();
            }
        }
        if (sg.r.Y(result.f31090b, "SUBSCRIPTION_STATE_", false) || (result.f31093e.equals("google_play") && result.f31089a)) {
            j();
        }
        q();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x016e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[LOOP:4: B:82:0x014a->B:123:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:64:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x0123  */
    /* JADX WARN: Code duplicated, block: B:75:0x0136  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0146  */
    /* JADX WARN: Code duplicated, block: B:84:0x0150  */
    /* JADX WARN: Code duplicated, block: B:91:0x016a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0174  */
    public final Object w(String str, cg.c cVar) throws Throwable {
        j2 j2Var;
        String str2;
        p2 p2Var;
        String accountKey;
        Object obj;
        Object obj2;
        Iterable<Purchase> iterable;
        ArrayList arrayList;
        boolean z2;
        boolean z8;
        Iterator it;
        boolean z10;
        boolean z11;
        int size;
        int i4;
        Object obj3;
        int size2;
        int i10;
        AccountIdentifiers accountIdentifiers;
        String obfuscatedAccountId;
        AccountIdentifiers accountIdentifiers2;
        String obfuscatedAccountId2;
        String string;
        Purchase purchase;
        if (cVar instanceof j2) {
            j2Var = (j2) cVar;
            int i11 = j2Var.f30751e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                j2Var.f30751e = i11 - Integer.MIN_VALUE;
            } else {
                j2Var = new j2(this, cVar);
            }
        } else {
            j2Var = new j2(this, cVar);
        }
        Object objF = j2Var.f30749c;
        bg.a aVar = bg.a.f2840a;
        int i12 = j2Var.f30751e;
        Object obj4 = null;
        if (i12 == 0) {
            cf.n5.y(objF);
            j2Var.f30747a = str;
            j2Var.f30748b = this;
            j2Var.f30751e = 1;
            objF = f(j2Var);
            if (objF != aVar) {
                str2 = str;
                p2Var = this;
            }
            return aVar;
        }
        if (i12 == 1) {
            p2Var = j2Var.f30748b;
            str2 = j2Var.f30747a;
            cf.n5.y(objF);
        } else {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            accountKey = j2Var.f30747a;
            cf.n5.y(objF);
        }
        vf.g gVar = (vf.g) objF;
        obj = gVar.f34445a;
        obj2 = gVar.f34446b;
        if (((BillingResult) obj).getResponseCode() == 0) {
            C(accountKey, (List) obj2);
        }
        iterable = (Iterable) obj2;
        arrayList = new ArrayList();
        for (Object obj5 : iterable) {
            purchase = (Purchase) obj5;
            if (purchase.getPurchaseState() != 1 && !purchase.isSuspended()) {
                arrayList.add(obj5);
            }
        }
        sg.i iVar = q2.f30958a;
        kotlin.jvm.internal.m.f(accountKey, "accountKey");
        if (!sg.k.s0(accountKey)) {
            size = arrayList.size();
            i4 = 0;
            do {
                if (i4 < size) {
                    obj3 = null;
                    break;
                }
                obj3 = arrayList.get(i4);
                i4++;
                Purchase purchase2 = (Purchase) obj3;
                kotlin.jvm.internal.m.f(purchase2, "purchase");
                accountIdentifiers2 = purchase2.getAccountIdentifiers();
                if (accountIdentifiers2 != null) {
                    obfuscatedAccountId2 = accountIdentifiers2.getObfuscatedAccountId();
                } else {
                    obfuscatedAccountId2 = null;
                }
                if (obfuscatedAccountId2 != null) {
                    string = sg.k.V0(obfuscatedAccountId2).toString();
                } else {
                    string = null;
                }
            } while (!kotlin.jvm.internal.m.a(string, accountKey));
            if (obj3 == null) {
                size2 = arrayList.size();
                i10 = 0;
                while (i10 < size2) {
                    Object obj6 = arrayList.get(i10);
                    i10++;
                    Purchase purchase3 = (Purchase) obj6;
                    kotlin.jvm.internal.m.f(purchase3, "purchase");
                    accountIdentifiers = purchase3.getAccountIdentifiers();
                    if (accountIdentifiers != null) {
                        obfuscatedAccountId = accountIdentifiers.getObfuscatedAccountId();
                    } else {
                        obfuscatedAccountId = null;
                    }
                    if (obfuscatedAccountId != null || sg.k.s0(obfuscatedAccountId)) {
                        obj4 = obj6;
                        break;
                    }
                }
            } else {
                obj4 = obj3;
            }
        }
        Purchase purchase4 = (Purchase) obj4;
        BillingResult billingResult = (BillingResult) gVar.f34445a;
        if (arrayList.isEmpty() && purchase4 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        z8 = iterable instanceof Collection;
        if (!z8 && ((Collection) iterable).isEmpty()) {
            z10 = false;
            break;
        }
        it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            if (((Purchase) it.next()).getPurchaseState() == 2) {
                z10 = true;
                break;
            }
        }
        if (z8 || !((Collection) iterable).isEmpty()) {
            for (Purchase purchase5 : iterable) {
                if (purchase5.getPurchaseState() != 1 && purchase5.isSuspended()) {
                    z11 = true;
                }
            }
            z11 = false;
        } else {
            z11 = false;
        }
        return new k3(billingResult, purchase4, z2, z10, z11);
        BillingResult billingResult2 = (BillingResult) objF;
        p2Var.getClass();
        BillingResult billingResult3 = billingResult2.getResponseCode() == 0 ? null : billingResult2;
        if (billingResult3 != null) {
            return new k3(billingResult3, null, false, false, false);
        }
        j2Var.f30747a = str2;
        j2Var.f30748b = null;
        j2Var.f30751e = 2;
        objF = s(j2Var);
        if (objF != aVar) {
            accountKey = str2;
            vf.g gVar2 = (vf.g) objF;
            obj = gVar2.f34445a;
            obj2 = gVar2.f34446b;
            if (((BillingResult) obj).getResponseCode() == 0) {
                C(accountKey, (List) obj2);
            }
            iterable = (Iterable) obj2;
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                purchase = (Purchase) obj5;
                if (purchase.getPurchaseState() != 1) {
                }
            }
            sg.i iVar2 = q2.f30958a;
            kotlin.jvm.internal.m.f(accountKey, "accountKey");
            if (!sg.k.s0(accountKey)) {
                size = arrayList.size();
                i4 = 0;
                do {
                    if (i4 < size) {
                        obj3 = null;
                        break;
                    }
                    obj3 = arrayList.get(i4);
                    i4++;
                    Purchase purchase6 = (Purchase) obj3;
                    kotlin.jvm.internal.m.f(purchase6, "purchase");
                    accountIdentifiers2 = purchase6.getAccountIdentifiers();
                    if (accountIdentifiers2 != null) {
                        obfuscatedAccountId2 = accountIdentifiers2.getObfuscatedAccountId();
                    } else {
                        obfuscatedAccountId2 = null;
                    }
                    if (obfuscatedAccountId2 != null) {
                        string = sg.k.V0(obfuscatedAccountId2).toString();
                    } else {
                        string = null;
                    }
                } while (!kotlin.jvm.internal.m.a(string, accountKey));
                if (obj3 == null) {
                    size2 = arrayList.size();
                    i10 = 0;
                    while (i10 < size2) {
                        Object obj7 = arrayList.get(i10);
                        i10++;
                        Purchase purchase7 = (Purchase) obj7;
                        kotlin.jvm.internal.m.f(purchase7, "purchase");
                        accountIdentifiers = purchase7.getAccountIdentifiers();
                        if (accountIdentifiers != null) {
                            obfuscatedAccountId = accountIdentifiers.getObfuscatedAccountId();
                        } else {
                            obfuscatedAccountId = null;
                        }
                        if (obfuscatedAccountId != null) {
                        }
                        obj4 = obj7;
                        break;
                    }
                } else {
                    obj4 = obj3;
                }
            }
            Purchase purchase8 = (Purchase) obj4;
            BillingResult billingResult4 = (BillingResult) gVar2.f34445a;
            if (arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = false;
            }
            z8 = iterable instanceof Collection;
            if (!z8) {
                it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (((Purchase) it.next()).getPurchaseState() == 2) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (((Purchase) it.next()).getPurchaseState() == 2) {
                        z10 = true;
                        break;
                    }
                }
            }
            if (z8) {
                while (r14.hasNext()) {
                    if (purchase5.getPurchaseState() != 1) {
                    }
                }
                z11 = false;
            } else {
                while (r14.hasNext()) {
                    if (purchase5.getPurchaseState() != 1) {
                    }
                }
                z11 = false;
            }
            return new k3(billingResult4, purchase8, z2, z10, z11);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(cg.c cVar) throws Throwable {
        k2 k2Var;
        if (cVar instanceof k2) {
            k2Var = (k2) cVar;
            int i4 = k2Var.f30771c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k2Var.f30771c = i4 - Integer.MIN_VALUE;
            } else {
                k2Var = new k2(this, cVar);
            }
        } else {
            k2Var = new k2(this, cVar);
        }
        Object objF = k2Var.f30769a;
        Object obj = bg.a.f2840a;
        int i10 = k2Var.f30771c;
        if (i10 == 0) {
            cf.n5.y(objF);
            k2Var.f30771c = 1;
            objF = f(k2Var);
            if (objF != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cf.n5.y(objF);
            return objF;
        }
        cf.n5.y(objF);
        if (((BillingResult) objF).getResponseCode() != 0) {
            throw new IllegalStateException("Google Play is unavailable. Try again.");
        }
        k2Var.f30771c = 2;
        ug.m mVar = new ug.m(1, hj.l(k2Var));
        mVar.s();
        LinkedHashSet linkedHashSet = B;
        ArrayList arrayList = new ArrayList(wf.n.T(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType("inapp").build());
        }
        this.f30925y.queryProductDetailsAsync(QueryProductDetailsParams.newBuilder().setProductList(arrayList).build(), new l2(this, mVar));
        Object objR = mVar.r();
        bg.a aVar = bg.a.f2840a;
        return objR == obj ? obj : objR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object y(java.lang.String r7, cg.c r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof qf.m2
            if (r0 == 0) goto L13
            r0 = r8
            qf.m2 r0 = (qf.m2) r0
            int r1 = r0.f30825d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30825d = r1
            goto L18
        L13:
            qf.m2 r0 = new qf.m2
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f30823b
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30825d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            java.lang.String r7 = r0.f30822a
            cf.n5.y(r8)
            goto L5e
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.String r7 = r0.f30822a
            cf.n5.y(r8)
            goto L48
        L3a:
            cf.n5.y(r8)
            r0.f30822a = r7
            r0.f30825d = r4
            java.lang.Object r8 = r6.f(r0)
            if (r8 != r1) goto L48
            goto L5d
        L48:
            com.android.billingclient.api.BillingResult r8 = (com.android.billingclient.api.BillingResult) r8
            int r8 = r8.getResponseCode()
            if (r8 == 0) goto L53
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L53:
            r0.f30822a = r7
            r0.f30825d = r3
            java.lang.Object r8 = r6.s(r0)
            if (r8 != r1) goto L5e
        L5d:
            return r1
        L5e:
            vf.g r8 = (vf.g) r8
            java.lang.Object r0 = r8.f34445a
            java.lang.Object r8 = r8.f34446b
            com.android.billingclient.api.BillingResult r0 = (com.android.billingclient.api.BillingResult) r0
            int r0 = r0.getResponseCode()
            if (r0 == 0) goto L6f
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            return r7
        L6f:
            java.util.List r8 = (java.util.List) r8
            r6.C(r7, r8)
            sg.i r0 = qf.q2.f30958a
            java.lang.String r0 = "purchases"
            kotlin.jvm.internal.m.f(r8, r0)
            java.lang.String r0 = "accountKey"
            kotlin.jvm.internal.m.f(r7, r0)
            boolean r0 = r8.isEmpty()
            r1 = 0
            if (r0 == 0) goto L89
        L87:
            r4 = r1
            goto Lbb
        L89:
            java.util.Iterator r8 = r8.iterator()
        L8d:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r8.next()
            com.android.billingclient.api.Purchase r0 = (com.android.billingclient.api.Purchase) r0
            java.lang.String r2 = "it"
            kotlin.jvm.internal.m.f(r0, r2)
            int r5 = r0.getPurchaseState()
            if (r5 != r3) goto L8d
            sg.i r5 = qf.q2.f30958a
            kotlin.jvm.internal.m.f(r0, r2)
            com.android.billingclient.api.AccountIdentifiers r0 = r0.getAccountIdentifiers()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getObfuscatedAccountId()
            goto Lb5
        Lb4:
            r0 = 0
        Lb5:
            boolean r0 = qf.q2.a(r0, r7)
            if (r0 == 0) goto L8d
        Lbb:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.y(java.lang.String, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r6 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable z(cg.c r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof qf.n2
            if (r0 == 0) goto L13
            r0 = r6
            qf.n2 r0 = (qf.n2) r0
            int r1 = r0.f30843c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f30843c = r1
            goto L18
        L13:
            qf.n2 r0 = new qf.n2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f30841a
            bg.a r1 = bg.a.f2840a
            int r2 = r0.f30843c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            cf.n5.y(r6)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            cf.n5.y(r6)
            goto L42
        L36:
            cf.n5.y(r6)
            r0.f30843c = r4
            java.lang.Object r6 = r5.f(r0)
            if (r6 != r1) goto L42
            goto L53
        L42:
            com.android.billingclient.api.BillingResult r6 = (com.android.billingclient.api.BillingResult) r6
            int r6 = r6.getResponseCode()
            if (r6 == 0) goto L4b
            goto L88
        L4b:
            r0.f30843c = r3
            java.lang.Object r6 = r5.s(r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            vf.g r6 = (vf.g) r6
            java.lang.Object r0 = r6.f34445a
            com.android.billingclient.api.BillingResult r0 = (com.android.billingclient.api.BillingResult) r0
            int r0 = r0.getResponseCode()
            if (r0 != 0) goto L88
            java.lang.Object r6 = r6.f34446b
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = wf.n.T(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L73:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L87
            java.lang.Object r1 = r6.next()
            com.android.billingclient.api.Purchase r1 = (com.android.billingclient.api.Purchase) r1
            qf.j1 r1 = qf.t.B(r1)
            r0.add(r1)
            goto L73
        L87:
            return r0
        L88:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: qf.p2.z(cg.c):java.io.Serializable");
    }
}
