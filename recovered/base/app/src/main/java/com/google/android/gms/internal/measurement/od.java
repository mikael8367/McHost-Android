package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class od implements com.google.android.gms.common.api.internal.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f17519c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile la.x f17520d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17522b;

    public /* synthetic */ od(String str, int i4) {
        this.f17521a = i4;
        this.f17522b = str;
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        int i4 = this.f17521a;
        String str = this.f17522b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        xa xaVar = (xa) obj;
        switch (i4) {
            case 1:
                int i10 = va.H;
                ta taVar = new ta(taskCompletionSource);
                wa waVar = (wa) xaVar.m();
                Parcel parcelU0 = waVar.u0();
                i6.c(parcelU0, taVar);
                parcelU0.writeString(str);
                parcelU0.writeString("");
                parcelU0.writeString(null);
                waVar.E0(parcelU0, 11);
                break;
            default:
                int i11 = va.H;
                ta taVar2 = new ta(taskCompletionSource);
                wa waVar2 = (wa) xaVar.m();
                Parcel parcelU1 = waVar2.u0();
                i6.c(parcelU1, taVar2);
                parcelU1.writeString(str);
                waVar2.E0(parcelU1, 5);
                break;
        }
    }

    public od(Context context, pd pdVar) {
        this.f17521a = 0;
        this.f17522b = pdVar.u() ? gb.b(context, pdVar.t()) : pdVar.t();
    }
}
