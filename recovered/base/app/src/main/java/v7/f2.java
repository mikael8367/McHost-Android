package v7;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.internal.ads.an;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.ji;
import com.google.android.gms.internal.ads.kg0;
import com.google.android.gms.internal.ads.yl;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f34077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p7.b f34078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p7.g[] f34079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q7.d f34080h;
    public p7.t j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f34082k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p7.j f34083l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f34084m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p7.n f34085n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final is f34073a = new is();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p7.s f34075c = new p7.s();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kg0 f34076d = new kg0(this);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicLong f34086o = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d3 f34074b = d3.f34049a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k0 f34081i = null;

    public f2(p7.j jVar) {
        this.f34083l = jVar;
        new AtomicBoolean(false);
    }

    public static e3 a(Context context, p7.g[] gVarArr) {
        for (p7.g gVar : gVarArr) {
            if (gVar.equals(p7.g.f29741m)) {
                return new e3("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false, false);
            }
        }
        e3 e3Var = new e3(context, gVarArr);
        e3Var.F = false;
        return e3Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb A[Catch: RemoteException -> 0x00b9, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x00b9, blocks: (B:26:0x0087, B:28:0x008d, B:30:0x009b, B:32:0x00ad, B:35:0x00bb), top: B:52:0x0087, outer: #1 }] */
    public final void b(e2 e2Var) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            k0 k0Var = this.f34081i;
            p7.j jVar = this.f34083l;
            if (k0Var == null) {
                if (this.f34079g == null || this.f34082k == null) {
                    if (k0Var == null) {
                        throw new IllegalStateException("The ad size and ad unit ID must be set before loadAd is called.");
                    }
                }
                Context context = jVar.getContext();
                k0 k0Var2 = (k0) new g(p.f34156g.f34158b, context, a(context, this.f34079g), this.f34082k, this.f34073a).d(context, false);
                this.f34081i = k0Var2;
                k0Var2.b4(new z2(this.f34076d));
                a aVar = this.f34077e;
                if (aVar != null) {
                    this.f34081i.k0(new q(aVar));
                }
                q7.d dVar = this.f34080h;
                if (dVar != null) {
                    this.f34081i.e3(new ji(dVar));
                }
                p7.t tVar = this.j;
                if (tVar != null) {
                    this.f34081i.D1(new y2(tVar));
                }
                this.f34081i.L1(new u2(this.f34085n));
                this.f34081i.h2(this.f34084m);
                k0 k0Var3 = this.f34081i;
                if (k0Var3 != null) {
                    try {
                        e9.a aVarZza = k0Var3.zza();
                        if (aVarZza != null) {
                            if (((Boolean) an.f6283f.o()).booleanValue()) {
                                if (((Boolean) r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                                    a8.f.f287b.post(new u8.j(1, this, aVarZza));
                                } else {
                                    jVar.addView((View) e9.b.G1(aVarZza));
                                }
                            } else {
                                jVar.addView((View) e9.b.G1(aVarZza));
                            }
                        }
                    } catch (RemoteException e10) {
                        a8.m.i("#007 Could not call remote method.", e10);
                    }
                }
            }
            e2Var.f34064n = jCurrentTimeMillis;
            k0 k0Var4 = this.f34081i;
            if (k0Var4 == null) {
                throw null;
            }
            AtomicLong atomicLong = this.f34086o;
            if (atomicLong.get() != 0) {
                k0Var4.c0(atomicLong.get());
            }
            d3 d3Var = this.f34074b;
            Context context2 = jVar.getContext();
            d3Var.getClass();
            k0Var4.P1(d3.a(context2, e2Var));
        } catch (RemoteException e11) {
            a8.m.i("#007 Could not call remote method.", e11);
        }
    }

    public final void c(a aVar) {
        try {
            this.f34077e = aVar;
            k0 k0Var = this.f34081i;
            if (k0Var != null) {
                k0Var.k0(aVar != null ? new q(aVar) : null);
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public final void d(p7.g... gVarArr) {
        p7.j jVar = this.f34083l;
        this.f34079g = gVarArr;
        try {
            k0 k0Var = this.f34081i;
            if (k0Var != null) {
                k0Var.G0(a(jVar.getContext(), this.f34079g));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
        jVar.requestLayout();
    }

    public final void e(q7.d dVar) {
        try {
            this.f34080h = dVar;
            k0 k0Var = this.f34081i;
            if (k0Var != null) {
                k0Var.e3(dVar != null ? new ji(dVar) : null);
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}
