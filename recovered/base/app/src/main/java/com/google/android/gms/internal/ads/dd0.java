package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dd0 extends uh implements ro {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ib0 f7253b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public rb0 f7254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public db0 f7255d;

    public dd0(Context context, ib0 ib0Var, rb0 rb0Var, db0 db0Var) {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        this.f7252a = context;
        this.f7253b = ib0Var;
        this.f7254c = rb0Var;
        this.f7255d = db0Var;
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final boolean R(e9.a aVar) {
        rb0 rb0Var;
        Object objG1 = e9.b.G1(aVar);
        if (!(objG1 instanceof ViewGroup) || (rb0Var = this.f7254c) == null || !rb0Var.c((ViewGroup) objG1, false)) {
            return false;
        }
        this.f7253b.i().Y(new ry0(this, 20));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final boolean d3(e9.a aVar) {
        rb0 rb0Var;
        Object objG1 = e9.b.G1(aVar);
        if (!(objG1 instanceof ViewGroup) || (rb0Var = this.f7254c) == null || !rb0Var.c((ViewGroup) objG1, true)) {
            return false;
        }
        this.f7253b.h().Y(new ry0(this, 20));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        eo eoVar;
        String str;
        List<String> arrayList;
        q.u uVar;
        q.u uVar2;
        q.u uVar3;
        q.u uVar4;
        db0 db0Var;
        eo eoVar2 = null;
        int i10 = 0;
        switch (i4) {
            case 1:
                String string = parcel.readString();
                vh.f(parcel);
                ib0 ib0Var = this.f7253b;
                synchronized (ib0Var) {
                    uVar3 = ib0Var.f9003w;
                }
                String str2 = (String) uVar3.get(string);
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 2:
                String string2 = parcel.readString();
                vh.f(parcel);
                ib0 ib0Var2 = this.f7253b;
                synchronized (ib0Var2) {
                    uVar4 = ib0Var2.f9002v;
                }
                go goVar = (go) uVar4.get(string2);
                parcel2.writeNoException();
                vh.e(parcel2, goVar);
                return true;
            case 3:
                try {
                    ib0 ib0Var3 = this.f7253b;
                    synchronized (ib0Var3) {
                        uVar = ib0Var3.f9002v;
                    }
                    synchronized (ib0Var3) {
                        uVar2 = ib0Var3.f9003w;
                    }
                    String[] strArr = new String[uVar.f30119c + uVar2.f30119c];
                    int i11 = 0;
                    for (int i12 = 0; i12 < uVar.f30119c; i12++) {
                        strArr[i11] = (String) uVar.g(i12);
                        i11++;
                    }
                    while (i10 < uVar2.f30119c) {
                        strArr[i11] = (String) uVar2.g(i10);
                        i11++;
                        i10++;
                    }
                    arrayList = Arrays.asList(strArr);
                } catch (NullPointerException e10) {
                    u7.k.C.f33314h.d("InternalNativeCustomTemplateAdShim.getAvailableAssetNames", e10);
                    arrayList = new ArrayList<>();
                }
                parcel2.writeNoException();
                parcel2.writeStringList(arrayList);
                return true;
            case 4:
                String strG = this.f7253b.g();
                parcel2.writeNoException();
                parcel2.writeString(strG);
                return true;
            case 5:
                String string3 = parcel.readString();
                vh.f(parcel);
                db0 db0Var2 = this.f7255d;
                if (db0Var2 != null) {
                    synchronized (db0Var2) {
                        db0Var2.f7236n.zzd(string3);
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                db0 db0Var3 = this.f7255d;
                if (db0Var3 != null) {
                    synchronized (db0Var3) {
                        if (!db0Var3.f7247y) {
                            db0Var3.f7236n.zzn();
                        }
                        break;
                    }
                }
                parcel2.writeNoException();
                return true;
            case 7:
                v7.a2 a2VarR = this.f7253b.r();
                parcel2.writeNoException();
                vh.e(parcel2, a2VarR);
                return true;
            case 8:
                db0 db0Var4 = this.f7255d;
                if (db0Var4 != null) {
                    db0Var4.n();
                }
                this.f7255d = null;
                this.f7254c = null;
                parcel2.writeNoException();
                return true;
            case 9:
                e9.a aVarZzm = zzm();
                parcel2.writeNoException();
                vh.e(parcel2, aVarZzm);
                return true;
            case 10:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                boolean zD3 = d3(aVarZ1);
                parcel2.writeNoException();
                parcel2.writeInt(zD3 ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                ClassLoader classLoader = vh.f13893a;
                parcel2.writeStrongBinder(null);
                return true;
            case 12:
                db0 db0Var5 = this.f7255d;
                if (db0Var5 == null || db0Var5.f7238p.c()) {
                    ib0 ib0Var4 = this.f7253b;
                    if (ib0Var4.j() != null && ib0Var4.h() == null) {
                        i10 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = vh.f13893a;
                parcel2.writeInt(i10);
                return true;
            case 13:
                ib0 ib0Var5 = this.f7253b;
                ti0 ti0VarK = ib0Var5.k();
                if (ti0VarK != null) {
                    o90 o90Var = u7.k.C.f33329x;
                    uu0 uu0Var = ti0VarK.f13264a;
                    o90Var.getClass();
                    o90.h(uu0Var);
                    if (ib0Var5.j() != null) {
                        ib0Var5.j().c("onSdkLoaded", new q.e(0));
                    }
                    i10 = 1;
                } else {
                    int i13 = z7.z.f37050b;
                    a8.m.f("Trying to start OMID session before creation.");
                }
                parcel2.writeNoException();
                ClassLoader classLoader3 = vh.f13893a;
                parcel2.writeInt(i10);
                return true;
            case 14:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                Object objG1 = e9.b.G1(aVarZ2);
                if ((objG1 instanceof View) && this.f7253b.k() != null && (db0Var = this.f7255d) != null) {
                    db0Var.f((View) objG1);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                try {
                    ib0 ib0Var6 = this.f7253b;
                    synchronized (ib0Var6) {
                        str = ib0Var6.f9005y;
                    }
                    if (Objects.equals(str, "Google")) {
                        int i14 = z7.z.f37050b;
                        a8.m.f("Illegal argument specified for omid partner name.");
                    } else if (TextUtils.isEmpty(str)) {
                        int i15 = z7.z.f37050b;
                        a8.m.f("Not starting OMID session. OM partner name has not been configured.");
                    } else {
                        db0 db0Var6 = this.f7255d;
                        if (db0Var6 != null) {
                            db0Var6.e(str, false);
                        }
                    }
                } catch (NullPointerException e11) {
                    u7.k.C.f33314h.d("InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement", e11);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                try {
                    gb0 gb0Var = this.f7255d.F;
                    synchronized (gb0Var) {
                        eoVar = gb0Var.f8243a;
                    }
                    eoVar2 = eoVar;
                } catch (NullPointerException e12) {
                    u7.k.C.f33314h.d("InternalNativeCustomTemplateAdShim.getMediaContent", e12);
                }
                parcel2.writeNoException();
                vh.e(parcel2, eoVar2);
                return true;
            case 17:
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                boolean zR = R(aVarZ3);
                parcel2.writeNoException();
                parcel2.writeInt(zR ? 1 : 0);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final String zzh() {
        return this.f7253b.g();
    }

    @Override // com.google.android.gms.internal.ads.ro
    public final e9.a zzm() {
        return new e9.b(this.f7252a);
    }
}
