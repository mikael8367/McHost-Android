package uc;

import android.content.Context;
import com.google.android.gms.internal.ads.ta;
import com.google.protobuf.Internal;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.util.Random;
import vc.i;
import wc.k0;
import wc.m0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mc.a f33405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f33406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f33407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f33408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f33409e;

    public d(Context context, ta taVar) {
        kj.d dVar = new kj.d(19);
        double dNextDouble = new Random().nextDouble();
        double dNextDouble2 = new Random().nextDouble();
        mc.a aVarE = mc.a.e();
        this.f33408d = null;
        this.f33409e = null;
        boolean z2 = false;
        if (!(0.0d <= dNextDouble && dNextDouble < 1.0d)) {
            throw new IllegalArgumentException("Sampling bucket ID should be in range [0.0, 1.0).");
        }
        if (0.0d <= dNextDouble2 && dNextDouble2 < 1.0d) {
            z2 = true;
        }
        if (!z2) {
            throw new IllegalArgumentException("Fragment sampling bucket ID should be in range [0.0, 1.0).");
        }
        this.f33406b = dNextDouble;
        this.f33407c = dNextDouble2;
        this.f33405a = aVarE;
        this.f33408d = new c(taVar, dVar, aVarE, "Trace");
        this.f33409e = new c(taVar, dVar, aVarE, AndroidInitializeBoldSDK.MSG_NETWORK);
        i.a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(Internal.ProtobufList protobufList) {
        return protobufList.size() > 0 && ((k0) protobufList.get(0)).k() > 0 && ((k0) protobufList.get(0)).j() == m0.GAUGES_AND_SYSTEM_EVENTS;
    }
}
