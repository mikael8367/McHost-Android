package p7;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.an;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.kg0;
import com.google.android.gms.internal.ads.yl;
import java.util.concurrent.atomic.AtomicLong;
import v7.e3;
import v7.f2;
import v7.k0;
import v7.u2;
import v7.w1;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f2 f29753a;

    public j(Context context) {
        super(context);
        this.f29753a = new f2(this);
    }

    public final void a() {
        yl.a(getContext());
        if (((Boolean) an.f6282e.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Uc)).booleanValue()) {
                a8.c.f283b.execute(new v(this, 2));
                return;
            }
        }
        f2 f2Var = this.f29753a;
        f2Var.getClass();
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.h();
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public final void b(f fVar) {
        z.d("#008 Must be called on the main UI thread.");
        yl.a(getContext());
        if (((Boolean) an.f6283f.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new cr0(23, this, fVar));
                return;
            }
        }
        this.f29753a.b(fVar.f29738a);
    }

    public final void c() {
        yl.a(getContext());
        if (((Boolean) an.f6284g.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Vc)).booleanValue()) {
                a8.c.f283b.execute(new v(this, 0));
                return;
            }
        }
        f2 f2Var = this.f29753a;
        f2Var.getClass();
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.zze();
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public final void d() {
        yl.a(getContext());
        if (((Boolean) an.f6285h.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Tc)).booleanValue()) {
                a8.c.f283b.execute(new v(this, 1));
                return;
            }
        }
        f2 f2Var = this.f29753a;
        f2Var.getClass();
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.zzf();
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public b getAdListener() {
        return this.f29753a.f34078f;
    }

    public g getAdSize() {
        e3 e3VarZzm;
        f2 f2Var = this.f29753a;
        f2Var.getClass();
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null && (e3VarZzm = k0Var.zzm()) != null) {
                return new g(e3VarZzm.f34069e, e3VarZzm.f34066b, e3VarZzm.f34065a);
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
        g[] gVarArr = f2Var.f34079g;
        if (gVarArr != null) {
            return gVarArr[0];
        }
        return null;
    }

    public String getAdUnitId() {
        k0 k0Var;
        f2 f2Var = this.f29753a;
        if (f2Var.f34082k == null && (k0Var = f2Var.f34081i) != null) {
            try {
                f2Var.f34082k = k0Var.i();
            } catch (RemoteException e10) {
                a8.m.i("#007 Could not call remote method.", e10);
            }
        }
        return f2Var.f34082k;
    }

    public n getOnPaidEventListener() {
        return this.f29753a.f34085n;
    }

    public long getPlacementId() {
        f2 f2Var = this.f29753a;
        AtomicLong atomicLong = f2Var.f34086o;
        if (atomicLong.get() != 0) {
            return atomicLong.get();
        }
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var == null) {
                return 0L;
            }
            atomicLong.set(k0Var.N());
            return atomicLong.get();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
            return 0L;
        }
    }

    public q getResponseInfo() {
        w1 w1VarZzs;
        f2 f2Var = this.f29753a;
        f2Var.getClass();
        try {
            k0 k0Var = f2Var.f34081i;
            w1VarZzs = k0Var != null ? k0Var.zzs() : null;
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
        if (w1VarZzs != null) {
            return new q(w1VarZzs);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i4, int i10, int i11, int i12) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i13 = ((i11 - i4) - measuredWidth) / 2;
        int i14 = ((i12 - i10) - measuredHeight) / 2;
        childAt.layout(i13, i14, measuredWidth + i13, measuredHeight + i14);
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i10) {
        g adSize;
        int iA;
        int iB;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e10) {
                a8.m.d("Unable to retrieve ad size.", e10);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int i11 = adSize.f29742a;
                if (i11 == -3) {
                    iB = -1;
                } else if (i11 != -1) {
                    a8.f fVar = v7.p.f34156g.f34157a;
                    iB = a8.f.b(context, i11);
                } else {
                    iB = context.getResources().getDisplayMetrics().widthPixels;
                }
                iA = adSize.a(context);
                measuredWidth = iB;
            } else {
                iA = 0;
            }
        } else {
            measureChild(childAt, i4, i10);
            measuredWidth = childAt.getMeasuredWidth();
            iA = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i4), View.resolveSize(Math.max(iA, getSuggestedMinimumHeight()), i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(b bVar) {
        f2 f2Var = this.f29753a;
        f2Var.f34078f = bVar;
        kg0 kg0Var = f2Var.f34076d;
        synchronized (kg0Var.f9824b) {
            kg0Var.f9825c = bVar;
        }
        if (bVar == 0) {
            f2Var.c(null);
            return;
        }
        if (bVar instanceof v7.a) {
            f2Var.c((v7.a) bVar);
        }
        if (bVar instanceof q7.d) {
            f2Var.e((q7.d) bVar);
        }
    }

    public void setAdSize(g gVar) {
        g[] gVarArr = {gVar};
        f2 f2Var = this.f29753a;
        if (f2Var.f34079g != null) {
            throw new IllegalStateException("The ad size can only be set once on AdView.");
        }
        f2Var.d(gVarArr);
    }

    public void setAdUnitId(String str) {
        f2 f2Var = this.f29753a;
        if (f2Var.f34082k != null) {
            throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
        }
        f2Var.f34082k = str;
    }

    public void setOnPaidEventListener(n nVar) {
        f2 f2Var = this.f29753a;
        f2Var.getClass();
        try {
            f2Var.f34085n = nVar;
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.L1(new u2(nVar));
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    public void setPlacementId(long j) {
        f2 f2Var = this.f29753a;
        f2Var.f34086o.set(j);
        try {
            k0 k0Var = f2Var.f34081i;
            if (k0Var != null) {
                k0Var.c0(j);
            }
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}
