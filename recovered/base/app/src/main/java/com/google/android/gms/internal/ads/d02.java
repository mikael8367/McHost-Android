package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d02 extends jz1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final x4 f7092r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ez1[] f7093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f7094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final oh[] f7095m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f7096n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7097o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long[][] f7098p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.datastore.preferences.protobuf.l f7099q;

    static {
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        List list = Collections.EMPTY_LIST;
        k3 k3Var = k3.f9657a;
        f7092r = new x4("MergingMediaSource", new z(), null, new v1(), t6.C);
    }

    public d02(qx1 qx1Var, ez1... ez1VarArr) {
        this.f7093k = ez1VarArr;
        this.f7096n = new ArrayList(Arrays.asList(ez1VarArr));
        this.f7094l = new ArrayList(ez1VarArr.length);
        int i4 = 0;
        while (true) {
            int length = ez1VarArr.length;
            if (i4 >= length) {
                this.f7095m = new oh[length];
                this.f7098p = new long[0][];
                new HashMap();
                j61 j61Var = new j61();
                j61Var.f9296e = Math.min(Math.max(8, 1), 1073741823);
                iz.l(j61Var.isEmpty());
                return;
            }
            this.f7094l.add(new ArrayList());
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void a(x4 x4Var) {
        this.f7093k[0].a(x4Var);
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void b(uz1 uz1Var) {
        b02 b02Var = (b02) uz1Var;
        int i4 = 0;
        while (true) {
            ez1[] ez1VarArr = this.f7093k;
            if (i4 >= ez1VarArr.length) {
                return;
            }
            List list = (List) this.f7094l.get(i4);
            uz1[] uz1VarArr = b02Var.f6396a;
            boolean[] zArr = b02Var.f6397b;
            uz1 uz1Var2 = zArr[i4] ? ((x02) uz1VarArr[i4]).f14378a : uz1VarArr[i4];
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (((c02) list.get(i10)).f6736b.equals(uz1Var2)) {
                    list.remove(i10);
                    break;
                }
            }
            ez1 ez1Var = ez1VarArr[i4];
            uz1[] uz1VarArr2 = b02Var.f6396a;
            ez1Var.b(zArr[i4] ? ((x02) uz1VarArr2[i4]).f14378a : uz1VarArr2[i4]);
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final uz1 c(vz1 vz1Var, w wVar, long j) {
        ez1[] ez1VarArr = this.f7093k;
        int length = ez1VarArr.length;
        uz1[] uz1VarArr = new uz1[length];
        oh[] ohVarArr = this.f7095m;
        int iE = ohVarArr[0].e(vz1Var.f14018a);
        for (int i4 = 0; i4 < length; i4++) {
            vz1 vz1VarA = vz1Var.a(ohVarArr[i4].f(iE));
            uz1VarArr[i4] = ez1VarArr[i4].c(vz1VarA, wVar, j - this.f7098p[iE][i4]);
            ((List) this.f7094l.get(i4)).add(new c02(vz1VarA, uz1VarArr[i4]));
        }
        return new b02(this.f7098p[iE], uz1VarArr);
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final x4 f() {
        ez1[] ez1VarArr = this.f7093k;
        return ez1VarArr.length > 0 ? ez1VarArr[0].f() : f7092r;
    }

    @Override // com.google.android.gms.internal.ads.ez1
    public final void h(wt1 wt1Var) {
        this.j = zr0.p();
        int i4 = 0;
        while (true) {
            ez1[] ez1VarArr = this.f7093k;
            if (i4 >= ez1VarArr.length) {
                return;
            }
            t(Integer.valueOf(i4), ez1VarArr[i4]);
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.jz1, com.google.android.gms.internal.ads.ez1
    public final void j() {
        super.j();
        Arrays.fill(this.f7095m, (Object) null);
        this.f7097o = -1;
        this.f7099q = null;
        ArrayList arrayList = this.f7096n;
        arrayList.clear();
        Collections.addAll(arrayList, this.f7093k);
    }

    @Override // com.google.android.gms.internal.ads.jz1, com.google.android.gms.internal.ads.ez1
    public final void r() throws androidx.datastore.preferences.protobuf.l {
        androidx.datastore.preferences.protobuf.l lVar = this.f7099q;
        if (lVar != null) {
            throw lVar;
        }
        super.r();
    }

    @Override // com.google.android.gms.internal.ads.jz1
    public final void s(Object obj, ez1 ez1Var, oh ohVar) {
        int iC;
        Integer num = (Integer) obj;
        if (this.f7099q != null) {
            return;
        }
        if (this.f7097o == -1) {
            iC = ohVar.c();
            this.f7097o = iC;
        } else {
            int iC2 = ohVar.c();
            int i4 = this.f7097o;
            if (iC2 != i4) {
                this.f7099q = new androidx.datastore.preferences.protobuf.l();
                return;
            }
            iC = i4;
        }
        int length = this.f7098p.length;
        oh[] ohVarArr = this.f7095m;
        if (length == 0) {
            this.f7098p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iC, ohVarArr.length);
        }
        ArrayList arrayList = this.f7096n;
        arrayList.remove(ez1Var);
        ohVarArr[num.intValue()] = ohVar;
        if (arrayList.isEmpty()) {
            k(ohVarArr[0]);
        }
    }

    @Override // com.google.android.gms.internal.ads.jz1
    public final /* synthetic */ vz1 v(Object obj, vz1 vz1Var) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.f7094l;
        List list = (List) arrayList.get(iIntValue);
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (((c02) list.get(i4)).f6735a.equals(vz1Var)) {
                return ((c02) ((List) arrayList.get(0)).get(i4)).f6735a;
            }
        }
        return null;
    }
}
