package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f8856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f8857g;

    public i0() {
        this.f8851a = 0;
        this.f8857g = new h0[5];
        this.f8856f = new ArrayList();
        this.f8852b = -1;
    }

    public Object a(Object key) {
        kotlin.jvm.internal.m.f(key, "key");
        return null;
    }

    public void b(boolean z2, Object key, Object oldValue, Object obj) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(oldValue, "oldValue");
    }

    public Object c(Object key) {
        Object objPut;
        kotlin.jvm.internal.m.f(key, "key");
        synchronized (((kj.d) this.f8857g)) {
            r.b bVar = (r.b) this.f8856f;
            bVar.getClass();
            Object obj = bVar.f31214a.get(key);
            if (obj != null) {
                this.f8854d++;
                return obj;
            }
            this.f8855e++;
            Object objA = a(key);
            if (objA == null) {
                return null;
            }
            synchronized (((kj.d) this.f8857g)) {
                r.b bVar2 = (r.b) this.f8856f;
                bVar2.getClass();
                objPut = bVar2.f31214a.put(key, objA);
                if (objPut != null) {
                    r.b bVar3 = (r.b) this.f8856f;
                    bVar3.getClass();
                    bVar3.f31214a.put(key, objPut);
                } else {
                    this.f8853c += f(key, objA);
                }
            }
            if (objPut != null) {
                b(false, key, objA, objPut);
                return objPut;
            }
            h(this.f8852b);
            return objA;
        }
    }

    public Object d(Object key, Object obj) {
        Object objPut;
        kotlin.jvm.internal.m.f(key, "key");
        synchronized (((kj.d) this.f8857g)) {
            this.f8853c += f(key, obj);
            r.b bVar = (r.b) this.f8856f;
            bVar.getClass();
            objPut = bVar.f31214a.put(key, obj);
            if (objPut != null) {
                this.f8853c -= f(key, objPut);
            }
        }
        if (objPut != null) {
            b(false, key, objPut, obj);
        }
        h(this.f8852b);
        return objPut;
    }

    public void e(Object key) {
        Object objRemove;
        kotlin.jvm.internal.m.f(key, "key");
        synchronized (((kj.d) this.f8857g)) {
            r.b bVar = (r.b) this.f8856f;
            bVar.getClass();
            objRemove = bVar.f31214a.remove(key);
            if (objRemove != null) {
                this.f8853c -= f(key, objRemove);
            }
        }
        if (objRemove != null) {
            b(false, key, objRemove, null);
        }
    }

    public int f(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (iG >= 0) {
            return iG;
        }
        String message = "Negative size: " + obj + '=' + obj2;
        kotlin.jvm.internal.m.f(message, "message");
        throw new IllegalStateException(message);
    }

    public int g(Object key, Object value) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(value, "value");
        return 1;
    }

    public void h(int i4) {
        Object key;
        Object value;
        while (true) {
            synchronized (((kj.d) this.f8857g)) {
                try {
                    if (this.f8853c < 0 || (((r.b) this.f8856f).f31214a.isEmpty() && this.f8853c != 0)) {
                        break;
                    }
                    if (this.f8853c > i4 && !((r.b) this.f8856f).f31214a.isEmpty()) {
                        Set setEntrySet = ((r.b) this.f8856f).f31214a.entrySet();
                        kotlin.jvm.internal.m.e(setEntrySet, "<get-entries>(...)");
                        Map.Entry entry = (Map.Entry) wf.m.l0(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        r.b bVar = (r.b) this.f8856f;
                        bVar.getClass();
                        kotlin.jvm.internal.m.f(key, "key");
                        bVar.f31214a.remove(key);
                        this.f8853c -= f(key, value);
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public void i(int i4, float f10) {
        h0 h0Var;
        h0[] h0VarArr = (h0[]) this.f8857g;
        ArrayList arrayList = (ArrayList) this.f8856f;
        if (this.f8852b != 1) {
            Collections.sort(arrayList, d.J);
            this.f8852b = 1;
        }
        int i10 = this.f8855e;
        if (i10 > 0) {
            int i11 = i10 - 1;
            this.f8855e = i11;
            h0Var = h0VarArr[i11];
        } else {
            h0Var = new h0();
        }
        int i12 = this.f8853c;
        this.f8853c = i12 + 1;
        h0Var.f8467a = i12;
        h0Var.f8468b = i4;
        h0Var.f8469c = f10;
        arrayList.add(h0Var);
        this.f8854d += i4;
        while (true) {
            int i13 = this.f8854d;
            if (i13 <= 2000) {
                return;
            }
            int i14 = i13 - 2000;
            h0 h0Var2 = (h0) arrayList.get(0);
            int i15 = h0Var2.f8468b;
            if (i15 <= i14) {
                this.f8854d -= i15;
                arrayList.remove(0);
                int i16 = this.f8855e;
                if (i16 < 5) {
                    this.f8855e = i16 + 1;
                    h0VarArr[i16] = h0Var2;
                }
            } else {
                h0Var2.f8468b = i15 - i14;
                this.f8854d -= i14;
            }
        }
    }

    public float j() {
        ArrayList arrayList = (ArrayList) this.f8856f;
        if (this.f8852b != 0) {
            Collections.sort(arrayList, d.I);
            this.f8852b = 0;
        }
        float f10 = this.f8854d;
        int i4 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            float f11 = 0.5f * f10;
            h0 h0Var = (h0) arrayList.get(i10);
            i4 += h0Var.f8468b;
            if (i4 >= f11) {
                return h0Var.f8469c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((h0) arrayList.get(arrayList.size() - 1)).f8469c;
    }

    public String toString() {
        String str;
        switch (this.f8851a) {
            case 1:
                synchronized (((kj.d) this.f8857g)) {
                    try {
                        int i4 = this.f8854d;
                        int i10 = this.f8855e + i4;
                        str = "LruCache[maxSize=" + this.f8852b + ",hits=" + this.f8854d + ",misses=" + this.f8855e + ",hitRate=" + (i10 != 0 ? (i4 * 100) / i10 : 0) + "%]";
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str;
            default:
                return super.toString();
        }
    }

    public i0(int i4) {
        this.f8851a = 1;
        this.f8852b = i4;
        if (i4 <= 0) {
            r.a.c("maxSize <= 0");
            throw null;
        }
        this.f8856f = new r.b(0);
        this.f8857g = new kj.d(14);
    }
}
