package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import bf.x0;
import cf.t5;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.tx0;
import com.google.android.gms.internal.measurement.sa;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.android.gms.common.api.j, com.google.android.gms.common.api.k {
    public final int C;
    public final a0 D;
    public boolean E;
    public final /* synthetic */ e I;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.c f6025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f6027d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f6024a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f6028e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f6029f = new HashMap();
    public final ArrayList F = new ArrayList();
    public v8.b G = null;
    public int H = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public p(e eVar, com.google.android.gms.common.api.i iVar) {
        this.I = eVar;
        Looper looper = eVar.I.getLooper();
        x0 x0VarB = iVar.b();
        v7.n nVar = new v7.n((String) x0VarB.f2796c, (String) x0VarB.f2797d, (q.f) x0VarB.f2795b);
        t5 t5Var = (t5) iVar.f5957d.f15778a;
        w8.z.h(t5Var);
        com.google.android.gms.common.api.c cVarC = t5Var.c(iVar.f5954a, looper, nVar, iVar.f5958e, this, this);
        q5.j jVar = iVar.f5956c;
        if (jVar == null || !(cVarC instanceof w8.e)) {
            String str = iVar.f5955b;
            if (str != null && (cVarC instanceof w8.e)) {
                ((w8.e) cVarC).f34761s = str;
            }
        } else {
            ((w8.e) cVarC).f34762t = jVar;
        }
        this.f6025b = cVarC;
        this.f6026c = iVar.f5959f;
        this.f6027d = new n();
        this.C = iVar.D;
        if (!cVarC.b()) {
            this.D = null;
            return;
        }
        Context context = eVar.f5994e;
        tx0 tx0Var = eVar.I;
        x0 x0VarB2 = iVar.b();
        this.D = new a0(context, tx0Var, new v7.n((String) x0VarB2.f2796c, (String) x0VarB2.f2797d, (q.f) x0VarB2.f2795b));
    }

    @Override // com.google.android.gms.common.api.k
    public final void M(v8.b bVar) {
        l(bVar, null);
    }

    public final void a() {
        Object obj = this.f6025b;
        e eVar = this.I;
        w8.z.c(eVar.I);
        this.G = null;
        i(v8.b.f34193f);
        if (this.E) {
            tx0 tx0Var = eVar.I;
            a aVar = this.f6026c;
            tx0Var.removeMessages(11, aVar);
            eVar.I.removeMessages(9, aVar);
            this.E = false;
        }
        Iterator it = this.f6029f.values().iterator();
        while (it.hasNext()) {
            z zVar = ((y) it.next()).f6054a;
            if (j((v8.d[]) zVar.f6058c) != null) {
                it.remove();
            } else {
                try {
                    ((k9.e) ((j) zVar.f6059d).f6008b).accept(obj, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    m(3);
                    ((w8.e) obj).f("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e10) {
                    e = e10;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e11) {
                    e = e11;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i4) {
        w8.z.c(this.I.I);
        this.G = null;
        this.E = true;
        String str = ((w8.e) this.f6025b).f34744a;
        n nVar = this.f6027d;
        nVar.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i4 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i4 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        nVar.a(true, new Status(20, sb2.toString(), null, null));
        a aVar = this.f6026c;
        e eVar = this.I;
        tx0 tx0Var = eVar.I;
        tx0Var.sendMessageDelayed(Message.obtain(tx0Var, 9, aVar), 5000L);
        tx0 tx0Var2 = eVar.I;
        tx0Var2.sendMessageDelayed(Message.obtain(tx0Var2, 11, aVar), UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
        SparseIntArray sparseIntArray = (SparseIntArray) eVar.C.f31915b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f6029f.values().iterator();
        while (it.hasNext()) {
            ((y) it.next()).getClass();
        }
    }

    public final boolean c(v8.b bVar) {
        synchronized (e.M) {
            this.I.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.f6024a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            e0 e0Var = (e0) arrayList.get(i4);
            if (!((w8.e) this.f6025b).q()) {
                return;
            }
            if (e(e0Var)) {
                linkedList.remove(e0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(e0 e0Var) {
        if (!(e0Var instanceof w)) {
            n nVar = this.f6027d;
            com.google.android.gms.common.api.c cVar = this.f6025b;
            e0Var.c(nVar, cVar.b());
            try {
                e0Var.d(this);
                return true;
            } catch (DeadObjectException unused) {
                m(1);
                ((w8.e) cVar).f("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        w wVar = (w) e0Var;
        v8.d dVarJ = j(wVar.f(this));
        if (dVarJ == null) {
            n nVar2 = this.f6027d;
            com.google.android.gms.common.api.c cVar2 = this.f6025b;
            e0Var.c(nVar2, cVar2.b());
            try {
                e0Var.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                m(1);
                ((w8.e) cVar2).f("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.f6025b.getClass().getName();
        String str = dVarJ.f34202a;
        long jE = dVarJ.e();
        int length = name.length();
        StringBuilder sb2 = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(jE).length() + 2);
        a4.a.u(sb2, name, " could not execute call because it requires feature (", str, ", ");
        sb2.append(jE);
        sb2.append(").");
        Log.w("GoogleApiManager", sb2.toString());
        e eVar = this.I;
        if (!eVar.J || !wVar.g(this)) {
            wVar.b(new com.google.android.gms.common.api.o(dVarJ));
            return true;
        }
        int iH = wVar.h(this);
        q qVar = new q(this.f6026c, dVarJ);
        ArrayList arrayList = this.F;
        int iIndexOf = arrayList.indexOf(qVar);
        if (iIndexOf >= 0) {
            q qVar2 = (q) arrayList.get(iIndexOf);
            eVar.I.removeMessages(15, qVar2);
            eVar.I.sendMessageDelayed(Message.obtain(eVar.I, 15, qVar2), 5000L);
            return false;
        }
        arrayList.add(qVar);
        eVar.I.sendMessageDelayed(Message.obtain(eVar.I, 15, qVar), 5000L);
        eVar.I.sendMessageDelayed(Message.obtain(eVar.I, 16, qVar), UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
        v8.b bVar = new v8.b(1, 2, null, null, Integer.valueOf(iH));
        if (c(bVar)) {
            String str2 = dVarJ.f34202a;
            long jE2 = dVarJ.e();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jE2).length());
            sb3.append("A dialog should be displayed for missing feature: ");
            sb3.append(str2);
            sb3.append(", version: ");
            sb3.append(jE2);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        if (!eVar.g(bVar, this.C)) {
            return false;
        }
        String str3 = dVarJ.f34202a;
        long jE3 = dVarJ.e();
        StringBuilder sb4 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jE3).length());
        sb4.append("Notification displayed for missing feature: ");
        sb4.append(str3);
        sb4.append(", version: ");
        sb4.append(jE3);
        Log.w("GoogleApiManager", sb4.toString());
        return false;
    }

    public final void f(Status status, Exception exc, boolean z2) {
        w8.z.c(this.I.I);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f6024a.iterator();
        while (it.hasNext()) {
            e0 e0Var = (e0) it.next();
            if (!z2 || e0Var.f5996a == 2) {
                if (status != null) {
                    e0Var.a(status);
                } else {
                    e0Var.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        w8.z.c(this.I.I);
        f(status, null, false);
    }

    public final void h() {
        e eVar = this.I;
        tx0 tx0Var = eVar.I;
        a aVar = this.f6026c;
        tx0Var.removeMessages(12, aVar);
        tx0 tx0Var2 = eVar.I;
        tx0Var2.sendMessageDelayed(tx0Var2.obtainMessage(12, aVar), eVar.f5990a);
    }

    public final void i(v8.b bVar) {
        HashSet hashSet = this.f6028e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        if (w8.z.l(bVar, v8.b.f34193f)) {
            w8.e eVar = (w8.e) this.f6025b;
            if (!eVar.q() || eVar.f34745b == null) {
                throw new RuntimeException("Failed to connect when checking package");
            }
        }
        throw null;
    }

    public final v8.d j(v8.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            w8.h0 h0Var = ((w8.e) this.f6025b).f34765w;
            v8.d[] dVarArr2 = h0Var == null ? null : h0Var.f34786b;
            if (dVarArr2 == null) {
                dVarArr2 = new v8.d[0];
            }
            q.e eVar = new q.e(dVarArr2.length);
            for (v8.d dVar : dVarArr2) {
                eVar.put(dVar.f34202a, Long.valueOf(dVar.e()));
            }
            for (v8.d dVar2 : dVarArr) {
                Long l10 = (Long) eVar.get(dVar2.f34202a);
                if (l10 == null || l10.longValue() < dVar2.e()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    public final void k(v8.b bVar) {
        w8.z.c(this.I.I);
        Object obj = this.f6025b;
        String name = obj.getClass().getName();
        String strValueOf = String.valueOf(bVar);
        w8.e eVar = (w8.e) obj;
        eVar.f(s.f0.q(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        l(bVar, null);
    }

    public final void l(v8.b bVar, RuntimeException runtimeException) {
        aa.a aVar;
        e eVar = this.I;
        w8.z.c(eVar.I);
        a0 a0Var = this.D;
        if (a0Var != null && (aVar = a0Var.C) != null) {
            aVar.e();
        }
        w8.z.c(this.I.I);
        this.G = null;
        SparseIntArray sparseIntArray = (SparseIntArray) eVar.C.f31915b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(bVar);
        if ((this.f6025b instanceof y8.e) && bVar.f34195b != 24) {
            eVar.f5991b = true;
            tx0 tx0Var = eVar.I;
            tx0Var.sendMessageDelayed(tx0Var.obtainMessage(19), 300000L);
        }
        int i4 = bVar.f34195b;
        if (i4 == 4) {
            g(e.L);
            return;
        }
        if (i4 == 25) {
            g(e.d(this.f6026c, bVar));
            return;
        }
        LinkedList linkedList = this.f6024a;
        if (linkedList.isEmpty()) {
            this.G = bVar;
            return;
        }
        if (runtimeException != null) {
            w8.z.c(eVar.I);
            f(null, runtimeException, false);
            return;
        }
        if (!eVar.J) {
            g(e.d(this.f6026c, bVar));
            return;
        }
        a aVar2 = this.f6026c;
        f(e.d(aVar2, bVar), null, true);
        if (linkedList.isEmpty() || c(bVar) || eVar.g(bVar, this.C)) {
            return;
        }
        if (bVar.f34195b == 18) {
            this.E = true;
        }
        if (!this.E) {
            g(e.d(aVar2, bVar));
        } else {
            tx0 tx0Var2 = eVar.I;
            tx0Var2.sendMessageDelayed(Message.obtain(tx0Var2, 9, aVar2), 5000L);
        }
    }

    @Override // com.google.android.gms.common.api.j
    public final void m(int i4) {
        e eVar = this.I;
        if (Looper.myLooper() == eVar.I.getLooper()) {
            b(i4);
        } else {
            eVar.I.post(new b3.a(this, i4, 2));
        }
    }

    public final void n(e0 e0Var) {
        w8.z.c(this.I.I);
        boolean zQ = ((w8.e) this.f6025b).q();
        LinkedList linkedList = this.f6024a;
        if (zQ) {
            if (e(e0Var)) {
                h();
                return;
            } else {
                linkedList.add(e0Var);
                return;
            }
        }
        linkedList.add(e0Var);
        v8.b bVar = this.G;
        if (bVar == null || bVar.f34195b == 0 || bVar.f34196c == null) {
            p();
        } else {
            l(bVar, null);
        }
    }

    public final void o() {
        e eVar = this.I;
        w8.z.c(eVar.I);
        Status status = e.K;
        g(status);
        this.f6027d.a(false, status);
        for (i iVar : (i[]) this.f6029f.keySet().toArray(new i[0])) {
            n(new c0(iVar, new TaskCompletionSource()));
        }
        i(new v8.b(4, null, null));
        if (((w8.e) this.f6025b).q()) {
            eVar.I.post(new androidx.lifecycle.a0(new xc.c(this, 5), 3));
        }
    }

    @Override // com.google.android.gms.common.api.j
    public final void onConnected() {
        e eVar = this.I;
        if (Looper.myLooper() == eVar.I.getLooper()) {
            a();
        } else {
            eVar.I.post(new androidx.lifecycle.a0(this, 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void p() {
        e eVar = this.I;
        w8.z.c(eVar.I);
        com.google.android.gms.common.api.c cVar = this.f6025b;
        w8.e eVar2 = (w8.e) cVar;
        if (eVar2.q() || eVar2.r()) {
            return;
        }
        try {
            int iL = eVar.C.l(eVar.f5994e, cVar);
            if (iL != 0) {
                v8.b bVar = new v8.b(iL, null, null);
                String name = cVar.getClass().getName();
                String string = bVar.toString();
                StringBuilder sb2 = new StringBuilder(name.length() + 35 + string.length());
                sb2.append("The service for ");
                sb2.append(name);
                sb2.append(" is not available: ");
                sb2.append(string);
                Log.w("GoogleApiManager", sb2.toString());
                l(bVar, null);
                return;
            }
            r rVar = new r();
            Objects.requireNonNull(eVar);
            rVar.f6037f = eVar;
            rVar.f6035d = null;
            rVar.f6036e = null;
            rVar.f6032a = false;
            rVar.f6033b = cVar;
            rVar.f6034c = this.f6026c;
            if (cVar.b()) {
                a0 a0Var = this.D;
                w8.z.h(a0Var);
                aa.a aVar = a0Var.C;
                if (aVar != null) {
                    aVar.e();
                }
                v7.n nVar = a0Var.f5977f;
                nVar.f34148f = Integer.valueOf(System.identityHashCode(a0Var));
                sa saVar = a0Var.f5975d;
                Context context = a0Var.f5973b;
                Handler handler = a0Var.f5974c;
                a0Var.C = (aa.a) saVar.c(context, handler.getLooper(), nVar, (z9.a) nVar.f34147e, a0Var, a0Var);
                a0Var.D = rVar;
                Set set = a0Var.f5976e;
                if (set == null || set.isEmpty()) {
                    handler.post(new androidx.lifecycle.a0(a0Var));
                } else {
                    aa.a aVar2 = a0Var.C;
                    aVar2.getClass();
                    aVar2.j = new w8.l((w8.e) aVar2);
                    aVar2.u(2, null);
                }
            }
            try {
                eVar2.j = rVar;
                eVar2.u(2, null);
            } catch (SecurityException e10) {
                l(new v8.b(10, null, null), e10);
            }
        } catch (IllegalStateException e11) {
            l(new v8.b(10, null, null), e11);
        }
    }
}
