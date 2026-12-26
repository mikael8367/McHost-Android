package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class ob implements h2, kc, ve0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f11261d = new d(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11264c;

    public ob(lc lcVar) {
        this.f11262a = -1;
        this.f11263b = new byte[8];
        this.f11264c = lcVar;
    }

    public static ob c(String str, boolean z2) {
        return new ob(str, 1, Boolean.valueOf(z2));
    }

    public static ob i(long j, String str) {
        return new ob(str, 2, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.ads.h2
    public g2 a(q2 q2Var, long j) {
        long j10;
        long jZzn = q2Var.zzn();
        int iMin = (int) Math.min(112800L, q2Var.zzo() - jZzn);
        bn0 bn0Var = (bn0) this.f11264c;
        bn0Var.y(iMin);
        q2Var.i(bn0Var.f6617a, 0, iMin);
        int i4 = bn0Var.f6619c;
        long j11 = -1;
        long j12 = -1;
        long j13 = -9223372036854775807L;
        while (true) {
            if (bn0Var.B() < 188) {
                j10 = -9223372036854775807L;
                break;
            }
            byte[] bArr = bn0Var.f6617a;
            int i10 = bn0Var.f6618b;
            while (true) {
                if (i10 >= i4) {
                    j10 = -9223372036854775807L;
                    break;
                }
                j10 = -9223372036854775807L;
                if (bArr[i10] == 71) {
                    break;
                }
                i10++;
            }
            int i11 = i10 + 188;
            if (i11 > i4) {
                break;
            }
            long jQ = iz.q(bn0Var, i10, this.f11262a);
            if (jQ != j10) {
                long jC = ((xq0) this.f11263b).c(jQ);
                if (jC > j) {
                    return j13 == j10 ? new g2(-1, jC, jZzn) : new g2(0, -9223372036854775807L, jZzn + j12);
                }
                j13 = jC;
                long j14 = i10;
                if (100000 + j13 > j) {
                    return new g2(0, -9223372036854775807L, jZzn + j14);
                }
                j12 = j14;
            }
            bn0Var.E(i11);
            j11 = i11;
        }
        return j13 != j10 ? new g2(-2, j13, jZzn + j11) : g2.f8155d;
    }

    public int b() {
        int i4 = this.f11262a;
        if (i4 != 2) {
            return i4 != 3 ? 0 : 512;
        }
        return 2048;
    }

    public Object d(int i4) {
        SparseArray sparseArray = (SparseArray) this.f11263b;
        if (this.f11262a == -1) {
            this.f11262a = 0;
        }
        while (true) {
            int i10 = this.f11262a;
            if (i10 <= 0 || i4 >= sparseArray.keyAt(i10)) {
                break;
            }
            this.f11262a--;
        }
        while (this.f11262a < sparseArray.size() - 1 && i4 >= sparseArray.keyAt(this.f11262a + 1)) {
            this.f11262a++;
        }
        return sparseArray.valueAt(this.f11262a);
    }

    @Override // com.google.android.gms.internal.ads.kc
    public rc e(rc rcVar, int i4, int i10) {
        if (i4 < 0 || i4 > i10 || i10 > rcVar.f12374a.length) {
            throw new IndexOutOfBoundsException();
        }
        byte[] bArr = new byte[i10 - i4];
        int i11 = 0;
        while (i4 < i10) {
            bArr[i11] = h(rcVar, i4);
            i4++;
            i11++;
        }
        return rc.e(bArr);
    }

    public void f(Object obj, Object obj2) {
        int i4 = this.f11262a + 1;
        Object[] objArr = (Object[]) this.f11263b;
        int length = objArr.length;
        int i10 = i4 + i4;
        if (i10 > length) {
            this.f11263b = Arrays.copyOf(objArr, p61.d(length, i10));
        }
        r41.m(obj, obj2);
        Object[] objArr2 = (Object[]) this.f11263b;
        int i11 = this.f11262a;
        int i12 = i11 + i11;
        objArr2[i12] = obj;
        objArr2[i12 + 1] = obj2;
        this.f11262a = i11 + 1;
    }

    public synchronized byte[] g(int i4) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f11264c;
            if (i10 >= arrayList.size()) {
                return new byte[i4];
            }
            byte[] bArr = (byte[]) arrayList.get(i10);
            int length = bArr.length;
            if (length >= i4) {
                this.f11262a -= length;
                arrayList.remove(i10);
                ((ArrayList) this.f11263b).remove(bArr);
                return bArr;
            }
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.kc
    public byte h(rc rcVar, int i4) {
        byte[] bArr = (byte[]) this.f11263b;
        int i10 = ((((~1264448664) & 231739608) | 1128901767) + ((1264448664 & 479203675) | 860794247)) - 1823332376;
        int i11 = 1761855727 % 1384724137;
        int i12 = (((((~143154913) & 992498304) | 439467622) + ((143154913 & 1627930754) | 1212551295)) - (-2089988634)) ^ (2033018190 % 70061690);
        int i13 = ((((~1661299468) & 613450408) | 2017391535) + ((1661299468 & 109051904) | 2071555381)) - (-441392543);
        int i14 = 1694830070 % 1383960411;
        int i15 = i4 >>> i12;
        if (i15 != this.f11262a) {
            ((lc) this.f11264c).g(i15, bArr);
            this.f11262a = i15;
        }
        int i16 = i13 ^ i14;
        return (byte) (((rcVar.b(i4) ^ bArr[i4 % (i10 ^ i11)]) << i16) >> i16);
    }

    public void j(ki kiVar) {
        synchronized (this.f11263b) {
            try {
                Iterator it = ((LinkedList) this.f11264c).iterator();
                while (it.hasNext()) {
                    ki kiVar2 = (ki) it.next();
                    u7.k kVar = u7.k.C;
                    if (kVar.f33314h.g().l()) {
                        if (!kVar.f33314h.g().m() && !kiVar.equals(kiVar2) && kiVar2.f9845q.equals(kiVar.f9845q)) {
                            it.remove();
                            return;
                        }
                    } else if (!kiVar.equals(kiVar2) && kiVar2.f9843o.equals(kiVar.f9843o)) {
                        it.remove();
                        return;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void k(Set set) {
        if (set instanceof Collection) {
            int size = set.size() + this.f11262a;
            Object[] objArr = (Object[]) this.f11263b;
            int length = objArr.length;
            int i4 = size + size;
            if (i4 > length) {
                this.f11263b = Arrays.copyOf(objArr, p61.d(length, i4));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            f(entry.getKey(), entry.getValue());
        }
    }

    public synchronized void l(byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            if (length <= 4096) {
                ((ArrayList) this.f11263b).add(bArr);
                ArrayList arrayList = (ArrayList) this.f11264c;
                int iBinarySearch = Collections.binarySearch(arrayList, bArr, f11261d);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                arrayList.add(iBinarySearch, bArr);
                this.f11262a += length;
                synchronized (this) {
                    while (this.f11262a > 4096) {
                        byte[] bArr2 = (byte[]) ((ArrayList) this.f11263b).remove(0);
                        ((ArrayList) this.f11264c).remove(bArr2);
                        this.f11262a -= bArr2.length;
                    }
                }
            }
        }
    }

    public w71 m() {
        return p(true);
    }

    public void n(ki kiVar) {
        synchronized (this.f11263b) {
            try {
                LinkedList linkedList = (LinkedList) this.f11264c;
                if (linkedList.size() >= 10) {
                    int size = linkedList.size();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 30);
                    sb2.append("Queue is full, current size = ");
                    sb2.append(size);
                    String string = sb2.toString();
                    int i4 = z7.z.f37050b;
                    a8.m.a(string);
                    linkedList.remove(0);
                }
                int i10 = this.f11262a;
                this.f11262a = i10 + 1;
                kiVar.f9840l = i10;
                synchronized (kiVar.f9836g) {
                    try {
                        int i11 = kiVar.f9839k;
                        int i12 = kiVar.f9840l;
                        int i13 = kiVar.f9831b;
                        if (!kiVar.f9833d) {
                            i13 = (i12 * i13) + (i11 * kiVar.f9830a);
                        }
                        if (i13 > kiVar.f9842n) {
                            kiVar.f9842n = i13;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                linkedList.add(kiVar);
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public Object o() {
        String str = (String) this.f11263b;
        Object obj = this.f11264c;
        vl vlVar = (vl) rn.f12460a.get();
        if (vlVar == null) {
            if (rn.f12461b.get() == null) {
                return obj;
            }
            throw new ClassCastException();
        }
        SharedPreferences sharedPreferences = vlVar.f13914a;
        int i4 = this.f11262a - 1;
        if (i4 == 0) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            try {
                return Boolean.valueOf(sharedPreferences.getBoolean(str, zBooleanValue));
            } catch (ClassCastException unused) {
                return Boolean.valueOf(sharedPreferences.getString(str, String.valueOf(zBooleanValue)));
            }
        }
        if (i4 == 1) {
            long jLongValue = ((Long) obj).longValue();
            try {
                return Long.valueOf(sharedPreferences.getLong(str, jLongValue));
            } catch (ClassCastException unused2) {
                return Long.valueOf(sharedPreferences.getInt(str, (int) jLongValue));
            }
        }
        if (i4 != 2) {
            return sharedPreferences.getString(str, (String) obj);
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        try {
            return Double.valueOf(sharedPreferences.getFloat(str, (float) dDoubleValue));
        } catch (ClassCastException unused3) {
            return Double.valueOf(sharedPreferences.getString(str, String.valueOf(dDoubleValue)));
        }
    }

    public w71 p(boolean z2) {
        w61 w61Var;
        w61 w61Var2;
        if (z2 && (w61Var2 = (w61) this.f11264c) != null) {
            throw w61Var2.a();
        }
        w71 w71VarD = w71.d(this.f11262a, (Object[]) this.f11263b, this);
        if (!z2 || (w61Var = (w61) this.f11264c) == null) {
            return w71VarD;
        }
        throw w61Var.a();
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo33zza(Object obj) {
        int i4 = wu1.f14302x0;
        ((fe) obj).J((we) this.f11263b, (we) this.f11264c, this.f11262a);
    }

    @Override // com.google.android.gms.internal.ads.h2
    public void zzb() {
        byte[] bArr = zr0.f15761b;
        int length = bArr.length;
        ((bn0) this.f11264c).z(0, bArr);
    }

    @Override // com.google.android.gms.internal.ads.kc
    /* JADX INFO: renamed from: zzc */
    public /* bridge */ /* synthetic */ kc mo35zzc() {
        return new ob((lc) this.f11264c);
    }

    public ob(String str, int i4, Object obj) {
        this.f11263b = str;
        this.f11264c = obj;
        this.f11262a = i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ob(int i4, boolean z2) {
        this(4);
        switch (i4) {
            case 4:
                this.f11263b = new Object();
                this.f11264c = new LinkedList();
                break;
            case 7:
                break;
            case 9:
                qx1 qx1Var = qx1.C;
                this.f11263b = new SparseArray();
                this.f11264c = qx1Var;
                this.f11262a = -1;
                break;
            default:
                this.f11263b = new ArrayList();
                this.f11264c = new ArrayList(64);
                this.f11262a = 0;
                break;
        }
    }

    public ob(int i4) {
        this.f11263b = new Object[i4 + i4];
        this.f11262a = 0;
    }
}
