package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b02 implements uz1, tz1 {
    public z02 C;
    public uz1[] D;
    public lz1 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final uz1[] f6396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f6397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f6398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f6399d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f6400e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f6401f;

    public b02(long[] jArr, uz1... uz1VarArr) {
        this.f6396a = uz1VarArr;
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        this.E = new lz1(r71Var, r71Var);
        this.f6398c = new IdentityHashMap();
        this.D = new uz1[0];
        this.f6397b = new boolean[uz1VarArr.length];
        for (int i4 = 0; i4 < uz1VarArr.length; i4++) {
            long j = jArr[i4];
            if (j != 0) {
                this.f6397b[i4] = true;
                this.f6396a[i4] = new x02(uz1VarArr[i4], j);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final void a(long j) {
        this.E.a(j);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.tz1
    public final void b(uz1 uz1Var) {
        uz1[] uz1VarArr;
        ArrayList arrayList = this.f6399d;
        arrayList.remove(uz1Var);
        if (arrayList.isEmpty()) {
            int i4 = 0;
            int i10 = 0;
            while (true) {
                uz1VarArr = this.f6396a;
                if (i4 >= uz1VarArr.length) {
                    break;
                }
                i10 += uz1VarArr[i4].zzn().f15508a;
                i4++;
            }
            ii[] iiVarArr = new ii[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < uz1VarArr.length; i12++) {
                z02 z02VarZzn = uz1VarArr[i12].zzn();
                int i13 = z02VarZzn.f15508a;
                int i14 = 0;
                while (i14 < i13) {
                    ii iiVarA = z02VarZzn.a(i14);
                    int i15 = iiVarA.f9061a;
                    jy1[] jy1VarArr = new jy1[i15];
                    int i16 = 0;
                    while (i16 < i15) {
                        jy1 jy1Var = iiVarA.f9064d[i16];
                        jy1Var.getClass();
                        nx1 nx1Var = new nx1(jy1Var);
                        String str = jy1Var.f9547a;
                        if (str == null) {
                            str = "";
                        }
                        uz1[] uz1VarArr2 = uz1VarArr;
                        int i17 = i11;
                        StringBuilder sb2 = new StringBuilder(str.length() + s.f0.e(i12, 1));
                        sb2.append(i12);
                        sb2.append(":");
                        sb2.append(str);
                        nx1Var.f11025a = sb2.toString();
                        String str2 = jy1Var.f9558m;
                        if (str2 != null) {
                            StringBuilder sb3 = new StringBuilder(s.f0.e(i12, 1) + str2.length());
                            sb3.append(i12);
                            sb3.append(":");
                            sb3.append(str2);
                            nx1Var.f11035l = sb3.toString();
                        }
                        jy1VarArr[i16] = new jy1(nx1Var);
                        i16++;
                        uz1VarArr = uz1VarArr2;
                        i11 = i17;
                    }
                    uz1[] uz1VarArr3 = uz1VarArr;
                    int i18 = i11;
                    String str3 = iiVarA.f9062b;
                    StringBuilder sb4 = new StringBuilder(s.f0.e(i12, 1) + String.valueOf(str3).length());
                    sb4.append(i12);
                    sb4.append(":");
                    sb4.append(str3);
                    ii iiVar = new ii(sb4.toString(), jy1VarArr);
                    this.f6400e.put(iiVar, iiVarA);
                    i11 = i18 + 1;
                    iiVarArr[i18] = iiVar;
                    i14++;
                    uz1VarArr = uz1VarArr3;
                }
            }
            this.C = new z02(iiVarArr);
            ?? r7 = this.f6401f;
            r7.getClass();
            r7.b(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void c(tz1 tz1Var, long j) {
        this.f6401f = tz1Var;
        ArrayList arrayList = this.f6399d;
        uz1[] uz1VarArr = this.f6396a;
        Collections.addAll(arrayList, uz1VarArr);
        for (uz1 uz1Var : uz1VarArr) {
            uz1Var.c(this, j);
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long d(s[] sVarArr, boolean[] zArr, s02[] s02VarArr, boolean[] zArr2, long j) {
        int length;
        IdentityHashMap identityHashMap;
        int length2 = sVarArr.length;
        int[] iArr = new int[length2];
        int[] iArr2 = new int[length2];
        int i4 = 0;
        int i10 = 0;
        while (true) {
            length = sVarArr.length;
            identityHashMap = this.f6398c;
            if (i10 >= length) {
                break;
            }
            s02 s02Var = s02VarArr[i10];
            Integer num = s02Var == null ? null : (Integer) identityHashMap.get(s02Var);
            iArr[i10] = num == null ? -1 : num.intValue();
            s sVar = sVarArr[i10];
            if (sVar != null) {
                String str = sVar.zza().f9062b;
                iArr2[i10] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i10] = -1;
            }
            i10++;
        }
        identityHashMap.clear();
        s02[] s02VarArr2 = new s02[length];
        s02[] s02VarArr3 = new s02[length];
        s[] sVarArr2 = new s[length];
        uz1[] uz1VarArr = this.f6396a;
        ArrayList arrayList = new ArrayList(uz1VarArr.length);
        long j10 = j;
        int i11 = 0;
        while (i11 < uz1VarArr.length) {
            int i12 = i4;
            while (i12 < sVarArr.length) {
                s02VarArr3[i12] = iArr[i12] == i11 ? s02VarArr[i12] : null;
                if (iArr2[i12] == i11) {
                    s sVar2 = sVarArr[i12];
                    sVar2.getClass();
                    ii iiVar = (ii) this.f6400e.get(sVar2.zza());
                    iiVar.getClass();
                    sVarArr2[i12] = new a02(sVar2, iiVar);
                } else {
                    sVarArr2[i12] = null;
                }
                i12++;
                iArr2 = iArr2;
                iArr = iArr;
            }
            int[] iArr3 = iArr2;
            int[] iArr4 = iArr;
            ArrayList arrayList2 = arrayList;
            uz1[] uz1VarArr2 = uz1VarArr;
            int i13 = i11;
            long jD = uz1VarArr[i11].d(sVarArr2, zArr, s02VarArr3, zArr2, j10);
            if (i13 == 0) {
                j10 = jD;
            } else if (jD != j10) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z2 = false;
            for (int i14 = 0; i14 < sVarArr.length; i14++) {
                if (iArr3[i14] == i13) {
                    s02 s02Var2 = s02VarArr3[i14];
                    s02Var2.getClass();
                    s02VarArr2[i14] = s02Var2;
                    identityHashMap.put(s02Var2, Integer.valueOf(i13));
                    z2 = true;
                } else if (iArr4[i14] == i13) {
                    iz.N(s02VarArr3[i14] == null);
                }
            }
            if (z2) {
                arrayList2.add(uz1VarArr2[i13]);
            }
            i11 = i13 + 1;
            arrayList = arrayList2;
            uz1VarArr = uz1VarArr2;
            iArr2 = iArr3;
            iArr = iArr4;
            i4 = 0;
        }
        int i15 = i4;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(s02VarArr2, i15, s02VarArr, i15, length);
        this.D = (uz1[]) arrayList3.toArray(new uz1[i15]);
        this.E = new lz1(arrayList3, s80.E(arrayList3, f21.j));
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long e(long j) {
        long jE = this.D[0].e(j);
        int i4 = 1;
        while (true) {
            uz1[] uz1VarArr = this.D;
            if (i4 >= uz1VarArr.length) {
                return jE;
            }
            if (uz1VarArr[i4].e(jE) != jE) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i4++;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.tz1
    public final /* bridge */ /* synthetic */ void f(t02 t02Var) {
        ?? r7 = this.f6401f;
        r7.getClass();
        r7.f(this);
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long g(long j, cw1 cw1Var) {
        uz1[] uz1VarArr = this.D;
        return (uz1VarArr.length > 0 ? uz1VarArr[0] : this.f6396a[0]).g(j, cw1Var);
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean h(hv1 hv1Var) {
        ArrayList arrayList = this.f6399d;
        if (arrayList.isEmpty()) {
            return this.E.h(hv1Var);
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((uz1) arrayList.get(i4)).h(hv1Var);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void i(long j) {
        for (uz1 uz1Var : this.D) {
            uz1Var.i(j);
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void u() {
        int i4 = 0;
        while (true) {
            uz1[] uz1VarArr = this.f6396a;
            if (i4 >= uz1VarArr.length) {
                return;
            }
            uz1VarArr[i4].u();
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzb() {
        return this.E.zzb();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzc() {
        return this.E.zzc();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean zze() {
        return this.E.zze();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void zzm() {
        int i4 = 0;
        while (true) {
            uz1[] uz1VarArr = this.f6396a;
            if (i4 >= uz1VarArr.length) {
                return;
            }
            uz1VarArr[i4].zzm();
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final z02 zzn() {
        z02 z02Var = this.C;
        z02Var.getClass();
        return z02Var;
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long zzs() {
        long j = -9223372036854775807L;
        for (uz1 uz1Var : this.D) {
            long jZzs = uz1Var.zzs();
            if (jZzs == -9223372036854775807L) {
                if (j != -9223372036854775807L && uz1Var.e(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (uz1 uz1Var2 : this.D) {
                    if (uz1Var2 == uz1Var) {
                        break;
                    }
                    if (uz1Var2.e(jZzs) != jZzs) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jZzs;
            } else if (jZzs != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }
}
