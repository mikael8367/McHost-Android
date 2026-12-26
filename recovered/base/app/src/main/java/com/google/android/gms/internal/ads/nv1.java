package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Pair;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nv1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f11015e;

    public /* synthetic */ nv1(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        this.f11011a = i4;
        this.f11012b = obj;
        this.f11013c = obj2;
        this.f11014d = obj3;
        this.f11015e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gj gjVar;
        boolean z2;
        long j;
        switch (this.f11011a) {
            case 0:
                Pair pair = (Pair) this.f11013c;
                ((jw1) ((pv1) this.f11012b).f11755b.F).c(((Integer) pair.first).intValue(), (vz1) pair.second, (nz1) this.f11014d, (sz1) this.f11015e);
                return;
            case 1:
                Pair pair2 = (Pair) this.f11013c;
                ((jw1) ((pv1) this.f11012b).f11755b.F).e(((Integer) pair2.first).intValue(), (vz1) pair2.second, (nz1) this.f11014d, (sz1) this.f11015e);
                return;
            default:
                lj ljVar = (lj) this.f11015e;
                ij ijVar = (ij) this.f11013c;
                zq0 zq0Var = (zq0) this.f11012b;
                try {
                    kj kjVar = (kj) ijVar.m();
                    boolean zV = ijVar.v();
                    jj jjVar = (jj) this.f11014d;
                    if (zV) {
                        Parcel parcelG1 = kjVar.g1();
                        vh.c(parcelG1, jjVar);
                        Parcel parcelZ1 = kjVar.z1(parcelG1, 2);
                        gjVar = (gj) vh.b(parcelZ1, gj.CREATOR);
                        parcelZ1.recycle();
                    } else {
                        Parcel parcelG2 = kjVar.g1();
                        vh.c(parcelG2, jjVar);
                        Parcel parcelZ2 = kjVar.z1(parcelG2, 1);
                        gjVar = (gj) vh.b(parcelZ2, gj.CREATOR);
                        parcelZ2.recycle();
                    }
                    if (!gjVar.e()) {
                        ljVar.c(new RuntimeException("No entry contents."));
                        ((b1.p) zq0Var.f15754d).f();
                        return;
                    }
                    mj mjVar = new mj(zq0Var, gjVar.f());
                    int i4 = mjVar.read();
                    if (i4 == -1) {
                        throw new IOException("Unable to read from cache.");
                    }
                    mjVar.unread(i4);
                    synchronized (gjVar) {
                        z2 = gjVar.f8298b;
                    }
                    boolean zZzg = gjVar.zzg();
                    synchronized (gjVar) {
                        j = gjVar.f8300d;
                    }
                    ljVar.b(new nj(mjVar, z2, zZzg, j, gjVar.g()));
                    return;
                } catch (RemoteException e10) {
                    e = e10;
                    int i10 = z7.z.f37050b;
                    a8.m.d("Unable to obtain a cache service instance.", e);
                    ljVar.c(e);
                    ((b1.p) zq0Var.f15754d).f();
                    return;
                } catch (IOException e11) {
                    e = e11;
                    int i11 = z7.z.f37050b;
                    a8.m.d("Unable to obtain a cache service instance.", e);
                    ljVar.c(e);
                    ((b1.p) zq0Var.f15754d).f();
                    return;
                }
        }
    }
}
