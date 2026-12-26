package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import cf.l3;
import com.google.android.gms.internal.ads.q3;
import com.google.android.gms.internal.measurement.bc;
import com.google.android.gms.internal.measurement.ce;
import com.google.android.gms.internal.measurement.ec;
import com.google.android.gms.internal.measurement.ee;
import com.google.android.gms.internal.measurement.fc;
import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.internal.measurement.wb;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.unity3d.services.UnityAdsConstants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import l0.x0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements com.google.android.gms.internal.p000firebaseauthapi.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6007a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6011e;

    /* JADX WARN: Code duplicated, block: B:116:0x0284  */
    /* JADX WARN: Code duplicated, block: B:117:0x0287  */
    /* JADX WARN: Code duplicated, block: B:120:0x028d  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:124:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02db  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:166:0x030f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    public j(ic icVar, q3 q3Var) {
        la.x xVarD;
        char c10;
        long j;
        long j10;
        String str;
        int i4 = 1;
        fc fcVar = icVar.f17334a;
        bc bcVar = icVar.f17335b;
        if (fcVar.f17178a.isEmpty()) {
            bc.A().equals(bcVar);
        }
        this.f6008b = bcVar.t();
        this.f6009c = bcVar.u();
        bcVar.getClass();
        bcVar.getClass();
        Map mapY = bcVar.x() == 0 ? null : bcVar.y();
        if (mapY != null) {
            Set setKeySet = mapY.keySet();
            if (!(setKeySet instanceof la.i) || (setKeySet instanceof SortedSet) || ((la.i) setKeySet).g()) {
                Object[] array = setKeySet.toArray();
                la.i.j(array, array.length);
            }
        } else {
            Object[] objArr = la.y.E;
        }
        fc fcVar2 = icVar.f17334a;
        char c11 = 3;
        if (bcVar.x() > 0) {
            Collection<wb> collectionValues = bcVar.y().values();
            if (collectionValues == null) {
                xVarD = la.x.C;
            } else {
                j0 j0Var = new j0(4);
                for (wb wbVar : collectionValues) {
                    int iH = wbVar.H();
                    int i10 = iH - 1;
                    if (iH == 0) {
                        throw null;
                    }
                    if (i10 == 0) {
                        j0Var.o(wbVar.t(), Long.valueOf(wbVar.u()));
                    } else if (i10 == 1) {
                        j0Var.o(wbVar.t(), Boolean.valueOf(wbVar.v()));
                    } else if (i10 == 2) {
                        j0Var.o(wbVar.t(), Double.valueOf(wbVar.w()));
                    } else if (i10 == 3) {
                        j0Var.o(wbVar.t(), wbVar.x());
                    } else {
                        if (i10 != 4) {
                            throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(wbVar.t())));
                        }
                        j0Var.o(wbVar.t(), wbVar.y().k());
                    }
                }
                xVarD = j0Var.d(false);
            }
            if (!xVarD.isEmpty()) {
                HashMap map = new HashMap(xVarD);
                la.k kVar = fcVar2.f17178a;
                la.j jVar = new la.j();
                com.google.android.gms.internal.play_billing.f0 it = kVar.iterator();
                while (true) {
                    la.d dVar = (la.d) it;
                    if (!dVar.hasNext()) {
                        for (String str2 : map.keySet()) {
                            Object obj = map.get(str2);
                            int length = str2.length();
                            if (length <= 19) {
                                if (length == 0) {
                                    c10 = c11;
                                } else {
                                    c10 = c11;
                                    long jCharAt = str2.charAt(0) - '0';
                                    if (jCharAt >= 1) {
                                        if (jCharAt <= 9) {
                                            int i11 = i4;
                                            while (true) {
                                                if (i11 >= length) {
                                                    j = 0;
                                                    if (jCharAt >= 0 && jCharAt <= 2305843009213693951L) {
                                                        j10 = jCharAt;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                int iCharAt = str2.charAt(i11) - '0';
                                                j = 0;
                                                if (!((iCharAt < 0) | (iCharAt > 9))) {
                                                    jCharAt = (jCharAt * 10) + ((long) iCharAt);
                                                    i11++;
                                                }
                                            }
                                        }
                                        if (j10 == j) {
                                            str = str2;
                                        } else {
                                            str = null;
                                        }
                                        if (obj instanceof String) {
                                            jVar.a(new ec(j10, str, 4, 0L, obj));
                                        } else if (obj instanceof byte[]) {
                                            jVar.a(new ec(j10, str, 5, 0L, obj));
                                        } else if (obj instanceof Boolean) {
                                            jVar.a(new ec(j10, str, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                                        } else if (obj instanceof Long) {
                                            jVar.a(new ec(j10, str, 2, ((Long) obj).longValue(), null));
                                        } else {
                                            if (obj instanceof Double) {
                                                String strValueOf = String.valueOf(obj);
                                                throw new IllegalStateException(s.f0.q(new StringBuilder(str2.length() + 28 + strValueOf.length()), "Cannot serialize override ", str2, ": ", strValueOf));
                                            }
                                            jVar.a(new ec(j10, str, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                                        }
                                        c11 = c10;
                                        i4 = 1;
                                    }
                                    j10 = j;
                                    if (j10 == j) {
                                        str = str2;
                                    } else {
                                        str = null;
                                    }
                                    if (obj instanceof String) {
                                        jVar.a(new ec(j10, str, 4, 0L, obj));
                                    } else if (obj instanceof byte[]) {
                                        jVar.a(new ec(j10, str, 5, 0L, obj));
                                    } else if (obj instanceof Boolean) {
                                        jVar.a(new ec(j10, str, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                                    } else if (obj instanceof Long) {
                                        jVar.a(new ec(j10, str, 2, ((Long) obj).longValue(), null));
                                    } else {
                                        if (obj instanceof Double) {
                                            String strValueOf2 = String.valueOf(obj);
                                            throw new IllegalStateException(s.f0.q(new StringBuilder(str2.length() + 28 + strValueOf2.length()), "Cannot serialize override ", str2, ": ", strValueOf2));
                                        }
                                        jVar.a(new ec(j10, str, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                                    }
                                    c11 = c10;
                                    i4 = 1;
                                }
                                j = 0;
                                j10 = 0;
                                if (j10 == j) {
                                    str = str2;
                                } else {
                                    str = null;
                                }
                                if (obj instanceof String) {
                                    jVar.a(new ec(j10, str, 4, 0L, obj));
                                } else if (obj instanceof byte[]) {
                                    jVar.a(new ec(j10, str, 5, 0L, obj));
                                } else if (obj instanceof Boolean) {
                                    jVar.a(new ec(j10, str, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                                } else if (obj instanceof Long) {
                                    jVar.a(new ec(j10, str, 2, ((Long) obj).longValue(), null));
                                } else {
                                    if (obj instanceof Double) {
                                        String strValueOf3 = String.valueOf(obj);
                                        throw new IllegalStateException(s.f0.q(new StringBuilder(str2.length() + 28 + strValueOf3.length()), "Cannot serialize override ", str2, ": ", strValueOf3));
                                    }
                                    jVar.a(new ec(j10, str, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                                }
                                c11 = c10;
                                i4 = 1;
                            } else {
                                c10 = c11;
                            }
                            j = 0;
                            j10 = j;
                            if (j10 == j) {
                                str = str2;
                            } else {
                                str = null;
                            }
                            if (obj instanceof String) {
                                jVar.a(new ec(j10, str, 4, 0L, obj));
                            } else if (obj instanceof byte[]) {
                                jVar.a(new ec(j10, str, 5, 0L, obj));
                            } else if (obj instanceof Boolean) {
                                jVar.a(new ec(j10, str, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                            } else if (obj instanceof Long) {
                                jVar.a(new ec(j10, str, 2, ((Long) obj).longValue(), null));
                            } else {
                                if (obj instanceof Double) {
                                    String strValueOf4 = String.valueOf(obj);
                                    throw new IllegalStateException(s.f0.q(new StringBuilder(str2.length() + 28 + strValueOf4.length()), "Cannot serialize override ", str2, ": ", strValueOf4));
                                }
                                jVar.a(new ec(j10, str, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                            }
                            c11 = c10;
                            i4 = 1;
                        }
                        fcVar2 = new fc(jVar.c());
                        break;
                    }
                    ec ecVar = (ec) dVar.next();
                    Object obj2 = ecVar.f17148b;
                    long j11 = ecVar.f17147a;
                    Object objRemove = map.remove(obj2 == null ? Long.toString(j11) : obj2);
                    if (objRemove == null) {
                        jVar.a(ecVar);
                    } else if (objRemove instanceof String) {
                        jVar.a(new ec(ecVar.f17147a, ecVar.f17148b, 4, 0L, objRemove));
                    } else if (objRemove instanceof byte[]) {
                        jVar.a(new ec(ecVar.f17147a, ecVar.f17148b, 5, 0L, objRemove));
                    } else if (objRemove instanceof Boolean) {
                        jVar.a(new ec(ecVar.f17147a, ecVar.f17148b, ((Boolean) objRemove).booleanValue() ? 1 : 0, 0L, null));
                    } else if (objRemove instanceof Long) {
                        jVar.a(new ec(ecVar.f17147a, ecVar.f17148b, 2, ((Long) objRemove).longValue(), null));
                    } else {
                        if (!(objRemove instanceof Double)) {
                            String string = ecVar.f17148b;
                            string = string == null ? Long.toString(j11) : string;
                            String string2 = objRemove.toString();
                            throw new IllegalStateException(s.f0.q(new StringBuilder(s.f0.h(46, string) + string2.length()), "Cannot serialize override for existing flag ", string, ": ", string2));
                        }
                        jVar.a(new ec(ecVar.f17147a, ecVar.f17148b, 3, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null));
                    }
                }
            }
        }
        int size = ((la.z) fcVar2.f17178a).C.size() + 3;
        ea.z.d(size, "expectedSize");
        j0 j0Var2 = new j0(size);
        com.google.android.gms.internal.play_billing.f0 it2 = fcVar2.f17178a.iterator();
        while (true) {
            la.d dVar2 = (la.d) it2;
            if (!dVar2.hasNext()) {
                j0Var2.o("__phenotype_server_token", bcVar.v());
                j0Var2.o("__phenotype_snapshot_token", bcVar.t());
                j0Var2.o("__phenotype_configuration_version", Long.valueOf(bcVar.w()));
                this.f6010d = j0Var2.d(false);
                this.f6011e = q3Var;
                return;
            }
            ec ecVar2 = (ec) dVar2.next();
            String string3 = ecVar2.f17148b;
            if (string3 == null) {
                string3 = Long.toString(ecVar2.f17147a);
            }
            j0Var2.o(string3, ecVar2.a());
        }
    }

    public boolean a(float f10, float f11) {
        ViewParent viewParentD;
        if (this.f6007a && (viewParentD = d(0)) != null) {
            try {
                return viewParentD.onNestedPreFling((NestedScrollView) this.f6010d, f10, f11);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onNestedPreFling", e10);
            }
        }
        return false;
    }

    public boolean b(int i4, int i10, int i11, int[] iArr, int[] iArr2) {
        ViewParent viewParentD;
        int i12;
        int i13;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f6010d;
        if (!this.f6007a || (viewParentD = d(i11)) == null) {
            return false;
        }
        if (i4 == 0 && i10 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            i12 = iArr2[0];
            i13 = iArr2[1];
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (iArr == null) {
            if (((int[]) this.f6011e) == null) {
                this.f6011e = new int[2];
            }
            iArr = (int[]) this.f6011e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParentD instanceof e3.j) {
            ((e3.j) viewParentD).d(i4, i10, i11, iArr);
        } else if (i11 == 0) {
            try {
                viewParentD.onNestedPreScroll(nestedScrollView, i4, i10, iArr);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onNestedPreScroll", e10);
            }
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i12;
            iArr2[1] = iArr2[1] - i13;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public boolean c(int i4, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        ViewParent viewParentD;
        int i14;
        int i15;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f6010d;
        if (this.f6007a && (viewParentD = d(i13)) != null) {
            if (i4 != 0 || i10 != 0 || i11 != 0 || i12 != 0) {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i14 = iArr[0];
                    i15 = iArr[1];
                } else {
                    i14 = 0;
                    i15 = 0;
                }
                if (iArr2 == null) {
                    if (((int[]) this.f6011e) == null) {
                        this.f6011e = new int[2];
                    }
                    int[] iArr4 = (int[]) this.f6011e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentD instanceof e3.k) {
                    ((e3.k) viewParentD).h(nestedScrollView, i4, i10, i11, i12, i13, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i11;
                    iArr3[1] = iArr3[1] + i12;
                    if (viewParentD instanceof e3.j) {
                        ((e3.j) viewParentD).a(nestedScrollView, i4, i10, i11, i12, i13);
                    } else if (i13 == 0) {
                        try {
                            viewParentD.onNestedScroll(nestedScrollView, i4, i10, i11, i12);
                        } catch (AbstractMethodError e10) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentD + " does not implement interface method onNestedScroll", e10);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i14;
                    iArr[1] = iArr[1] - i15;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public ViewParent d(int i4) {
        if (i4 == 0) {
            return (ViewParent) this.f6008b;
        }
        if (i4 != 1) {
            return null;
        }
        return (ViewParent) this.f6009c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int e(com.google.android.gms.internal.p000firebaseauthapi.f fVar, t1.s sVar, boolean z2) {
        int i4;
        Object[] objArr;
        int i10;
        j7 j7Var = (j7) this.f6009c;
        s1.s sVar2 = (s1.s) this.f6011e;
        if (this.f6007a) {
            return 0;
        }
        try {
            this.f6007a = true;
            b1.p pVarL = ((xc.c) this.f6010d).l(fVar, sVar);
            q.j jVar = (q.j) pVarL.f1847b;
            int iD = jVar.d();
            while (true) {
                if (i4 >= iD) {
                    objArr = true;
                    break;
                }
                n1.q qVar = (n1.q) jVar.e(i4);
                i4 = (qVar.f28320d || qVar.f28324h) ? 0 : i4 + 1;
                objArr = false;
                break;
            }
            int iD2 = jVar.d();
            for (int i11 = 0; i11 < iD2; i11++) {
                n1.q qVar2 = (n1.q) jVar.e(i11);
                if (objArr != false || n1.o.a(qVar2)) {
                    ((androidx.compose.ui.node.a) this.f6008b).v(qVar2.f28319c, (s1.s) this.f6011e, qVar2.f28325i == 1, true);
                    if (!sVar2.isEmpty()) {
                        j7Var.f(qVar2.f28317a, sVar2);
                        sVar2.clear();
                    }
                }
            }
            ((n1.g) j7Var.f16543c).d();
            boolean zK = j7Var.k(pVarL, z2);
            if (!pVarL.f1846a) {
                int iD3 = jVar.d();
                for (int i12 = 0; i12 < iD3; i12++) {
                    n1.q qVar3 = (n1.q) jVar.e(i12);
                    if (!c1.c.b(n1.o.f(qVar3, true), c1.c.f2936b) && qVar3.b()) {
                        i10 = 2;
                        int i13 = (zK ? 1 : 0) | i10;
                        this.f6007a = false;
                        return i13;
                    }
                }
            }
            i10 = 0;
            int i14 = (zK ? 1 : 0) | i10;
            this.f6007a = false;
            return i14;
        } catch (Throwable th2) {
            this.f6007a = false;
            throw th2;
        }
    }

    public void f() {
        if (this.f6007a) {
            return;
        }
        q.j jVar = (q.j) ((xc.c) this.f6010d).f35910b;
        int i4 = jVar.f30077d;
        Object[] objArr = jVar.f30076c;
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            objArr[i11] = null;
        }
        jVar.f30077d = 0;
        jVar.f30074a = false;
        n1.g gVar = (n1.g) ((j7) this.f6009c).f16543c;
        n0.f fVar = gVar.f28304a;
        int i12 = fVar.f28283c;
        if (i12 > 0) {
            Object[] objArr2 = fVar.f28281a;
            do {
                ((n1.f) objArr2[i10]).f();
                i10++;
            } while (i10 < i12);
        }
        gVar.f28304a.f();
    }

    public void g(int i4, int i10) {
        if (i4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException(("Index should be non-negative (" + i4 + ')').toString());
        }
        ((x0) this.f6008b).i(i4);
        z.u uVar = (z.u) this.f6011e;
        if (i4 != uVar.f36867b) {
            uVar.f36867b = i4;
            int i11 = (i4 / 30) * 30;
            uVar.f36866a.setValue(l3.L(Math.max(i11 - 100, 0), i11 + 130));
        }
        ((x0) this.f6009c).i(i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("email", (String) this.f6008b);
        jSONObject.put("password", (String) this.f6009c);
        jSONObject.put("returnSecureToken", this.f6007a);
        String str = (String) this.f6010d;
        if (str != null) {
            jSONObject.put("tenantId", str);
        }
        String str2 = (String) this.f6011e;
        if (str2 != null) {
            b8.J(jSONObject, "captchaResponse", str2);
        } else {
            jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
        }
        return jSONObject.toString();
    }

    public j(ce ceVar, q3 q3Var) {
        ce.A().equals(ceVar);
        this.f6008b = ceVar.t();
        this.f6009c = ceVar.u();
        int i4 = la.i.f26569c;
        Object[] objArr = la.y.E;
        int iY = ceVar.y() + 3;
        ea.z.d(iY, "expectedSize");
        j0 j0Var = new j0(iY);
        for (ee eeVar : ceVar.x()) {
            int iG = eeVar.G();
            int i10 = iG - 1;
            if (iG == 0) {
                throw null;
            }
            if (i10 == 0) {
                j0Var.o(eeVar.t(), Long.valueOf(eeVar.u()));
            } else if (i10 == 1) {
                j0Var.o(eeVar.t(), Boolean.valueOf(eeVar.v()));
            } else if (i10 == 2) {
                j0Var.o(eeVar.t(), Double.valueOf(eeVar.w()));
            } else if (i10 == 3) {
                j0Var.o(eeVar.t(), eeVar.x());
            } else if (i10 == 4) {
                j0Var.o(eeVar.t(), eeVar.y().k());
            }
        }
        j0Var.o("__phenotype_server_token", ceVar.v());
        j0Var.o("__phenotype_snapshot_token", ceVar.t());
        j0Var.o("__phenotype_configuration_version", Long.valueOf(ceVar.w()));
        this.f6010d = j0Var.d(false);
        this.f6011e = q3Var;
    }
}
