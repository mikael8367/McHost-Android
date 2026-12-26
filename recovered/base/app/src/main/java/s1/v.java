package s1;

import android.content.Context;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import cf.j3;
import com.google.android.gms.internal.ads.a3;
import com.google.android.gms.internal.play_billing.a4;
import com.google.android.gms.internal.play_billing.e4;
import com.google.android.gms.internal.play_billing.h4;
import com.google.android.gms.internal.play_billing.i4;
import com.google.android.gms.internal.play_billing.m4;
import com.google.android.gms.internal.play_billing.o4;
import com.google.android.gms.internal.play_billing.p4;
import com.google.android.gms.internal.play_billing.q4;
import com.google.android.gms.internal.play_billing.t4;
import com.google.android.gms.internal.play_billing.u4;
import com.google.android.gms.internal.play_billing.w3;
import com.google.android.gms.internal.play_billing.x3;
import com.google.android.gms.internal.play_billing.y3;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import x9.k3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v implements u6.g, ActivityRetainedComponentBuilder, q1.b1, a8.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f31916c;

    public /* synthetic */ v(int i4, Object obj, Object obj2) {
        this.f31914a = i4;
        this.f31915b = obj;
        this.f31916c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [x0.n] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [n0.f] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void d(androidx.compose.ui.node.a aVar) {
        m0 m0Var = aVar.T;
        int i4 = 0;
        if (m0Var.f31861c == 5 && !m0Var.f31863e && !m0Var.f31862d && !aVar.f1213b0 && aVar.D()) {
            x0.n nVar = (x0.n) aVar.S.f6750f;
            if ((nVar.f35304d & 256) != 0) {
                while (nVar != null) {
                    if ((nVar.f35303c & 256) != 0) {
                        x0.n F = nVar;
                        n0.f fVar = null;
                        while (F != null) {
                            if (F instanceof p) {
                                p pVar = (p) F;
                                pVar.D(f.z(pVar, 256));
                            } else if ((F.f35303c & 256) != 0 && (F instanceof n)) {
                                x0.n nVar2 = ((n) F).K;
                                int i10 = 0;
                                F = F;
                                fVar = fVar;
                                while (nVar2 != null) {
                                    if ((nVar2.f35303c & 256) != 0) {
                                        i10++;
                                        fVar = fVar;
                                        if (i10 == 1) {
                                            F = nVar2;
                                        } else {
                                            if (fVar == null) {
                                                fVar = new n0.f(new x0.n[16]);
                                            }
                                            if (F != null) {
                                                fVar.b(F);
                                                F = null;
                                            }
                                            fVar.b(nVar2);
                                        }
                                    }
                                    nVar2 = nVar2.f35306f;
                                    F = F;
                                    fVar = fVar;
                                }
                                if (i10 == 1) {
                                }
                            }
                            F = f.f(fVar);
                        }
                    }
                    if ((nVar.f35304d & 256) == 0) {
                        break;
                    } else {
                        nVar = nVar.f35306f;
                    }
                }
            }
        }
        aVar.f1211a0 = false;
        n0.f fVarU = aVar.u();
        int i11 = fVarU.f28283c;
        if (i11 > 0) {
            Object[] objArr = fVarU.f28281a;
            do {
                d((androidx.compose.ui.node.a) objArr[i4]);
                i4++;
            } while (i4 < i11);
        }
    }

    public static String e(th.c cVar) {
        int i4 = cVar.f33026a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cVar.f33029d ? ":" : "");
        sb2.append("s");
        sb2.append(i4);
        sb2.append(cVar.f33032g ? "^" : "");
        String string = sb2.toString();
        if (!cVar.f33029d) {
            return string;
        }
        if (cVar.f33033h != null) {
            StringBuilder sbR = s.f0.r(string, "=>");
            sbR.append(Arrays.toString(cVar.f33033h));
            return sbR.toString();
        }
        StringBuilder sbR2 = s.f0.r(string, "=>");
        sbR2.append(cVar.f33030e);
        return sbR2.toString();
    }

    public static id.o h(id.o oVar, float f10, float f11) {
        float f12 = oVar.f23873a;
        float f13 = oVar.f23874b;
        return new id.o(f12 < f10 ? f12 - 1.0f : f12 + 1.0f, f13 < f11 ? f13 - 1.0f : f13 + 1.0f);
    }

    public static id.o i(id.o oVar, id.o oVar2, int i4) {
        float f10 = oVar2.f23873a;
        float f11 = oVar.f23873a;
        float f12 = i4 + 1;
        float f13 = oVar2.f23874b;
        float f14 = oVar.f23874b;
        return new id.o(f11 + ((f10 - f11) / f12), f14 + ((f13 - f14) / f12));
    }

    public void a(Object obj, String str) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.f31915b).add(a4.a.j(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // q1.b1
    public void b(q1.a1 a1Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f31916c;
        linkedHashMap.clear();
        Iterator it = a1Var.f30165a.iterator();
        while (it.hasNext()) {
            Object objB = ((z.r) this.f31915b).b(it.next());
            Integer num = (Integer) linkedHashMap.get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
    public ActivityRetainedComponent build() {
        j3.d((SavedStateHandleHolder) this.f31916c, SavedStateHandleHolder.class);
        return new ue.b((ue.f) this.f31915b);
    }

    @Override // q1.b1
    public boolean c(Object obj, Object obj2) {
        z.r rVar = (z.r) this.f31915b;
        return kotlin.jvm.internal.m.a(rVar.b(obj), rVar.b(obj2));
    }

    public boolean f(id.o oVar) {
        float f10 = oVar.f23873a;
        if (f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return false;
        }
        od.b bVar = (od.b) this.f31915b;
        if (f10 >= bVar.f28606a) {
            return false;
        }
        float f11 = oVar.f23874b;
        return f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f11 < ((float) bVar.f28607b);
    }

    public q1.h0 g() {
        q1.h0 h0Var = (q1.h0) ((l0.a1) this.f31916c).getValue();
        if (h0Var != null) {
            return h0Var;
        }
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.");
    }

    public void j(s5.h workSpecId, int i4) {
        kotlin.jvm.internal.m.f(workSpecId, "workSpecId");
        ((c6.a) this.f31916c).a(new b6.k((s5.c) this.f31915b, workSpecId, false, i4));
    }

    public int k(id.o oVar, id.o oVar2) {
        od.b bVar = (od.b) this.f31915b;
        int i4 = (int) oVar.f23873a;
        int i10 = (int) oVar.f23874b;
        int i11 = (int) oVar2.f23873a;
        int i12 = (int) oVar2.f23874b;
        int i13 = 0;
        boolean z2 = Math.abs(i12 - i10) > Math.abs(i11 - i4);
        if (z2) {
            i4 = i10;
            i10 = i4;
            i11 = i12;
            i12 = i11;
        }
        int iAbs = Math.abs(i11 - i4);
        int iAbs2 = Math.abs(i12 - i10);
        int i14 = (-iAbs) / 2;
        int i15 = i10 < i12 ? 1 : -1;
        int i16 = i4 >= i11 ? -1 : 1;
        boolean zC = bVar.c(z2 ? i10 : i4, z2 ? i4 : i10);
        while (i4 != i11) {
            boolean zC2 = bVar.c(z2 ? i10 : i4, z2 ? i4 : i10);
            if (zC2 != zC) {
                i13++;
                zC = zC2;
            }
            i14 += iAbs2;
            if (i14 > 0) {
                if (i10 == i12) {
                    return i13;
                }
                i10 += i15;
                i14 -= iAbs;
            }
            i4 += i16;
        }
        return i13;
    }

    public int l(Context context, com.google.android.gms.common.api.c cVar) {
        int i4;
        int iD;
        w8.z.h(context);
        w8.z.h(cVar);
        int iA = cVar.a();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f31915b;
        synchronized (sparseIntArray) {
            i4 = sparseIntArray.get(iA, -1);
        }
        if (i4 != -1) {
            return i4;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.f31915b;
        synchronized (sparseIntArray2) {
            iD = 0;
            int i10 = 0;
            while (true) {
                try {
                    if (i10 >= sparseIntArray2.size()) {
                        iD = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i10);
                    if (iKeyAt > iA && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i10++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (iD == -1) {
                iD = ((v8.e) this.f31916c).d(context, iA);
            }
            sparseIntArray2.put(iA, iD);
        }
        return iD;
    }

    public void m(x3 x3Var) {
        try {
            v(x3Var, (i4) this.f31915b);
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void n(x3 x3Var, int i4) {
        try {
            h4 h4Var = (h4) ((i4) this.f31915b).l();
            h4Var.d();
            i4.D((i4) h4Var.f17894b, i4);
            this.f31915b = (i4) h4Var.b();
            m(x3Var);
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void o(x3 x3Var, int i4, long j) {
        try {
            h4 h4Var = (h4) ((i4) this.f31915b).l();
            h4Var.d();
            i4.D((i4) h4Var.f17894b, i4);
            i4 i4Var = (i4) h4Var.b();
            this.f31915b = i4Var;
            if (j != 0) {
                h4 h4Var2 = (h4) i4Var.l();
                h4Var2.d();
                i4.F((i4) h4Var2.f17894b, j);
                i4Var = (i4) h4Var2.b();
            }
            v(x3Var, i4Var);
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void p(x3 x3Var, long j, boolean z2) {
        i4 i4Var;
        try {
            w3 w3Var = (w3) x3Var.l();
            m4 m4Var = (m4) x3Var.v().l();
            m4Var.d();
            o4.r((o4) m4Var.f17894b, z2);
            w3Var.d();
            x3.q((x3) w3Var.f17894b, (o4) m4Var.b());
            x3 x3Var2 = (x3) w3Var.b();
            if (j == 0) {
                i4Var = (i4) this.f31915b;
            } else {
                h4 h4Var = (h4) ((i4) this.f31915b).l();
                h4Var.d();
                i4.F((i4) h4Var.f17894b, j);
                i4Var = (i4) h4Var.b();
            }
            v(x3Var2, i4Var);
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void q(x3 x3Var, int i4, long j, boolean z2) {
        i4 i4Var;
        try {
            h4 h4Var = (h4) ((i4) this.f31915b).l();
            h4Var.d();
            i4.D((i4) h4Var.f17894b, i4);
            this.f31915b = (i4) h4Var.b();
            w3 w3Var = (w3) x3Var.l();
            m4 m4Var = (m4) x3Var.v().l();
            m4Var.d();
            o4.r((o4) m4Var.f17894b, z2);
            w3Var.d();
            x3.q((x3) w3Var.f17894b, (o4) m4Var.b());
            x3 x3Var2 = (x3) w3Var.b();
            if (j == 0) {
                i4Var = (i4) this.f31915b;
            } else {
                h4 h4Var2 = (h4) ((i4) this.f31915b).l();
                h4Var2.d();
                i4.F((i4) h4Var2.f17894b, j);
                i4Var = (i4) h4Var2.b();
            }
            v(x3Var2, i4Var);
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void r(a4 a4Var, long j, boolean z2) {
        i4 i4Var;
        try {
            y3 y3Var = (y3) a4Var.l();
            m4 m4Var = (m4) a4Var.s().l();
            m4Var.d();
            o4.r((o4) m4Var.f17894b, z2);
            y3Var.d();
            a4.v((a4) y3Var.f17894b, (o4) m4Var.b());
            a4 a4Var2 = (a4) y3Var.b();
            if (j == 0) {
                i4Var = (i4) this.f31915b;
            } else {
                h4 h4Var = (h4) ((i4) this.f31915b).l();
                h4Var.d();
                i4.F((i4) h4Var.f17894b, j);
                i4Var = (i4) h4Var.b();
            }
            w(a4Var2, i4Var);
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void s(e4 e4Var) {
        try {
            p4 p4VarR = q4.r();
            p4VarR.f((i4) this.f31915b);
            p4VarR.d();
            q4.u((q4) p4VarR.f17894b, e4Var);
            ((ab.g) this.f31916c).m((q4) p4VarR.b());
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
    public ActivityRetainedComponentBuilder savedStateHandleHolder(SavedStateHandleHolder savedStateHandleHolder) {
        savedStateHandleHolder.getClass();
        this.f31916c = savedStateHandleHolder;
        return this;
    }

    public void t(t4 t4Var) {
        try {
            ab.g gVar = (ab.g) this.f31916c;
            p4 p4VarR = q4.r();
            p4VarR.f((i4) this.f31915b);
            p4VarR.d();
            q4.w((q4) p4VarR.f17894b, t4Var);
            gVar.m((q4) p4VarR.b());
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public String toString() {
        switch (this.f31914a) {
            case 4:
                if (((th.a) this.f31915b).f33020b != null) {
                    StringBuilder sb2 = new StringBuilder();
                    ArrayList arrayList = new ArrayList(((th.a) this.f31915b).f33019a.keySet());
                    Collections.sort(arrayList, new a2.f(10));
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        th.c cVar = (th.c) obj;
                        th.c[] cVarArr = cVar.f33028c;
                        int length = cVarArr != null ? cVarArr.length : 0;
                        for (int i10 = 0; i10 < length; i10++) {
                            th.c cVar2 = cVar.f33028c[i10];
                            if (cVar2 != null && cVar2.f33026a != Integer.MAX_VALUE) {
                                sb2.append(e(cVar));
                                String strA = ((rh.t) ((rh.s) this.f31916c)).a(i10 - 1);
                                sb2.append("-");
                                sb2.append(strA);
                                sb2.append("->");
                                sb2.append(e(cVar2));
                                sb2.append('\n');
                            }
                        }
                    }
                    String string = sb2.toString();
                    if (string.length() != 0) {
                        return string;
                    }
                }
                return null;
            case 9:
                StringBuilder sb3 = new StringBuilder(100);
                sb3.append(this.f31916c.getClass().getSimpleName());
                sb3.append('{');
                ArrayList arrayList2 = (ArrayList) this.f31915b;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    sb3.append((String) arrayList2.get(i11));
                    if (i11 < size2 - 1) {
                        sb3.append(", ");
                    }
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public void u(u4 u4Var) {
        if (u4Var == null) {
            return;
        }
        try {
            p4 p4VarR = q4.r();
            p4VarR.f((i4) this.f31915b);
            p4VarR.d();
            q4.q((q4) p4VarR.f17894b, u4Var);
            ((ab.g) this.f31916c).m((q4) p4VarR.b());
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void v(x3 x3Var, i4 i4Var) {
        if (x3Var == null) {
            return;
        }
        try {
            p4 p4VarR = q4.r();
            p4VarR.f(i4Var);
            p4VarR.d();
            q4.s((q4) p4VarR.f17894b, x3Var);
            ((ab.g) this.f31916c).m((q4) p4VarR.b());
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public void w(a4 a4Var, i4 i4Var) {
        if (a4Var == null) {
            return;
        }
        try {
            p4 p4VarR = q4.r();
            p4VarR.f(i4Var);
            p4VarR.d();
            q4.t((q4) p4VarR.f17894b, a4Var);
            ((ab.g) this.f31916c).m((q4) p4VarR.b());
        } catch (Throwable th2) {
            com.google.android.gms.internal.play_billing.x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    @Override // a8.e
    public a8.o zza(String str) {
        z7.a0 a0Var = z7.d0.f36977l;
        z7.d0 d0Var = u7.k.C.f33309c;
        new z7.u((Context) this.f31915b, (String) this.f31916c, str, null).w();
        return a8.o.f311a;
    }

    public v(bi.b bVar) {
        this.f31914a = 8;
        this.f31916c = bVar;
        this.f31915b = new short[768];
    }

    public v(Context context, i4 i4Var) {
        this.f31914a = 5;
        ab.g gVar = new ab.g(9, false);
        try {
            d7.r.b(context);
            gVar.f348c = d7.r.a().c(b7.a.f2175e).a("PLAY_BILLING_LIBRARY", new a7.c("proto"), new a7.e() { // from class: com.android.billingclient.api.zzdm
                @Override // a7.e, k7.g
                public final Object apply(Object obj) {
                    return ((q4) obj).b();
                }
            });
        } catch (Throwable unused) {
            gVar.f347b = true;
        }
        this.f31916c = gVar;
        this.f31915b = i4Var;
    }

    public v(IBinder iBinder) throws RemoteException {
        this.f31914a = 6;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f31915b = new Messenger(iBinder);
            this.f31916c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f31916c = new u8.f(iBinder);
            this.f31915b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public /* synthetic */ v(Object obj) {
        this.f31914a = 9;
        this.f31916c = obj;
        this.f31915b = new ArrayList();
    }

    public v(x9.d1 d1Var, String str) {
        this.f31914a = 11;
        this.f31915b = str;
        this.f31916c = d1Var;
    }

    public v(k3 k3Var) {
        this.f31914a = 12;
        this.f31916c = k3Var;
    }

    public v(int i4) {
        this.f31914a = i4;
        switch (i4) {
            case 10:
                v8.e eVar = v8.e.f34207e;
                this.f31915b = new SparseIntArray();
                this.f31916c = eVar;
                break;
            default:
                this.f31915b = new n0.f(new androidx.compose.ui.node.a[16]);
                break;
        }
    }

    public v(androidx.compose.ui.node.a aVar) {
        this.f31914a = 0;
        this.f31915b = aVar;
        this.f31916c = l0.p.M(null, l0.o0.f26392e);
    }

    public v(od.b bVar) {
        this.f31914a = 3;
        this.f31915b = bVar;
        this.f31916c = new a3(bVar);
    }

    public v(s5.c processor, c6.a workTaskExecutor) {
        this.f31914a = 2;
        kotlin.jvm.internal.m.f(processor, "processor");
        kotlin.jvm.internal.m.f(workTaskExecutor, "workTaskExecutor");
        this.f31915b = processor;
        this.f31916c = workTaskExecutor;
    }

    public v(bc.b bVar) {
        this.f31914a = 15;
        this.f31916c = Collections.synchronizedMap(new HashMap());
        this.f31915b = bVar;
    }

    public v(z.r rVar) {
        this.f31914a = 13;
        this.f31915b = rVar;
        this.f31916c = new LinkedHashMap();
    }

    public v(ue.f fVar) {
        this.f31914a = 7;
        this.f31915b = fVar;
    }
}
