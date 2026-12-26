package g4;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.b1;
import androidx.lifecycle.c1;
import androidx.lifecycle.g1;
import androidx.lifecycle.h1;
import androidx.lifecycle.t0;
import androidx.lifecycle.w0;
import cf.pj;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.v, h1, androidx.lifecycle.j, f5.h {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final Object f22016n0 = new Object();
    public m C;
    public int E;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public c0 N;
    public o O;
    public m Q;
    public int R;
    public int S;
    public String T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean Y;
    public ViewGroup Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f22018a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f22019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray f22021c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public l f22022c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f22023d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f22024d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f22026e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bundle f22027f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f22028f0;
    public androidx.lifecycle.o g0;
    public androidx.lifecycle.x h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.lifecycle.e0 f22029i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public w0 f22030j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public f5.g f22031k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final ArrayList f22032l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final k f22033m0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22017a = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f22025e = UUID.randomUUID().toString();
    public String D = null;
    public Boolean F = null;
    public c0 P = new c0();
    public final boolean X = true;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f22020b0 = true;

    public m() {
        new androidx.lifecycle.a0(this, 10);
        this.g0 = androidx.lifecycle.o.f1482e;
        this.f22029i0 = new androidx.lifecycle.e0();
        new AtomicInteger();
        this.f22032l0 = new ArrayList();
        this.f22033m0 = new k(this);
        j();
    }

    public final Context A() {
        o oVar = this.O;
        p pVar = oVar == null ? null : oVar.f22037f;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final void B(int i4, int i10, int i11, int i12) {
        if (this.f22022c0 == null && i4 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            return;
        }
        f().f22008b = i4;
        f().f22009c = i10;
        f().f22010d = i11;
        f().f22011e = i12;
    }

    public pj d() {
        return new i(this);
    }

    public void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.R));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.S));
        printWriter.print(" mTag=");
        printWriter.println(this.T);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f22017a);
        printWriter.print(" mWho=");
        printWriter.print(this.f22025e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.M);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.G);
        printWriter.print(" mRemoving=");
        printWriter.print(this.H);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.I);
        printWriter.print(" mInLayout=");
        printWriter.println(this.J);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.U);
        printWriter.print(" mDetached=");
        printWriter.print(this.V);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.X);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.W);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f22020b0);
        if (this.N != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.N);
        }
        if (this.O != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.O);
        }
        if (this.Q != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.Q);
        }
        if (this.f22027f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f22027f);
        }
        if (this.f22019b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f22019b);
        }
        if (this.f22021c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f22021c);
        }
        if (this.f22023d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f22023d);
        }
        m mVarC = this.C;
        if (mVarC == null) {
            c0 c0Var = this.N;
            mVarC = (c0Var == null || (str2 = this.D) == null) ? null : c0Var.f21927c.c(str2);
        }
        if (mVarC != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(mVarC);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.E);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        l lVar = this.f22022c0;
        printWriter.println(lVar == null ? false : lVar.f22007a);
        l lVar2 = this.f22022c0;
        if ((lVar2 == null ? 0 : lVar2.f22008b) != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            l lVar3 = this.f22022c0;
            printWriter.println(lVar3 == null ? 0 : lVar3.f22008b);
        }
        l lVar4 = this.f22022c0;
        if ((lVar4 == null ? 0 : lVar4.f22009c) != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            l lVar5 = this.f22022c0;
            printWriter.println(lVar5 == null ? 0 : lVar5.f22009c);
        }
        l lVar6 = this.f22022c0;
        if ((lVar6 == null ? 0 : lVar6.f22010d) != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            l lVar7 = this.f22022c0;
            printWriter.println(lVar7 == null ? 0 : lVar7.f22010d);
        }
        l lVar8 = this.f22022c0;
        if ((lVar8 == null ? 0 : lVar8.f22011e) != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            l lVar9 = this.f22022c0;
            printWriter.println(lVar9 != null ? lVar9.f22011e : 0);
        }
        if (this.Z != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.Z);
        }
        o oVar = this.O;
        if ((oVar != null ? oVar.f22037f : null) != null) {
            new j7(this, getViewModelStore()).y(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.P + ":");
        this.P.v(l.c.y(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final l f() {
        if (this.f22022c0 == null) {
            l lVar = new l();
            Object obj = f22016n0;
            lVar.f22012f = obj;
            lVar.f22013g = obj;
            lVar.f22014h = obj;
            lVar.f22015i = null;
            this.f22022c0 = lVar;
        }
        return this.f22022c0;
    }

    public final c0 g() {
        if (this.O != null) {
            return this.P;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    @Override // androidx.lifecycle.j
    public final l4.c getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = A().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && c0.G(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + A().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        l4.d dVar = new l4.d(0);
        LinkedHashMap linkedHashMap = dVar.f26538a;
        if (application != null) {
            linkedHashMap.put(b1.f1428d, application);
        }
        linkedHashMap.put(t0.f1501a, this);
        linkedHashMap.put(t0.f1502b, this);
        Bundle bundle = this.f22027f;
        if (bundle != null) {
            linkedHashMap.put(t0.f1503c, bundle);
        }
        return dVar;
    }

    @Override // androidx.lifecycle.j
    public final c1 getDefaultViewModelProviderFactory() {
        Application application;
        if (this.N == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f22030j0 == null) {
            Context applicationContext = A().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && c0.G(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + A().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f22030j0 = new w0(application, this, this.f22027f);
        }
        return this.f22030j0;
    }

    @Override // androidx.lifecycle.v
    public final androidx.lifecycle.p getLifecycle() {
        return this.h0;
    }

    @Override // f5.h
    public final f5.f getSavedStateRegistry() {
        return this.f22031k0.f21603b;
    }

    @Override // androidx.lifecycle.h1
    public final g1 getViewModelStore() {
        if (this.N == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (h() == 1) {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        HashMap map = this.N.L.f21965c;
        g1 g1Var = (g1) map.get(this.f22025e);
        if (g1Var != null) {
            return g1Var;
        }
        g1 g1Var2 = new g1();
        map.put(this.f22025e, g1Var2);
        return g1Var2;
    }

    public final int h() {
        androidx.lifecycle.o oVar = this.g0;
        return (oVar == androidx.lifecycle.o.f1479b || this.Q == null) ? oVar.ordinal() : Math.min(oVar.ordinal(), this.Q.h());
    }

    public final c0 i() {
        c0 c0Var = this.N;
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    public final void j() {
        this.h0 = new androidx.lifecycle.x(this);
        this.f22031k0 = new f5.g(this);
        this.f22030j0 = null;
        ArrayList arrayList = this.f22032l0;
        k kVar = this.f22033m0;
        if (arrayList.contains(kVar)) {
            return;
        }
        if (this.f22017a < 0) {
            arrayList.add(kVar);
            return;
        }
        m mVar = kVar.f22006a;
        mVar.f22031k0.a();
        t0.e(mVar);
    }

    public final void k() {
        j();
        this.f22028f0 = this.f22025e;
        this.f22025e = UUID.randomUUID().toString();
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        this.M = 0;
        this.N = null;
        this.P = new c0();
        this.O = null;
        this.R = 0;
        this.S = 0;
        this.T = null;
        this.U = false;
        this.V = false;
    }

    public final boolean l() {
        if (this.U) {
            return true;
        }
        c0 c0Var = this.N;
        if (c0Var != null) {
            m mVar = this.Q;
            c0Var.getClass();
            if (mVar == null ? false : mVar.l()) {
                return true;
            }
        }
        return false;
    }

    public final boolean m() {
        return this.M > 0;
    }

    public void n() {
        this.Y = true;
    }

    public void o(int i4, int i10, Intent intent) {
        if (c0.G(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i4 + " resultCode: " + i10 + " data: " + intent);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.Y = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        o oVar = this.O;
        p pVar = oVar == null ? null : oVar.f22036e;
        if (pVar != null) {
            pVar.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.Y = true;
    }

    public void p(Context context) {
        this.Y = true;
        o oVar = this.O;
        if ((oVar == null ? null : oVar.f22036e) != null) {
            this.Y = true;
        }
    }

    public abstract void q(Bundle bundle);

    public void r() {
        this.Y = true;
    }

    public void s() {
        this.Y = true;
    }

    public final void startActivityForResult(Intent intent, int i4) throws Exception {
        if (this.O == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        c0 c0VarI = i();
        if (c0VarI.f21949z == null) {
            o oVar = c0VarI.f21943t;
            if (i4 == -1) {
                oVar.f22037f.startActivity(intent, null);
                return;
            } else {
                oVar.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        }
        String str = this.f22025e;
        z zVar = new z();
        zVar.f22056a = str;
        zVar.f22057b = i4;
        c0VarI.C.addLast(zVar);
        c0VarI.f21949z.a(intent);
    }

    public void t() {
        this.Y = true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} (");
        sb2.append(this.f22025e);
        if (this.R != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.R));
        }
        if (this.T != null) {
            sb2.append(" tag=");
            sb2.append(this.T);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public LayoutInflater u(Bundle bundle) {
        o oVar = this.O;
        if (oVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        p pVar = oVar.E;
        LayoutInflater layoutInflaterCloneInContext = pVar.getLayoutInflater().cloneInContext(pVar);
        layoutInflaterCloneInContext.setFactory2(this.P.f21930f);
        return layoutInflaterCloneInContext;
    }

    public void v() {
        this.Y = true;
    }

    public abstract void w(Bundle bundle);

    public abstract void x();

    public abstract void y();

    public void z(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.P.M();
        this.L = true;
        getViewModelStore();
    }
}
