package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fi0 extends qi {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseArray f8015i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f8016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b70 f8017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TelephonyManager f8018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final di0 f8019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8020h;

    static {
        SparseArray sparseArray = new SparseArray();
        f8015i = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zj.CONNECTED);
        int iOrdinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        zj zjVar = zj.CONNECTING;
        sparseArray.put(iOrdinal, zjVar);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zjVar);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zjVar);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zj.DISCONNECTING);
        int iOrdinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        zj zjVar2 = zj.DISCONNECTED;
        sparseArray.put(iOrdinal2, zjVar2);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zjVar2);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zjVar2);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zjVar2);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zjVar2);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zj.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zjVar);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zjVar);
    }

    public fi0(Context context, b70 b70Var, di0 di0Var, bc0 bc0Var, z7.b0 b0Var) {
        super(bc0Var, b0Var);
        this.f8016d = context;
        this.f8017e = b70Var;
        this.f8019g = di0Var;
        this.f8018f = (TelephonyManager) context.getSystemService("phone");
    }
}
