package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m02 implements uz1, r2, f0 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Map f10413e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final jy1 f10414f0;
    public final w C;
    public final long D;
    public final long E;
    public final ju0 G;
    public final i02 M;
    public Object N;
    public s4 O;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public hx0 W;
    public c3 X;
    public long Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f10415a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f10416a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yj1 f10417b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f10418b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bc1 f10419c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f10420c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u50 f10421d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f10422d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bc0 f10423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o02 f10424f;
    public final zq0 F = new zq0(1);
    public final dc0 H = new dc0();
    public final j02 I = new j02(this, 2);
    public final j02 J = new j02(this, 0);
    public final Handler K = zr0.p();
    public l02[] R = new l02[0];
    public r02[] Q = new r02[0];
    public g02[] P = new g02[0];
    public final ArrayList L = new ArrayList();

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        f10413e0 = Collections.unmodifiableMap(map);
        nx1 nx1Var = new nx1();
        nx1Var.f11025a = "icy";
        nx1Var.e("application/x-icy");
        f10414f0 = new jy1(nx1Var);
    }

    public m02(Uri uri, yj1 yj1Var, ju0 ju0Var, bc1 bc1Var, bc0 bc0Var, u50 u50Var, o02 o02Var, w wVar, int i4, long j) {
        this.f10415a = uri;
        this.f10417b = yj1Var;
        this.f10419c = bc1Var;
        this.f10423e = bc0Var;
        this.f10421d = u50Var;
        this.f10424f = o02Var;
        this.C = wVar;
        this.D = i4;
        this.G = ju0Var;
        this.E = j;
        i02 i02Var = new i02();
        i02Var.f8862a = 1;
        i02Var.f8864c = -9223372036854775807L;
        this.M = i02Var;
        this.f10416a0 = 1;
    }

    @Override // com.google.android.gms.internal.ads.r2
    public final void A(c3 c3Var) {
        this.K.post(new cr0(13, this, c3Var));
    }

    @Override // com.google.android.gms.internal.ads.r2
    public final l3 b(int i4, int i10) {
        return m(new l02(i4, false));
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void c(tz1 tz1Var, long j) {
        this.N = tz1Var;
        this.H.a();
        o();
    }

    /* JADX WARN: Code duplicated, block: B:119:0x022c  */
    /* JADX WARN: Code duplicated, block: B:128:0x024a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0269  */
    /* JADX WARN: Code duplicated, block: B:144:0x0276  */
    /* JADX WARN: Code duplicated, block: B:148:0x0282  */
    /* JADX WARN: Code duplicated, block: B:150:0x0288  */
    /* JADX WARN: Code duplicated, block: B:152:0x0292 A[LOOP:9: B:151:0x0290->B:152:0x0292, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:153:0x029b  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a1 A[LOOP:10: B:154:0x029f->B:155:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x02b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:166:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:167:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:188:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x027e A[EDGE_INSN: B:195:0x027e->B:146:0x027e BREAK  A[LOOP:8: B:140:0x0264->B:145:0x027b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x027b A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:150:0x0288, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:153:0x029b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // com.google.android.gms.internal.ads.uz1
    public final long d(s[] sVarArr, boolean[] zArr, s02[] s02VarArr, boolean[] zArr2, long j) {
        boolean z2;
        boolean z8;
        ArrayList arrayList;
        boolean z10;
        int i4;
        boolean z11;
        int length;
        boolean[] zArr3;
        int i10;
        int i11;
        g02[] g02VarArr;
        int i12;
        ?? r7;
        int i13;
        zq0 zq0Var;
        int i14;
        int i15;
        g02 g02Var;
        boolean z12;
        boolean z13;
        boolean z14;
        s sVar;
        boolean z15;
        Object obj;
        Object obj2;
        s[] sVarArr2 = sVarArr;
        long jE = j;
        r();
        hx0 hx0Var = this.W;
        z02 z02Var = (z02) hx0Var.f8827b;
        int i16 = z02Var.f15508a;
        r71 r71Var = z02Var.f15509b;
        boolean[] zArr4 = (boolean[]) hx0Var.f8829d;
        int i17 = this.f10418b0;
        boolean z16 = false;
        int i18 = 0;
        while (true) {
            if (i18 >= sVarArr2.length) {
                z2 = false;
                break;
            }
            s sVar2 = sVarArr2[i18];
            if (sVar2 != null) {
                int iIndexOf = r71Var.indexOf(sVar2.zza());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                if (Objects.equals(z02Var.a(iIndexOf).f9064d[0].f9560o, "application/x-itut-t35")) {
                    z2 = true;
                    break;
                }
            }
            i18++;
        }
        int i19 = 0;
        while (true) {
            int length2 = sVarArr2.length;
            z8 = z16;
            arrayList = this.L;
            if (i19 >= length2) {
                break;
            }
            ?? r14 = s02VarArr[i19];
            if (r14 != 0) {
                if (sVarArr2[i19] == null || !zArr[i19]) {
                    obj2 = null;
                } else if (z2) {
                    obj2 = null;
                    if (r14 instanceof e02) {
                    }
                }
                if (r14 instanceof e02) {
                    e02 e02Var = (e02) r14;
                    arrayList.remove(e02Var);
                    int i20 = e02Var.f7491a.f9594a;
                    iz.N(zArr4[i20]);
                    this.f10418b0--;
                    zArr4[i20] = z8;
                    int i21 = e02Var.f7492b.f9594a;
                    iz.N(zArr4[i21]);
                    this.f10418b0--;
                    zArr4[i21] = z8;
                } else {
                    int i22 = ((k02) r14).f9594a;
                    iz.N(zArr4[i22]);
                    this.f10418b0--;
                    zArr4[i22] = z8;
                }
                s02VarArr[i19] = obj2;
            }
            i19++;
            z16 = z8;
        }
        i02 i02Var = this.M;
        boolean z17 = (!i02Var.f8868g ? !(jE == 0 || this.V) : i17 == 0) ? z8 : true;
        boolean z18 = z8;
        boolean z19 = z18;
        ?? r15 = z18;
        while (r15 < sVarArr2.length) {
            if (s02VarArr[r15] != 0 || (sVar = sVarArr2[r15]) == null) {
                z13 = z2;
                z14 = z17;
            } else {
                z13 = z2;
                iz.N(sVar.zze() == 1 ? true : z8);
                iz.N(sVar.e(z8 ? 1 : 0) == 0);
                int iIndexOf2 = r71Var.indexOf(sVar.zza());
                if (iIndexOf2 < 0) {
                    iIndexOf2 = -1;
                }
                iz.N(!zArr4[iIndexOf2]);
                this.f10418b0++;
                zArr4[iIndexOf2] = true;
                boolean z20 = (sVar.zzc().f9566u ? 1 : 0) | (z19 ? 1 : 0);
                k02 k02Var = new k02(this, iIndexOf2, sVar.zzc().f9566u);
                int i23 = iIndexOf2;
                if (Build.VERSION.SDK_INT < 37 || z13 || !ea.b(sVar.zzc().f9560o)) {
                    z15 = z20;
                    obj = k02Var;
                    break;
                }
                int i24 = 0;
                z20 = z20;
                while (true) {
                    if (i24 >= i16) {
                        z15 = z20;
                        obj = k02Var;
                        break;
                    }
                    jy1 jy1Var = z02Var.a(i24).f9064d[0];
                    byte[] bArr = eb0.f7605a;
                    s sVar3 = sVar;
                    if (Objects.equals(jy1Var.f9560o, "application/x-itut-t35")) {
                        Iterator it = jy1Var.f9563r.iterator();
                        z20 = z20;
                        while (it.hasNext()) {
                            byte[] bArr2 = (byte[]) it.next();
                            Iterator it2 = it;
                            int length3 = bArr2.length;
                            byte[] bArr3 = eb0.f7609e;
                            boolean z21 = z20;
                            int length4 = bArr3.length;
                            int i25 = 5;
                            if (length3 >= 5) {
                                int i26 = 0;
                                while (true) {
                                    if (i26 >= i25) {
                                        iz.N(!zArr4[i24]);
                                        this.f10418b0++;
                                        zArr4[i24] = true;
                                        e02 e02Var2 = new e02(k02Var, new k02(this, i24, false), sVar3.zzc());
                                        arrayList.add(e02Var2);
                                        obj = e02Var2;
                                        z15 = z21;
                                        break;
                                    }
                                    int i27 = i26;
                                    if (bArr2[i26] != bArr3[i27]) {
                                        break;
                                    }
                                    i26 = i27 + 1;
                                    i25 = 5;
                                }
                            }
                            it = it2;
                            z20 = z21;
                        }
                    }
                    i24++;
                    sVar = sVar3;
                    z20 = z20;
                }
                s02VarArr[r15] = obj;
                zArr2[r15] = true;
                if (this.P[i23].f8149d.get()) {
                    z14 = z17 | i02Var.f8868g;
                } else if (z17) {
                    z14 = z17;
                } else {
                    r02 r02Var = this.Q[i23];
                    z14 = (r02Var.f12233p + r02Var.f12235r == 0 || r02Var.p(true, jE)) ? false : true;
                }
                z19 = z15;
            }
            z17 = z14;
            z2 = z13;
            r71Var = r71Var;
            z8 = false;
            sVarArr2 = sVarArr;
            r15++;
            z19 = z19;
        }
        if (this.f10418b0 == 0) {
            i02Var.f8866e = false;
            i02Var.f8867f = false;
            int i28 = i02Var.f8862a;
            if (i28 == 2 || i28 == 3) {
                i02Var.f8862a = 3;
            } else {
                z10 = true;
                i02Var.f8862a = 1;
            }
            i02Var.f8868g = z10;
            i4 = 0;
            while (true) {
                if (i4 < i16) {
                    z11 = false;
                    break;
                }
                if (!zArr4[i4] && ((boolean[]) this.W.f8828c)[i4]) {
                    z11 = true;
                    break;
                }
                i4++;
            }
            this.W.f8826a = z11;
            length = zArr4.length;
            zArr3 = new boolean[length];
            for (i10 = 0; i10 < length; i10++) {
                int i29 = z02Var.a(i10).f9063c;
                zArr3[i10] = (i29 == 2 && i29 != 4) || zArr4[i10];
            }
            i11 = 0;
            while (true) {
                g02VarArr = this.P;
                if (i11 < g02VarArr.length) {
                    break;
                }
                g02Var = g02VarArr[i11];
                z12 = zArr3[i11];
                g02Var.f8149d.set(!z12);
                if (!z12) {
                    g02Var.f8147b.g();
                }
                i11++;
            }
            if (this.f10418b0 == 0) {
                i13 = i02Var.f8862a;
                zq0Var = this.F;
                if (i13 != 3) {
                    for (r02 r02Var2 : this.Q) {
                        r02Var2.g();
                    }
                    e0 e0Var = (e0) zq0Var.f15753c;
                    e0Var.getClass();
                    e0Var.a(false);
                    return jE;
                }
                zq0Var.f15754d = null;
                for (r02 r02Var3 : this.Q) {
                    r02Var3.m(false);
                }
            } else if (z17) {
                jE = e(jE);
                for (i12 = 0; i12 < s02VarArr.length; i12++) {
                    r7 = s02VarArr[i12];
                    if (r7 != 0) {
                        zArr2[i12] = true;
                        if (r7 instanceof e02) {
                            e02 e02Var3 = (e02) r7;
                            e02Var3.f7495e.clear();
                            e02Var3.f7497g = null;
                            e02Var3.f7498h = -9223372036854775807L;
                            e02Var3.f7499i = false;
                            e02Var3.j = false;
                            e02Var3.f7494d.j();
                        }
                    }
                }
            }
            return jE;
        }
        if (i02Var.f8867f || !i02Var.f8868g) {
            i02Var.f8867f = z19;
        }
        z10 = true;
        i02Var.f8868g = z10;
        i4 = 0;
        while (true) {
            if (i4 < i16) {
                z11 = false;
                break;
            }
            if (!zArr4[i4]) {
            }
            i4++;
        }
        this.W.f8826a = z11;
        length = zArr4.length;
        zArr3 = new boolean[length];
        while (i10 < length) {
            int i210 = z02Var.a(i10).f9063c;
            zArr3[i10] = (i210 == 2 && i210 != 4) || zArr4[i10];
        }
        i11 = 0;
        while (true) {
            g02VarArr = this.P;
            if (i11 < g02VarArr.length) {
                break;
                break;
            }
            g02Var = g02VarArr[i11];
            z12 = zArr3[i11];
            g02Var.f8149d.set(!z12);
            if (!z12) {
                g02Var.f8147b.g();
            }
            i11++;
        }
        if (this.f10418b0 == 0) {
            i13 = i02Var.f8862a;
            zq0Var = this.F;
            if (i13 != 3) {
                while (i14 < r5) {
                    r02Var2.g();
                }
                e0 e0Var2 = (e0) zq0Var.f15753c;
                e0Var2.getClass();
                e0Var2.a(false);
                return jE;
            }
            zq0Var.f15754d = null;
            while (i15 < r2) {
                r02Var3.m(false);
            }
        } else if (z17) {
            jE = e(jE);
            while (i12 < s02VarArr.length) {
                r7 = s02VarArr[i12];
                if (r7 != 0) {
                    zArr2[i12] = true;
                    if (r7 instanceof e02) {
                        e02 e02Var4 = (e02) r7;
                        e02Var4.f7495e.clear();
                        e02Var4.f7497g = null;
                        e02Var4.f7498h = -9223372036854775807L;
                        e02Var4.f7499i = false;
                        e02Var4.j = false;
                        e02Var4.f7494d.j();
                    }
                }
            }
        }
        return jE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.uz1
    public final long e(long j) {
        boolean z2;
        boolean z8;
        boolean zP;
        int i4;
        int i10;
        int i11;
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        int i12 = 0;
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList.get(i13);
            i13++;
            e02 e02Var = (e02) obj;
            e02Var.f7495e.clear();
            e02Var.f7497g = null;
            e02Var.f7498h = -9223372036854775807L;
            e02Var.f7499i = false;
            e02Var.j = false;
            e02Var.f7494d.j();
        }
        r();
        boolean[] zArr = (boolean[]) this.W.f8828c;
        long j10 = true != this.X.zzb() ? 0L : j;
        i02 i02Var = this.M;
        boolean zB = i02Var.b();
        boolean z10 = i02Var.f8863b == j10;
        int i14 = this.f10416a0;
        if (i02Var.b() || i14 == 7 || (!i02Var.a() && (i11 = i02Var.f8862a) != 2 && i11 != 5)) {
            z2 = false;
            z8 = 0;
            break;
        }
        int length = this.Q.length;
        int i15 = 0;
        while (true) {
            if (i15 >= length) {
                z8 = i12;
                z2 = true;
                break;
            }
            r02 r02Var = this.Q[i15];
            if (!this.P[i15].f8149d.get()) {
                int i16 = r02Var.f12233p;
                if (r02Var.f12235r + i16 != 0 || !z10) {
                    if (this.V) {
                        synchronized (r02Var) {
                            synchronized (r02Var) {
                                r02Var.f12235r = i12;
                                p02 p02Var = r02Var.f12219a;
                                p02Var.f11471e = (e6) p02Var.f11470d;
                            }
                        }
                        int i17 = r02Var.f12233p;
                        if (i16 < i17 || i16 > r02Var.f12232o + i17 || (((i4 = r02Var.f12240w) != -1 && i16 >= i4) || ((i10 = r02Var.f12241x) != -1 && i16 >= i10))) {
                            zP = false;
                        } else {
                            r02Var.f12236s = Long.MIN_VALUE;
                            r02Var.f12235r = i16 - i17;
                            zP = true;
                        }
                    } else {
                        zP = r02Var.p(i02Var.a(), j10);
                    }
                    if (!zP && (zArr[i15] || !this.U)) {
                        z2 = false;
                        z8 = 0;
                        break;
                    }
                }
            }
            i15++;
            i12 = 0;
        }
        i02Var.f8866e = z8;
        i02Var.f8863b = j10;
        if (i02Var.b()) {
            i02Var.f8864c = j10;
        } else if (!z2) {
            i02Var.f8864c = j10;
            i02Var.f8867f = z8;
            int i18 = i02Var.f8862a;
            i02Var.f8862a = (i18 == 2 || i18 == 3) ? 3 : 1;
        }
        if (!z2 && !zB) {
            if (i02Var.f8862a == 3) {
                for (r02 r02Var2 : this.Q) {
                    r02Var2.g();
                }
                e0 e0Var = (e0) this.F.f15753c;
                e0Var.getClass();
                e0Var.a(false);
                return j10;
            }
            this.F.f15754d = null;
            for (r02 r02Var3 : this.Q) {
                r02Var3.m(false);
            }
        }
        return j10;
    }

    /* JADX WARN: Type inference failed for: r13v4, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    public final void f(h02 h02Var, boolean z2) {
        h02Var.getClass();
        Uri uri = h02Var.j.f6921a;
        nz1 nz1Var = new nz1();
        long j = h02Var.f8484i;
        long j10 = this.Y;
        u50 u50Var = this.f10421d;
        u50Var.D(new yz1(u50Var, nz1Var, new sz1(-1, null, zr0.t(j), zr0.t(j10)), 1));
        i02 i02Var = this.M;
        if (z2) {
            i02Var.getClass();
        } else if (i02Var.f8862a == 3) {
            i02Var.f8862a = 1;
        }
        if (z2) {
            return;
        }
        if (i02Var.b()) {
            for (r02 r02Var : this.Q) {
                r02Var.m(false);
            }
        }
        if (this.f10418b0 <= 0 || i02Var.a()) {
            return;
        }
        ?? r13 = this.N;
        r13.getClass();
        r13.f(this);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4 A[RETURN] */
    @Override // com.google.android.gms.internal.ads.uz1
    public final long g(long j, cw1 cw1Var) {
        long j10;
        boolean z2;
        long j11;
        boolean z8;
        r();
        if (!this.X.zzb()) {
            return 0L;
        }
        b3 b3VarA = this.X.a(j);
        d3 d3Var = b3VarA.f6418a;
        d3 d3Var2 = b3VarA.f6419b;
        long j12 = cw1Var.f7030a;
        if (j12 == 0) {
            return j;
        }
        String str = zr0.f15760a;
        long j13 = j - j12;
        long j14 = Long.MAX_VALUE;
        long j15 = (((j ^ j13) > 0L ? 1 : ((j ^ j13) == 0L ? 0 : -1)) >= 0) | (((j12 ^ j) > 0L ? 1 : ((j12 ^ j) == 0L ? 0 : -1)) >= 0) ? j13 : ((j13 >>> 63) ^ 1) + Long.MAX_VALUE;
        long j16 = Long.MIN_VALUE;
        if (j15 != Long.MIN_VALUE) {
            if (j15 == Long.MAX_VALUE) {
                if (j13 != Long.MAX_VALUE) {
                    j15 = Long.MIN_VALUE;
                } else {
                    j15 = Long.MAX_VALUE;
                }
            }
        } else if (j13 == Long.MIN_VALUE) {
            j13 = Long.MIN_VALUE;
            if (j15 == Long.MAX_VALUE) {
                if (j13 != Long.MAX_VALUE) {
                    j15 = Long.MIN_VALUE;
                } else {
                    j15 = Long.MAX_VALUE;
                }
            }
        } else {
            j15 = Long.MIN_VALUE;
        }
        if (j == Long.MIN_VALUE) {
            if (j == Long.MIN_VALUE) {
            }
            j10 = d3Var.f7119a;
            if (j15 <= j10 || j10 > j14) {
                z2 = false;
            } else {
                z2 = true;
            }
            j11 = d3Var2.f7119a;
            z8 = j15 > j11 && j11 <= j14;
            if (!z2 && z8) {
                if (Math.abs(j10 - j) <= Math.abs(j11 - j)) {
                    return j10;
                }
                return j11;
            }
            if (!z2) {
                if (z8) {
                    return j11;
                }
                return j15;
            }
            return j10;
        }
        j16 = j;
        if (j == Long.MAX_VALUE) {
            int i4 = (j16 > Long.MAX_VALUE ? 1 : (j16 == Long.MAX_VALUE ? 0 : -1));
        } else {
            j14 = j;
        }
        j10 = d3Var.f7119a;
        if (j15 <= j10) {
            z2 = false;
        } else {
            z2 = false;
        }
        j11 = d3Var2.f7119a;
        if (j15 > j11) {
        }
        if (!z2) {
        }
        if (!z2) {
            if (z8) {
                return j11;
            }
            return j15;
        }
        return j10;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean h(hv1 hv1Var) {
        boolean z2 = this.T;
        int i4 = this.f10418b0;
        int i10 = this.M.f8862a;
        if (i10 != 1 && i10 != 2) {
            return false;
        }
        if (z2 && i4 <= 0) {
            return false;
        }
        boolean zA = this.H.a();
        if (((e0) this.F.f15753c) != null) {
            return zA;
        }
        o();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    @Override // com.google.android.gms.internal.ads.uz1
    public final void i(long j) {
        long j10;
        long jK;
        int i4;
        if (this.V) {
            return;
        }
        r();
        if (this.M.b()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.W.f8829d;
        int length = this.Q.length;
        int i10 = 0;
        while (i10 < length) {
            r02 r02Var = this.Q[i10];
            boolean z2 = zArr[i10];
            p02 p02Var = r02Var.f12219a;
            synchronized (r02Var) {
                try {
                    int i11 = r02Var.f12232o;
                    if (i11 != 0) {
                        long[] jArr = r02Var.f12230m;
                        int i12 = r02Var.f12234q;
                        if (j < jArr[i12]) {
                            j10 = j;
                        } else {
                            j10 = j;
                            int iJ = r02Var.j(i12, (!z2 || (i4 = r02Var.f12235r) == i11) ? i11 : i4 + 1, j10, false);
                            jK = iJ != -1 ? r02Var.k(iJ) : -1L;
                        }
                    } else {
                        j10 = j;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            p02Var.a(jK);
            i10++;
            j = j10;
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    public final void j(h02 h02Var) {
        if (this.Y == -9223372036854775807L && this.X != null) {
            long jQ = q(true);
            long j = jQ == Long.MIN_VALUE ? 0L : jQ + 10000;
            this.Y = j;
            this.f10424f.s(j, this.X, this.Z);
        }
        h02Var.getClass();
        Uri uri = h02Var.j.f6921a;
        nz1 nz1Var = new nz1();
        long j10 = h02Var.f8484i;
        long j11 = this.Y;
        u50 u50Var = this.f10421d;
        u50Var.D(new yz1(u50Var, nz1Var, new sz1(-1, null, zr0.t(j10), zr0.t(j11)), 0));
        i02 i02Var = this.M;
        i02Var.f8864c = -9223372036854775807L;
        i02Var.f8862a = 4;
        ?? r7 = this.N;
        r7.getClass();
        r7.f(this);
    }

    public final void k(int i4) {
        r();
        hx0 hx0Var = this.W;
        boolean[] zArr = (boolean[]) hx0Var.f8830e;
        if (zArr[i4]) {
            return;
        }
        jy1 jy1Var = ((z02) hx0Var.f8827b).a(i4).f9064d[0];
        sz1 sz1Var = new sz1(ea.f(jy1Var.f9560o), jy1Var, zr0.t(this.M.f8863b), -9223372036854775807L);
        u50 u50Var = this.f10421d;
        u50Var.D(new bc0(25, u50Var, sz1Var));
        zArr[i4] = true;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    public final void l(int i4) {
        r();
        i02 i02Var = this.M;
        if (i02Var.f8862a == 5) {
            if ((!this.U || ((boolean[]) this.W.f8828c)[i4]) && !this.Q[i4].o(false)) {
                i02Var.f8864c = 0L;
                i02Var.f8866e = true;
                i02Var.f8863b = 0L;
                i02Var.f8865d = 0;
                i02Var.f8862a = 1;
                for (r02 r02Var : this.Q) {
                    r02Var.m(false);
                }
                ?? r7 = this.N;
                r7.getClass();
                r7.f(this);
            }
        }
    }

    public final l3 m(l02 l02Var) {
        int length = this.Q.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (l02Var.equals(this.R[i4])) {
                return this.Q[i4];
            }
        }
        if (this.S) {
            int i10 = l02Var.f10002a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 55);
            sb2.append("Extractor added new track (id=");
            sb2.append(i10);
            sb2.append(") after finishing tracks.");
            yv0.A("ProgressiveMediaPeriod", sb2.toString());
            return new n2();
        }
        r02 r02Var = new r02(this.C, this.f10419c, this.f10423e);
        g02 g02Var = new g02(r02Var);
        r02Var.f12223e = this;
        int i11 = length + 1;
        l02[] l02VarArr = (l02[]) Arrays.copyOf(this.R, i11);
        l02VarArr[length] = l02Var;
        String str = zr0.f15760a;
        this.R = l02VarArr;
        r02[] r02VarArr = (r02[]) Arrays.copyOf(this.Q, i11);
        r02VarArr[length] = r02Var;
        this.Q = r02VarArr;
        g02[] g02VarArr = (g02[]) Arrays.copyOf(this.P, i11);
        g02VarArr[length] = g02Var;
        this.P = g02VarArr;
        return g02Var;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.android.gms.internal.ads.tz1, java.lang.Object] */
    public final void n() {
        int i4;
        char c10;
        if (this.f10422d0 || this.T || !this.S || this.X == null) {
            return;
        }
        for (r02 r02Var : this.Q) {
            if (r02Var.n() == null) {
                return;
            }
        }
        dc0 dc0Var = this.H;
        synchronized (dc0Var) {
            dc0Var.f7249a = false;
        }
        int length = this.Q.length;
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            char c11 = 1;
            if (i11 >= length) {
                break;
            }
            jy1 jy1VarN = this.Q[i11].n();
            jy1VarN.getClass();
            int iF = ea.f(jy1VarN.f9560o);
            if (iF == 1) {
                c10 = 3;
            } else if (iF == 2) {
                c10 = 4;
            } else if (iF != 3) {
                c10 = iF != 4 ? (char) 0 : (char) 2;
            } else {
                c10 = 1;
            }
            if (i10 == 1) {
                c11 = 3;
            } else if (i10 == 2) {
                c11 = 4;
            } else if (i10 != 3) {
                c11 = i10 != 4 ? (char) 0 : (char) 2;
            }
            if (c10 > c11) {
                i10 = iF;
            }
            if (c10 > c11) {
                i12 = i11;
            }
            i11++;
        }
        ii[] iiVarArr = new ii[length];
        boolean[] zArr = new boolean[length];
        for (int i13 = 0; i13 < length; i13++) {
            jy1 jy1VarN2 = this.Q[i13].n();
            jy1VarN2.getClass();
            String str = jy1VarN2.f9560o;
            boolean zA = ea.a(str);
            boolean z2 = zA || ea.b(str);
            zArr[i13] = z2;
            this.U = z2 | this.U;
            this.V = this.E != -9223372036854775807L && length == 1 && ea.c(str);
            s4 s4Var = this.O;
            if (s4Var != null) {
                if (zA || this.R[i13].f10003b) {
                    d8 d8Var = jy1VarN2.f9557l;
                    d8 d8Var2 = d8Var == null ? new d8(s4Var) : d8Var.c(s4Var);
                    nx1 nx1Var = new nx1(jy1VarN2);
                    nx1Var.f11034k = d8Var2;
                    jy1VarN2 = new jy1(nx1Var);
                }
                if (zA && jy1VarN2.f9554h == -1 && jy1VarN2.f9555i == -1 && (i4 = s4Var.f12608a) != -1) {
                    nx1 nx1Var2 = new nx1(jy1VarN2);
                    nx1Var2.f11032h = i4;
                    jy1VarN2 = new jy1(nx1Var2);
                }
            }
            this.f10419c.getClass();
            int i14 = jy1VarN2.f9564s != null ? 1 : 0;
            nx1 nx1Var3 = new nx1(jy1VarN2);
            nx1Var3.O = i14;
            jy1 jy1Var = new jy1(nx1Var3);
            if (i13 != i12) {
                nx1 nx1Var4 = new nx1(jy1Var);
                nx1Var4.f11035l = Integer.toString(i12);
                jy1Var = new jy1(nx1Var4);
            }
            iiVarArr[i13] = new ii(Integer.toString(i13), jy1Var);
            r02 r02Var2 = this.Q[i13];
            synchronized (r02Var2) {
                if (r02Var2.f12237t != Long.MIN_VALUE) {
                    r02Var2.f12237t = Long.MIN_VALUE;
                    r02Var2.f12240w = -1;
                    r02Var2.f12241x = -1;
                }
            }
        }
        this.W = new hx0(new z02(iiVarArr), zArr);
        if (this.V && this.Y == -9223372036854775807L) {
            this.Y = this.E;
            this.X = new f02(this, this.X);
        }
        this.f10424f.s(this.Y, this.X, this.Z);
        this.T = true;
        ?? r7 = this.N;
        r7.getClass();
        r7.b(this);
    }

    public final void o() {
        int i4;
        long j;
        i02 i02Var = this.M;
        boolean zB = i02Var.b();
        long j10 = zB ? i02Var.f8864c : -9223372036854775807L;
        boolean z2 = this.T;
        long j11 = this.Y;
        int iP = p();
        if (!z2 || !i02Var.b() || j11 == -9223372036854775807L || i02Var.f8864c <= j11) {
            i02Var.f8865d = iP;
            i02Var.f8864c = -9223372036854775807L;
            i4 = 2;
        } else {
            i02Var.f8864c = -9223372036854775807L;
            i4 = 4;
        }
        i02Var.f8862a = i4;
        if (i02Var.a()) {
            return;
        }
        h02 h02Var = new h02(this, this.f10415a, this.f10417b, this.G, this, this.H);
        if (this.T) {
            if (zB) {
                c3 c3Var = this.X;
                c3Var.getClass();
                h02Var.f8481f.f3573a = c3Var.a(j10).f6418a.f7120b;
                h02Var.f8484i = j10;
                h02Var.f8483h = true;
                h02Var.f8486l = false;
                for (r02 r02Var : this.Q) {
                    r02Var.f12236s = j10;
                }
            } else {
                r();
                iz.N(this.f10418b0 > 0);
                long jMin = Long.MAX_VALUE;
                int i10 = 0;
                while (true) {
                    r02[] r02VarArr = this.Q;
                    if (i10 >= r02VarArr.length) {
                        iz.N(jMin != Long.MAX_VALUE);
                        break;
                    }
                    hx0 hx0Var = this.W;
                    if (((boolean[]) hx0Var.f8829d)[i10] && (((boolean[]) hx0Var.f8828c)[i10] || !hx0Var.f8826a)) {
                        r02 r02Var2 = r02VarArr[i10];
                        synchronized (r02Var2) {
                            j = r02Var2.f12239v;
                        }
                        if (j == Long.MIN_VALUE) {
                            jMin = i02Var.f8863b;
                            break;
                        }
                        jMin = Math.min(jMin, j);
                    }
                    i10++;
                }
                c3 c3Var2 = this.X;
                c3Var2.getClass();
                d3 d3Var = c3Var2.a(jMin).f6418a;
                long j12 = d3Var.f7120b;
                long j13 = d3Var.f7119a;
                h02Var.f8481f.f3573a = j12;
                h02Var.f8484i = j13;
                h02Var.f8483h = true;
                h02Var.f8486l = false;
                for (r02 r02Var3 : this.Q) {
                    int i11 = r02Var3.f12232o;
                    if (i11 > 0) {
                        r02Var3.f12243z = false;
                        int i12 = i11 - 1;
                        r02Var3.F = r02Var3.f12230m[r02Var3.l(i12)];
                        int i13 = 0;
                        while (i12 >= 0) {
                            if (Math.abs(r02Var3.f12230m[r02Var3.l(i12)] - r02Var3.F) > 1000) {
                                break;
                            }
                            i13++;
                            i12--;
                        }
                        r02Var3.G = i13;
                        r02Var3.E = true;
                    } else {
                        r02Var3.E = false;
                        r02Var3.G = 0;
                    }
                }
            }
        }
        zq0 zq0Var = this.F;
        zq0Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        zq0Var.f15754d = null;
        e0 e0Var = new e0(zq0Var, looperMyLooper, h02Var, this, SystemClock.elapsedRealtime());
        zq0 zq0Var2 = e0Var.D;
        iz.N(((e0) zq0Var2.f15753c) == null);
        zq0Var2.f15753c = e0Var;
        e0Var.b();
    }

    public final int p() {
        int i4 = 0;
        for (r02 r02Var : this.Q) {
            i4 += r02Var.f12233p + r02Var.f12232o;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long q(boolean z2) {
        r02 r02Var;
        int i4 = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            r02[] r02VarArr = this.Q;
            if (i4 >= r02VarArr.length) {
                return jMax;
            }
            if (z2) {
                r02Var = r02VarArr[i4];
                synchronized (r02Var) {
                    jMax = Math.max(jMax, r02Var.f12239v);
                }
            } else {
                hx0 hx0Var = this.W;
                hx0Var.getClass();
                if (((boolean[]) hx0Var.f8829d)[i4]) {
                    r02Var = r02VarArr[i4];
                    synchronized (r02Var) {
                    }
                    jMax = Math.max(jMax, r02Var.f12239v);
                } else {
                    continue;
                }
            }
            i4++;
        }
    }

    public final void r() {
        iz.N(this.T);
        this.W.getClass();
        this.X.getClass();
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void u() {
        this.M.f8869h = true;
    }

    @Override // com.google.android.gms.internal.ads.r2
    public final void z() {
        this.S = true;
        this.K.post(this.I);
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzb() {
        long jQ;
        boolean z2;
        long j;
        r();
        i02 i02Var = this.M;
        if (i02Var.a() || this.f10418b0 == 0) {
            return Long.MIN_VALUE;
        }
        if (i02Var.b()) {
            return i02Var.f8864c;
        }
        if (this.U) {
            int length = this.Q.length;
            jQ = Long.MAX_VALUE;
            for (int i4 = 0; i4 < length; i4++) {
                hx0 hx0Var = this.W;
                if (((boolean[]) hx0Var.f8828c)[i4] && ((boolean[]) hx0Var.f8829d)[i4]) {
                    r02 r02Var = this.Q[i4];
                    synchronized (r02Var) {
                        z2 = r02Var.f12242y;
                    }
                    if (z2) {
                        continue;
                    } else {
                        r02 r02Var2 = this.Q[i4];
                        synchronized (r02Var2) {
                            j = r02Var2.f12239v;
                        }
                        jQ = Math.min(jQ, j);
                    }
                }
            }
        } else {
            jQ = Long.MAX_VALUE;
        }
        if (jQ == Long.MAX_VALUE) {
            jQ = q(false);
        }
        return jQ == Long.MIN_VALUE ? i02Var.f8863b : jQ;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final boolean zze() {
        boolean z2;
        int i4 = this.M.f8862a;
        if (i4 != 2 && i4 != 3) {
            return false;
        }
        dc0 dc0Var = this.H;
        synchronized (dc0Var) {
            z2 = dc0Var.f7249a;
        }
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final void zzm() throws IOException {
        IOException iOException;
        int i4 = this.f10416a0 == 7 ? 6 : 3;
        zq0 zq0Var = this.F;
        IOException iOException2 = (IOException) zq0Var.f15754d;
        if (iOException2 != null) {
            throw iOException2;
        }
        e0 e0Var = (e0) zq0Var.f15753c;
        if (e0Var != null && (iOException = e0Var.f7485c) != null && e0Var.f7486d > i4) {
            throw iOException;
        }
        if (this.M.a() && !this.T) {
            throw ra.a(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final z02 zzn() {
        r();
        return (z02) this.W.f8827b;
    }

    @Override // com.google.android.gms.internal.ads.uz1
    public final long zzs() {
        int iP = p();
        i02 i02Var = this.M;
        if (!i02Var.f8869h && i02Var.f8867f) {
            i02Var.f8867f = false;
        } else {
            if (!i02Var.f8866e) {
                return -9223372036854775807L;
            }
            if (!i02Var.a() && iP <= i02Var.f8865d) {
                return -9223372036854775807L;
            }
            i02Var.f8866e = false;
        }
        return i02Var.f8863b;
    }

    @Override // com.google.android.gms.internal.ads.t02
    public final void a(long j) {
    }
}
