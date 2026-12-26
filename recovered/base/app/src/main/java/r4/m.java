package r4;

import android.util.Log;
import androidx.lifecycle.g1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import xg.f1;
import xg.h1;
import xg.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f31350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h1 f31351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f31352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s0 f31354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s0 f31355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f31356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a0 f31357h;

    public m(a0 a0Var, j0 navigator) {
        kotlin.jvm.internal.m.f(navigator, "navigator");
        this.f31357h = a0Var;
        this.f31350a = new ReentrantLock(true);
        h1 h1VarC = xg.k.c(wf.t.f35060a);
        this.f31351b = h1VarC;
        h1 h1VarC2 = xg.k.c(wf.v.f35062a);
        this.f31352c = h1VarC2;
        this.f31354e = new s0(h1VarC);
        this.f31355f = new s0(h1VarC2);
        this.f31356g = navigator;
    }

    public final void a(k backStackEntry) {
        kotlin.jvm.internal.m.f(backStackEntry, "backStackEntry");
        ReentrantLock reentrantLock = this.f31350a;
        reentrantLock.lock();
        try {
            h1 h1Var = this.f31351b;
            ArrayList arrayListB0 = wf.m.B0((Collection) h1Var.getValue(), backStackEntry);
            h1Var.getClass();
            h1Var.k(null, arrayListB0);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    public final void b(k entry) {
        p pVar;
        g1 g1Var;
        kotlin.jvm.internal.m.f(entry, "entry");
        String backStackEntryId = entry.f31343f;
        a0 a0Var = this.f31357h;
        LinkedHashMap linkedHashMap = a0Var.f31296z;
        h1 h1Var = a0Var.f31280i;
        boolean zA = kotlin.jvm.internal.m.a(linkedHashMap.get(entry), Boolean.TRUE);
        h1 h1Var2 = this.f31352c;
        h1Var2.k(null, wf.d0.F((Set) h1Var2.getValue(), entry));
        a0Var.f31296z.remove(entry);
        wf.k kVar = a0Var.f31278g;
        if (kVar.contains(entry)) {
            if (this.f31353d) {
                return;
            }
            a0Var.s();
            h1 h1Var3 = a0Var.f31279h;
            ArrayList arrayListP0 = wf.m.P0(kVar);
            h1Var3.getClass();
            h1Var3.k(null, arrayListP0);
            ArrayList arrayListP = a0Var.p();
            h1Var.getClass();
            h1Var.k(null, arrayListP);
            return;
        }
        a0Var.r(entry);
        if (entry.D.f1519d.compareTo(androidx.lifecycle.o.f1480c) >= 0) {
            entry.b(androidx.lifecycle.o.f1478a);
        }
        if (kVar == null || !kVar.isEmpty()) {
            Iterator it = kVar.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.m.a(((k) it.next()).f31343f, backStackEntryId)) {
                }
            }
            if (!zA && (pVar = a0Var.f31286p) != null) {
                kotlin.jvm.internal.m.f(backStackEntryId, "backStackEntryId");
                g1Var = (g1) pVar.f31363a.remove(backStackEntryId);
                if (g1Var != null) {
                    g1Var.a();
                }
            }
        } else if (!zA) {
            kotlin.jvm.internal.m.f(backStackEntryId, "backStackEntryId");
            g1Var = (g1) pVar.f31363a.remove(backStackEntryId);
            if (g1Var != null) {
                g1Var.a();
            }
        }
        a0Var.s();
        ArrayList arrayListP2 = a0Var.p();
        h1Var.getClass();
        h1Var.k(null, arrayListP2);
    }

    public final void c(k popUpTo, boolean z2) {
        kotlin.jvm.internal.m.f(popUpTo, "popUpTo");
        a0 a0Var = this.f31357h;
        j0 j0VarB = a0Var.f31292v.b(popUpTo.f31339b.f31388a);
        if (!j0VarB.equals(this.f31356g)) {
            Object obj = a0Var.f31293w.get(j0VarB);
            kotlin.jvm.internal.m.c(obj);
            ((m) obj).c(popUpTo, z2);
            return;
        }
        d0.g0 g0Var = a0Var.f31295y;
        if (g0Var != null) {
            g0Var.invoke(popUpTo);
            d(popUpTo);
            return;
        }
        a0.g gVar = new a0.g(this, popUpTo, z2);
        wf.k kVar = a0Var.f31278g;
        int iIndexOf = kVar.indexOf(popUpTo);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i4 = iIndexOf + 1;
        if (i4 != kVar.f35058c) {
            a0Var.m(((k) kVar.get(i4)).f31339b.f31393f, true, false);
        }
        a0.o(a0Var, popUpTo);
        gVar.invoke();
        a0Var.t();
        a0Var.b();
    }

    public final void d(k popUpTo) {
        kotlin.jvm.internal.m.f(popUpTo, "popUpTo");
        ReentrantLock reentrantLock = this.f31350a;
        reentrantLock.lock();
        try {
            h1 h1Var = this.f31351b;
            Iterable iterable = (Iterable) h1Var.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (kotlin.jvm.internal.m.a((k) obj, popUpTo)) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            h1Var.getClass();
            h1Var.k(null, arrayList);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[SYNTHETIC] */
    public final void e(k popUpTo, boolean z2) {
        ListIterator listIterator;
        Object objPrevious;
        k kVar;
        k kVar2;
        kotlin.jvm.internal.m.f(popUpTo, "popUpTo");
        h1 h1Var = this.f31352c;
        Iterable iterable = (Iterable) h1Var.getValue();
        boolean z8 = iterable instanceof Collection;
        s0 s0Var = this.f31354e;
        if (z8 && ((Collection) iterable).isEmpty()) {
            h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), popUpTo));
            f1 f1Var = s0Var.f36175a;
            f1 f1Var2 = s0Var.f36175a;
            List list = (List) f1Var.getValue();
            listIterator = list.listIterator(list.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                } else {
                    objPrevious = listIterator.previous();
                    kVar2 = (k) objPrevious;
                    if (kotlin.jvm.internal.m.a(kVar2, popUpTo)) {
                    }
                }
            }
            kVar = (k) objPrevious;
            if (kVar != null) {
                h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), kVar));
            }
            c(popUpTo, z2);
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((k) it.next()) == popUpTo) {
                    Iterable iterable2 = (Iterable) s0Var.f36175a.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (((k) it2.next()) != popUpTo);
                    }
                }
            }
            h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), popUpTo));
            f1 f1Var3 = s0Var.f36175a;
            f1 f1Var4 = s0Var.f36175a;
            List list2 = (List) f1Var3.getValue();
            listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                kVar2 = (k) objPrevious;
                if (kotlin.jvm.internal.m.a(kVar2, popUpTo) && ((List) f1Var4.getValue()).lastIndexOf(kVar2) < ((List) f1Var4.getValue()).lastIndexOf(popUpTo)) {
                    break;
                }
            }
            kVar = (k) objPrevious;
            if (kVar != null) {
                h1Var.k(null, wf.d0.I((Set) h1Var.getValue(), kVar));
            }
            c(popUpTo, z2);
        }
        this.f31357h.f31296z.put(popUpTo, Boolean.valueOf(z2));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [kg.c, kotlin.jvm.internal.n] */
    public final void f(k backStackEntry) {
        kotlin.jvm.internal.m.f(backStackEntry, "backStackEntry");
        a0 a0Var = this.f31357h;
        j0 j0VarB = a0Var.f31292v.b(backStackEntry.f31339b.f31388a);
        if (!j0VarB.equals(this.f31356g)) {
            Object obj = a0Var.f31293w.get(j0VarB);
            if (obj == null) {
                throw new IllegalStateException(l.c.n(new StringBuilder("NavigatorBackStack for "), backStackEntry.f31339b.f31388a, " should already be created").toString());
            }
            ((m) obj).f(backStackEntry);
            return;
        }
        ?? r7 = a0Var.f31294x;
        if (r7 != 0) {
            r7.invoke(backStackEntry);
            a(backStackEntry);
        } else {
            Log.i("NavController", "Ignoring add of destination " + backStackEntry.f31339b + " outside of the call to navigate(). ");
        }
    }
}
