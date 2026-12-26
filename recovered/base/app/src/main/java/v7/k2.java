package v7;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.internal.ads.an;
import com.google.android.gms.internal.ads.dl0;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.nq;
import com.google.android.gms.internal.ads.sq;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zf0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashSet f34123l = new HashSet(Arrays.asList(p7.a.APP_OPEN_AD, p7.a.INTERSTITIAL, p7.a.REWARDED));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static k2 f34124m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g2 f34125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g2 f34126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g2 f34127c;
    public g1 j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f34128d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f34129e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34131g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34132h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f34133i = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p7.p f34134k = new p7.p(-1, null, new ArrayList());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f34130f = new ArrayList();

    public static dl0 a(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nq nqVar = (nq) it.next();
            map.put(nqVar.f10966a, new sq(nqVar.f10967b ? AdapterStatus.State.READY : AdapterStatus.State.NOT_READY, nqVar.f10969d, nqVar.f10968c));
        }
        return new dl0(map, 11);
    }

    public static k2 d() {
        k2 k2Var;
        synchronized (k2.class) {
            try {
                if (f34124m == null) {
                    f34124m = new k2();
                }
                k2Var = f34124m;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return k2Var;
    }

    public final void b(Context context) {
        if (this.j == null) {
            this.j = (g1) new l(p.f34156g.f34158b, context).d(context, false);
        }
    }

    public final void c() {
        g1 g1Var = this.j;
        if (g1Var == null) {
            return;
        }
        try {
            g1Var.zze();
            this.j.i3(new e9.b(null), null);
        } catch (RemoteException e10) {
            a8.m.g("MobileAdsSettingManager initialization failed", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a8 A[Catch: all -> 0x004d, TryCatch #2 {all -> 0x004d, blocks: (B:25:0x0033, B:27:0x003a, B:32:0x0052, B:44:0x0074, B:46:0x0085, B:48:0x0097, B:55:0x00dc, B:56:0x00f7, B:49:0x00a8, B:51:0x00b6, B:53:0x00c8, B:54:0x00d4, B:35:0x005a, B:38:0x005f, B:41:0x0069, B:43:0x006f), top: B:64:0x0033, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6 A[Catch: all -> 0x004d, TryCatch #2 {all -> 0x004d, blocks: (B:25:0x0033, B:27:0x003a, B:32:0x0052, B:44:0x0074, B:46:0x0085, B:48:0x0097, B:55:0x00dc, B:56:0x00f7, B:49:0x00a8, B:51:0x00b6, B:53:0x00c8, B:54:0x00d4, B:35:0x005a, B:38:0x005f, B:41:0x0069, B:43:0x006f), top: B:64:0x0033, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c8 A[Catch: all -> 0x004d, TryCatch #2 {all -> 0x004d, blocks: (B:25:0x0033, B:27:0x003a, B:32:0x0052, B:44:0x0074, B:46:0x0085, B:48:0x0097, B:55:0x00dc, B:56:0x00f7, B:49:0x00a8, B:51:0x00b6, B:53:0x00c8, B:54:0x00d4, B:35:0x005a, B:38:0x005f, B:41:0x0069, B:43:0x006f), top: B:64:0x0033, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4 A[Catch: all -> 0x004d, TryCatch #2 {all -> 0x004d, blocks: (B:25:0x0033, B:27:0x003a, B:32:0x0052, B:44:0x0074, B:46:0x0085, B:48:0x0097, B:55:0x00dc, B:56:0x00f7, B:49:0x00a8, B:51:0x00b6, B:53:0x00c8, B:54:0x00d4, B:35:0x005a, B:38:0x005f, B:41:0x0069, B:43:0x006f), top: B:64:0x0033, inners: #0 }] */
    public final void e(Context context, OnInitializationCompleteListener onInitializationCompleteListener) {
        g1 g1Var;
        synchronized (this.f34128d) {
            try {
                if (this.f34131g) {
                    if (onInitializationCompleteListener != null) {
                        this.f34130f.add(onInitializationCompleteListener);
                    }
                    return;
                }
                if (this.f34132h) {
                    if (onInitializationCompleteListener != null) {
                        onInitializationCompleteListener.onInitializationComplete(f());
                    }
                    return;
                }
                this.f34131g = true;
                if (onInitializationCompleteListener != null) {
                    this.f34130f.add(onInitializationCompleteListener);
                }
                if (context == null) {
                    throw new IllegalArgumentException("Context cannot be null.");
                }
                synchronized (this.f34133i) {
                    try {
                        try {
                            b(context);
                            g1 g1Var2 = this.j;
                            if (g1Var2 != null) {
                                g1Var2.f4(new zf0(this));
                                this.j.Y1(new is());
                            }
                            p7.p pVar = this.f34134k;
                            if (pVar.f29755a != -1 && (g1Var = this.j) != null) {
                                try {
                                    g1Var.U3(new w2(pVar));
                                } catch (RemoteException e10) {
                                    a8.m.d("Unable to set request configuration parcel.", e10);
                                }
                            }
                        } catch (RemoteException e11) {
                            a8.m.g("MobileAdsSettingManager initialization failed", e11);
                        }
                        yl.a(context);
                        if (((Boolean) an.f6278a.o()).booleanValue()) {
                            if (((Boolean) r.f34166e.f34169c.a(yl.Wc)).booleanValue()) {
                                a8.m.a("Initializing on bg thread");
                                final int i4 = 1;
                                a8.c.f282a.execute(new Runnable(this) { // from class: v7.j2

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ k2 f34119b;

                                    {
                                        this.f34119b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        switch (i4) {
                                            case 0:
                                                k2 k2Var = this.f34119b;
                                                synchronized (k2Var.f34133i) {
                                                    k2Var.c();
                                                    break;
                                                }
                                                return;
                                            default:
                                                k2 k2Var2 = this.f34119b;
                                                synchronized (k2Var2.f34133i) {
                                                    k2Var2.c();
                                                    break;
                                                }
                                                return;
                                        }
                                    }
                                });
                            } else if (((Boolean) an.f6279b.o()).booleanValue()) {
                                a8.m.a("Initializing on calling thread");
                                c();
                            } else if (((Boolean) r.f34166e.f34169c.a(yl.Wc)).booleanValue()) {
                                final int i10 = 0;
                                a8.c.f283b.execute(new Runnable(this) { // from class: v7.j2

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ k2 f34119b;

                                    {
                                        this.f34119b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        switch (i10) {
                                            case 0:
                                                k2 k2Var = this.f34119b;
                                                synchronized (k2Var.f34133i) {
                                                    k2Var.c();
                                                    break;
                                                }
                                                return;
                                            default:
                                                k2 k2Var2 = this.f34119b;
                                                synchronized (k2Var2.f34133i) {
                                                    k2Var2.c();
                                                    break;
                                                }
                                                return;
                                        }
                                    }
                                });
                            } else {
                                a8.m.a("Initializing on calling thread");
                                c();
                            }
                        } else if (((Boolean) an.f6279b.o()).booleanValue()) {
                            a8.m.a("Initializing on calling thread");
                            c();
                        } else if (((Boolean) r.f34166e.f34169c.a(yl.Wc)).booleanValue()) {
                            final int i11 = 0;
                            a8.c.f283b.execute(new Runnable(this) { // from class: v7.j2

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final /* synthetic */ k2 f34119b;

                                {
                                    this.f34119b = this;
                                }

                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    switch (i11) {
                                        case 0:
                                            k2 k2Var = this.f34119b;
                                            synchronized (k2Var.f34133i) {
                                                k2Var.c();
                                                break;
                                            }
                                            return;
                                        default:
                                            k2 k2Var2 = this.f34119b;
                                            synchronized (k2Var2.f34133i) {
                                                k2Var2.c();
                                                break;
                                            }
                                            return;
                                    }
                                }
                            });
                        } else {
                            a8.m.a("Initializing on calling thread");
                            c();
                        }
                        this.f34125a = new g2(context, p7.a.INTERSTITIAL);
                        this.f34126b = new g2(context, p7.a.REWARDED);
                        this.f34127c = new g2(context, p7.a.APP_OPEN_AD);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final InitializationStatus f() {
        synchronized (this.f34133i) {
            w8.z.j("MobileAds.initialize() must be called prior to getting initialization status.", this.j != null);
            g1 g1Var = this.j;
            if (g1Var == null) {
                return new n6.d(this);
            }
            try {
                return a(g1Var.a());
            } catch (RemoteException unused) {
                a8.m.c("Unable to get Initialization status.");
                return new n6.d(this);
            }
        }
    }
}
