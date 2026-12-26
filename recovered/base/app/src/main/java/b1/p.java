package b1;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Binder;
import cf.g1;
import com.google.android.gms.internal.ads.al0;
import com.google.android.gms.internal.ads.h51;
import com.google.android.gms.internal.ads.i51;
import com.google.android.gms.internal.ads.ij;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.li;
import com.google.android.gms.internal.ads.mi;
import com.google.android.gms.internal.ads.ms0;
import com.google.android.gms.internal.ads.my;
import com.google.android.gms.internal.ads.qs0;
import com.google.android.gms.internal.ads.sq0;
import com.google.android.gms.internal.ads.t41;
import com.google.android.gms.internal.ads.u41;
import com.google.android.gms.internal.ads.w41;
import com.google.android.gms.internal.ads.yi0;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zi0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import n1.s;
import v7.z1;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements ja1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1848c;

    public p(Context context, int i4) {
        switch (i4) {
            case 4:
                ExecutorService executorService = a8.c.f283b;
                this.f1848c = executorService;
                executorService.execute(new ka1(8, this, context));
                break;
            default:
                this.f1848c = new Object();
                break;
        }
    }

    public static final void a(p pVar) {
        n0.f fVar = (n0.f) pVar.f1848c;
        int i4 = fVar.f28283c;
        if (i4 > 0) {
            Object[] objArr = fVar.f28281a;
            int i10 = 0;
            do {
                ((kg.a) objArr[i10]).invoke();
                i10++;
            } while (i10 < i4);
        }
        fVar.f();
        ((LinkedHashMap) pVar.f1847b).clear();
        pVar.f1846a = false;
    }

    public static final void b(p pVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) pVar.f1847b;
        for (o oVar : linkedHashMap.keySet()) {
            oVar.getClass();
            n nVar = (n) ((LinkedHashMap) g1.o(oVar).f1847b).get(oVar);
            if (nVar == null) {
                throw new IllegalStateException("committing a node that was not updated in the current transaction");
            }
            oVar.L = nVar;
        }
        linkedHashMap.clear();
        pVar.f1846a = false;
    }

    public static p d(u41 u41Var) {
        return new p(new sq0(u41Var, 7));
    }

    public boolean c(long j) {
        Object obj;
        List list = (List) ((com.google.android.gms.internal.p000firebaseauthapi.f) this.f1848c).f16407c;
        int size = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i4);
            if (n1.p.a(((s) obj).f28332a, j)) {
                break;
            }
            i4++;
        }
        s sVar = (s) obj;
        if (sVar != null) {
            return sVar.f28339h;
        }
        return false;
    }

    public void e(Context context) {
        synchronized (this.f1847b) {
            try {
                if (!this.f1846a) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext == null) {
                        applicationContext = context;
                    }
                    Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                    if (application == null) {
                        int i4 = z.f37050b;
                        a8.m.f("Can not cast Context to Application");
                        return;
                    }
                    if (((li) this.f1848c) == null) {
                        this.f1848c = new li();
                    }
                    li liVar = (li) this.f1848c;
                    if (!liVar.E) {
                        application.registerActivityLifecycleCallbacks(liVar);
                        if (context instanceof Activity) {
                            liVar.a((Activity) context);
                        }
                        liVar.f10229b = application;
                        liVar.F = ((Long) v7.r.f34166e.f34169c.a(yl.N1)).longValue();
                        liVar.E = true;
                    }
                    this.f1846a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public /* synthetic */ void f() {
        synchronized (this.f1848c) {
            try {
                ij ijVar = (ij) this.f1847b;
                if (ijVar == null) {
                    return;
                }
                ijVar.e();
                this.f1847b = null;
                Binder.flushPendingCommands();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        ms0 ms0Var = (ms0) this.f1848c;
        if (ms0Var.zzb()) {
            qs0 qs0Var = (qs0) this.f1847b;
            ms0Var.b(th2);
            ms0Var.a(false);
            qs0Var.a(ms0Var);
            if (this.f1846a) {
                qs0Var.h();
            }
        }
    }

    public synchronized void h(int i4) {
        if (this.f1846a) {
            return;
        }
        this.f1846a = true;
        m(new z1(i4, al0.c(i4, ((yi0) this.f1847b).f14876a), "undefined", null, null));
    }

    public void i(mi miVar) {
        synchronized (this.f1847b) {
            try {
                if (((li) this.f1848c) == null) {
                    this.f1848c = new li();
                }
                li liVar = (li) this.f1848c;
                synchronized (liVar.f10230c) {
                    liVar.f10233f.add(miVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void j(mi miVar) {
        synchronized (this.f1847b) {
            try {
                li liVar = (li) this.f1848c;
                if (liVar == null) {
                    return;
                }
                synchronized (liVar.f10230c) {
                    liVar.f10233f.remove(miVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public Activity k() {
        synchronized (this.f1847b) {
            try {
                li liVar = (li) this.f1848c;
                if (liVar == null) {
                    return null;
                }
                return liVar.f10228a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public p l(t41 t41Var) {
        t41Var.getClass();
        return new p((i51) this.f1848c, this.f1846a, t41Var);
    }

    public synchronized void m(z1 z1Var) {
        int i4 = 1;
        if (true == ((Boolean) v7.r.f34166e.f34169c.a(yl.M6)).booleanValue()) {
            i4 = 3;
        }
        ((my) this.f1848c).c(new zi0(i4, z1Var));
    }

    public boolean n() {
        synchronized (this.f1847b) {
            try {
                li liVar = (li) this.f1848c;
                if (liVar == null) {
                    return false;
                }
                return liVar.f10231d.get();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List o(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itD = ((i51) this.f1848c).d(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            h51 h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) h51Var.next());
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        ms0 ms0Var = (ms0) this.f1848c;
        ms0Var.a(true);
        qs0 qs0Var = (qs0) this.f1847b;
        qs0Var.a(ms0Var);
        if (this.f1846a) {
            qs0Var.h();
        }
    }

    public p(i51 i51Var, boolean z2, t41 t41Var) {
        this.f1848c = i51Var;
        this.f1846a = z2;
        this.f1847b = t41Var;
    }

    public p(i51 i51Var) {
        this(i51Var, false, w41.f14081b);
    }

    public p(int i4) {
        switch (i4) {
            case 2:
                this.f1847b = new Object();
                this.f1848c = null;
                this.f1846a = false;
                break;
            case 4:
                this.f1848c = a8.c.f283b;
                break;
            case 8:
                this.f1847b = new ArrayList();
                this.f1848c = new HashMap();
                this.f1846a = false;
                break;
            default:
                this.f1847b = new LinkedHashMap();
                this.f1848c = new n0.f(new kg.a[16]);
                break;
        }
    }
}
