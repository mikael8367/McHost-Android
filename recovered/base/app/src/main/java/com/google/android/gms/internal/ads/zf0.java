package com.google.android.gms.internal.ads;

import android.os.Parcel;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zf0 extends uh implements rq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15651b;

    public zf0() {
        super("com.google.android.gms.ads.internal.initialization.IInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(nq.CREATOR);
        vh.f(parcel);
        t1(arrayListCreateTypedArrayList);
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.rq
    public final void t1(List list) {
        int i4;
        ArrayList arrayList;
        switch (this.f15650a) {
            case 0:
                ((bg0) this.f15651b).b(list);
                return;
            default:
                v7.k2 k2Var = (v7.k2) this.f15651b;
                synchronized (k2Var.f34128d) {
                    k2Var.f34131g = false;
                    k2Var.f34132h = true;
                    arrayList = new ArrayList(k2Var.f34130f);
                    k2Var.f34130f.clear();
                    break;
                }
                dl0 dl0VarA = v7.k2.a(list);
                int size = arrayList.size();
                for (i4 = 0; i4 < size; i4++) {
                    ((OnInitializationCompleteListener) arrayList.get(i4)).onInitializationComplete(dl0VarA);
                }
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zf0(bg0 bg0Var) {
        this();
        this.f15650a = 0;
        this.f15651b = bg0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf0(v7.k2 k2Var) {
        this();
        this.f15650a = 1;
        Objects.requireNonNull(k2Var);
        this.f15651b = k2Var;
    }
}
