package u8;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import cf.l3;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.measurement.l0;
import com.google.android.gms.internal.measurement.lg;
import com.google.android.gms.internal.measurement.td;
import com.google.android.gms.internal.measurement.wf;
import com.google.android.gms.internal.measurement.yb;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import id.o;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import pa.d0;
import pa.m0;
import pa.y;
import t.c1;
import t.d1;
import t.f1;
import t.t;
import t.v;
import v7.z1;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class m implements y, se.l, f1 {
    public static HandlerThread C;
    public static Handler D;
    public static m E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static m f33372f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f33375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f33377e;

    public /* synthetic */ m(int i4, Comparable comparable, Object obj, Object obj2, int i10) {
        this.f33373a = i10;
        this.f33374b = i4;
        this.f33375c = comparable;
        this.f33376d = obj;
        this.f33377e = obj2;
    }

    public static synchronized m o(Context context) {
        try {
            if (f33372f == null) {
                f33372f = new m(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new a8.b("MessengerIpcClient", 2))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f33372f;
    }

    public void b(oa0 oa0Var) {
        if (oa0Var != null) {
            be.e eVar = (be.e) oa0Var;
            be.a aVar = (be.a) this.f33375c;
            be.a[] aVarArr = (be.a[]) eVar.f11259c;
            for (be.a aVar2 : aVarArr) {
                if (aVar2 != null) {
                    aVar2.b();
                }
            }
            eVar.D(aVarArr, aVar);
            be.c cVar = (be.c) eVar.f11258b;
            boolean z2 = eVar.f2298e;
            o oVar = z2 ? cVar.f2287b : cVar.f2289d;
            o oVar2 = z2 ? cVar.f2288c : cVar.f2290e;
            int iQ = eVar.q((int) oVar.f23874b);
            int iQ2 = eVar.q((int) oVar2.f23874b);
            int i4 = -1;
            int iMax = 1;
            int i10 = 0;
            while (iQ < iQ2) {
                be.a aVar3 = aVarArr[iQ];
                if (aVar3 != null) {
                    int i11 = aVar3.f2284f;
                    int i12 = i11 - i4;
                    if (i12 == 0) {
                        i10++;
                    } else {
                        if (i12 == 1) {
                            iMax = Math.max(iMax, i10);
                            i4 = aVar3.f2284f;
                        } else if (i12 < 0 || i11 >= aVar.f2284f || i12 > iQ) {
                            aVarArr[iQ] = null;
                        } else {
                            if (iMax > 2) {
                                i12 *= iMax - 2;
                            }
                            boolean z8 = i12 >= iQ;
                            for (int i13 = 1; i13 <= i12 && !z8; i13++) {
                                z8 = aVarArr[iQ - i13] != null;
                            }
                            if (z8) {
                                aVarArr[iQ] = null;
                            } else {
                                i4 = aVar3.f2284f;
                            }
                        }
                        i10 = 1;
                    }
                }
                iQ++;
            }
        }
    }

    @Override // pa.y
    public ListenableFuture call() {
        td tdVar = (td) this.f33375c;
        l0 l0Var = (l0) this.f33376d;
        int i4 = this.f33374b;
        ArrayList arrayList = (ArrayList) this.f33377e;
        ListenableFuture listenableFutureD = m0.d(l0Var);
        for (int i10 = 0; i10 < i4; i10++) {
            if (((Boolean) m0.b((Future) arrayList.get(i10))).booleanValue()) {
                if (((List) tdVar.f17661b).get(i10) != null) {
                    throw new ClassCastException();
                }
                yb ybVar = new yb(1);
                int i11 = lg.f17431a;
                listenableFutureD = m0.g(listenableFutureD, new td(4, wf.a(), ybVar), d0.f29830a);
            }
        }
        return listenableFutureD;
    }

    @Override // t.e1
    public t.n d(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        long j10 = (j / 1000000) - ((long) 0);
        int i4 = this.f33374b;
        int iO = (int) l3.o(j10, 0L, i4);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f33375c;
        if (linkedHashMap.containsKey(Integer.valueOf(iO))) {
            return (t.n) ((vf.g) z.m0(Integer.valueOf(iO), linkedHashMap)).f34445a;
        }
        if (iO >= i4) {
            return nVar2;
        }
        if (iO <= 0) {
            return nVar;
        }
        t tVar = v.f32464d;
        t.n nVar4 = nVar;
        int i10 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            vf.g gVar = (vf.g) entry.getValue();
            if (iO > iIntValue && iIntValue >= i10) {
                nVar4 = (t.n) gVar.f34445a;
                tVar = (t) gVar.f34446b;
                i10 = iIntValue;
            } else if (iO < iIntValue && iIntValue <= i4) {
                nVar2 = (t.n) gVar.f34445a;
                i4 = iIntValue;
            }
        }
        float fA = tVar.a((iO - i10) / (i4 - i10));
        if (((t.n) this.f33376d) == null) {
            this.f33376d = nVar.c();
            this.f33377e = nVar.c();
        }
        int iB = nVar4.b();
        for (int i11 = 0; i11 < iB; i11++) {
            t.n nVar5 = (t.n) this.f33376d;
            if (nVar5 == null) {
                kotlin.jvm.internal.m.l("valueVector");
                throw null;
            }
            float fA2 = nVar4.a(i11);
            float fA3 = nVar2.a(i11);
            c1 c1Var = d1.f32361a;
            nVar5.e(i11, (fA3 * fA) + ((1 - fA) * fA2));
        }
        t.n nVar6 = (t.n) this.f33376d;
        if (nVar6 != null) {
            return nVar6;
        }
        kotlin.jvm.internal.m.l("valueVector");
        throw null;
    }

    public int e() {
        int iD = t.f.d(this.f33374b);
        if (iD == 0) {
            return ((ByteBuffer) this.f33375c).arrayOffset();
        }
        if (iD == 1) {
            return ((CharBuffer) this.f33376d).arrayOffset();
        }
        if (iD == 2) {
            return ((IntBuffer) this.f33377e).arrayOffset();
        }
        throw new UnsupportedOperationException("Not reached");
    }

    public void f() {
        synchronized (this.f33377e) {
            try {
                if (((Handler) this.f33375c) == null) {
                    if (this.f33374b <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f33376d = handlerThread;
                    handlerThread.start();
                    this.f33375c = new Handler(((HandlerThread) this.f33376d).getLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // t.e1
    public t.n h(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        long jO = l3.o((j / 1000000) - ((long) 0), 0L, this.f33374b);
        if (jO <= 0) {
            return nVar3;
        }
        t.n nVarD = d((jO - 1) * 1000000, nVar, nVar2, nVar3);
        t.n nVarD2 = d(jO * 1000000, nVar, nVar2, nVar3);
        if (((t.n) this.f33376d) == null) {
            this.f33376d = nVar.c();
            this.f33377e = nVar.c();
        }
        int iB = nVarD.b();
        for (int i4 = 0; i4 < iB; i4++) {
            t.n nVar4 = (t.n) this.f33377e;
            if (nVar4 == null) {
                kotlin.jvm.internal.m.l("velocityVector");
                throw null;
            }
            nVar4.e(i4, (nVarD.a(i4) - nVarD2.a(i4)) * 1000.0f);
        }
        t.n nVar5 = (t.n) this.f33377e;
        if (nVar5 != null) {
            return nVar5;
        }
        kotlin.jvm.internal.m.l("velocityVector");
        throw null;
    }

    @Override // t.f1
    public int i() {
        return 0;
    }

    public void j(Runnable runnable) {
        synchronized (this.f33377e) {
            f();
            ((Handler) this.f33375c).post(runnable);
        }
    }

    @Override // t.f1
    public int k() {
        return this.f33374b;
    }

    public int l() {
        int iD = t.f.d(this.f33374b);
        if (iD == 0) {
            return ((ByteBuffer) this.f33375c).position();
        }
        if (iD == 1) {
            return ((CharBuffer) this.f33376d).position();
        }
        if (iD == 2) {
            return ((IntBuffer) this.f33377e).position();
        }
        throw new UnsupportedOperationException("Not reached");
    }

    public int m() {
        int iD = t.f.d(this.f33374b);
        if (iD == 0) {
            return ((ByteBuffer) this.f33375c).remaining();
        }
        if (iD == 1) {
            return ((CharBuffer) this.f33376d).remaining();
        }
        if (iD == 2) {
            return ((IntBuffer) this.f33377e).remaining();
        }
        throw new UnsupportedOperationException("Not reached");
    }

    public Looper n() {
        Looper looper;
        Object obj = this.f33377e;
        synchronized (obj) {
            try {
                if (this.f33374b != 0) {
                    w8.z.i((HandlerThread) this.f33375c, "Invalid state: handlerThread should already been initialized.");
                } else if (((HandlerThread) this.f33375c) == null) {
                    z7.z.k("Starting the looper thread.");
                    HandlerThread handlerThread = new HandlerThread("LooperProvider");
                    this.f33375c = handlerThread;
                    handlerThread.start();
                    this.f33376d = new tx0(((HandlerThread) this.f33375c).getLooper(), 0);
                    z7.z.k("Looper thread started.");
                } else {
                    z7.z.k("Resuming the looper thread");
                    obj.notifyAll();
                }
                this.f33374b++;
                looper = ((HandlerThread) this.f33375c).getLooper();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return looper;
    }

    public z1 p() {
        z1 z1Var;
        m mVar = (m) this.f33377e;
        if (mVar == null) {
            z1Var = null;
        } else {
            z1Var = new z1(mVar.f33374b, (String) mVar.f33375c, (String) mVar.f33376d, null, null);
        }
        return new z1(this.f33374b, (String) this.f33375c, (String) this.f33376d, z1Var, null);
    }

    public void q(Throwable th2) {
        com.android.billingclient.api.l lVar = (com.android.billingclient.api.l) this.f33377e;
        if (th2 instanceof TimeoutException) {
            lVar.T(28, com.android.billingclient.api.m.E, c4.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            x.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th2);
        } else {
            lVar.T(28, com.android.billingclient.api.m.E, c4.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            x.i("BillingClientTesting", "An error occurred while retrieving billing override.", th2);
        }
        ((Runnable) this.f33376d).run();
    }

    public JSONObject r() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f33374b);
        jSONObject.put("Message", (String) this.f33375c);
        jSONObject.put("Domain", (String) this.f33376d);
        m mVar = (m) this.f33377e;
        if (mVar == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", mVar.r());
        return jSONObject;
    }

    public synchronized Task s(l lVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(lVar.toString()));
            }
            if (!((k) this.f33377e).a(lVar)) {
                k kVar = new k(this);
                this.f33377e = kVar;
                kVar.a(lVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return lVar.f33368b.getTask();
    }

    public String toString() {
        switch (this.f33373a) {
            case 1:
                int i4 = this.f33374b;
                oa0[] oa0VarArr = (oa0[]) this.f33376d;
                oa0 oa0Var = oa0VarArr[0];
                if (oa0Var == null) {
                    oa0Var = oa0VarArr[i4 + 1];
                }
                Formatter formatter = new Formatter();
                for (int i10 = 0; i10 < ((be.a[]) oa0Var.f11259c).length; i10++) {
                    try {
                        formatter.format("CW %3d:", Integer.valueOf(i10));
                        for (int i11 = 0; i11 < i4 + 2; i11++) {
                            oa0 oa0Var2 = oa0VarArr[i11];
                            if (oa0Var2 == null) {
                                formatter.format("    |   ", new Object[0]);
                            } else {
                                be.a aVar = ((be.a[]) oa0Var2.f11259c)[i10];
                                if (aVar == null) {
                                    formatter.format("    |   ", new Object[0]);
                                } else {
                                    formatter.format(" %3d|%3d", Integer.valueOf(aVar.f2284f), Integer.valueOf(aVar.f2283e));
                                }
                            }
                        }
                        formatter.format("%n", new Object[0]);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            try {
                                formatter.close();
                                break;
                            } catch (Throwable th4) {
                                th2.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
                String string = formatter.toString();
                formatter.close();
                return string;
            case 4:
                try {
                    return r().toString(2);
                } catch (JSONException unused) {
                    return "Error forming toString output.";
                }
            default:
                return super.toString();
        }
    }

    public m(int i4, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f33373a = 11;
        this.f33374b = i4;
        this.f33377e = str;
        this.f33375c = arrayList;
        this.f33376d = arrayList2;
    }

    public /* synthetic */ m(int i4, boolean z2) {
        this.f33373a = i4;
    }

    public /* synthetic */ m(td tdVar, l0 l0Var, int i4, ArrayList arrayList) {
        this.f33373a = 2;
        this.f33375c = tdVar;
        this.f33376d = l0Var;
        this.f33374b = i4;
        this.f33377e = arrayList;
    }

    public m(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f33373a = 0;
        this.f33377e = new k(this);
        this.f33374b = 1;
        this.f33376d = scheduledExecutorService;
        this.f33375c = context.getApplicationContext();
    }

    public m(com.android.billingclient.api.l lVar, int i4, d3.a aVar, Runnable runnable) {
        this.f33373a = 12;
        this.f33374b = i4;
        this.f33375c = aVar;
        this.f33376d = runnable;
        this.f33377e = lVar;
    }

    public m(u00 u00Var) throws y7.g {
        this.f33373a = 14;
        this.f33376d = u00Var.getLayoutParams();
        ViewParent parent = u00Var.getParent();
        this.f33375c = u00Var.L();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            this.f33377e = viewGroup;
            this.f33374b = viewGroup.indexOfChild(u00Var.B());
            viewGroup.removeView(u00Var.B());
            u00Var.T0(true);
            return;
        }
        throw new y7.g("Could not get the parent of the WebView for an overlay.");
    }

    public m(String str, p7.a aVar) {
        this.f33373a = 3;
        this.f33377e = new p7.f(new p7.e(2));
        this.f33375c = str;
        this.f33376d = aVar;
    }

    public m(be.a aVar, be.c cVar) {
        this.f33373a = 1;
        this.f33375c = aVar;
        int i4 = aVar.f2280b;
        this.f33374b = i4;
        this.f33377e = cVar;
        this.f33376d = new oa0[i4 + 2];
    }

    public m(int i4, ag.h hVar, wg.a aVar, xg.g gVar) {
        this.f33373a = 13;
        this.f33375c = gVar;
        this.f33374b = i4;
        this.f33376d = aVar;
        this.f33377e = hVar;
    }

    public m(LinkedHashMap linkedHashMap, int i4) {
        this.f33373a = 8;
        this.f33375c = linkedHashMap;
        this.f33374b = i4;
    }

    public m(int i4) {
        this.f33373a = i4;
        switch (i4) {
            case 10:
                this.f33374b = 0;
                this.f33377e = new Object();
                break;
            case 15:
                this.f33375c = null;
                this.f33376d = null;
                this.f33374b = 0;
                this.f33377e = new Object();
                break;
            default:
                this.f33375c = new SparseIntArray[9];
                this.f33376d = new ArrayList();
                this.f33377e = new t2.f(this);
                this.f33374b = 1;
                break;
        }
    }
}
