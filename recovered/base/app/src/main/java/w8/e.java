package w8;

import android.accounts.Account;
import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.r0;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.ads.th;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final v8.d[] f34743y = new v8.d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f34744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r0 f34745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f34746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0 f34747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v8.f f34748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c0 f34749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f34750g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f34751h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v f34752i;
    public d j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IInterface f34753k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f34754l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e0 f34755m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f34756n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f34757o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f34758p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f34759q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f34760r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile String f34761s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile q5.j f34762t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public v8.b f34763u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f34764v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile h0 f34765w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AtomicInteger f34766x;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Context context, Looper looper, int i4, b bVar, c cVar) {
        l0 l0VarA = l0.a(context);
        v8.f fVar = v8.f.f34210b;
        z.h(bVar);
        z.h(cVar);
        this(context, looper, l0VarA, fVar, i4, bVar, cVar, null);
    }

    public int a() {
        return v8.f.f34209a;
    }

    public boolean b() {
        return false;
    }

    public final void c() {
        int iD = this.f34748e.d(this.f34746c, a());
        if (iD == 0) {
            this.j = new l(this);
            u(2, null);
            return;
        }
        u(1, null);
        this.j = new l(this);
        int i4 = this.f34766x.get();
        c0 c0Var = this.f34749f;
        c0Var.sendMessage(c0Var.obtainMessage(3, i4, iD, null));
    }

    public abstract IInterface d(IBinder iBinder);

    public final void e() {
        this.f34766x.incrementAndGet();
        ArrayList arrayList = this.f34754l;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    u uVar = (u) arrayList.get(i4);
                    synchronized (uVar) {
                        uVar.f34848a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f34751h) {
            this.f34752i = null;
        }
        u(1, null);
    }

    public final void f(String str) {
        this.f34744a = str;
        e();
    }

    public Account g() {
        return null;
    }

    public v8.d[] h() {
        return f34743y;
    }

    public Executor i() {
        return null;
    }

    public Bundle j() {
        return new Bundle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(i iVar, Set set) {
        AttributionSource attributionSource;
        Bundle bundleJ = j();
        String attributionTag = (Build.VERSION.SDK_INT < 31 || this.f34762t == null || (attributionSource = (AttributionSource) this.f34762t.f30337b) == null || attributionSource.getAttributionTag() == null) ? this.f34761s : attributionSource.getAttributionTag();
        String str = attributionTag;
        int i4 = this.f34759q;
        int i10 = v8.f.f34209a;
        Scope[] scopeArr = g.K;
        Bundle bundle = new Bundle();
        v8.d[] dVarArr = g.L;
        g gVar = new g(6, i4, i10, null, null, scopeArr, bundle, null, dVarArr, dVarArr, true, 0, false, str);
        gVar.f34780d = this.f34746c.getPackageName();
        gVar.C = bundleJ;
        if (set != null) {
            gVar.f34782f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (b()) {
            Account accountG = g();
            if (accountG == null) {
                accountG = new Account("<<default account>>", "com.google");
            }
            gVar.D = accountG;
            if (iVar != 0) {
                gVar.f34781e = ((th) iVar).f13255b;
            }
        }
        gVar.E = f34743y;
        gVar.F = h();
        if (s()) {
            gVar.I = true;
        }
        try {
            synchronized (this.f34751h) {
                try {
                    v vVar = this.f34752i;
                    if (vVar != null) {
                        vVar.m(new d0(this, this.f34766x.get()), gVar);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (DeadObjectException e10) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e10);
            int i11 = this.f34766x.get();
            c0 c0Var = this.f34749f;
            c0Var.sendMessage(c0Var.obtainMessage(6, i11, 3));
        } catch (RemoteException e11) {
            e = e11;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i12 = this.f34766x.get();
            f0 f0Var = new f0(this, 8, null, null);
            c0 c0Var2 = this.f34749f;
            c0Var2.sendMessage(c0Var2.obtainMessage(1, i12, -1, f0Var));
        } catch (SecurityException e12) {
            throw e12;
        } catch (RuntimeException e13) {
            e = e13;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            int i13 = this.f34766x.get();
            f0 f0Var2 = new f0(this, 8, null, null);
            c0 c0Var3 = this.f34749f;
            c0Var3.sendMessage(c0Var3.obtainMessage(1, i13, -1, f0Var2));
        }
    }

    public Set l() {
        return Collections.EMPTY_SET;
    }

    public final IInterface m() {
        IInterface iInterface;
        synchronized (this.f34750g) {
            try {
                if (this.f34756n == 5) {
                    throw new DeadObjectException();
                }
                if (!q()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.f34753k;
                z.i(iInterface, "Client is connected but service is null");
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iInterface;
    }

    public abstract String n();

    public abstract String o();

    public boolean p() {
        return a() >= 211700000;
    }

    public final boolean q() {
        boolean z2;
        synchronized (this.f34750g) {
            z2 = this.f34756n == 4;
        }
        return z2;
    }

    public final boolean r() {
        boolean z2;
        synchronized (this.f34750g) {
            int i4 = this.f34756n;
            z2 = true;
            if (i4 != 2 && i4 != 3) {
                z2 = false;
            }
        }
        return z2;
    }

    public boolean s() {
        return this instanceof t8.f;
    }

    public final /* synthetic */ boolean t(int i4, int i10, IInterface iInterface) {
        synchronized (this.f34750g) {
            try {
                if (this.f34756n != i4) {
                    return false;
                }
                u(i10, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void u(int i4, IInterface iInterface) {
        r0 r0Var;
        z.b((i4 == 4) == (iInterface != null));
        synchronized (this.f34750g) {
            try {
                this.f34756n = i4;
                this.f34753k = iInterface;
                Bundle bundle = null;
                if (i4 == 1) {
                    e0 e0Var = this.f34755m;
                    if (e0Var != null) {
                        l0 l0Var = this.f34747d;
                        String str = this.f34745b.f1731b;
                        z.h(str);
                        this.f34745b.getClass();
                        if (this.f34760r == null) {
                            this.f34746c.getClass();
                        }
                        l0Var.c(str, e0Var, this.f34745b.f1730a);
                        this.f34755m = null;
                    }
                } else if (i4 == 2 || i4 == 3) {
                    e0 e0Var2 = this.f34755m;
                    if (e0Var2 != null && (r0Var = this.f34745b) != null) {
                        String str2 = r0Var.f1731b;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb2.append("Calling connect() while still connected, missing disconnect() for ");
                        sb2.append(str2);
                        sb2.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb2.toString());
                        l0 l0Var2 = this.f34747d;
                        String str3 = this.f34745b.f1731b;
                        z.h(str3);
                        this.f34745b.getClass();
                        if (this.f34760r == null) {
                            this.f34746c.getClass();
                        }
                        l0Var2.c(str3, e0Var2, this.f34745b.f1730a);
                        this.f34766x.incrementAndGet();
                    }
                    e0 e0Var3 = new e0(this, this.f34766x.get());
                    this.f34755m = e0Var3;
                    String strO = o();
                    boolean zP = p();
                    this.f34745b = new r0(strO, zP);
                    if (zP && a() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f34745b.f1731b)));
                    }
                    l0 l0Var3 = this.f34747d;
                    String str4 = this.f34745b.f1731b;
                    z.h(str4);
                    this.f34745b.getClass();
                    String name = this.f34760r;
                    if (name == null) {
                        name = this.f34746c.getClass().getName();
                    }
                    v8.b bVarB = l0Var3.b(new i0(str4, this.f34745b.f1730a), e0Var3, name, i());
                    if (!(bVarB.f34195b == 0)) {
                        String str5 = this.f34745b.f1731b;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb3.append("unable to connect to service: ");
                        sb3.append(str5);
                        sb3.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb3.toString());
                        int i10 = bVarB.f34195b;
                        if (i10 == -1) {
                            i10 = 16;
                        }
                        if (bVarB.f34196c != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", bVarB.f34196c);
                        }
                        int i11 = this.f34766x.get();
                        g0 g0Var = new g0(this, i10, bundle);
                        c0 c0Var = this.f34749f;
                        c0Var.sendMessage(c0Var.obtainMessage(7, i11, -1, g0Var));
                    }
                } else if (i4 == 4) {
                    z.h(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public e(Context context, Looper looper, l0 l0Var, v8.f fVar, int i4, b bVar, c cVar, String str) {
        this.f34744a = null;
        this.f34750g = new Object();
        this.f34751h = new Object();
        this.f34754l = new ArrayList();
        this.f34756n = 1;
        this.f34763u = null;
        this.f34764v = false;
        this.f34765w = null;
        this.f34766x = new AtomicInteger(0);
        z.i(context, "Context must not be null");
        this.f34746c = context;
        z.i(looper, "Looper must not be null");
        z.i(l0Var, "Supervisor must not be null");
        this.f34747d = l0Var;
        z.i(fVar, "API availability must not be null");
        this.f34748e = fVar;
        this.f34749f = new c0(this, looper);
        this.f34759q = i4;
        this.f34757o = bVar;
        this.f34758p = cVar;
        this.f34760r = str;
    }
}
