package g4;

import af.y2;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.g1;
import androidx.lifecycle.p0;
import bf.x0;
import cf.pj;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.eo1;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    public g.h A;
    public g.h B;
    public ArrayDeque C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public ArrayList J;
    public ArrayList K;
    public f0 L;
    public final androidx.lifecycle.a0 M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21926b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f21928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f21929e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d.a0 f21931g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j7 f21935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList f21936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t f21937n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f21938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final t f21939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final t f21940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final u f21941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f21942s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o f21943t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public pj f21944u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public m f21945v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public m f21946w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final v f21947x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final oc.b f21948y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public g.h f21949z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21925a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y2 f21927c = new y2(9);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f21930f = new r(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d.b0 f21932h = new d.b0(this, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f21933i = new AtomicInteger();
    public final Map j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f21934k = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v12, types: [g4.t] */
    /* JADX WARN: Type inference failed for: r0v13, types: [g4.t] */
    /* JADX WARN: Type inference failed for: r0v14, types: [g4.t] */
    /* JADX WARN: Type inference failed for: r0v15, types: [g4.t] */
    public c0() {
        Collections.synchronizedMap(new HashMap());
        this.f21935l = new j7(this);
        this.f21936m = new CopyOnWriteArrayList();
        final int i4 = 0;
        this.f21937n = new d3.a(this) { // from class: g4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c0 f22050b;

            {
                this.f22050b = this;
            }

            @Override // d3.a
            public final void accept(Object obj) {
                switch (i4) {
                    case 0:
                        c0 c0Var = this.f22050b;
                        if (c0Var.I()) {
                            c0Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c0 c0Var2 = this.f22050b;
                        if (c0Var2.I() && num.intValue() == 80) {
                            c0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        t2.g gVar = (t2.g) obj;
                        c0 c0Var3 = this.f22050b;
                        if (c0Var3.I()) {
                            boolean z2 = gVar.f32761a;
                            c0Var3.m(false);
                        }
                        break;
                    default:
                        t2.u uVar = (t2.u) obj;
                        c0 c0Var4 = this.f22050b;
                        if (c0Var4.I()) {
                            boolean z8 = uVar.f32814a;
                            c0Var4.r(false);
                        }
                        break;
                }
            }
        };
        final int i10 = 1;
        this.f21938o = new d3.a(this) { // from class: g4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c0 f22050b;

            {
                this.f22050b = this;
            }

            @Override // d3.a
            public final void accept(Object obj) {
                switch (i10) {
                    case 0:
                        c0 c0Var = this.f22050b;
                        if (c0Var.I()) {
                            c0Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c0 c0Var2 = this.f22050b;
                        if (c0Var2.I() && num.intValue() == 80) {
                            c0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        t2.g gVar = (t2.g) obj;
                        c0 c0Var3 = this.f22050b;
                        if (c0Var3.I()) {
                            boolean z2 = gVar.f32761a;
                            c0Var3.m(false);
                        }
                        break;
                    default:
                        t2.u uVar = (t2.u) obj;
                        c0 c0Var4 = this.f22050b;
                        if (c0Var4.I()) {
                            boolean z8 = uVar.f32814a;
                            c0Var4.r(false);
                        }
                        break;
                }
            }
        };
        final int i11 = 2;
        this.f21939p = new d3.a(this) { // from class: g4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c0 f22050b;

            {
                this.f22050b = this;
            }

            @Override // d3.a
            public final void accept(Object obj) {
                switch (i11) {
                    case 0:
                        c0 c0Var = this.f22050b;
                        if (c0Var.I()) {
                            c0Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c0 c0Var2 = this.f22050b;
                        if (c0Var2.I() && num.intValue() == 80) {
                            c0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        t2.g gVar = (t2.g) obj;
                        c0 c0Var3 = this.f22050b;
                        if (c0Var3.I()) {
                            boolean z2 = gVar.f32761a;
                            c0Var3.m(false);
                        }
                        break;
                    default:
                        t2.u uVar = (t2.u) obj;
                        c0 c0Var4 = this.f22050b;
                        if (c0Var4.I()) {
                            boolean z8 = uVar.f32814a;
                            c0Var4.r(false);
                        }
                        break;
                }
            }
        };
        final int i12 = 3;
        this.f21940q = new d3.a(this) { // from class: g4.t

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c0 f22050b;

            {
                this.f22050b = this;
            }

            @Override // d3.a
            public final void accept(Object obj) {
                switch (i12) {
                    case 0:
                        c0 c0Var = this.f22050b;
                        if (c0Var.I()) {
                            c0Var.h(false);
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        c0 c0Var2 = this.f22050b;
                        if (c0Var2.I() && num.intValue() == 80) {
                            c0Var2.l(false);
                            break;
                        }
                        break;
                    case 2:
                        t2.g gVar = (t2.g) obj;
                        c0 c0Var3 = this.f22050b;
                        if (c0Var3.I()) {
                            boolean z2 = gVar.f32761a;
                            c0Var3.m(false);
                        }
                        break;
                    default:
                        t2.u uVar = (t2.u) obj;
                        c0 c0Var4 = this.f22050b;
                        if (c0Var4.I()) {
                            boolean z8 = uVar.f32814a;
                            c0Var4.r(false);
                        }
                        break;
                }
            }
        };
        this.f21941r = new u(this);
        this.f21942s = -1;
        this.f21947x = new v(this);
        this.f21948y = new oc.b(20);
        this.C = new ArrayDeque();
        this.M = new androidx.lifecycle.a0(this, 11);
    }

    public static boolean G(int i4) {
        return Log.isLoggable("FragmentManager", i4);
    }

    public static boolean H(m mVar) {
        mVar.getClass();
        ArrayList arrayListG = mVar.P.f21927c.g();
        int size = arrayListG.size();
        boolean zH = false;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListG.get(i4);
            i4++;
            m mVar2 = (m) obj;
            if (mVar2 != null) {
                zH = H(mVar2);
            }
            if (zH) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(m mVar) {
        if (mVar == null) {
            return true;
        }
        if (mVar.X) {
            return mVar.N == null || J(mVar.Q);
        }
        return false;
    }

    public static boolean K(m mVar) {
        if (mVar == null) {
            return true;
        }
        c0 c0Var = mVar.N;
        return mVar.equals(c0Var.f21946w) && K(c0Var.f21945v);
    }

    public static void Y(m mVar) {
        if (G(2)) {
            Log.v("FragmentManager", "show: " + mVar);
        }
        if (mVar.U) {
            mVar.U = false;
            mVar.f22024d0 = !mVar.f22024d0;
        }
    }

    public final m A(int i4) {
        y2 y2Var = this.f21927c;
        ArrayList arrayList = (ArrayList) y2Var.f943a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m mVar = (m) arrayList.get(size);
            if (mVar != null && mVar.R == i4) {
                return mVar;
            }
        }
        for (i0 i0Var : ((HashMap) y2Var.f944b).values()) {
            if (i0Var != null) {
                m mVar2 = i0Var.f21982c;
                if (mVar2.R == i4) {
                    return mVar2;
                }
            }
        }
        return null;
    }

    public final m B(String str) {
        y2 y2Var = this.f21927c;
        ArrayList arrayList = (ArrayList) y2Var.f943a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m mVar = (m) arrayList.get(size);
            if (mVar != null && str.equals(mVar.T)) {
                return mVar;
            }
        }
        for (i0 i0Var : ((HashMap) y2Var.f944b).values()) {
            if (i0Var != null) {
                m mVar2 = i0Var.f21982c;
                if (str.equals(mVar2.T)) {
                    return mVar2;
                }
            }
        }
        return null;
    }

    public final ViewGroup C(m mVar) {
        ViewGroup viewGroup = mVar.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (mVar.S <= 0 || !this.f21944u.s()) {
            return null;
        }
        View viewR = this.f21944u.r(mVar.S);
        if (viewR instanceof ViewGroup) {
            return (ViewGroup) viewR;
        }
        return null;
    }

    public final v D() {
        m mVar = this.f21945v;
        return mVar != null ? mVar.N.D() : this.f21947x;
    }

    public final oc.b E() {
        m mVar = this.f21945v;
        return mVar != null ? mVar.N.E() : this.f21948y;
    }

    public final void F(m mVar) {
        if (G(2)) {
            Log.v("FragmentManager", "hide: " + mVar);
        }
        if (mVar.U) {
            return;
        }
        mVar.U = true;
        mVar.f22024d0 = true ^ mVar.f22024d0;
        X(mVar);
    }

    public final boolean I() {
        m mVar = this.f21945v;
        if (mVar == null) {
            return true;
        }
        return mVar.O != null && mVar.G && mVar.i().I();
    }

    public final void L(int i4, boolean z2) {
        o oVar;
        if (this.f21943t == null && i4 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z2 || i4 != this.f21942s) {
            this.f21942s = i4;
            y2 y2Var = this.f21927c;
            HashMap map = (HashMap) y2Var.f944b;
            ArrayList arrayList = (ArrayList) y2Var.f943a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                i0 i0Var = (i0) map.get(((m) obj).f22025e);
                if (i0Var != null) {
                    i0Var.j();
                }
            }
            for (i0 i0Var2 : map.values()) {
                if (i0Var2 != null) {
                    i0Var2.j();
                    m mVar = i0Var2.f21982c;
                    if (mVar.H && !mVar.m()) {
                        y2Var.l(i0Var2);
                    }
                }
            }
            Z();
            if (this.D && (oVar = this.f21943t) != null && this.f21942s == 7) {
                oVar.E.invalidateMenu();
                this.D = false;
            }
        }
    }

    public final void M() {
        if (this.f21943t == null) {
            return;
        }
        this.E = false;
        this.F = false;
        this.L.f21968f = false;
        for (m mVar : this.f21927c.h()) {
            if (mVar != null) {
                mVar.P.M();
            }
        }
    }

    public final boolean N() {
        y(false);
        x(true);
        m mVar = this.f21946w;
        if (mVar != null && mVar.g().N()) {
            return true;
        }
        boolean zO = O(this.I, this.J, -1, 0);
        if (zO) {
            this.f21926b = true;
            try {
                Q(this.I, this.J);
                d();
            } catch (Throwable th2) {
                d();
                throw th2;
            }
        }
        b0();
        u();
        ((HashMap) this.f21927c.f944b).values().removeAll(Collections.singleton(null));
        return zO;
    }

    public final boolean O(ArrayList arrayList, ArrayList arrayList2, int i4, int i10) {
        boolean z2 = (i10 & 1) != 0;
        ArrayList arrayList3 = this.f21928d;
        int size = -1;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            if (i4 < 0) {
                size = z2 ? 0 : this.f21928d.size() - 1;
            } else {
                int size2 = this.f21928d.size() - 1;
                while (size2 >= 0) {
                    a aVar = (a) this.f21928d.get(size2);
                    if (i4 >= 0 && i4 == aVar.f21914r) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z2) {
                    size = size2;
                    while (size > 0) {
                        a aVar2 = (a) this.f21928d.get(size - 1);
                        if (i4 < 0 || i4 != aVar2.f21914r) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.f21928d.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.f21928d.size() - 1; size3 >= size; size3--) {
            arrayList.add((a) this.f21928d.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void P(m mVar) {
        if (G(2)) {
            Log.v("FragmentManager", "remove: " + mVar + " nesting=" + mVar.M);
        }
        boolean zM = mVar.m();
        if (mVar.V && zM) {
            return;
        }
        y2 y2Var = this.f21927c;
        synchronized (((ArrayList) y2Var.f943a)) {
            ((ArrayList) y2Var.f943a).remove(mVar);
        }
        mVar.G = false;
        if (H(mVar)) {
            this.D = true;
        }
        mVar.H = true;
        X(mVar);
    }

    public final void Q(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i4 < size) {
            if (!((a) arrayList.get(i4)).f21911o) {
                if (i10 != i4) {
                    z(arrayList, arrayList2, i10, i4);
                }
                i10 = i4 + 1;
                if (((Boolean) arrayList2.get(i4)).booleanValue()) {
                    while (i10 < size && ((Boolean) arrayList2.get(i10)).booleanValue() && !((a) arrayList.get(i10)).f21911o) {
                        i10++;
                    }
                }
                z(arrayList, arrayList2, i4, i10);
                i4 = i10 - 1;
            }
            i4++;
        }
        if (i10 != size) {
            z(arrayList, arrayList2, i10, size);
        }
    }

    public final void R(Parcelable parcelable) {
        j7 j7Var;
        int i4;
        boolean z2;
        int i10;
        i0 i0Var;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f21943t.f22037f.getClassLoader());
                this.f21934k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f21943t.f22037f.getClassLoader());
                arrayList.add((h0) bundle.getParcelable("state"));
            }
        }
        y2 y2Var = this.f21927c;
        HashMap map = (HashMap) y2Var.f945c;
        HashMap map2 = (HashMap) y2Var.f944b;
        map.clear();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            h0 h0Var = (h0) obj;
            map.put(h0Var.f21973b, h0Var);
        }
        d0 d0Var = (d0) bundle3.getParcelable("state");
        if (d0Var == null) {
            return;
        }
        map2.clear();
        ArrayList arrayList2 = d0Var.f21950a;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (true) {
            j7Var = this.f21935l;
            i4 = 2;
            if (i12 >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i12);
            i12++;
            h0 h0Var2 = (h0) ((HashMap) y2Var.f945c).remove((String) obj2);
            if (h0Var2 != null) {
                m mVar = (m) this.L.f21963a.get(h0Var2.f21973b);
                if (mVar != null) {
                    if (G(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + mVar);
                    }
                    i0Var = new i0(j7Var, y2Var, mVar, h0Var2);
                } else {
                    i0Var = new i0(this.f21935l, this.f21927c, this.f21943t.f22037f.getClassLoader(), D(), h0Var2);
                }
                m mVar2 = i0Var.f21982c;
                mVar2.N = this;
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + mVar2.f22025e + "): " + mVar2);
                }
                i0Var.l(this.f21943t.f22037f.getClassLoader());
                y2Var.k(i0Var);
                i0Var.f21984e = this.f21942s;
            }
        }
        f0 f0Var = this.L;
        f0Var.getClass();
        ArrayList arrayList3 = new ArrayList(f0Var.f21963a.values());
        int size3 = arrayList3.size();
        int i13 = 0;
        while (true) {
            z2 = true;
            if (i13 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i13);
            i13++;
            m mVar3 = (m) obj3;
            if (map2.get(mVar3.f22025e) == null) {
                if (G(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + mVar3 + " that was not found in the set of active Fragments " + d0Var.f21950a);
                }
                this.L.c(mVar3);
                mVar3.N = this;
                i0 i0Var2 = new i0(j7Var, y2Var, mVar3);
                i0Var2.f21984e = 1;
                i0Var2.j();
                mVar3.H = true;
                i0Var2.j();
            }
        }
        ArrayList arrayList4 = d0Var.f21951b;
        ((ArrayList) y2Var.f943a).clear();
        if (arrayList4 != null) {
            int size4 = arrayList4.size();
            int i14 = 0;
            while (i14 < size4) {
                Object obj4 = arrayList4.get(i14);
                i14++;
                String str3 = (String) obj4;
                m mVarC = y2Var.c(str3);
                if (mVarC == null) {
                    throw new IllegalStateException(s.f0.o("No instantiated fragment for (", str3, ")"));
                }
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + mVarC);
                }
                y2Var.b(mVarC);
            }
        }
        if (d0Var.f21952c != null) {
            this.f21928d = new ArrayList(d0Var.f21952c.length);
            int i15 = 0;
            while (true) {
                b[] bVarArr = d0Var.f21952c;
                if (i15 >= bVarArr.length) {
                    break;
                }
                b bVar = bVarArr[i15];
                ArrayList arrayList5 = bVar.f21916b;
                a aVar = new a(this);
                int[] iArr = bVar.f21915a;
                int i16 = 0;
                int i17 = 0;
                while (i16 < iArr.length) {
                    j0 j0Var = new j0();
                    int i18 = i16 + 1;
                    int i19 = i4;
                    j0Var.f21997a = iArr[i16];
                    if (G(i19)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i17 + " base fragment #" + iArr[i18]);
                    }
                    j0Var.f22004h = androidx.lifecycle.o.values()[bVar.f21917c[i17]];
                    j0Var.f22005i = androidx.lifecycle.o.values()[bVar.f21918d[i17]];
                    int i20 = i16 + 2;
                    j0Var.f21999c = iArr[i18] != 0 ? z2 : false;
                    int i21 = iArr[i20];
                    j0Var.f22000d = i21;
                    int i22 = iArr[i16 + 3];
                    j0Var.f22001e = i22;
                    int i23 = i16 + 5;
                    int i24 = iArr[i16 + 4];
                    j0Var.f22002f = i24;
                    i16 += 6;
                    int[] iArr2 = iArr;
                    int i25 = iArr2[i23];
                    j0Var.f22003g = i25;
                    aVar.f21899b = i21;
                    aVar.f21900c = i22;
                    aVar.f21901d = i24;
                    aVar.f21902e = i25;
                    aVar.b(j0Var);
                    i17++;
                    i4 = i19;
                    iArr = iArr2;
                    z2 = true;
                }
                int i26 = i4;
                aVar.f21903f = bVar.f21919e;
                aVar.f21905h = bVar.f21920f;
                aVar.f21904g = true;
                aVar.f21906i = bVar.D;
                aVar.j = bVar.E;
                aVar.f21907k = bVar.F;
                aVar.f21908l = bVar.G;
                aVar.f21909m = bVar.H;
                aVar.f21910n = bVar.I;
                aVar.f21911o = bVar.J;
                aVar.f21914r = bVar.C;
                for (int i27 = 0; i27 < arrayList5.size(); i27++) {
                    String str4 = (String) arrayList5.get(i27);
                    if (str4 != null) {
                        ((j0) aVar.f21898a.get(i27)).f21998b = y2Var.c(str4);
                    }
                }
                aVar.c(1);
                if (G(i26)) {
                    StringBuilder sbD = x8.b.d("restoreAllState: back stack #", i15, " (index ");
                    sbD.append(aVar.f21914r);
                    sbD.append("): ");
                    sbD.append(aVar);
                    Log.v("FragmentManager", sbD.toString());
                    PrintWriter printWriter = new PrintWriter(new eo1());
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f21928d.add(aVar);
                i15++;
                i4 = i26;
                z2 = true;
            }
            i10 = 0;
        } else {
            i10 = 0;
            this.f21928d = null;
        }
        this.f21933i.set(d0Var.f21953d);
        String str5 = d0Var.f21954e;
        if (str5 != null) {
            m mVarC2 = y2Var.c(str5);
            this.f21946w = mVarC2;
            q(mVarC2);
        }
        ArrayList arrayList6 = d0Var.f21955f;
        if (arrayList6 != null) {
            while (i10 < arrayList6.size()) {
                this.j.put((String) arrayList6.get(i10), (c) d0Var.C.get(i10));
                i10++;
            }
        }
        this.C = new ArrayDeque(d0Var.D);
    }

    public final Bundle S() {
        int i4;
        ArrayList arrayList;
        b[] bVarArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it = e().iterator();
        while (true) {
            i4 = 0;
            if (!it.hasNext()) {
                break;
            }
            f fVar = (f) it.next();
            if (fVar.f21961e) {
                if (G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
                }
                fVar.f21961e = false;
                fVar.b();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((f) it2.next()).c();
        }
        y(true);
        this.E = true;
        this.L.f21968f = true;
        y2 y2Var = this.f21927c;
        y2Var.getClass();
        HashMap map = (HashMap) y2Var.f944b;
        ArrayList arrayList2 = new ArrayList(map.size());
        Iterator it3 = map.values().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            i0 i0Var = (i0) it3.next();
            if (i0Var != null) {
                m mVar = i0Var.f21982c;
                h0 h0Var = new h0(mVar);
                if (mVar.f22017a <= -1 || h0Var.I != null) {
                    h0Var.I = mVar.f22019b;
                } else {
                    Bundle bundle2 = new Bundle();
                    mVar.w(bundle2);
                    mVar.f22031k0.c(bundle2);
                    bundle2.putParcelable("android:support:fragments", mVar.P.S());
                    i0Var.f21980a.u(false);
                    Bundle bundle3 = bundle2.isEmpty() ? null : bundle2;
                    if (mVar.f22021c != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putSparseParcelableArray("android:view_state", mVar.f22021c);
                    }
                    if (mVar.f22023d != null) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBundle("android:view_registry_state", mVar.f22023d);
                    }
                    if (!mVar.f22020b0) {
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putBoolean("android:user_visible_hint", mVar.f22020b0);
                    }
                    h0Var.I = bundle3;
                    if (mVar.D != null) {
                        if (bundle3 == null) {
                            h0Var.I = new Bundle();
                        }
                        h0Var.I.putString("android:target_state", mVar.D);
                        int i10 = mVar.E;
                        if (i10 != 0) {
                            h0Var.I.putInt("android:target_req_state", i10);
                        }
                    }
                }
                arrayList2.add(mVar.f22025e);
                if (G(2)) {
                    Log.v("FragmentManager", "Saved state of " + mVar + ": " + mVar.f22019b);
                }
            }
        }
        y2 y2Var2 = this.f21927c;
        y2Var2.getClass();
        ArrayList arrayList3 = new ArrayList(((HashMap) y2Var2.f945c).values());
        if (!arrayList3.isEmpty()) {
            y2 y2Var3 = this.f21927c;
            synchronized (((ArrayList) y2Var3.f943a)) {
                try {
                    if (((ArrayList) y2Var3.f943a).isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(((ArrayList) y2Var3.f943a).size());
                        ArrayList arrayList4 = (ArrayList) y2Var3.f943a;
                        int size2 = arrayList4.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj = arrayList4.get(i11);
                            i11++;
                            m mVar2 = (m) obj;
                            arrayList.add(mVar2.f22025e);
                            if (G(2)) {
                                Log.v("FragmentManager", "saveAllState: adding fragment (" + mVar2.f22025e + "): " + mVar2);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ArrayList arrayList5 = this.f21928d;
            if (arrayList5 == null || (size = arrayList5.size()) <= 0) {
                bVarArr = null;
            } else {
                bVarArr = new b[size];
                for (int i12 = 0; i12 < size; i12++) {
                    bVarArr[i12] = new b((a) this.f21928d.get(i12));
                    if (G(2)) {
                        StringBuilder sbD = x8.b.d("saveAllState: adding back stack #", i12, ": ");
                        sbD.append(this.f21928d.get(i12));
                        Log.v("FragmentManager", sbD.toString());
                    }
                }
            }
            d0 d0Var = new d0();
            d0Var.f21954e = null;
            ArrayList arrayList6 = new ArrayList();
            d0Var.f21955f = arrayList6;
            ArrayList arrayList7 = new ArrayList();
            d0Var.C = arrayList7;
            d0Var.f21950a = arrayList2;
            d0Var.f21951b = arrayList;
            d0Var.f21952c = bVarArr;
            d0Var.f21953d = this.f21933i.get();
            m mVar3 = this.f21946w;
            if (mVar3 != null) {
                d0Var.f21954e = mVar3.f22025e;
            }
            arrayList6.addAll(this.j.keySet());
            arrayList7.addAll(this.j.values());
            d0Var.D = new ArrayList(this.C);
            bundle.putParcelable("state", d0Var);
            for (String str : this.f21934k.keySet()) {
                bundle.putBundle(l.c.h("result_", str), (Bundle) this.f21934k.get(str));
            }
            int size3 = arrayList3.size();
            while (i4 < size3) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                h0 h0Var2 = (h0) obj2;
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable("state", h0Var2);
                bundle.putBundle("fragment_" + h0Var2.f21973b, bundle4);
            }
        } else if (G(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    public final void T() {
        synchronized (this.f21925a) {
            try {
                if (this.f21925a.size() == 1) {
                    this.f21943t.C.removeCallbacks(this.M);
                    this.f21943t.C.post(this.M);
                    b0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void U(m mVar, boolean z2) {
        ViewGroup viewGroupC = C(mVar);
        if (viewGroupC == null || !(viewGroupC instanceof q)) {
            return;
        }
        ((q) viewGroupC).setDrawDisappearingViewsLast(!z2);
    }

    public final void V(m mVar, androidx.lifecycle.o oVar) {
        if (mVar.equals(this.f21927c.c(mVar.f22025e)) && (mVar.O == null || mVar.N == this)) {
            mVar.g0 = oVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void W(m mVar) {
        if (mVar != null) {
            if (!mVar.equals(this.f21927c.c(mVar.f22025e)) || (mVar.O != null && mVar.N != this)) {
                throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        m mVar2 = this.f21946w;
        this.f21946w = mVar;
        q(mVar2);
        q(this.f21946w);
    }

    public final void X(m mVar) {
        ViewGroup viewGroupC = C(mVar);
        if (viewGroupC != null) {
            l lVar = mVar.f22022c0;
            if ((lVar == null ? 0 : lVar.f22011e) + (lVar == null ? 0 : lVar.f22010d) + (lVar == null ? 0 : lVar.f22009c) + (lVar == null ? 0 : lVar.f22008b) > 0) {
                if (viewGroupC.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupC.setTag(R.id.visible_removing_fragment_view_tag, mVar);
                }
                m mVar2 = (m) viewGroupC.getTag(R.id.visible_removing_fragment_view_tag);
                l lVar2 = mVar.f22022c0;
                boolean z2 = lVar2 != null ? lVar2.f22007a : false;
                if (mVar2.f22022c0 == null) {
                    return;
                }
                mVar2.f().f22007a = z2;
            }
        }
    }

    public final void Z() {
        ArrayList arrayListF = this.f21927c.f();
        int size = arrayListF.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListF.get(i4);
            i4++;
            i0 i0Var = (i0) obj;
            m mVar = i0Var.f21982c;
            if (mVar.f22018a0) {
                if (this.f21926b) {
                    this.H = true;
                } else {
                    mVar.f22018a0 = false;
                    i0Var.j();
                }
            }
        }
    }

    public final i0 a(m mVar) {
        String str = mVar.f22028f0;
        if (str != null) {
            h4.c.c(mVar, str);
        }
        if (G(2)) {
            Log.v("FragmentManager", "add: " + mVar);
        }
        i0 i0VarF = f(mVar);
        mVar.N = this;
        y2 y2Var = this.f21927c;
        y2Var.k(i0VarF);
        if (!mVar.V) {
            y2Var.b(mVar);
            mVar.H = false;
            mVar.f22024d0 = false;
            if (H(mVar)) {
                this.D = true;
            }
        }
        return i0VarF;
    }

    public final void a0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new eo1());
        o oVar = this.f21943t;
        if (oVar == null) {
            try {
                v("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw illegalStateException;
            }
        }
        try {
            oVar.E.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw illegalStateException;
        }
    }

    public final void b(o oVar, pj pjVar, m mVar) {
        if (this.f21943t != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f21943t = oVar;
        this.f21944u = pjVar;
        this.f21945v = mVar;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21936m;
        if (mVar != null) {
            copyOnWriteArrayList.add(new w(mVar));
        } else if (oVar != null) {
            copyOnWriteArrayList.add(oVar);
        }
        if (this.f21945v != null) {
            b0();
        }
        if (oVar != null) {
            d.a0 onBackPressedDispatcher = oVar.E.getOnBackPressedDispatcher();
            this.f21931g = onBackPressedDispatcher;
            onBackPressedDispatcher.a(mVar != null ? mVar : oVar, this.f21932h);
        }
        if (mVar != null) {
            f0 f0Var = mVar.N.L;
            HashMap map = f0Var.f21964b;
            f0 f0Var2 = (f0) map.get(mVar.f22025e);
            if (f0Var2 == null) {
                f0Var2 = new f0(f0Var.f21966d);
                map.put(mVar.f22025e, f0Var2);
            }
            this.L = f0Var2;
        } else if (oVar != null) {
            g1 store = oVar.E.getViewModelStore();
            kotlin.jvm.internal.m.f(store, "store");
            l4.a defaultCreationExtras = l4.a.f26537b;
            kotlin.jvm.internal.m.f(defaultCreationExtras, "defaultCreationExtras");
            x0 x0Var = new x0(store, f0.f21962g, defaultCreationExtras);
            kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.d0.a(f0.class);
            String strB = fVarA.b();
            if (strB == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            this.L = (f0) x0Var.p(fVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        } else {
            this.L = new f0(false);
        }
        f0 f0Var3 = this.L;
        f0Var3.f21968f = this.E || this.F;
        this.f21927c.f946d = f0Var3;
        o oVar2 = this.f21943t;
        if (oVar2 != null && mVar == null) {
            f5.f savedStateRegistry = oVar2.E.getSavedStateRegistry();
            savedStateRegistry.c("android:support:fragments", new p0(this, 3));
            Bundle bundleA = savedStateRegistry.a("android:support:fragments");
            if (bundleA != null) {
                R(bundleA);
            }
        }
        o oVar3 = this.f21943t;
        if (oVar3 != null) {
            g.i activityResultRegistry = oVar3.E.getActivityResultRegistry();
            String strH = l.c.h("FragmentManager:", mVar != null ? l.c.n(new StringBuilder(), mVar.f22025e, ":") : "");
            this.f21949z = activityResultRegistry.c(l.c.y(strH, "StartActivityForResult"), new x(5), new xc.c(this, 12));
            this.A = activityResultRegistry.c(l.c.y(strH, "StartIntentSenderForResult"), new x(0), new q5.j(this, 16));
            this.B = activityResultRegistry.c(l.c.y(strH, "RequestPermissions"), new x(3), new r8.i(this));
        }
        o oVar4 = this.f21943t;
        if (oVar4 != null) {
            oVar4.E.addOnConfigurationChangedListener(this.f21937n);
        }
        o oVar5 = this.f21943t;
        if (oVar5 != null) {
            oVar5.E.addOnTrimMemoryListener(this.f21938o);
        }
        o oVar6 = this.f21943t;
        if (oVar6 != null) {
            oVar6.E.addOnMultiWindowModeChangedListener(this.f21939p);
        }
        o oVar7 = this.f21943t;
        if (oVar7 != null) {
            oVar7.E.addOnPictureInPictureModeChangedListener(this.f21940q);
        }
        o oVar8 = this.f21943t;
        if (oVar8 == null || mVar != null) {
            return;
        }
        oVar8.E.addMenuProvider(this.f21941r);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kg.a, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r1v10, types: [kg.a, kotlin.jvm.internal.k] */
    public final void b0() {
        synchronized (this.f21925a) {
            try {
                if (!this.f21925a.isEmpty()) {
                    d.b0 b0Var = this.f21932h;
                    b0Var.f18942a = true;
                    kotlin.jvm.internal.k r7 = b0Var.f18944c;
                    if (r7 != null) {
                        r7.invoke();
                    }
                    return;
                }
                d.b0 b0Var2 = this.f21932h;
                ArrayList arrayList = this.f21928d;
                b0Var2.f18942a = (arrayList != null ? arrayList.size() : 0) > 0 && K(this.f21945v);
                kotlin.jvm.internal.k r10 = b0Var2.f18944c;
                if (r10 != null) {
                    r10.invoke();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(m mVar) {
        if (G(2)) {
            Log.v("FragmentManager", "attach: " + mVar);
        }
        if (mVar.V) {
            mVar.V = false;
            if (mVar.G) {
                return;
            }
            this.f21927c.b(mVar);
            if (G(2)) {
                Log.v("FragmentManager", "add from attach: " + mVar);
            }
            if (H(mVar)) {
                this.D = true;
            }
        }
    }

    public final void d() {
        this.f21926b = false;
        this.J.clear();
        this.I.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList arrayListF = this.f21927c.f();
        int size = arrayListF.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListF.get(i4);
            i4++;
            ViewGroup viewGroup = ((i0) obj).f21982c.Z;
            if (viewGroup != null) {
                hashSet.add(f.d(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final i0 f(m mVar) {
        String str = mVar.f22025e;
        y2 y2Var = this.f21927c;
        i0 i0Var = (i0) ((HashMap) y2Var.f944b).get(str);
        if (i0Var != null) {
            return i0Var;
        }
        i0 i0Var2 = new i0(this.f21935l, y2Var, mVar);
        i0Var2.l(this.f21943t.f22037f.getClassLoader());
        i0Var2.f21984e = this.f21942s;
        return i0Var2;
    }

    public final void g(m mVar) {
        if (G(2)) {
            Log.v("FragmentManager", "detach: " + mVar);
        }
        if (mVar.V) {
            return;
        }
        mVar.V = true;
        if (mVar.G) {
            if (G(2)) {
                Log.v("FragmentManager", "remove from detach: " + mVar);
            }
            y2 y2Var = this.f21927c;
            synchronized (((ArrayList) y2Var.f943a)) {
                ((ArrayList) y2Var.f943a).remove(mVar);
            }
            mVar.G = false;
            if (H(mVar)) {
                this.D = true;
            }
            X(mVar);
        }
    }

    public final void h(boolean z2) {
        if (z2 && this.f21943t != null) {
            a0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (m mVar : this.f21927c.h()) {
            if (mVar != null) {
                mVar.Y = true;
                if (z2) {
                    mVar.P.h(true);
                }
            }
        }
    }

    public final boolean i() {
        if (this.f21942s < 1) {
            return false;
        }
        for (m mVar : this.f21927c.h()) {
            if (mVar != null) {
                if (!mVar.U ? mVar.P.i() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j() {
        if (this.f21942s < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z2 = false;
        for (m mVar : this.f21927c.h()) {
            if (mVar != null && J(mVar)) {
                if (!mVar.U ? mVar.P.j() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVar);
                    z2 = true;
                }
            }
        }
        if (this.f21929e != null) {
            for (int i4 = 0; i4 < this.f21929e.size(); i4++) {
                m mVar2 = (m) this.f21929e.get(i4);
                if (arrayList == null || !arrayList.contains(mVar2)) {
                    mVar2.getClass();
                }
            }
        }
        this.f21929e = arrayList;
        return z2;
    }

    public final void k() {
        boolean zIsChangingConfigurations = true;
        this.G = true;
        y(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((f) it.next()).c();
        }
        o oVar = this.f21943t;
        y2 y2Var = this.f21927c;
        if (oVar != null) {
            zIsChangingConfigurations = ((f0) y2Var.f946d).f21967e;
        } else {
            p pVar = oVar.f22037f;
            if (pVar != null) {
                zIsChangingConfigurations = true ^ pVar.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it2 = this.j.values().iterator();
            while (it2.hasNext()) {
                ArrayList arrayList = ((c) it2.next()).f21923a;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    String str = (String) obj;
                    f0 f0Var = (f0) y2Var.f946d;
                    f0Var.getClass();
                    if (G(3)) {
                        Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
                    }
                    f0Var.b(str);
                }
            }
        }
        t(-1);
        o oVar2 = this.f21943t;
        if (oVar2 != null) {
            oVar2.E.removeOnTrimMemoryListener(this.f21938o);
        }
        o oVar3 = this.f21943t;
        if (oVar3 != null) {
            oVar3.E.removeOnConfigurationChangedListener(this.f21937n);
        }
        o oVar4 = this.f21943t;
        if (oVar4 != null) {
            oVar4.E.removeOnMultiWindowModeChangedListener(this.f21939p);
        }
        o oVar5 = this.f21943t;
        if (oVar5 != null) {
            oVar5.E.removeOnPictureInPictureModeChangedListener(this.f21940q);
        }
        o oVar6 = this.f21943t;
        if (oVar6 != null && this.f21945v == null) {
            oVar6.E.removeMenuProvider(this.f21941r);
        }
        this.f21943t = null;
        this.f21944u = null;
        this.f21945v = null;
        if (this.f21931g != null) {
            Iterator it3 = this.f21932h.f18943b.iterator();
            while (it3.hasNext()) {
                ((d.c) it3.next()).cancel();
            }
            this.f21931g = null;
        }
        g.h hVar = this.f21949z;
        if (hVar != null) {
            hVar.b();
            this.A.b();
            this.B.b();
        }
    }

    public final void l(boolean z2) {
        if (z2 && this.f21943t != null) {
            a0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (m mVar : this.f21927c.h()) {
            if (mVar != null) {
                mVar.Y = true;
                if (z2) {
                    mVar.P.l(true);
                }
            }
        }
    }

    public final void m(boolean z2) {
        if (z2 && this.f21943t != null) {
            a0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (m mVar : this.f21927c.h()) {
            if (mVar != null && z2) {
                mVar.P.m(true);
            }
        }
    }

    public final void n() {
        ArrayList arrayListG = this.f21927c.g();
        int size = arrayListG.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListG.get(i4);
            i4++;
            m mVar = (m) obj;
            if (mVar != null) {
                mVar.l();
                mVar.P.n();
            }
        }
    }

    public final boolean o() {
        if (this.f21942s >= 1) {
            for (m mVar : this.f21927c.h()) {
                if (mVar != null) {
                    if (!mVar.U ? mVar.P.o() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void p() {
        if (this.f21942s < 1) {
            return;
        }
        for (m mVar : this.f21927c.h()) {
            if (mVar != null && !mVar.U) {
                mVar.P.p();
            }
        }
    }

    public final void q(m mVar) {
        if (mVar != null) {
            if (mVar.equals(this.f21927c.c(mVar.f22025e))) {
                mVar.N.getClass();
                boolean zK = K(mVar);
                Boolean bool = mVar.F;
                if (bool == null || bool.booleanValue() != zK) {
                    mVar.F = Boolean.valueOf(zK);
                    c0 c0Var = mVar.P;
                    c0Var.b0();
                    c0Var.q(c0Var.f21946w);
                }
            }
        }
    }

    public final void r(boolean z2) {
        if (z2 && this.f21943t != null) {
            a0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (m mVar : this.f21927c.h()) {
            if (mVar != null && z2) {
                mVar.P.r(true);
            }
        }
    }

    public final boolean s() {
        if (this.f21942s < 1) {
            return false;
        }
        boolean z2 = false;
        for (m mVar : this.f21927c.h()) {
            if (mVar != null && J(mVar)) {
                if (!mVar.U ? mVar.P.s() : false) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void t(int i4) {
        try {
            this.f21926b = true;
            for (i0 i0Var : ((HashMap) this.f21927c.f944b).values()) {
                if (i0Var != null) {
                    i0Var.f21984e = i4;
                }
            }
            L(i4, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((f) it.next()).c();
            }
            this.f21926b = false;
            y(true);
        } catch (Throwable th2) {
            this.f21926b = false;
            throw th2;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        m mVar = this.f21945v;
        if (mVar != null) {
            sb2.append(mVar.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f21945v)));
            sb2.append("}");
        } else {
            o oVar = this.f21943t;
            if (oVar != null) {
                sb2.append(oVar.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f21943t)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u() {
        if (this.H) {
            this.H = false;
            Z();
        }
    }

    public final void v(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strY = l.c.y(str, "    ");
        y2 y2Var = this.f21927c;
        ArrayList arrayList = (ArrayList) y2Var.f943a;
        String strY2 = l.c.y(str, "    ");
        HashMap map = (HashMap) y2Var.f944b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (i0 i0Var : map.values()) {
                printWriter.print(str);
                if (i0Var != null) {
                    m mVar = i0Var.f21982c;
                    printWriter.println(mVar);
                    mVar.e(strY2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i4 = 0; i4 < size3; i4++) {
                m mVar2 = (m) arrayList.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(mVar2.toString());
            }
        }
        ArrayList arrayList2 = this.f21929e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                m mVar3 = (m) this.f21929e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(mVar3.toString());
            }
        }
        ArrayList arrayList3 = this.f21928d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) this.f21928d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(strY, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f21933i.get());
        synchronized (this.f21925a) {
            try {
                int size4 = this.f21925a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size4; i12++) {
                        Object obj = (a0) this.f21925a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f21943t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f21944u);
        if (this.f21945v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f21945v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f21942s);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.E);
        printWriter.print(" mStopped=");
        printWriter.print(this.F);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.G);
        if (this.D) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.D);
        }
    }

    public final void w(a0 a0Var, boolean z2) {
        if (!z2) {
            if (this.f21943t == null) {
                if (!this.G) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.E || this.F) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f21925a) {
            try {
                if (this.f21943t == null) {
                    if (!z2) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f21925a.add(a0Var);
                    T();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void x(boolean z2) {
        if (this.f21926b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f21943t == null) {
            if (!this.G) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f21943t.C.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z2 && (this.E || this.F)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.I == null) {
            this.I = new ArrayList();
            this.J = new ArrayList();
        }
    }

    public final boolean y(boolean z2) {
        boolean zA;
        x(z2);
        boolean z8 = false;
        while (true) {
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = this.J;
            synchronized (this.f21925a) {
                if (this.f21925a.isEmpty()) {
                    zA = false;
                } else {
                    try {
                        int size = this.f21925a.size();
                        zA = false;
                        for (int i4 = 0; i4 < size; i4++) {
                            zA |= ((a0) this.f21925a.get(i4)).a(arrayList, arrayList2);
                        }
                        this.f21925a.clear();
                        this.f21943t.C.removeCallbacks(this.M);
                    } catch (Throwable th2) {
                        this.f21925a.clear();
                        this.f21943t.C.removeCallbacks(this.M);
                        throw th2;
                    }
                }
            }
            if (!zA) {
                b0();
                u();
                ((HashMap) this.f21927c.f944b).values().removeAll(Collections.singleton(null));
                return z8;
            }
            z8 = true;
            this.f21926b = true;
            try {
                Q(this.I, this.J);
                d();
            } catch (Throwable th3) {
                d();
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x022b A[PHI: r14
      0x022b: PHI (r14v21 char) = (r14v20 char), (r14v22 char) binds: [B:103:0x021b, B:108:0x0227] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x0179  */
    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    public final void z(ArrayList arrayList, ArrayList arrayList2, int i4, int i10) {
        ViewGroup viewGroup;
        boolean z2;
        int i11;
        boolean z8;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        int i14;
        y2 y2Var = this.f21927c;
        boolean z12 = ((a) arrayList.get(i4)).f21911o;
        ArrayList arrayList3 = this.K;
        if (arrayList3 == null) {
            this.K = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.K.addAll(y2Var.h());
        m mVar = this.f21946w;
        int i15 = i4;
        boolean z13 = false;
        while (true) {
            int i16 = 1;
            if (i15 >= i10) {
                boolean z14 = z12;
                this.K.clear();
                if (!z14 && this.f21942s >= 1) {
                    for (int i17 = i4; i17 < i10; i17++) {
                        ArrayList arrayList4 = ((a) arrayList.get(i17)).f21898a;
                        int size = arrayList4.size();
                        int i18 = 0;
                        while (i18 < size) {
                            Object obj = arrayList4.get(i18);
                            i18++;
                            m mVar2 = ((j0) obj).f21998b;
                            if (mVar2 != null && mVar2.N != null) {
                                y2Var.k(f(mVar2));
                            }
                        }
                    }
                }
                for (int i19 = i4; i19 < i10; i19++) {
                    a aVar = (a) arrayList.get(i19);
                    if (((Boolean) arrayList2.get(i19)).booleanValue()) {
                        aVar.c(-1);
                        c0 c0Var = aVar.f21912p;
                        ArrayList arrayList5 = aVar.f21898a;
                        boolean z15 = true;
                        for (int size2 = arrayList5.size() - 1; size2 >= 0; size2--) {
                            j0 j0Var = (j0) arrayList5.get(size2);
                            m mVar3 = j0Var.f21998b;
                            if (mVar3 != null) {
                                if (mVar3.f22022c0 != null) {
                                    mVar3.f().f22007a = z15;
                                }
                                int i20 = aVar.f21903f;
                                char c10 = 8194;
                                char c11 = 4097;
                                if (i20 != 4097) {
                                    if (i20 != 8194) {
                                        c10 = 4100;
                                        c11 = 8197;
                                        if (i20 != 8197) {
                                            if (i20 == 4099) {
                                                c10 = 4099;
                                            } else if (i20 != 4100) {
                                                c10 = 0;
                                            } else {
                                                c10 = c11;
                                            }
                                        }
                                    } else {
                                        c10 = c11;
                                    }
                                }
                                if (mVar3.f22022c0 != null || c10 != 0) {
                                    mVar3.f();
                                    mVar3.f22022c0.getClass();
                                }
                                mVar3.f();
                                mVar3.f22022c0.getClass();
                            }
                            switch (j0Var.f21997a) {
                                case 1:
                                    mVar3.B(j0Var.f22000d, j0Var.f22001e, j0Var.f22002f, j0Var.f22003g);
                                    z15 = true;
                                    c0Var.U(mVar3, true);
                                    c0Var.P(mVar3);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + j0Var.f21997a);
                                case 3:
                                    mVar3.B(j0Var.f22000d, j0Var.f22001e, j0Var.f22002f, j0Var.f22003g);
                                    c0Var.a(mVar3);
                                    z15 = true;
                                    break;
                                case 4:
                                    mVar3.B(j0Var.f22000d, j0Var.f22001e, j0Var.f22002f, j0Var.f22003g);
                                    c0Var.getClass();
                                    Y(mVar3);
                                    z15 = true;
                                    break;
                                case 5:
                                    mVar3.B(j0Var.f22000d, j0Var.f22001e, j0Var.f22002f, j0Var.f22003g);
                                    c0Var.U(mVar3, true);
                                    c0Var.F(mVar3);
                                    z15 = true;
                                    break;
                                case 6:
                                    mVar3.B(j0Var.f22000d, j0Var.f22001e, j0Var.f22002f, j0Var.f22003g);
                                    c0Var.c(mVar3);
                                    z15 = true;
                                    break;
                                case 7:
                                    mVar3.B(j0Var.f22000d, j0Var.f22001e, j0Var.f22002f, j0Var.f22003g);
                                    c0Var.U(mVar3, true);
                                    c0Var.g(mVar3);
                                    z15 = true;
                                    break;
                                case 8:
                                    c0Var.W(null);
                                    z15 = true;
                                    break;
                                case 9:
                                    c0Var.W(mVar3);
                                    z15 = true;
                                    break;
                                case 10:
                                    c0Var.V(mVar3, j0Var.f22004h);
                                    z15 = true;
                                    break;
                            }
                        }
                    } else {
                        aVar.c(1);
                        c0 c0Var2 = aVar.f21912p;
                        ArrayList arrayList6 = aVar.f21898a;
                        int size3 = arrayList6.size();
                        for (int i21 = 0; i21 < size3; i21++) {
                            j0 j0Var2 = (j0) arrayList6.get(i21);
                            m mVar4 = j0Var2.f21998b;
                            if (mVar4 != null) {
                                if (mVar4.f22022c0 != null) {
                                    mVar4.f().f22007a = false;
                                }
                                int i22 = aVar.f21903f;
                                if (mVar4.f22022c0 != null || i22 != 0) {
                                    mVar4.f();
                                    mVar4.f22022c0.getClass();
                                }
                                mVar4.f();
                                mVar4.f22022c0.getClass();
                            }
                            switch (j0Var2.f21997a) {
                                case 1:
                                    mVar4.B(j0Var2.f22000d, j0Var2.f22001e, j0Var2.f22002f, j0Var2.f22003g);
                                    c0Var2.U(mVar4, false);
                                    c0Var2.a(mVar4);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + j0Var2.f21997a);
                                case 3:
                                    mVar4.B(j0Var2.f22000d, j0Var2.f22001e, j0Var2.f22002f, j0Var2.f22003g);
                                    c0Var2.P(mVar4);
                                    break;
                                case 4:
                                    mVar4.B(j0Var2.f22000d, j0Var2.f22001e, j0Var2.f22002f, j0Var2.f22003g);
                                    c0Var2.F(mVar4);
                                    break;
                                case 5:
                                    mVar4.B(j0Var2.f22000d, j0Var2.f22001e, j0Var2.f22002f, j0Var2.f22003g);
                                    c0Var2.U(mVar4, false);
                                    Y(mVar4);
                                    break;
                                case 6:
                                    mVar4.B(j0Var2.f22000d, j0Var2.f22001e, j0Var2.f22002f, j0Var2.f22003g);
                                    c0Var2.g(mVar4);
                                    break;
                                case 7:
                                    mVar4.B(j0Var2.f22000d, j0Var2.f22001e, j0Var2.f22002f, j0Var2.f22003g);
                                    c0Var2.U(mVar4, false);
                                    c0Var2.c(mVar4);
                                    break;
                                case 8:
                                    c0Var2.W(mVar4);
                                    break;
                                case 9:
                                    c0Var2.W(null);
                                    break;
                                case 10:
                                    c0Var2.V(mVar4, j0Var2.f22005i);
                                    break;
                            }
                        }
                    }
                }
                boolean zBooleanValue = ((Boolean) arrayList2.get(i10 - 1)).booleanValue();
                for (int i23 = i4; i23 < i10; i23++) {
                    a aVar2 = (a) arrayList.get(i23);
                    if (zBooleanValue) {
                        for (int size4 = aVar2.f21898a.size() - 1; size4 >= 0; size4--) {
                            m mVar5 = ((j0) aVar2.f21898a.get(size4)).f21998b;
                            if (mVar5 != null) {
                                f(mVar5).j();
                            }
                        }
                    } else {
                        ArrayList arrayList7 = aVar2.f21898a;
                        int size5 = arrayList7.size();
                        int i24 = 0;
                        while (i24 < size5) {
                            Object obj2 = arrayList7.get(i24);
                            i24++;
                            m mVar6 = ((j0) obj2).f21998b;
                            if (mVar6 != null) {
                                f(mVar6).j();
                            }
                        }
                    }
                }
                L(this.f21942s, true);
                HashSet<f> hashSet = new HashSet();
                for (int i25 = i4; i25 < i10; i25++) {
                    ArrayList arrayList8 = ((a) arrayList.get(i25)).f21898a;
                    int size6 = arrayList8.size();
                    int i26 = 0;
                    while (i26 < size6) {
                        Object obj3 = arrayList8.get(i26);
                        i26++;
                        m mVar7 = ((j0) obj3).f21998b;
                        if (mVar7 != null && (viewGroup = mVar7.Z) != null) {
                            hashSet.add(f.d(viewGroup, E()));
                        }
                    }
                }
                for (f fVar : hashSet) {
                    fVar.f21960d = zBooleanValue;
                    synchronized (fVar.f21958b) {
                        fVar.e();
                        fVar.f21961e = false;
                        int size7 = fVar.f21958b.size() - 1;
                        if (size7 >= 0) {
                            ((l0) fVar.f21958b.get(size7)).getClass();
                            throw null;
                        }
                    }
                    fVar.b();
                }
                for (int i27 = i4; i27 < i10; i27++) {
                    a aVar3 = (a) arrayList.get(i27);
                    if (((Boolean) arrayList2.get(i27)).booleanValue() && aVar3.f21914r >= 0) {
                        aVar3.f21914r = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            a aVar4 = (a) arrayList.get(i15);
            if (((Boolean) arrayList2.get(i15)).booleanValue()) {
                z2 = z12;
                i11 = i15;
                z8 = z13;
                int i28 = 1;
                ArrayList arrayList9 = this.K;
                ArrayList arrayList10 = aVar4.f21898a;
                int size8 = arrayList10.size() - 1;
                while (size8 >= 0) {
                    j0 j0Var3 = (j0) arrayList10.get(size8);
                    int i29 = j0Var3.f21997a;
                    if (i29 == i28) {
                        arrayList9.remove(j0Var3.f21998b);
                    } else if (i29 != 3) {
                        switch (i29) {
                            case 6:
                                arrayList9.add(j0Var3.f21998b);
                                break;
                            case 7:
                                arrayList9.remove(j0Var3.f21998b);
                                break;
                            case 8:
                                mVar = null;
                                break;
                            case 9:
                                mVar = j0Var3.f21998b;
                                break;
                            case 10:
                                j0Var3.f22005i = j0Var3.f22004h;
                                break;
                        }
                    } else {
                        arrayList9.add(j0Var3.f21998b);
                    }
                    size8--;
                    i28 = 1;
                }
            } else {
                ArrayList arrayList11 = this.K;
                ArrayList arrayList12 = aVar4.f21898a;
                int i30 = 0;
                while (i30 < arrayList12.size()) {
                    j0 j0Var4 = (j0) arrayList12.get(i30);
                    int i31 = j0Var4.f21997a;
                    if (i31 != i16) {
                        z10 = z12;
                        if (i31 != 2) {
                            if (i31 == 3 || i31 == 6) {
                                arrayList11.remove(j0Var4.f21998b);
                                m mVar8 = j0Var4.f21998b;
                                if (mVar8 == mVar) {
                                    arrayList12.add(i30, new j0(9, mVar8));
                                    i30++;
                                    i13 = i15;
                                    z11 = z13;
                                    i12 = 1;
                                    mVar = null;
                                }
                            } else if (i31 == 7) {
                                i12 = 1;
                            } else if (i31 == 8) {
                                arrayList12.add(i30, new j0(9, mVar, 0));
                                j0Var4.f21999c = true;
                                i30++;
                                mVar = j0Var4.f21998b;
                            }
                            i13 = i15;
                            z11 = z13;
                            i12 = 1;
                        } else {
                            m mVar9 = j0Var4.f21998b;
                            int i32 = mVar9.S;
                            int size9 = arrayList11.size() - 1;
                            boolean z16 = false;
                            while (size9 >= 0) {
                                int i33 = size9;
                                m mVar10 = (m) arrayList11.get(size9);
                                int i34 = i15;
                                if (mVar10.S != i32) {
                                    z13 = z13;
                                } else if (mVar10 == mVar9) {
                                    z13 = z13;
                                    z16 = true;
                                } else {
                                    if (mVar10 == mVar) {
                                        i14 = 0;
                                        arrayList12.add(i30, new j0(9, mVar10, 0));
                                        i30++;
                                        mVar = null;
                                    } else {
                                        i14 = 0;
                                    }
                                    j0 j0Var5 = new j0(3, mVar10, i14);
                                    j0Var5.f22000d = j0Var4.f22000d;
                                    j0Var5.f22002f = j0Var4.f22002f;
                                    j0Var5.f22001e = j0Var4.f22001e;
                                    j0Var5.f22003g = j0Var4.f22003g;
                                    arrayList12.add(i30, j0Var5);
                                    arrayList11.remove(mVar10);
                                    i30++;
                                    mVar = mVar;
                                }
                                size9 = i33 - 1;
                                z13 = z13;
                                i15 = i34;
                            }
                            i13 = i15;
                            z11 = z13;
                            i12 = 1;
                            if (z16) {
                                arrayList12.remove(i30);
                                i30--;
                            } else {
                                j0Var4.f21997a = 1;
                                j0Var4.f21999c = true;
                                arrayList11.add(mVar9);
                            }
                        }
                        i30 += i12;
                        i16 = i12;
                        z12 = z10;
                        z13 = z11;
                        i15 = i13;
                    } else {
                        z10 = z12;
                        i12 = i16;
                    }
                    i13 = i15;
                    z11 = z13;
                    arrayList11.add(j0Var4.f21998b);
                    i30 += i12;
                    i16 = i12;
                    z12 = z10;
                    z13 = z11;
                    i15 = i13;
                }
                z2 = z12;
                i11 = i15;
                z8 = z13;
            }
            z13 = z8 || aVar4.f21904g;
            i15 = i11 + 1;
            z12 = z2;
        }
    }
}
