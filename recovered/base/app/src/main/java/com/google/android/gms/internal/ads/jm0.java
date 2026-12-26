package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f9436d;

    public /* synthetic */ jm0(int i4, Object obj, Object obj2, Object obj3) {
        this.f9433a = i4;
        this.f9434b = obj;
        this.f9435c = obj2;
        this.f9436d = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        String strValueOf;
        String str;
        String str2;
        String installingPackageName;
        int i4 = this.f9433a;
        String str3 = null;
        Object obj = this.f9434b;
        Object obj2 = this.f9436d;
        Object obj3 = this.f9435c;
        switch (i4) {
            case 0:
                Executor executor = (Executor) obj3;
                ListenableFuture listenableFutureT = r41.T((ListenableFuture) obj, o30.f11161i, executor);
                ul ulVar = yl.f15173qe;
                v7.r rVar = v7.r.f34166e;
                if (((Integer) rVar.f34169c.a(ulVar)).intValue() > 0) {
                    listenableFutureT = r41.R(listenableFutureT, ((Integer) rVar.f34169c.a(ulVar)).intValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) obj2);
                }
                return r41.Q(listenableFutureT, Throwable.class, o30.f11160h, executor);
            case 1:
                return ((jy) ((ra1) obj)).I(new sf(this, 11));
            case 2:
                Context context = (Context) obj2;
                String str4 = ((ApplicationInfo) obj).packageName;
                PackageInfo packageInfo = (PackageInfo) obj3;
                Integer numValueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
                String str5 = packageInfo == null ? null : packageInfo.versionName;
                try {
                    z7.a0 a0Var = z7.d0.f36977l;
                    Context context2 = d9.b.a(context).f1976a;
                    strValueOf = String.valueOf(context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str4, 0)));
                } catch (PackageManager.NameNotFoundException unused) {
                    strValueOf = null;
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Fe)).booleanValue()) {
                        try {
                            InstallSourceInfo installSourceInfo = context.getPackageManager().getInstallSourceInfo(str4);
                            if (installSourceInfo != null) {
                                installingPackageName = installSourceInfo.getInstallingPackageName();
                                try {
                                    if (TextUtils.isEmpty(installingPackageName)) {
                                        z7.z.k("No installing package name found");
                                        installingPackageName = null;
                                    }
                                    String initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                                    try {
                                        if (TextUtils.isEmpty(initiatingPackageName)) {
                                            z7.z.k("No initiating package name found");
                                            str2 = str3;
                                            str = installingPackageName;
                                        } else {
                                            str = installingPackageName;
                                            str2 = initiatingPackageName;
                                        }
                                    } catch (PackageManager.NameNotFoundException e10) {
                                        e = e10;
                                        str3 = initiatingPackageName;
                                        u7.k.C.f33314h.d("PackageInfoSignalSource.getInstallSourceInfo", e);
                                    }
                                } catch (PackageManager.NameNotFoundException e11) {
                                    e = e11;
                                }
                            } else {
                                str = null;
                                str2 = null;
                            }
                        } catch (PackageManager.NameNotFoundException e12) {
                            e = e12;
                            installingPackageName = null;
                        }
                    } else {
                        str = null;
                        str2 = null;
                    }
                } else {
                    str = null;
                    str2 = null;
                }
                return r41.f(new wn0(str4, numValueOf, str5, strValueOf, str, str2));
            case 3:
                return ((jy) ((ra1) obj3)).I(new sf(this, 24));
            default:
                ul ulVar2 = yl.f14911b4;
                v7.r rVar2 = v7.r.f34166e;
                if (((Boolean) rVar2.f34169c.a(ulVar2)).booleanValue()) {
                    if (((Boolean) rVar2.f34169c.a(yl.f14998g4)).booleanValue()) {
                        ra1 ra1Var = (ra1) obj3;
                        ListenableFuture listenableFutureT2 = r41.T(tt.g(Tasks.forResult(null)), o30.f11163l, ra1Var);
                        if (((Boolean) sm.f12865a.o()).booleanValue()) {
                            listenableFutureT2 = r41.R(listenableFutureT2, ((Long) sm.f12866b.o()).longValue(), TimeUnit.MILLISECONDS, (ScheduledExecutorService) obj2);
                        }
                        return r41.N(listenableFutureT2, Exception.class, new pv(this, 5), ra1Var);
                    }
                }
                return r41.f(new um0(str3, -1, 2));
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f9433a) {
            case 0:
                return 6;
            case 1:
                return 9;
            case 2:
                return 29;
            case 3:
                return 34;
            default:
                return 43;
        }
    }

    public jm0(ey eyVar, ScheduledExecutorService scheduledExecutorService, ra1 ra1Var) {
        this.f9433a = 4;
        this.f9434b = eyVar;
        this.f9436d = scheduledExecutorService;
        this.f9435c = ra1Var;
    }
}
