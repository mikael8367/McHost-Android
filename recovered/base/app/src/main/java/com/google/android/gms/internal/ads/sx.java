package com.google.android.gms.internal.ads;

import android.graphics.Point;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class sx extends uh implements tx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12962a = 0;

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        qx pxVar = null;
        switch (i4) {
            case 1:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                xx xxVar = (xx) vh.b(parcel, xx.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalCallback");
                    pxVar = iInterfaceQueryLocalInterface instanceof qx ? (qx) iInterfaceQueryLocalInterface : new px(strongBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback", 0);
                }
                vh.f(parcel);
                ((h8.i) this).X3(aVarZ1, xxVar, pxVar);
                parcel2.writeNoException();
                return true;
            case 2:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                h8.i iVar = (h8.i) this;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.N8)).booleanValue()) {
                    MotionEvent motionEvent = (MotionEvent) e9.b.G1(aVarZ2);
                    av avVar = iVar.E;
                    View view = avVar != null ? avVar.f6334a : null;
                    int[] iArr = new int[2];
                    if (view != null) {
                        view.getLocationOnScreen(iArr);
                    }
                    iVar.F = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
                    if (motionEvent.getAction() == 0) {
                        iVar.G = iVar.F;
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    Point point = iVar.F;
                    motionEventObtain.setLocation(point.x, point.y);
                    iVar.f23166d.f12042b.b(motionEventObtain);
                    motionEventObtain.recycle();
                }
                parcel2.writeNoException();
                return true;
            case 3:
                e9.b.z1(parcel.readStrongBinder());
                e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 4:
                e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Uri.CREATOR);
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                xu xuVarI4 = wu.i4(parcel.readStrongBinder());
                vh.f(parcel);
                ((h8.i) this).i4(arrayListCreateTypedArrayList, aVarZ3, xuVarI4, false);
                parcel2.writeNoException();
                return true;
            case 6:
                ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(Uri.CREATOR);
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                xu xuVarI5 = wu.i4(parcel.readStrongBinder());
                vh.f(parcel);
                ((h8.i) this).j4(arrayListCreateTypedArrayList2, aVarZ4, xuVarI5, false);
                parcel2.writeNoException();
                return true;
            case 7:
                av avVar2 = (av) vh.b(parcel, av.CREATOR);
                vh.f(parcel);
                h8.i iVar2 = (h8.i) this;
                iVar2.E = avVar2;
                iVar2.f23168f.a(1);
                parcel2.writeNoException();
                return true;
            case 8:
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                ((h8.i) this).w(aVarZ5);
                parcel2.writeNoException();
                return true;
            case 9:
                ArrayList arrayListCreateTypedArrayList3 = parcel.createTypedArrayList(Uri.CREATOR);
                e9.a aVarZ6 = e9.b.z1(parcel.readStrongBinder());
                xu xuVarI6 = wu.i4(parcel.readStrongBinder());
                vh.f(parcel);
                ((h8.i) this).i4(arrayListCreateTypedArrayList3, aVarZ6, xuVarI6, true);
                parcel2.writeNoException();
                return true;
            case 10:
                ArrayList arrayListCreateTypedArrayList4 = parcel.createTypedArrayList(Uri.CREATOR);
                e9.a aVarZ7 = e9.b.z1(parcel.readStrongBinder());
                xu xuVarI7 = wu.i4(parcel.readStrongBinder());
                vh.f(parcel);
                ((h8.i) this).j4(arrayListCreateTypedArrayList4, aVarZ7, xuVarI7, true);
                parcel2.writeNoException();
                return true;
            case 11:
                e9.a aVarZ8 = e9.b.z1(parcel.readStrongBinder());
                e9.a aVarZ9 = e9.b.z1(parcel.readStrongBinder());
                String string = parcel.readString();
                e9.a aVarZ10 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                e9.a aVarF2 = ((h8.i) this).F2(aVarZ8, aVarZ9, string, aVarZ10);
                parcel2.writeNoException();
                vh.e(parcel2, aVarF2);
                return true;
            default:
                return false;
        }
    }
}
