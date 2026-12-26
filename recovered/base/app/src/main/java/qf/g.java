package qf;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.MobileAds;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f30646a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f30647b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f30648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f30649d;

    public static void a(Context context, kg.a aVar) {
        boolean z2;
        boolean z8;
        kotlin.jvm.internal.m.f(context, "context");
        synchronized (f30646a) {
            z2 = true;
            if (f30649d) {
                z8 = false;
            } else {
                f30647b.add(aVar);
                if (f30648c) {
                    z8 = false;
                    z2 = false;
                } else {
                    f30648c = true;
                    z8 = true;
                    z2 = false;
                }
            }
        }
        if (z2) {
            new Handler(Looper.getMainLooper()).post(new p2.a(3, aVar));
        } else if (z8) {
            MobileAds.setRequestConfiguration(new p7.p(0, "T", new ArrayList()));
            MobileAds.initialize(context.getApplicationContext(), new f());
        }
    }
}
