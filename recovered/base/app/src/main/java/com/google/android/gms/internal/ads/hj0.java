package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hj0 implements bj0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f8669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8670d;

    public /* synthetic */ hj0(Context context, Object obj, Executor executor, int i4) {
        this.f8667a = i4;
        this.f8668b = context;
        this.f8670d = obj;
        this.f8669c = executor;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x052f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0547  */
    private final Object c(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws mk0, uq0 {
        ar0 ar0Var;
        rs rsVar;
        us usVar;
        ss ssVar;
        ib0 ib0VarM;
        ss ssVar2;
        ss ssVar3;
        ar0 ar0Var2 = (ar0) yi0Var.f14877b;
        ms msVar = ar0Var2.f6316a;
        try {
            rs rsVarZzO = msVar.zzO();
            try {
                ss ssVarP = msVar.P();
                try {
                    us usVarQ = msVar.q();
                    if (usVarQ == null || !d(nq0Var, 6)) {
                        if (rsVarZzO != null && d(nq0Var, 6)) {
                            try {
                                Parcel parcelZ1 = rsVarZzO.z1(rsVarZzO.g1(), 17);
                                v7.a2 a2VarI4 = v7.y1.i4(parcelZ1.readStrongBinder());
                                parcelZ1.recycle();
                                hb0 hb0Var = a2VarI4 == null ? null : new hb0(a2VarI4, null);
                                Parcel parcelZ2 = rsVarZzO.z1(rsVarZzO.g1(), 19);
                                ao aoVarI4 = zn.i4(parcelZ2.readStrongBinder());
                                parcelZ2.recycle();
                                Parcel parcelZ3 = rsVarZzO.z1(rsVarZzO.g1(), 18);
                                e9.a aVarZ1 = e9.b.z1(parcelZ3.readStrongBinder());
                                parcelZ3.recycle();
                                View view = (View) ib0.n(aVarZ1);
                                Parcel parcelZ4 = rsVarZzO.z1(rsVarZzO.g1(), 2);
                                String string = parcelZ4.readString();
                                parcelZ4.recycle();
                                Parcel parcelZ5 = rsVarZzO.z1(rsVarZzO.g1(), 3);
                                ArrayList arrayList = parcelZ5.readArrayList(vh.f13893a);
                                parcelZ5.recycle();
                                Parcel parcelZ6 = rsVarZzO.z1(rsVarZzO.g1(), 4);
                                String string2 = parcelZ6.readString();
                                parcelZ6.recycle();
                                Parcel parcelZ7 = rsVarZzO.z1(rsVarZzO.g1(), 15);
                                Bundle bundle = (Bundle) vh.b(parcelZ7, Bundle.CREATOR);
                                parcelZ7.recycle();
                                Parcel parcelZ8 = rsVarZzO.z1(rsVarZzO.g1(), 6);
                                String string3 = parcelZ8.readString();
                                parcelZ8.recycle();
                                View view2 = (View) ib0.n(rsVarZzO.i4());
                                Parcel parcelZ9 = rsVarZzO.z1(rsVarZzO.g1(), 21);
                                e9.a aVarZ2 = e9.b.z1(parcelZ9.readStrongBinder());
                                parcelZ9.recycle();
                                Parcel parcelZ10 = rsVarZzO.z1(rsVarZzO.g1(), 8);
                                String string4 = parcelZ10.readString();
                                parcelZ10.recycle();
                                Parcel parcelZ11 = rsVarZzO.z1(rsVarZzO.g1(), 9);
                                String string5 = parcelZ11.readString();
                                parcelZ11.recycle();
                                Parcel parcelZ12 = rsVarZzO.z1(rsVarZzO.g1(), 7);
                                double d10 = parcelZ12.readDouble();
                                parcelZ12.recycle();
                                Parcel parcelZ13 = rsVarZzO.z1(rsVarZzO.g1(), 5);
                                go goVarI4 = vn.i4(parcelZ13.readStrongBinder());
                                parcelZ13.recycle();
                                ib0VarM = ib0.m(hb0Var, aoVarI4, view, string, arrayList, string2, bundle, string3, view2, aVarZ2, string4, string5, d10, goVarI4, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                            } catch (RemoteException e10) {
                                int i4 = z7.z.f37050b;
                                a8.m.g("Failed to get native ad assets from app install ad mapper", e10);
                                ib0VarM = null;
                            }
                        } else if (rsVarZzO == null || !d(nq0Var, 2)) {
                            ar0Var = ar0Var2;
                            rsVar = rsVarZzO;
                            usVar = usVarQ;
                            if (ssVarP != null && d(nq0Var, 6)) {
                                try {
                                    ssVar2 = ssVarP;
                                    try {
                                        Parcel parcelZ14 = ssVar2.z1(ssVarP.g1(), 16);
                                        v7.a2 a2VarI5 = v7.y1.i4(parcelZ14.readStrongBinder());
                                        parcelZ14.recycle();
                                        hb0 hb0Var2 = a2VarI5 == null ? null : new hb0(a2VarI5, null);
                                        Parcel parcelZ15 = ssVar2.z1(ssVar2.g1(), 19);
                                        ao aoVarI5 = zn.i4(parcelZ15.readStrongBinder());
                                        parcelZ15.recycle();
                                        Parcel parcelZ16 = ssVar2.z1(ssVar2.g1(), 15);
                                        e9.a aVarZ3 = e9.b.z1(parcelZ16.readStrongBinder());
                                        parcelZ16.recycle();
                                        View view3 = (View) ib0.n(aVarZ3);
                                        Parcel parcelZ17 = ssVar2.z1(ssVar2.g1(), 2);
                                        String string6 = parcelZ17.readString();
                                        parcelZ17.recycle();
                                        Parcel parcelZ18 = ssVar2.z1(ssVar2.g1(), 3);
                                        ArrayList arrayList2 = parcelZ18.readArrayList(vh.f13893a);
                                        parcelZ18.recycle();
                                        Parcel parcelZ19 = ssVar2.z1(ssVar2.g1(), 4);
                                        String string7 = parcelZ19.readString();
                                        parcelZ19.recycle();
                                        Parcel parcelZ20 = ssVar2.z1(ssVar2.g1(), 13);
                                        Bundle bundle2 = (Bundle) vh.b(parcelZ20, Bundle.CREATOR);
                                        parcelZ20.recycle();
                                        Parcel parcelZ21 = ssVar2.z1(ssVar2.g1(), 6);
                                        String string8 = parcelZ21.readString();
                                        parcelZ21.recycle();
                                        View view4 = (View) ib0.n(ssVar2.g());
                                        Parcel parcelZ22 = ssVar2.z1(ssVar2.g1(), 21);
                                        e9.a aVarZ4 = e9.b.z1(parcelZ22.readStrongBinder());
                                        parcelZ22.recycle();
                                        Parcel parcelZ23 = ssVar2.z1(ssVar2.g1(), 5);
                                        go goVarI5 = vn.i4(parcelZ23.readStrongBinder());
                                        parcelZ23.recycle();
                                        Parcel parcelZ24 = ssVar2.z1(ssVar2.g1(), 7);
                                        String string9 = parcelZ24.readString();
                                        parcelZ24.recycle();
                                        ib0VarM = ib0.m(hb0Var2, aoVarI5, view3, string6, arrayList2, string7, bundle2, string8, view4, aVarZ4, null, null, -1.0d, goVarI5, string9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                    } catch (RemoteException e11) {
                                        e = e11;
                                        int i10 = z7.z.f37050b;
                                        a8.m.g("Failed to get native ad assets from content ad mapper", e);
                                        ib0VarM = null;
                                    }
                                } catch (RemoteException e12) {
                                    e = e12;
                                    ssVar2 = ssVarP;
                                }
                                ssVar = ssVar2;
                            } else {
                                if (ssVarP == null || !d(nq0Var, 1)) {
                                    throw new mk0(1, "No native ad mappers");
                                }
                                try {
                                    Parcel parcelZ25 = ssVarP.z1(ssVarP.g1(), 16);
                                    v7.a2 a2VarI6 = v7.y1.i4(parcelZ25.readStrongBinder());
                                    parcelZ25.recycle();
                                    hb0 hb0Var3 = a2VarI6 == null ? null : new hb0(a2VarI6, null);
                                    Parcel parcelZ26 = ssVarP.z1(ssVarP.g1(), 19);
                                    ao aoVarI6 = zn.i4(parcelZ26.readStrongBinder());
                                    parcelZ26.recycle();
                                    Parcel parcelZ27 = ssVarP.z1(ssVarP.g1(), 15);
                                    e9.a aVarZ5 = e9.b.z1(parcelZ27.readStrongBinder());
                                    parcelZ27.recycle();
                                    View view5 = (View) ib0.n(aVarZ5);
                                    Parcel parcelZ28 = ssVarP.z1(ssVarP.g1(), 2);
                                    String string10 = parcelZ28.readString();
                                    parcelZ28.recycle();
                                    Parcel parcelZ29 = ssVarP.z1(ssVarP.g1(), 3);
                                    ArrayList arrayList3 = parcelZ29.readArrayList(vh.f13893a);
                                    parcelZ29.recycle();
                                    Parcel parcelZ30 = ssVarP.z1(ssVarP.g1(), 4);
                                    String string11 = parcelZ30.readString();
                                    parcelZ30.recycle();
                                    Parcel parcelZ31 = ssVarP.z1(ssVarP.g1(), 13);
                                    Bundle bundle3 = (Bundle) vh.b(parcelZ31, Bundle.CREATOR);
                                    parcelZ31.recycle();
                                    Parcel parcelZ32 = ssVarP.z1(ssVarP.g1(), 6);
                                    String string12 = parcelZ32.readString();
                                    parcelZ32.recycle();
                                    View view6 = (View) ib0.n(ssVarP.g());
                                    Parcel parcelZ33 = ssVarP.z1(ssVarP.g1(), 21);
                                    e9.a aVarZ6 = e9.b.z1(parcelZ33.readStrongBinder());
                                    parcelZ33.recycle();
                                    Parcel parcelZ34 = ssVarP.z1(ssVarP.g1(), 7);
                                    String string13 = parcelZ34.readString();
                                    parcelZ34.recycle();
                                    Parcel parcelZ35 = ssVarP.z1(ssVarP.g1(), 5);
                                    go goVarI6 = vn.i4(parcelZ35.readStrongBinder());
                                    parcelZ35.recycle();
                                    ib0 ib0Var = new ib0();
                                    ssVar = ssVarP;
                                    try {
                                        ib0Var.f8982a = 1;
                                        ib0Var.f8983b = hb0Var3;
                                        ib0Var.f8984c = aoVarI6;
                                        ib0Var.f8985d = view5;
                                        ib0Var.o("headline", string10);
                                        ib0Var.f8986e = arrayList3;
                                        ib0Var.o("body", string11);
                                        ib0Var.f8989h = bundle3;
                                        ib0Var.o("call_to_action", string12);
                                        ib0Var.f8995o = view6;
                                        ib0Var.f8997q = aVarZ6;
                                        ib0Var.o("advertiser", string13);
                                        ib0Var.f9000t = goVarI6;
                                        ib0VarM = ib0Var;
                                    } catch (RemoteException e13) {
                                        e = e13;
                                        int i11 = z7.z.f37050b;
                                        a8.m.g("Failed to get native ad from content ad mapper", e);
                                        ib0VarM = null;
                                    }
                                } catch (RemoteException e14) {
                                    e = e14;
                                    ssVar = ssVarP;
                                }
                            }
                        } else {
                            try {
                                Parcel parcelZ36 = rsVarZzO.z1(rsVarZzO.g1(), 17);
                                v7.a2 a2VarI7 = v7.y1.i4(parcelZ36.readStrongBinder());
                                parcelZ36.recycle();
                                hb0 hb0Var4 = a2VarI7 == null ? null : new hb0(a2VarI7, null);
                                Parcel parcelZ37 = rsVarZzO.z1(rsVarZzO.g1(), 19);
                                ao aoVarI7 = zn.i4(parcelZ37.readStrongBinder());
                                parcelZ37.recycle();
                                Parcel parcelZ38 = rsVarZzO.z1(rsVarZzO.g1(), 18);
                                e9.a aVarZ7 = e9.b.z1(parcelZ38.readStrongBinder());
                                parcelZ38.recycle();
                                View view7 = (View) ib0.n(aVarZ7);
                                Parcel parcelZ39 = rsVarZzO.z1(rsVarZzO.g1(), 2);
                                String string14 = parcelZ39.readString();
                                parcelZ39.recycle();
                                Parcel parcelZ40 = rsVarZzO.z1(rsVarZzO.g1(), 3);
                                ArrayList arrayList4 = parcelZ40.readArrayList(vh.f13893a);
                                parcelZ40.recycle();
                                ar0Var = ar0Var2;
                                try {
                                    Parcel parcelZ41 = rsVarZzO.z1(rsVarZzO.g1(), 4);
                                    String string15 = parcelZ41.readString();
                                    parcelZ41.recycle();
                                    usVar = usVarQ;
                                    try {
                                        Parcel parcelZ42 = rsVarZzO.z1(rsVarZzO.g1(), 15);
                                        Bundle bundle4 = (Bundle) vh.b(parcelZ42, Bundle.CREATOR);
                                        parcelZ42.recycle();
                                        Parcel parcelZ43 = rsVarZzO.z1(rsVarZzO.g1(), 6);
                                        String string16 = parcelZ43.readString();
                                        parcelZ43.recycle();
                                        View view8 = (View) ib0.n(rsVarZzO.i4());
                                        ssVar3 = ssVarP;
                                        try {
                                            Parcel parcelZ44 = rsVarZzO.z1(rsVarZzO.g1(), 21);
                                            e9.a aVarZ8 = e9.b.z1(parcelZ44.readStrongBinder());
                                            parcelZ44.recycle();
                                            Parcel parcelZ45 = rsVarZzO.z1(rsVarZzO.g1(), 8);
                                            String string17 = parcelZ45.readString();
                                            parcelZ45.recycle();
                                            Parcel parcelZ46 = rsVarZzO.z1(rsVarZzO.g1(), 9);
                                            String string18 = parcelZ46.readString();
                                            parcelZ46.recycle();
                                            Parcel parcelZ47 = rsVarZzO.z1(rsVarZzO.g1(), 7);
                                            double d11 = parcelZ47.readDouble();
                                            parcelZ47.recycle();
                                            Parcel parcelZ48 = rsVarZzO.z1(rsVarZzO.g1(), 5);
                                            go goVarI7 = vn.i4(parcelZ48.readStrongBinder());
                                            parcelZ48.recycle();
                                            ib0 ib0Var2 = new ib0();
                                            rsVar = rsVarZzO;
                                            try {
                                                ib0Var2.f8982a = 2;
                                                ib0Var2.f8983b = hb0Var4;
                                                ib0Var2.f8984c = aoVarI7;
                                                ib0Var2.f8985d = view7;
                                                ib0Var2.o("headline", string14);
                                                ib0Var2.f8986e = arrayList4;
                                                ib0Var2.o("body", string15);
                                                ib0Var2.f8989h = bundle4;
                                                ib0Var2.o("call_to_action", string16);
                                                ib0Var2.f8995o = view8;
                                                ib0Var2.f8997q = aVarZ8;
                                                ib0Var2.o("store", string17);
                                                ib0Var2.o(InAppPurchaseMetaData.KEY_PRICE, string18);
                                                ib0Var2.f8998r = d11;
                                                ib0Var2.f8999s = goVarI7;
                                                ib0VarM = ib0Var2;
                                            } catch (RemoteException e15) {
                                                e = e15;
                                                int i12 = z7.z.f37050b;
                                                a8.m.g("Failed to get native ad from app install ad mapper", e);
                                                ib0VarM = null;
                                            }
                                        } catch (RemoteException e16) {
                                            e = e16;
                                            rsVar = rsVarZzO;
                                        }
                                    } catch (RemoteException e17) {
                                        e = e17;
                                        rsVar = rsVarZzO;
                                        ssVar3 = ssVarP;
                                    }
                                } catch (RemoteException e18) {
                                    e = e18;
                                    rsVar = rsVarZzO;
                                    ssVar3 = ssVarP;
                                    usVar = usVarQ;
                                    int i13 = z7.z.f37050b;
                                    a8.m.g("Failed to get native ad from app install ad mapper", e);
                                    ib0VarM = null;
                                    ssVar = ssVar3;
                                    if (ib0VarM != null) {
                                        if (((rq0) nq0Var.f10970a.f8039b).f12494h.contains(Integer.toString(ib0VarM.q()))) {
                                            o20 o20Var = (o20) this.f8670d;
                                            zq0 zq0Var = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                                            wy0 wy0Var = new wy0(ib0VarM, 21);
                                            zq0 zq0Var2 = new zq0(ssVar, rsVar, usVar);
                                            q20 q20Var = o20Var.f11114b;
                                            o20 o20Var2 = o20Var.f11115c;
                                            y50 y50Var = new y50(zq0Var, 0);
                                            ha0 ha0Var = new ha0(3);
                                            y50 y50Var2 = new y50(zq0Var, 3);
                                            mt1 mt1Var = o20Var2.f11120h;
                                            hi hiVar = q20Var.I0;
                                            mt1 mt1VarA = mt1.a(new y60(mt1Var, y50Var, ha0Var, y50Var2, q20Var.f11845f, q20Var.f11856m, q20Var.R));
                                            mt1 mt1VarA2 = mt1.a(new m60(mt1VarA, 8));
                                            int i14 = st1.f12923c;
                                            ArrayList arrayList5 = new ArrayList(1);
                                            ArrayList arrayList6 = new ArrayList(2);
                                            arrayList6.add(o20Var2.f11128q);
                                            arrayList6.add(o20Var2.f11129r);
                                            arrayList5.add(mt1VarA2);
                                            mt1 mt1VarA3 = mt1.a(new j70(new st1(arrayList5, arrayList6), 3));
                                            mt1 mt1VarA4 = mt1.a(s80.f12723e);
                                            mt1 mt1Var2 = q20Var.f11839c;
                                            mt1 mt1VarA5 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 4));
                                            y50 y50Var3 = new y50(zq0Var, 2);
                                            e20 e20Var = q20Var.f11847g;
                                            mt1 mt1VarA6 = mt1.a(new x30(q20Var.O, q20Var.N, y50Var, y50Var3, mt1.a(new x30(e20Var, q20Var.G, mt1.a(new j30(e20Var, 24)), mt1.a(r41.G), q20Var.G0, q20Var.f11841d)), o20Var2.f11117e));
                                            ha0 ha0Var2 = new ha0(5);
                                            mt1 mt1VarA7 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 9));
                                            mt1 mt1VarA8 = mt1.a(s80.f12724f);
                                            xa0 xa0Var = new xa0(mt1VarA8, 3);
                                            ArrayList arrayList7 = new ArrayList(2);
                                            ArrayList arrayList8 = new ArrayList(1);
                                            arrayList8.add(o20Var2.f11134w);
                                            arrayList7.add(mt1VarA7);
                                            arrayList7.add(xa0Var);
                                            mt1 mt1VarA9 = mt1.a(new fx(new st1(arrayList7, arrayList8), y50Var, y50Var2, 5));
                                            mt1 mt1VarA10 = mt1.a(new q30(y50Var2, 8));
                                            mt1 mt1VarA11 = mt1.a(new f40(q20Var.f11847g, q20Var.f11839c, q20Var.f11841d, y50Var2, y50Var, o20Var2.f11124m, mt1VarA6, ha0Var2, ha0Var, q20Var.K, o20Var2.f11125n, o20Var2.f11117e, o20Var2.f11133v, mt1VarA9, mt1VarA10, o20Var2.f11122k));
                                            h20 h20Var = new h20(mt1VarA11, 24);
                                            m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var.f11838b0, 0)), 12);
                                            ArrayList arrayList9 = new ArrayList(4);
                                            ArrayList arrayList10 = new ArrayList(2);
                                            arrayList9.add(o20Var2.f11130s);
                                            arrayList10.add(o20Var2.f11131t);
                                            arrayList10.add(o20Var2.f11132u);
                                            arrayList9.add(mt1VarA5);
                                            arrayList9.add(h20Var);
                                            arrayList9.add(m60Var);
                                            mt1 mt1VarA12 = mt1.a(new j70(new st1(arrayList9, arrayList10), 4));
                                            mt1 mt1VarA13 = mt1.a(new y60(q20Var.f11847g, q20Var.F0, q20Var.f11856m, y50Var2, y50Var, q20Var.M, iz.f9214k));
                                            mt1 mt1VarA14 = mt1.a(new m60(mt1VarA13, 5));
                                            mt1 mt1VarA15 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 3));
                                            mt1 mt1Var3 = q20Var.B0;
                                            g70 g70Var = o20Var2.f11116d;
                                            mt1 mt1VarA16 = mt1.a(new m60(mt1.a(new d50(mt1Var3, g70Var, 1)), 3));
                                            h20 h20Var2 = new h20(mt1VarA11, 23);
                                            ArrayList arrayList11 = new ArrayList(5);
                                            ArrayList arrayList12 = new ArrayList(3);
                                            arrayList11.add(o20Var2.f11135x);
                                            arrayList11.add(o20Var2.f11136y);
                                            arrayList12.add(o20Var2.f11137z);
                                            arrayList12.add(o20Var2.A);
                                            arrayList11.add(mt1VarA14);
                                            arrayList11.add(mt1VarA15);
                                            arrayList12.add(mt1VarA16);
                                            arrayList11.add(h20Var2);
                                            mt1 mt1VarA17 = mt1.a(new j70(new st1(arrayList11, arrayList12), 0));
                                            mt1 mt1VarA18 = mt1.a(new m60(mt1VarA13, 6));
                                            mt1 mt1VarA19 = mt1.a(new m60(mt1VarA, 7));
                                            mt1 mt1VarA20 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 6));
                                            mt1 mt1VarA21 = mt1.a(new j30(o20Var2.f11119g, 14));
                                            h20 h20Var3 = new h20(mt1VarA9, 12);
                                            h20 h20Var4 = new h20(mt1VarA11, 26);
                                            ArrayList arrayList13 = new ArrayList(8);
                                            ArrayList arrayList14 = new ArrayList(2);
                                            arrayList13.add(o20Var2.B);
                                            arrayList13.add(o20Var2.C);
                                            arrayList14.add(o20Var2.D);
                                            arrayList14.add(o20Var2.E);
                                            arrayList13.add(mt1VarA18);
                                            arrayList13.add(mt1VarA19);
                                            arrayList13.add(mt1VarA20);
                                            arrayList13.add(mt1VarA21);
                                            arrayList13.add(h20Var3);
                                            arrayList13.add(h20Var4);
                                            mt1 mt1VarA22 = mt1.a(new j70(new st1(arrayList13, arrayList14), 2));
                                            h20 h20Var5 = new h20(mt1VarA11, 29);
                                            ArrayList arrayList15 = new ArrayList(1);
                                            ArrayList arrayList16 = new ArrayList(1);
                                            arrayList16.add(o20Var2.F);
                                            arrayList15.add(h20Var5);
                                            mt1 mt1VarA23 = mt1.a(new j70(new st1(arrayList15, arrayList16), 19));
                                            h20 h20Var6 = new h20(mt1.a(new z30(y50Var, q20Var.O, 1)), 22);
                                            ArrayList arrayList17 = new ArrayList(1);
                                            new ArrayList(1).add(o20Var2.G);
                                            arrayList17.add(h20Var6);
                                            mt1 mt1VarA24 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 10));
                                            ArrayList arrayList18 = new ArrayList(1);
                                            ArrayList arrayList19 = new ArrayList(1);
                                            arrayList19.add(o20Var2.H);
                                            arrayList18.add(mt1VarA24);
                                            mt1 mt1VarA25 = mt1.a(new j70(new st1(arrayList18, arrayList19), 20));
                                            mt1 mt1VarA26 = mt1.a(new m60(mt1VarA, 9));
                                            h20 h20Var7 = new h20(mt1VarA11, 27);
                                            ArrayList arrayList20 = new ArrayList(7);
                                            ArrayList arrayList21 = new ArrayList(4);
                                            arrayList20.add(o20Var2.I);
                                            arrayList21.add(o20Var2.J);
                                            arrayList20.add(o20Var2.K);
                                            arrayList20.add(o20Var2.L);
                                            arrayList21.add(o20Var2.M);
                                            arrayList21.add(o20Var2.N);
                                            arrayList21.add(o20Var2.O);
                                            arrayList20.add(o20Var2.P);
                                            arrayList20.add(o20Var2.Q);
                                            arrayList20.add(mt1VarA26);
                                            arrayList20.add(h20Var7);
                                            mt1 mt1VarA27 = mt1.a(new j70(new st1(arrayList20, arrayList21), 5));
                                            m60 m60Var2 = new m60(mt1.a(new h20(mt1VarA12, 11)), 1);
                                            mt1 mt1VarA28 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 8));
                                            ArrayList arrayList22 = new ArrayList(2);
                                            ArrayList arrayList23 = new ArrayList(1);
                                            arrayList23.add(o20Var2.S);
                                            arrayList22.add(m60Var2);
                                            arrayList22.add(mt1VarA28);
                                            mt1 mt1VarA29 = mt1.a(new j70(new st1(arrayList22, arrayList23), 9));
                                            q30 q30Var = new q30(wy0Var, 13);
                                            ox oxVar = new ox(new ab0(q30Var, 1), mt1Var2, 15);
                                            ArrayList arrayList24 = new ArrayList(1);
                                            ArrayList arrayList25 = new ArrayList(1);
                                            arrayList25.add(o20Var2.T);
                                            arrayList24.add(oxVar);
                                            mt1 mt1VarA30 = mt1.a(new j70(new st1(arrayList24, arrayList25), 24));
                                            mt1 mt1VarA31 = mt1.a(new m60(mt1VarA13, 4));
                                            hc0 hc0Var = new hc0(zq0Var2, 0);
                                            hc0 hc0Var2 = new hc0(zq0Var2, 1);
                                            hc0 hc0Var3 = new hc0(zq0Var2, 2);
                                            mt1 mt1VarA32 = mt1.a(new m60(mt1VarA13, 2));
                                            h20 h20Var8 = new h20(mt1VarA11, 28);
                                            ArrayList arrayList26 = new ArrayList(2);
                                            ArrayList arrayList27 = new ArrayList(1);
                                            arrayList27.add(o20Var2.f11113a0);
                                            arrayList26.add(mt1VarA32);
                                            arrayList26.add(h20Var8);
                                            mt1 mt1VarA33 = mt1.a(new d60(hc0Var, hc0Var2, hc0Var3, mt1VarA22, mt1.a(new j70(new st1(arrayList26, arrayList27), 10)), mt1VarA17, mt1VarA25, o20Var2.f11120h, y50Var, q20Var.f11848h, g70Var));
                                            xa0 xa0Var2 = new xa0(mt1VarA33, 6);
                                            ArrayList arrayList28 = new ArrayList(1);
                                            ArrayList arrayList29 = new ArrayList(1);
                                            arrayList28.add(mt1VarA31);
                                            arrayList29.add(xa0Var2);
                                            mt1 mt1VarA34 = mt1.a(new j70(new st1(arrayList28, arrayList29), 13));
                                            mt1 mt1VarA35 = mt1.a(new k40(mt1VarA4, (rt1) mt1Var2, 5));
                                            h20 h20Var9 = new h20(mt1VarA11, 25);
                                            ArrayList arrayList30 = new ArrayList(2);
                                            ArrayList arrayList31 = new ArrayList(1);
                                            arrayList31.add(o20Var2.U);
                                            arrayList30.add(mt1VarA35);
                                            arrayList30.add(h20Var9);
                                            j70 j70Var = new j70(new st1(arrayList30, arrayList31), 1);
                                            mt1 mt1VarA36 = mt1.a(new m60(mt1VarA13, 0));
                                            ArrayList arrayList32 = new ArrayList(1);
                                            List list = Collections.EMPTY_LIST;
                                            arrayList32.add(mt1VarA36);
                                            mt1 mt1VarA37 = mt1.a(new fx(j70Var, new st1(arrayList32, list), q20Var.f11841d, 4));
                                            y50 y50Var4 = new y50(zq0Var, 1);
                                            j50 j50Var = new j50(y50Var, y50Var4, o20Var2.f11121i, y50Var3, o20Var2.f11118f);
                                            ArrayList arrayList33 = new ArrayList(1);
                                            ArrayList arrayList34 = new ArrayList(1);
                                            arrayList34.add(o20Var2.W);
                                            arrayList33.add(o20Var2.X);
                                            d60 d60Var = new d60(y50Var2, y50Var, mt1VarA3, mt1VarA27, o20Var2.V, j50Var, mt1VarA4, new j70(new st1(arrayList33, arrayList34), 6), mt1VarA23, mt1VarA10, q20Var.f11865q0);
                                            xa0 xa0Var3 = new xa0(mt1VarA33, 5);
                                            mt1 mt1VarA38 = mt1.a(new q40(y50Var, 1));
                                            ha0 ha0Var3 = new ha0(6);
                                            ha0 ha0Var4 = new ha0(7);
                                            mt1 mt1VarA39 = mt1.a(new q30(new ab0(q30Var, 0), 12));
                                            b20 b20Var = q20Var.G;
                                            mt1 mt1Var4 = q20Var.f11839c;
                                            sb0 sb0Var = new sb0(b20Var, g70Var, mt1VarA38, q30Var, ha0Var3, ha0Var4, mt1Var4, mt1VarA39);
                                            mn0 mn0Var = new mn0();
                                            mt1 mt1VarA40 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 1));
                                            mt1 mt1VarA41 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 0));
                                            mt1 mt1VarA42 = mt1.a(new mm((rt1) y50Var4, (rt1) mn0Var, (rt1) q30Var, (rt1) q20Var.f11856m, 9));
                                            mt1 mt1VarA43 = mt1.a(new ox(mn0Var, q30Var, 17));
                                            e20 e20Var2 = q20Var.f11847g;
                                            mn0.a(mn0Var, mt1.a(new fb0(d60Var, mt1Var4, q30Var, xa0Var3, sb0Var, mt1VarA38, o20Var2.j, mt1VarA40, mt1VarA41, mt1VarA42, mt1VarA43, mt1.a(new mm(e20Var2, q30Var, sb0Var, mn0Var, 8)), new nb0(e20Var2, g70Var), q20Var.K, q20Var.f11848h, e20Var2, mt1VarA39, mt1VarA8, q20Var.P0)));
                                            ((sj0) yi0Var.f14878c).j4(new bl0((i70) mt1VarA17.zzb(), (u90) mt1VarA25.zzb(), (s70) mt1VarA22.zzb(), (y70) mt1VarA12.zzb(), (a80) mt1VarA27.zzb(), (z80) o20Var2.R.zzb(), (i80) mt1VarA29.zzb(), (ca0) mt1VarA30.zzb(), (w80) mt1VarA34.zzb(), (q70) mt1VarA37.zzb()));
                                            ((w70) mt1VarA3.zzb()).r1(new v30(ar0Var, 0), this.f8669c);
                                            return (db0) mn0Var.zzb();
                                        }
                                    }
                                    throw new mk0(1, "No corresponding native ad listener");
                                }
                            } catch (RemoteException e19) {
                                e = e19;
                                ar0Var = ar0Var2;
                            }
                            ssVar = ssVar3;
                        }
                        if (ib0VarM != null) {
                            if (((rq0) nq0Var.f10970a.f8039b).f12494h.contains(Integer.toString(ib0VarM.q()))) {
                                o20 o20Var3 = (o20) this.f8670d;
                                zq0 zq0Var3 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                                wy0 wy0Var2 = new wy0(ib0VarM, 21);
                                zq0 zq0Var4 = new zq0(ssVar, rsVar, usVar);
                                q20 q20Var2 = o20Var3.f11114b;
                                o20 o20Var4 = o20Var3.f11115c;
                                y50 y50Var5 = new y50(zq0Var3, 0);
                                ha0 ha0Var5 = new ha0(3);
                                y50 y50Var6 = new y50(zq0Var3, 3);
                                mt1 mt1Var5 = o20Var4.f11120h;
                                hi hiVar2 = q20Var2.I0;
                                mt1 mt1VarA44 = mt1.a(new y60(mt1Var5, y50Var5, ha0Var5, y50Var6, q20Var2.f11845f, q20Var2.f11856m, q20Var2.R));
                                mt1 mt1VarA45 = mt1.a(new m60(mt1VarA44, 8));
                                int i15 = st1.f12923c;
                                ArrayList arrayList35 = new ArrayList(1);
                                ArrayList arrayList36 = new ArrayList(2);
                                arrayList36.add(o20Var4.f11128q);
                                arrayList36.add(o20Var4.f11129r);
                                arrayList35.add(mt1VarA45);
                                mt1 mt1VarA46 = mt1.a(new j70(new st1(arrayList35, arrayList36), 3));
                                mt1 mt1VarA47 = mt1.a(s80.f12723e);
                                mt1 mt1Var6 = q20Var2.f11839c;
                                mt1 mt1VarA48 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 4));
                                y50 y50Var7 = new y50(zq0Var3, 2);
                                e20 e20Var3 = q20Var2.f11847g;
                                mt1 mt1VarA49 = mt1.a(new x30(q20Var2.O, q20Var2.N, y50Var5, y50Var7, mt1.a(new x30(e20Var3, q20Var2.G, mt1.a(new j30(e20Var3, 24)), mt1.a(r41.G), q20Var2.G0, q20Var2.f11841d)), o20Var4.f11117e));
                                ha0 ha0Var6 = new ha0(5);
                                mt1 mt1VarA50 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 9));
                                mt1 mt1VarA51 = mt1.a(s80.f12724f);
                                xa0 xa0Var4 = new xa0(mt1VarA51, 3);
                                ArrayList arrayList37 = new ArrayList(2);
                                ArrayList arrayList38 = new ArrayList(1);
                                arrayList38.add(o20Var4.f11134w);
                                arrayList37.add(mt1VarA50);
                                arrayList37.add(xa0Var4);
                                mt1 mt1VarA52 = mt1.a(new fx(new st1(arrayList37, arrayList38), y50Var5, y50Var6, 5));
                                mt1 mt1VarA110 = mt1.a(new q30(y50Var6, 8));
                                mt1 mt1VarA111 = mt1.a(new f40(q20Var2.f11847g, q20Var2.f11839c, q20Var2.f11841d, y50Var6, y50Var5, o20Var4.f11124m, mt1VarA49, ha0Var6, ha0Var5, q20Var2.K, o20Var4.f11125n, o20Var4.f11117e, o20Var4.f11133v, mt1VarA52, mt1VarA110, o20Var4.f11122k));
                                h20 h20Var10 = new h20(mt1VarA111, 24);
                                m60 m60Var3 = new m60(mt1.a(new z30(y50Var5, q20Var2.f11838b0, 0)), 12);
                                ArrayList arrayList39 = new ArrayList(4);
                                ArrayList arrayList110 = new ArrayList(2);
                                arrayList39.add(o20Var4.f11130s);
                                arrayList110.add(o20Var4.f11131t);
                                arrayList110.add(o20Var4.f11132u);
                                arrayList39.add(mt1VarA48);
                                arrayList39.add(h20Var10);
                                arrayList39.add(m60Var3);
                                mt1 mt1VarA112 = mt1.a(new j70(new st1(arrayList39, arrayList110), 4));
                                mt1 mt1VarA113 = mt1.a(new y60(q20Var2.f11847g, q20Var2.F0, q20Var2.f11856m, y50Var6, y50Var5, q20Var2.M, iz.f9214k));
                                mt1 mt1VarA114 = mt1.a(new m60(mt1VarA113, 5));
                                mt1 mt1VarA115 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 3));
                                mt1 mt1Var7 = q20Var2.B0;
                                g70 g70Var2 = o20Var4.f11116d;
                                mt1 mt1VarA116 = mt1.a(new m60(mt1.a(new d50(mt1Var7, g70Var2, 1)), 3));
                                h20 h20Var11 = new h20(mt1VarA111, 23);
                                ArrayList arrayList111 = new ArrayList(5);
                                ArrayList arrayList112 = new ArrayList(3);
                                arrayList111.add(o20Var4.f11135x);
                                arrayList111.add(o20Var4.f11136y);
                                arrayList112.add(o20Var4.f11137z);
                                arrayList112.add(o20Var4.A);
                                arrayList111.add(mt1VarA114);
                                arrayList111.add(mt1VarA115);
                                arrayList112.add(mt1VarA116);
                                arrayList111.add(h20Var11);
                                mt1 mt1VarA117 = mt1.a(new j70(new st1(arrayList111, arrayList112), 0));
                                mt1 mt1VarA118 = mt1.a(new m60(mt1VarA113, 6));
                                mt1 mt1VarA119 = mt1.a(new m60(mt1VarA44, 7));
                                mt1 mt1VarA210 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 6));
                                mt1 mt1VarA211 = mt1.a(new j30(o20Var4.f11119g, 14));
                                h20 h20Var12 = new h20(mt1VarA52, 12);
                                h20 h20Var13 = new h20(mt1VarA111, 26);
                                ArrayList arrayList113 = new ArrayList(8);
                                ArrayList arrayList114 = new ArrayList(2);
                                arrayList113.add(o20Var4.B);
                                arrayList113.add(o20Var4.C);
                                arrayList114.add(o20Var4.D);
                                arrayList114.add(o20Var4.E);
                                arrayList113.add(mt1VarA118);
                                arrayList113.add(mt1VarA119);
                                arrayList113.add(mt1VarA210);
                                arrayList113.add(mt1VarA211);
                                arrayList113.add(h20Var12);
                                arrayList113.add(h20Var13);
                                mt1 mt1VarA212 = mt1.a(new j70(new st1(arrayList113, arrayList114), 2));
                                h20 h20Var14 = new h20(mt1VarA111, 29);
                                ArrayList arrayList115 = new ArrayList(1);
                                ArrayList arrayList116 = new ArrayList(1);
                                arrayList116.add(o20Var4.F);
                                arrayList115.add(h20Var14);
                                mt1 mt1VarA213 = mt1.a(new j70(new st1(arrayList115, arrayList116), 19));
                                h20 h20Var15 = new h20(mt1.a(new z30(y50Var5, q20Var2.O, 1)), 22);
                                ArrayList arrayList117 = new ArrayList(1);
                                new ArrayList(1).add(o20Var4.G);
                                arrayList117.add(h20Var15);
                                mt1 mt1VarA214 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 10));
                                ArrayList arrayList118 = new ArrayList(1);
                                ArrayList arrayList119 = new ArrayList(1);
                                arrayList119.add(o20Var4.H);
                                arrayList118.add(mt1VarA214);
                                mt1 mt1VarA215 = mt1.a(new j70(new st1(arrayList118, arrayList119), 20));
                                mt1 mt1VarA216 = mt1.a(new m60(mt1VarA44, 9));
                                h20 h20Var16 = new h20(mt1VarA111, 27);
                                ArrayList arrayList210 = new ArrayList(7);
                                ArrayList arrayList211 = new ArrayList(4);
                                arrayList210.add(o20Var4.I);
                                arrayList211.add(o20Var4.J);
                                arrayList210.add(o20Var4.K);
                                arrayList210.add(o20Var4.L);
                                arrayList211.add(o20Var4.M);
                                arrayList211.add(o20Var4.N);
                                arrayList211.add(o20Var4.O);
                                arrayList210.add(o20Var4.P);
                                arrayList210.add(o20Var4.Q);
                                arrayList210.add(mt1VarA216);
                                arrayList210.add(h20Var16);
                                mt1 mt1VarA217 = mt1.a(new j70(new st1(arrayList210, arrayList211), 5));
                                m60 m60Var4 = new m60(mt1.a(new h20(mt1VarA112, 11)), 1);
                                mt1 mt1VarA218 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 8));
                                ArrayList arrayList212 = new ArrayList(2);
                                ArrayList arrayList213 = new ArrayList(1);
                                arrayList213.add(o20Var4.S);
                                arrayList212.add(m60Var4);
                                arrayList212.add(mt1VarA218);
                                mt1 mt1VarA219 = mt1.a(new j70(new st1(arrayList212, arrayList213), 9));
                                q30 q30Var2 = new q30(wy0Var2, 13);
                                ox oxVar2 = new ox(new ab0(q30Var2, 1), mt1Var6, 15);
                                ArrayList arrayList214 = new ArrayList(1);
                                ArrayList arrayList215 = new ArrayList(1);
                                arrayList215.add(o20Var4.T);
                                arrayList214.add(oxVar2);
                                mt1 mt1VarA310 = mt1.a(new j70(new st1(arrayList214, arrayList215), 24));
                                mt1 mt1VarA311 = mt1.a(new m60(mt1VarA113, 4));
                                hc0 hc0Var4 = new hc0(zq0Var4, 0);
                                hc0 hc0Var5 = new hc0(zq0Var4, 1);
                                hc0 hc0Var6 = new hc0(zq0Var4, 2);
                                mt1 mt1VarA312 = mt1.a(new m60(mt1VarA113, 2));
                                h20 h20Var17 = new h20(mt1VarA111, 28);
                                ArrayList arrayList216 = new ArrayList(2);
                                ArrayList arrayList217 = new ArrayList(1);
                                arrayList217.add(o20Var4.f11113a0);
                                arrayList216.add(mt1VarA312);
                                arrayList216.add(h20Var17);
                                mt1 mt1VarA313 = mt1.a(new d60(hc0Var4, hc0Var5, hc0Var6, mt1VarA212, mt1.a(new j70(new st1(arrayList216, arrayList217), 10)), mt1VarA117, mt1VarA215, o20Var4.f11120h, y50Var5, q20Var2.f11848h, g70Var2));
                                xa0 xa0Var5 = new xa0(mt1VarA313, 6);
                                ArrayList arrayList218 = new ArrayList(1);
                                ArrayList arrayList219 = new ArrayList(1);
                                arrayList218.add(mt1VarA311);
                                arrayList219.add(xa0Var5);
                                mt1 mt1VarA314 = mt1.a(new j70(new st1(arrayList218, arrayList219), 13));
                                mt1 mt1VarA315 = mt1.a(new k40(mt1VarA47, (rt1) mt1Var6, 5));
                                h20 h20Var18 = new h20(mt1VarA111, 25);
                                ArrayList arrayList310 = new ArrayList(2);
                                ArrayList arrayList311 = new ArrayList(1);
                                arrayList311.add(o20Var4.U);
                                arrayList310.add(mt1VarA315);
                                arrayList310.add(h20Var18);
                                j70 j70Var2 = new j70(new st1(arrayList310, arrayList311), 1);
                                mt1 mt1VarA316 = mt1.a(new m60(mt1VarA113, 0));
                                ArrayList arrayList312 = new ArrayList(1);
                                List list2 = Collections.EMPTY_LIST;
                                arrayList312.add(mt1VarA316);
                                mt1 mt1VarA317 = mt1.a(new fx(j70Var2, new st1(arrayList312, list2), q20Var2.f11841d, 4));
                                y50 y50Var8 = new y50(zq0Var3, 1);
                                j50 j50Var2 = new j50(y50Var5, y50Var8, o20Var4.f11121i, y50Var7, o20Var4.f11118f);
                                ArrayList arrayList313 = new ArrayList(1);
                                ArrayList arrayList314 = new ArrayList(1);
                                arrayList314.add(o20Var4.W);
                                arrayList313.add(o20Var4.X);
                                d60 d60Var2 = new d60(y50Var6, y50Var5, mt1VarA46, mt1VarA217, o20Var4.V, j50Var2, mt1VarA47, new j70(new st1(arrayList313, arrayList314), 6), mt1VarA213, mt1VarA110, q20Var2.f11865q0);
                                xa0 xa0Var6 = new xa0(mt1VarA313, 5);
                                mt1 mt1VarA318 = mt1.a(new q40(y50Var5, 1));
                                ha0 ha0Var7 = new ha0(6);
                                ha0 ha0Var8 = new ha0(7);
                                mt1 mt1VarA319 = mt1.a(new q30(new ab0(q30Var2, 0), 12));
                                b20 b20Var2 = q20Var2.G;
                                mt1 mt1Var8 = q20Var2.f11839c;
                                sb0 sb0Var2 = new sb0(b20Var2, g70Var2, mt1VarA318, q30Var2, ha0Var7, ha0Var8, mt1Var8, mt1VarA319);
                                mn0 mn0Var2 = new mn0();
                                mt1 mt1VarA410 = mt1.a(new bd0(y50Var8, mn0Var2, q30Var2, 1));
                                mt1 mt1VarA411 = mt1.a(new bd0(y50Var8, mn0Var2, q30Var2, 0));
                                mt1 mt1VarA412 = mt1.a(new mm((rt1) y50Var8, (rt1) mn0Var2, (rt1) q30Var2, (rt1) q20Var2.f11856m, 9));
                                mt1 mt1VarA413 = mt1.a(new ox(mn0Var2, q30Var2, 17));
                                e20 e20Var4 = q20Var2.f11847g;
                                mn0.a(mn0Var2, mt1.a(new fb0(d60Var2, mt1Var8, q30Var2, xa0Var6, sb0Var2, mt1VarA318, o20Var4.j, mt1VarA410, mt1VarA411, mt1VarA412, mt1VarA413, mt1.a(new mm(e20Var4, q30Var2, sb0Var2, mn0Var2, 8)), new nb0(e20Var4, g70Var2), q20Var2.K, q20Var2.f11848h, e20Var4, mt1VarA319, mt1VarA51, q20Var2.P0)));
                                ((sj0) yi0Var.f14878c).j4(new bl0((i70) mt1VarA117.zzb(), (u90) mt1VarA215.zzb(), (s70) mt1VarA212.zzb(), (y70) mt1VarA112.zzb(), (a80) mt1VarA217.zzb(), (z80) o20Var4.R.zzb(), (i80) mt1VarA219.zzb(), (ca0) mt1VarA310.zzb(), (w80) mt1VarA314.zzb(), (q70) mt1VarA317.zzb()));
                                ((w70) mt1VarA46.zzb()).r1(new v30(ar0Var, 0), this.f8669c);
                                return (db0) mn0Var2.zzb();
                            }
                        }
                        throw new mk0(1, "No corresponding native ad listener");
                    }
                    ib0VarM = ib0.l(usVarQ);
                    ar0Var = ar0Var2;
                    rsVar = rsVarZzO;
                    ssVar = ssVarP;
                    usVar = usVarQ;
                    if (ib0VarM != null) {
                        if (((rq0) nq0Var.f10970a.f8039b).f12494h.contains(Integer.toString(ib0VarM.q()))) {
                            o20 o20Var5 = (o20) this.f8670d;
                            zq0 zq0Var5 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                            wy0 wy0Var3 = new wy0(ib0VarM, 21);
                            zq0 zq0Var6 = new zq0(ssVar, rsVar, usVar);
                            q20 q20Var3 = o20Var5.f11114b;
                            o20 o20Var6 = o20Var5.f11115c;
                            y50 y50Var9 = new y50(zq0Var5, 0);
                            ha0 ha0Var9 = new ha0(3);
                            y50 y50Var10 = new y50(zq0Var5, 3);
                            mt1 mt1Var9 = o20Var6.f11120h;
                            hi hiVar3 = q20Var3.I0;
                            mt1 mt1VarA414 = mt1.a(new y60(mt1Var9, y50Var9, ha0Var9, y50Var10, q20Var3.f11845f, q20Var3.f11856m, q20Var3.R));
                            mt1 mt1VarA415 = mt1.a(new m60(mt1VarA414, 8));
                            int i16 = st1.f12923c;
                            ArrayList arrayList315 = new ArrayList(1);
                            ArrayList arrayList316 = new ArrayList(2);
                            arrayList316.add(o20Var6.f11128q);
                            arrayList316.add(o20Var6.f11129r);
                            arrayList315.add(mt1VarA415);
                            mt1 mt1VarA416 = mt1.a(new j70(new st1(arrayList315, arrayList316), 3));
                            mt1 mt1VarA417 = mt1.a(s80.f12723e);
                            mt1 mt1Var10 = q20Var3.f11839c;
                            mt1 mt1VarA418 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 4));
                            y50 y50Var11 = new y50(zq0Var5, 2);
                            e20 e20Var5 = q20Var3.f11847g;
                            mt1 mt1VarA419 = mt1.a(new x30(q20Var3.O, q20Var3.N, y50Var9, y50Var11, mt1.a(new x30(e20Var5, q20Var3.G, mt1.a(new j30(e20Var5, 24)), mt1.a(r41.G), q20Var3.G0, q20Var3.f11841d)), o20Var6.f11117e));
                            ha0 ha0Var10 = new ha0(5);
                            mt1 mt1VarA53 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 9));
                            mt1 mt1VarA54 = mt1.a(s80.f12724f);
                            xa0 xa0Var7 = new xa0(mt1VarA54, 3);
                            ArrayList arrayList317 = new ArrayList(2);
                            ArrayList arrayList318 = new ArrayList(1);
                            arrayList318.add(o20Var6.f11134w);
                            arrayList317.add(mt1VarA53);
                            arrayList317.add(xa0Var7);
                            mt1 mt1VarA55 = mt1.a(new fx(new st1(arrayList317, arrayList318), y50Var9, y50Var10, 5));
                            mt1 mt1VarA1110 = mt1.a(new q30(y50Var10, 8));
                            mt1 mt1VarA1111 = mt1.a(new f40(q20Var3.f11847g, q20Var3.f11839c, q20Var3.f11841d, y50Var10, y50Var9, o20Var6.f11124m, mt1VarA419, ha0Var10, ha0Var9, q20Var3.K, o20Var6.f11125n, o20Var6.f11117e, o20Var6.f11133v, mt1VarA55, mt1VarA1110, o20Var6.f11122k));
                            h20 h20Var19 = new h20(mt1VarA1111, 24);
                            m60 m60Var5 = new m60(mt1.a(new z30(y50Var9, q20Var3.f11838b0, 0)), 12);
                            ArrayList arrayList319 = new ArrayList(4);
                            ArrayList arrayList1110 = new ArrayList(2);
                            arrayList319.add(o20Var6.f11130s);
                            arrayList1110.add(o20Var6.f11131t);
                            arrayList1110.add(o20Var6.f11132u);
                            arrayList319.add(mt1VarA418);
                            arrayList319.add(h20Var19);
                            arrayList319.add(m60Var5);
                            mt1 mt1VarA1112 = mt1.a(new j70(new st1(arrayList319, arrayList1110), 4));
                            mt1 mt1VarA1113 = mt1.a(new y60(q20Var3.f11847g, q20Var3.F0, q20Var3.f11856m, y50Var10, y50Var9, q20Var3.M, iz.f9214k));
                            mt1 mt1VarA1114 = mt1.a(new m60(mt1VarA1113, 5));
                            mt1 mt1VarA1115 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 3));
                            mt1 mt1Var11 = q20Var3.B0;
                            g70 g70Var3 = o20Var6.f11116d;
                            mt1 mt1VarA1116 = mt1.a(new m60(mt1.a(new d50(mt1Var11, g70Var3, 1)), 3));
                            h20 h20Var110 = new h20(mt1VarA1111, 23);
                            ArrayList arrayList1111 = new ArrayList(5);
                            ArrayList arrayList1112 = new ArrayList(3);
                            arrayList1111.add(o20Var6.f11135x);
                            arrayList1111.add(o20Var6.f11136y);
                            arrayList1112.add(o20Var6.f11137z);
                            arrayList1112.add(o20Var6.A);
                            arrayList1111.add(mt1VarA1114);
                            arrayList1111.add(mt1VarA1115);
                            arrayList1112.add(mt1VarA1116);
                            arrayList1111.add(h20Var110);
                            mt1 mt1VarA1117 = mt1.a(new j70(new st1(arrayList1111, arrayList1112), 0));
                            mt1 mt1VarA1118 = mt1.a(new m60(mt1VarA1113, 6));
                            mt1 mt1VarA1119 = mt1.a(new m60(mt1VarA414, 7));
                            mt1 mt1VarA2110 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 6));
                            mt1 mt1VarA2111 = mt1.a(new j30(o20Var6.f11119g, 14));
                            h20 h20Var111 = new h20(mt1VarA55, 12);
                            h20 h20Var112 = new h20(mt1VarA1111, 26);
                            ArrayList arrayList1113 = new ArrayList(8);
                            ArrayList arrayList1114 = new ArrayList(2);
                            arrayList1113.add(o20Var6.B);
                            arrayList1113.add(o20Var6.C);
                            arrayList1114.add(o20Var6.D);
                            arrayList1114.add(o20Var6.E);
                            arrayList1113.add(mt1VarA1118);
                            arrayList1113.add(mt1VarA1119);
                            arrayList1113.add(mt1VarA2110);
                            arrayList1113.add(mt1VarA2111);
                            arrayList1113.add(h20Var111);
                            arrayList1113.add(h20Var112);
                            mt1 mt1VarA2112 = mt1.a(new j70(new st1(arrayList1113, arrayList1114), 2));
                            h20 h20Var113 = new h20(mt1VarA1111, 29);
                            ArrayList arrayList1115 = new ArrayList(1);
                            ArrayList arrayList1116 = new ArrayList(1);
                            arrayList1116.add(o20Var6.F);
                            arrayList1115.add(h20Var113);
                            mt1 mt1VarA2113 = mt1.a(new j70(new st1(arrayList1115, arrayList1116), 19));
                            h20 h20Var114 = new h20(mt1.a(new z30(y50Var9, q20Var3.O, 1)), 22);
                            ArrayList arrayList1117 = new ArrayList(1);
                            new ArrayList(1).add(o20Var6.G);
                            arrayList1117.add(h20Var114);
                            mt1 mt1VarA2114 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 10));
                            ArrayList arrayList1118 = new ArrayList(1);
                            ArrayList arrayList1119 = new ArrayList(1);
                            arrayList1119.add(o20Var6.H);
                            arrayList1118.add(mt1VarA2114);
                            mt1 mt1VarA2115 = mt1.a(new j70(new st1(arrayList1118, arrayList1119), 20));
                            mt1 mt1VarA2116 = mt1.a(new m60(mt1VarA414, 9));
                            h20 h20Var115 = new h20(mt1VarA1111, 27);
                            ArrayList arrayList2110 = new ArrayList(7);
                            ArrayList arrayList2111 = new ArrayList(4);
                            arrayList2110.add(o20Var6.I);
                            arrayList2111.add(o20Var6.J);
                            arrayList2110.add(o20Var6.K);
                            arrayList2110.add(o20Var6.L);
                            arrayList2111.add(o20Var6.M);
                            arrayList2111.add(o20Var6.N);
                            arrayList2111.add(o20Var6.O);
                            arrayList2110.add(o20Var6.P);
                            arrayList2110.add(o20Var6.Q);
                            arrayList2110.add(mt1VarA2116);
                            arrayList2110.add(h20Var115);
                            mt1 mt1VarA2117 = mt1.a(new j70(new st1(arrayList2110, arrayList2111), 5));
                            m60 m60Var6 = new m60(mt1.a(new h20(mt1VarA1112, 11)), 1);
                            mt1 mt1VarA2118 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 8));
                            ArrayList arrayList2112 = new ArrayList(2);
                            ArrayList arrayList2113 = new ArrayList(1);
                            arrayList2113.add(o20Var6.S);
                            arrayList2112.add(m60Var6);
                            arrayList2112.add(mt1VarA2118);
                            mt1 mt1VarA2119 = mt1.a(new j70(new st1(arrayList2112, arrayList2113), 9));
                            q30 q30Var3 = new q30(wy0Var3, 13);
                            ox oxVar3 = new ox(new ab0(q30Var3, 1), mt1Var10, 15);
                            ArrayList arrayList2114 = new ArrayList(1);
                            ArrayList arrayList2115 = new ArrayList(1);
                            arrayList2115.add(o20Var6.T);
                            arrayList2114.add(oxVar3);
                            mt1 mt1VarA3110 = mt1.a(new j70(new st1(arrayList2114, arrayList2115), 24));
                            mt1 mt1VarA3111 = mt1.a(new m60(mt1VarA1113, 4));
                            hc0 hc0Var7 = new hc0(zq0Var6, 0);
                            hc0 hc0Var8 = new hc0(zq0Var6, 1);
                            hc0 hc0Var9 = new hc0(zq0Var6, 2);
                            mt1 mt1VarA3112 = mt1.a(new m60(mt1VarA1113, 2));
                            h20 h20Var116 = new h20(mt1VarA1111, 28);
                            ArrayList arrayList2116 = new ArrayList(2);
                            ArrayList arrayList2117 = new ArrayList(1);
                            arrayList2117.add(o20Var6.f11113a0);
                            arrayList2116.add(mt1VarA3112);
                            arrayList2116.add(h20Var116);
                            mt1 mt1VarA3113 = mt1.a(new d60(hc0Var7, hc0Var8, hc0Var9, mt1VarA2112, mt1.a(new j70(new st1(arrayList2116, arrayList2117), 10)), mt1VarA1117, mt1VarA2115, o20Var6.f11120h, y50Var9, q20Var3.f11848h, g70Var3));
                            xa0 xa0Var8 = new xa0(mt1VarA3113, 6);
                            ArrayList arrayList2118 = new ArrayList(1);
                            ArrayList arrayList2119 = new ArrayList(1);
                            arrayList2118.add(mt1VarA3111);
                            arrayList2119.add(xa0Var8);
                            mt1 mt1VarA3114 = mt1.a(new j70(new st1(arrayList2118, arrayList2119), 13));
                            mt1 mt1VarA3115 = mt1.a(new k40(mt1VarA417, (rt1) mt1Var10, 5));
                            h20 h20Var117 = new h20(mt1VarA1111, 25);
                            ArrayList arrayList3110 = new ArrayList(2);
                            ArrayList arrayList3111 = new ArrayList(1);
                            arrayList3111.add(o20Var6.U);
                            arrayList3110.add(mt1VarA3115);
                            arrayList3110.add(h20Var117);
                            j70 j70Var3 = new j70(new st1(arrayList3110, arrayList3111), 1);
                            mt1 mt1VarA3116 = mt1.a(new m60(mt1VarA1113, 0));
                            ArrayList arrayList3112 = new ArrayList(1);
                            List list3 = Collections.EMPTY_LIST;
                            arrayList3112.add(mt1VarA3116);
                            mt1 mt1VarA3117 = mt1.a(new fx(j70Var3, new st1(arrayList3112, list3), q20Var3.f11841d, 4));
                            y50 y50Var12 = new y50(zq0Var5, 1);
                            j50 j50Var3 = new j50(y50Var9, y50Var12, o20Var6.f11121i, y50Var11, o20Var6.f11118f);
                            ArrayList arrayList3113 = new ArrayList(1);
                            ArrayList arrayList3114 = new ArrayList(1);
                            arrayList3114.add(o20Var6.W);
                            arrayList3113.add(o20Var6.X);
                            d60 d60Var3 = new d60(y50Var10, y50Var9, mt1VarA416, mt1VarA2117, o20Var6.V, j50Var3, mt1VarA417, new j70(new st1(arrayList3113, arrayList3114), 6), mt1VarA2113, mt1VarA1110, q20Var3.f11865q0);
                            xa0 xa0Var9 = new xa0(mt1VarA3113, 5);
                            mt1 mt1VarA3118 = mt1.a(new q40(y50Var9, 1));
                            ha0 ha0Var11 = new ha0(6);
                            ha0 ha0Var12 = new ha0(7);
                            mt1 mt1VarA3119 = mt1.a(new q30(new ab0(q30Var3, 0), 12));
                            b20 b20Var3 = q20Var3.G;
                            mt1 mt1Var12 = q20Var3.f11839c;
                            sb0 sb0Var3 = new sb0(b20Var3, g70Var3, mt1VarA3118, q30Var3, ha0Var11, ha0Var12, mt1Var12, mt1VarA3119);
                            mn0 mn0Var3 = new mn0();
                            mt1 mt1VarA4110 = mt1.a(new bd0(y50Var12, mn0Var3, q30Var3, 1));
                            mt1 mt1VarA4111 = mt1.a(new bd0(y50Var12, mn0Var3, q30Var3, 0));
                            mt1 mt1VarA4112 = mt1.a(new mm((rt1) y50Var12, (rt1) mn0Var3, (rt1) q30Var3, (rt1) q20Var3.f11856m, 9));
                            mt1 mt1VarA4113 = mt1.a(new ox(mn0Var3, q30Var3, 17));
                            e20 e20Var6 = q20Var3.f11847g;
                            mn0.a(mn0Var3, mt1.a(new fb0(d60Var3, mt1Var12, q30Var3, xa0Var9, sb0Var3, mt1VarA3118, o20Var6.j, mt1VarA4110, mt1VarA4111, mt1VarA4112, mt1VarA4113, mt1.a(new mm(e20Var6, q30Var3, sb0Var3, mn0Var3, 8)), new nb0(e20Var6, g70Var3), q20Var3.K, q20Var3.f11848h, e20Var6, mt1VarA3119, mt1VarA54, q20Var3.P0)));
                            ((sj0) yi0Var.f14878c).j4(new bl0((i70) mt1VarA1117.zzb(), (u90) mt1VarA2115.zzb(), (s70) mt1VarA2112.zzb(), (y70) mt1VarA1112.zzb(), (a80) mt1VarA2117.zzb(), (z80) o20Var6.R.zzb(), (i80) mt1VarA2119.zzb(), (ca0) mt1VarA3110.zzb(), (w80) mt1VarA3114.zzb(), (q70) mt1VarA3117.zzb()));
                            ((w70) mt1VarA416.zzb()).r1(new v30(ar0Var, 0), this.f8669c);
                            return (db0) mn0Var3.zzb();
                        }
                    }
                    throw new mk0(1, "No corresponding native ad listener");
                } catch (Throwable th2) {
                    throw new uq0(th2);
                }
            } catch (Throwable th3) {
                throw new uq0(th3);
            }
        } catch (Throwable th4) {
            throw new uq0(th4);
        }
    }

    public static final boolean d(nq0 nq0Var, int i4) {
        return ((rq0) nq0Var.f10970a.f8039b).f12494h.contains(Integer.toString(i4));
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final Object a(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws uq0 {
        View view;
        int i4 = this.f8667a;
        Executor executor = this.f8669c;
        Object obj = this.f8670d;
        boolean z2 = true;
        switch (i4) {
            case 0:
                zq0 zq0Var = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                oa0 oa0Var = new oa0(28, new gj0(this, yi0Var, hq0Var, 0), null);
                r9 r9Var = new r9(hq0Var.f8730a0, 1);
                t20 t20Var = (t20) obj;
                q20 q20Var = t20Var.f13042c;
                t20 t20Var2 = t20Var.f13043d;
                r20 r20Var = new r20(q20Var, t20Var2, zq0Var, oa0Var, r9Var);
                ((w70) r20Var.f12256t0.zzb()).r1(new v30((ar0) yi0Var.f14877b, 0), executor);
                ((sj0) yi0Var.f14878c).j4(new bl0((i70) r20Var.B0.zzb(), (u90) r20Var.D0.zzb(), (s70) r20Var.f12260x0.zzb(), (y70) r20Var.A0.zzb(), (a80) r20Var.E0.zzb(), (z80) t20Var2.S.zzb(), (i80) r20Var.F0.zzb(), (ca0) r20Var.G0.zzb(), (w80) r20Var.H0.zzb(), (q70) r20Var.J0.zzb()));
                return r20Var.T();
            case 1:
                Object obj2 = yi0Var.f14877b;
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15102m9)).booleanValue() || !hq0Var.g0) {
                    try {
                        view = (View) e9.b.G1(((ar0) obj2).f6316a.zzf());
                    } catch (Throwable th2) {
                        throw new uq0(th2);
                    }
                    break;
                } else {
                    try {
                        qs qsVarL = ((ar0) obj2).f6316a.L();
                        if (qsVarL == null) {
                            int i10 = z7.z.f37050b;
                            a8.m.c("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                            throw new uq0(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
                        }
                        try {
                            Parcel parcelZ1 = qsVarL.z1(qsVarL.g1(), 1);
                            e9.a aVarZ1 = e9.b.z1(parcelZ1.readStrongBinder());
                            parcelZ1.recycle();
                            view = (View) e9.b.G1(aVarZ1);
                            Parcel parcelZ2 = qsVarL.z1(qsVarL.g1(), 2);
                            ClassLoader classLoader = vh.f13893a;
                            if (parcelZ2.readInt() == 0) {
                                z2 = false;
                            }
                            parcelZ2.recycle();
                            if (view == null) {
                                throw new uq0(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                            }
                            if (z2) {
                                try {
                                    view = (View) r41.T(na1.f10830b, new v50(5, this, view, hq0Var), ky.f9968f).get();
                                } catch (InterruptedException | ExecutionException e10) {
                                    throw new uq0(e10);
                                }
                            }
                        } catch (RemoteException e11) {
                            throw new uq0(e11);
                        }
                    } catch (Throwable th3) {
                        throw new uq0(th3);
                    }
                    break;
                }
                v20 v20Var = (v20) obj;
                zq0 zq0Var2 = new zq0(nq0Var, hq0Var, yi0Var.f14876a);
                ar0 ar0Var = (ar0) obj2;
                hx hxVar = new hx(view, (u00) null, new dl0(ar0Var, 29), (iq0) hq0Var.f8766u.get(0));
                q20 q20Var2 = v20Var.f13754d;
                v20 v20Var2 = v20Var.f13756e;
                u20 u20Var = new u20(q20Var2, v20Var2, zq0Var2, hxVar);
                ((t90) u20Var.M0.zzb()).A1(view);
                ((w70) u20Var.f13432t0.zzb()).r1(new v30(ar0Var, 0), executor);
                ((sj0) yi0Var.f14878c).j4(new bl0((i70) u20Var.f13437y0.zzb(), (u90) u20Var.E0.zzb(), (s70) u20Var.B0.zzb(), (y70) u20Var.f13436x0.zzb(), u20Var.T(), (z80) v20Var2.U.zzb(), (i80) u20Var.H0.zzb(), (ca0) u20Var.I0.zzb(), (w80) u20Var.J0.zzb(), (q70) u20Var.K0.zzb()));
                return u20Var.U();
            default:
                return c(nq0Var, hq0Var, yi0Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.bj0
    public final void b(nq0 nq0Var, hq0 hq0Var, yi0 yi0Var) throws uq0 {
        v7.e3 e3VarN;
        switch (this.f8667a) {
            case 0:
                ar0 ar0Var = (ar0) yi0Var.f14877b;
                rq0 rq0Var = (rq0) nq0Var.f10970a.f8039b;
                String string = hq0Var.f8768v.toString();
                Context context = this.f8668b;
                ps psVar = (ps) yi0Var.f14878c;
                try {
                    ar0Var.f6316a.T3(new e9.b(context), rq0Var.f12490d, string, psVar);
                    return;
                } catch (Throwable th2) {
                    throw new uq0(th2);
                }
            case 1:
                lq0 lq0Var = hq0Var.f8762s;
                JSONObject jSONObject = hq0Var.f8768v;
                boolean z2 = hq0Var.g0;
                IInterface iInterface = yi0Var.f14878c;
                Object obj = yi0Var.f14877b;
                rq0 rq0Var2 = (rq0) nq0Var.f10970a.f8039b;
                v7.e3 e3Var = rq0Var2.f12492f;
                boolean z8 = e3Var.J;
                int i4 = e3Var.f34066b;
                int i10 = e3Var.f34069e;
                Context context2 = this.f8668b;
                if (z8) {
                    p7.g gVar = new p7.g(i10, i4);
                    gVar.f29747f = true;
                    gVar.f29748g = i4;
                    e3VarN = new v7.e3(context2, gVar);
                } else {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15102m9)).booleanValue() && z2) {
                        p7.g gVar2 = new p7.g(i10, i4);
                        gVar2.f29749h = true;
                        gVar2.f29750i = i4;
                        e3VarN = new v7.e3(context2, gVar2);
                    } else {
                        e3VarN = bp1.n(context2, hq0Var.f8766u);
                    }
                }
                v7.e3 e3Var2 = e3VarN;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15102m9)).booleanValue() && z2) {
                    ar0 ar0Var2 = (ar0) obj;
                    try {
                        ar0Var2.f6316a.T0(new e9.b(context2), e3Var2, rq0Var2.f12490d, jSONObject.toString(), kb.a2.y(lq0Var), (ps) iInterface);
                        return;
                    } catch (Throwable th3) {
                        throw new uq0(th3);
                    }
                }
                ar0 ar0Var3 = (ar0) obj;
                try {
                    ar0Var3.f6316a.a0(new e9.b(context2), e3Var2, rq0Var2.f12490d, jSONObject.toString(), kb.a2.y(lq0Var), (ps) iInterface);
                    return;
                } catch (Throwable th4) {
                    throw new uq0(th4);
                }
            default:
                ar0 ar0Var4 = (ar0) yi0Var.f14877b;
                rq0 rq0Var3 = (rq0) nq0Var.f10970a.f8039b;
                String string2 = hq0Var.f8768v.toString();
                String strY = kb.a2.y(hq0Var.f8762s);
                Context context3 = this.f8668b;
                ps psVar2 = (ps) yi0Var.f14878c;
                xn xnVar = rq0Var3.j;
                ArrayList arrayList = rq0Var3.f12494h;
                try {
                    ar0Var4.f6316a.x1(new e9.b(context3), rq0Var3.f12490d, string2, strY, psVar2, xnVar, arrayList);
                    return;
                } catch (Throwable th5) {
                    throw new uq0(th5);
                }
        }
    }
}
