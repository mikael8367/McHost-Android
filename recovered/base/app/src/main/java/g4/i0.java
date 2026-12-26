package g4;

import af.y2;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.g1;
import androidx.lifecycle.t0;
import bf.x0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j7 f21980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y2 f21981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f21982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21983d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21984e = -1;

    public i0(j7 j7Var, y2 y2Var, m mVar) {
        this.f21980a = j7Var;
        this.f21981b = y2Var;
        this.f21982c = mVar;
    }

    public final void a() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + mVar);
        }
        Bundle bundle = mVar.f22019b;
        mVar.P.M();
        mVar.f22017a = 3;
        mVar.Y = false;
        mVar.n();
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onActivityCreated()");
        }
        if (c0.G(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + mVar);
        }
        mVar.f22019b = null;
        c0 c0Var = mVar.P;
        c0Var.E = false;
        c0Var.F = false;
        c0Var.L.f21968f = false;
        c0Var.t(4);
        this.f21980a.l(false);
    }

    public final void b() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "moveto ATTACHED: " + mVar);
        }
        m mVar2 = mVar.C;
        i0 i0Var = null;
        y2 y2Var = this.f21981b;
        if (mVar2 != null) {
            i0 i0Var2 = (i0) ((HashMap) y2Var.f944b).get(mVar2.f22025e);
            if (i0Var2 == null) {
                throw new IllegalStateException("Fragment " + mVar + " declared target fragment " + mVar.C + " that does not belong to this FragmentManager!");
            }
            mVar.D = mVar.C.f22025e;
            mVar.C = null;
            i0Var = i0Var2;
        } else {
            String str = mVar.D;
            if (str != null && (i0Var = (i0) ((HashMap) y2Var.f944b).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(mVar);
                sb2.append(" declared target fragment ");
                throw new IllegalStateException(l.c.n(sb2, mVar.D, " that does not belong to this FragmentManager!"));
            }
        }
        if (i0Var != null) {
            i0Var.j();
        }
        c0 c0Var = mVar.N;
        mVar.O = c0Var.f21943t;
        mVar.Q = c0Var.f21945v;
        j7 j7Var = this.f21980a;
        j7Var.r(false);
        ArrayList arrayList = mVar.f22032l0;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            m mVar3 = ((k) obj).f22006a;
            mVar3.f22031k0.a();
            t0.e(mVar3);
        }
        arrayList.clear();
        mVar.P.b(mVar.O, mVar.d(), mVar);
        mVar.f22017a = 0;
        mVar.Y = false;
        mVar.p(mVar.O.f22037f);
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onAttach()");
        }
        Iterator it = mVar.N.f21936m.iterator();
        while (it.hasNext()) {
            ((g0) it.next()).a();
        }
        c0 c0Var2 = mVar.P;
        c0Var2.E = false;
        c0Var2.F = false;
        c0Var2.L.f21968f = false;
        c0Var2.t(0);
        j7Var.m(false);
    }

    public final int c() {
        m mVar = this.f21982c;
        if (mVar.N == null) {
            return mVar.f22017a;
        }
        int iMin = this.f21984e;
        int iOrdinal = mVar.g0.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (mVar.I) {
            if (mVar.J) {
                iMin = Math.max(this.f21984e, 2);
            } else {
                iMin = this.f21984e < 4 ? Math.min(iMin, mVar.f22017a) : Math.min(iMin, 1);
            }
        }
        if (!mVar.G) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = mVar.Z;
        if (viewGroup != null) {
            f fVarD = f.d(viewGroup, mVar.i().E());
            ArrayList arrayList = fVarD.f21958b;
            if (arrayList.size() > 0) {
                ((l0) arrayList.get(0)).getClass();
                throw null;
            }
            ArrayList arrayList2 = fVarD.f21959c;
            if (arrayList2.size() > 0) {
                ((l0) arrayList2.get(0)).getClass();
                throw null;
            }
        }
        if (mVar.H) {
            iMin = mVar.m() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (mVar.f22018a0 && mVar.f22017a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (c0.G(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + mVar);
        }
        return iMin;
    }

    public final void d() {
        Parcelable parcelable;
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "moveto CREATED: " + mVar);
        }
        if (mVar.f22026e0) {
            Bundle bundle = mVar.f22019b;
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                mVar.P.R(parcelable);
                c0 c0Var = mVar.P;
                c0Var.E = false;
                c0Var.F = false;
                c0Var.L.f21968f = false;
                c0Var.t(1);
            }
            mVar.f22017a = 1;
            return;
        }
        j7 j7Var = this.f21980a;
        j7Var.s(false);
        Bundle bundle2 = mVar.f22019b;
        mVar.P.M();
        mVar.f22017a = 1;
        mVar.Y = false;
        mVar.h0.a(new f5.b(mVar, 4));
        mVar.f22031k0.b(bundle2);
        mVar.q(bundle2);
        mVar.f22026e0 = true;
        if (mVar.Y) {
            mVar.h0.f(androidx.lifecycle.n.ON_CREATE);
            j7Var.n(false);
        } else {
            throw new m0("Fragment " + mVar + " did not call through to super.onCreate()");
        }
    }

    public final void e() {
        String resourceName;
        m mVar = this.f21982c;
        if (mVar.I) {
            return;
        }
        if (c0.G(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + mVar);
        }
        LayoutInflater layoutInflaterU = mVar.u(mVar.f22019b);
        ViewGroup viewGroup = mVar.Z;
        if (viewGroup == null) {
            int i4 = mVar.S;
            if (i4 == 0) {
                viewGroup = null;
            } else {
                if (i4 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + mVar + " for a container view with no id");
                }
                viewGroup = (ViewGroup) mVar.N.f21944u.r(i4);
                if (viewGroup == null) {
                    if (!mVar.K) {
                        try {
                            resourceName = mVar.A().getResources().getResourceName(mVar.S);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(mVar.S) + " (" + resourceName + ") for fragment " + mVar);
                    }
                } else if (!(viewGroup instanceof q)) {
                    h4.b bVar = h4.c.f23100a;
                    h4.c.b(new h4.d(mVar, viewGroup, 1));
                    h4.c.a(mVar).getClass();
                }
            }
        }
        mVar.Z = viewGroup;
        mVar.z(layoutInflaterU, viewGroup, mVar.f22019b);
        mVar.f22017a = 2;
    }

    public final void f() {
        m mVarC;
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "movefrom CREATED: " + mVar);
        }
        boolean zIsChangingConfigurations = true;
        int i4 = 0;
        boolean z2 = mVar.H && !mVar.m();
        y2 y2Var = this.f21981b;
        if (z2) {
        }
        if (!z2) {
            f0 f0Var = (f0) y2Var.f946d;
            if (!((f0Var.f21963a.containsKey(mVar.f22025e) && f0Var.f21966d) ? f0Var.f21967e : true)) {
                String str = mVar.D;
                if (str != null && (mVarC = y2Var.c(str)) != null && mVarC.W) {
                    mVar.C = mVarC;
                }
                mVar.f22017a = 0;
                return;
            }
        }
        o oVar = mVar.O;
        if (oVar != null) {
            zIsChangingConfigurations = ((f0) y2Var.f946d).f21967e;
        } else {
            p pVar = oVar.f22037f;
            if (pVar != null) {
                zIsChangingConfigurations = true ^ pVar.isChangingConfigurations();
            }
        }
        if (z2 || zIsChangingConfigurations) {
            ((f0) y2Var.f946d).a(mVar);
        }
        mVar.P.k();
        mVar.h0.f(androidx.lifecycle.n.ON_DESTROY);
        mVar.f22017a = 0;
        mVar.Y = false;
        mVar.f22026e0 = false;
        mVar.r();
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onDestroy()");
        }
        this.f21980a.o(false);
        ArrayList arrayListF = y2Var.f();
        int size = arrayListF.size();
        while (i4 < size) {
            Object obj = arrayListF.get(i4);
            i4++;
            i0 i0Var = (i0) obj;
            if (i0Var != null) {
                m mVar2 = i0Var.f21982c;
                if (mVar.f22025e.equals(mVar2.D)) {
                    mVar2.C = mVar;
                    mVar2.D = null;
                }
            }
        }
        String str2 = mVar.D;
        if (str2 != null) {
            mVar.C = y2Var.c(str2);
        }
        y2Var.l(this);
    }

    public final void g() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + mVar);
        }
        ViewGroup viewGroup = mVar.Z;
        mVar.P.t(1);
        mVar.f22017a = 1;
        mVar.Y = false;
        mVar.s();
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onDestroyView()");
        }
        g1 store = mVar.getViewModelStore();
        kotlin.jvm.internal.m.f(store, "store");
        l4.a defaultCreationExtras = l4.a.f26537b;
        kotlin.jvm.internal.m.f(defaultCreationExtras, "defaultCreationExtras");
        x0 x0Var = new x0(store, o4.b.f28537c, defaultCreationExtras);
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(o4.b.class);
        String strB = fVarA.b();
        if (strB == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        q.v vVar = ((o4.b) x0Var.p(fVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB))).f28538a;
        int iG = vVar.g();
        for (int i4 = 0; i4 < iG; i4++) {
            ((o4.a) vVar.h(i4)).j();
        }
        mVar.L = false;
        this.f21980a.x(false);
        mVar.Z = null;
        mVar.f22029i0.i(null);
        mVar.J = false;
    }

    public final void h() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + mVar);
        }
        mVar.f22017a = -1;
        mVar.Y = false;
        mVar.t();
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onDetach()");
        }
        c0 c0Var = mVar.P;
        if (!c0Var.G) {
            c0Var.k();
            mVar.P = new c0();
        }
        this.f21980a.p(false);
        mVar.f22017a = -1;
        mVar.O = null;
        mVar.Q = null;
        mVar.N = null;
        if (!mVar.H || mVar.m()) {
            f0 f0Var = (f0) this.f21981b.f946d;
            if (!((f0Var.f21963a.containsKey(mVar.f22025e) && f0Var.f21966d) ? f0Var.f21967e : true)) {
                return;
            }
        }
        if (c0.G(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + mVar);
        }
        mVar.k();
    }

    public final void i() {
        m mVar = this.f21982c;
        if (mVar.I && mVar.J && !mVar.L) {
            if (c0.G(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + mVar);
            }
            mVar.z(mVar.u(mVar.f22019b), null, mVar.f22019b);
        }
    }

    public final void j() {
        y2 y2Var = this.f21981b;
        boolean z2 = this.f21983d;
        m mVar = this.f21982c;
        if (z2) {
            if (c0.G(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + mVar);
                return;
            }
            return;
        }
        try {
            this.f21983d = true;
            boolean z8 = false;
            while (true) {
                int iC = c();
                int i4 = mVar.f22017a;
                if (iC == i4) {
                    if (!z8 && i4 == -1 && mVar.H && !mVar.m()) {
                        if (c0.G(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + mVar);
                        }
                        ((f0) y2Var.f946d).a(mVar);
                        y2Var.l(this);
                        if (c0.G(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + mVar);
                        }
                        mVar.k();
                    }
                    if (mVar.f22024d0) {
                        c0 c0Var = mVar.N;
                        if (c0Var != null && mVar.G && c0.H(mVar)) {
                            c0Var.D = true;
                        }
                        mVar.f22024d0 = false;
                        mVar.P.n();
                    }
                    return;
                }
                if (iC <= i4) {
                    switch (i4 - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            mVar.f22017a = 1;
                            break;
                        case 2:
                            mVar.J = false;
                            mVar.f22017a = 2;
                            break;
                        case 3:
                            if (c0.G(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + mVar);
                            }
                            mVar.f22017a = 3;
                            break;
                        case 4:
                            o();
                            break;
                        case 5:
                            mVar.f22017a = 5;
                            break;
                        case 6:
                            k();
                            break;
                    }
                } else {
                    switch (i4 + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            mVar.f22017a = 4;
                            break;
                        case 5:
                            n();
                            break;
                        case 6:
                            mVar.f22017a = 6;
                            break;
                        case 7:
                            m();
                            break;
                    }
                }
                z8 = true;
            }
        } finally {
            this.f21983d = false;
        }
    }

    public final void k() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "movefrom RESUMED: " + mVar);
        }
        mVar.P.t(5);
        mVar.h0.f(androidx.lifecycle.n.ON_PAUSE);
        mVar.f22017a = 6;
        mVar.Y = true;
        this.f21980a.q(mVar, false);
    }

    public final void l(ClassLoader classLoader) {
        m mVar = this.f21982c;
        Bundle bundle = mVar.f22019b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        mVar.f22021c = mVar.f22019b.getSparseParcelableArray("android:view_state");
        mVar.f22023d = mVar.f22019b.getBundle("android:view_registry_state");
        String string = mVar.f22019b.getString("android:target_state");
        mVar.D = string;
        if (string != null) {
            mVar.E = mVar.f22019b.getInt("android:target_req_state", 0);
        }
        boolean z2 = mVar.f22019b.getBoolean("android:user_visible_hint", true);
        mVar.f22020b0 = z2;
        if (z2) {
            return;
        }
        mVar.f22018a0 = true;
    }

    public final void m() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "moveto RESUMED: " + mVar);
        }
        l lVar = mVar.f22022c0;
        View view = lVar == null ? null : lVar.f22015i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        mVar.f().f22015i = null;
        mVar.P.M();
        mVar.P.y(true);
        mVar.f22017a = 7;
        mVar.Y = false;
        mVar.v();
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onResume()");
        }
        mVar.h0.f(androidx.lifecycle.n.ON_RESUME);
        c0 c0Var = mVar.P;
        c0Var.E = false;
        c0Var.F = false;
        c0Var.L.f21968f = false;
        c0Var.t(7);
        this.f21980a.t(mVar, false);
        mVar.f22019b = null;
        mVar.f22021c = null;
        mVar.f22023d = null;
    }

    public final void n() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "moveto STARTED: " + mVar);
        }
        mVar.P.M();
        mVar.P.y(true);
        mVar.f22017a = 5;
        mVar.Y = false;
        mVar.x();
        if (!mVar.Y) {
            throw new m0("Fragment " + mVar + " did not call through to super.onStart()");
        }
        mVar.h0.f(androidx.lifecycle.n.ON_START);
        c0 c0Var = mVar.P;
        c0Var.E = false;
        c0Var.F = false;
        c0Var.L.f21968f = false;
        c0Var.t(5);
        this.f21980a.v(false);
    }

    public final void o() {
        boolean zG = c0.G(3);
        m mVar = this.f21982c;
        if (zG) {
            Log.d("FragmentManager", "movefrom STARTED: " + mVar);
        }
        c0 c0Var = mVar.P;
        c0Var.F = true;
        c0Var.L.f21968f = true;
        c0Var.t(4);
        mVar.h0.f(androidx.lifecycle.n.ON_STOP);
        mVar.f22017a = 4;
        mVar.Y = false;
        mVar.y();
        if (mVar.Y) {
            this.f21980a.w(false);
            return;
        }
        throw new m0("Fragment " + mVar + " did not call through to super.onStop()");
    }

    public i0(j7 j7Var, y2 y2Var, ClassLoader classLoader, v vVar, h0 h0Var) {
        this.f21980a = j7Var;
        this.f21981b = y2Var;
        m mVarA = vVar.a(h0Var.f21972a);
        Bundle bundle = h0Var.F;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        c0 c0Var = mVarA.N;
        if (c0Var != null && (c0Var.E || c0Var.F)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        mVarA.f22027f = bundle;
        mVarA.f22025e = h0Var.f21973b;
        mVarA.I = h0Var.f21974c;
        mVarA.K = true;
        mVarA.R = h0Var.f21975d;
        mVarA.S = h0Var.f21976e;
        mVarA.T = h0Var.f21977f;
        mVarA.W = h0Var.C;
        mVarA.H = h0Var.D;
        mVarA.V = h0Var.E;
        mVarA.U = h0Var.G;
        mVarA.g0 = androidx.lifecycle.o.values()[h0Var.H];
        Bundle bundle2 = h0Var.I;
        if (bundle2 != null) {
            mVarA.f22019b = bundle2;
        } else {
            mVarA.f22019b = new Bundle();
        }
        this.f21982c = mVarA;
        if (c0.G(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + mVarA);
        }
    }

    public i0(j7 j7Var, y2 y2Var, m mVar, h0 h0Var) {
        this.f21980a = j7Var;
        this.f21981b = y2Var;
        this.f21982c = mVar;
        mVar.f22021c = null;
        mVar.f22023d = null;
        mVar.M = 0;
        mVar.J = false;
        mVar.G = false;
        m mVar2 = mVar.C;
        mVar.D = mVar2 != null ? mVar2.f22025e : null;
        mVar.C = null;
        Bundle bundle = h0Var.I;
        if (bundle != null) {
            mVar.f22019b = bundle;
        } else {
            mVar.f22019b = new Bundle();
        }
    }
}
