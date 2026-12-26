package w6;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import cf.c1;
import com.google.android.gms.internal.ads.oa;
import java.util.List;
import n6.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34733a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o7.c f34735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public oa f34736d;

    public b(Context context) {
        this.f34734b = context.getApplicationContext();
    }

    @Override // w6.a
    public final void a() {
        this.f34733a = 3;
        if (this.f34736d != null) {
            c1.k("Unbinding from service.");
            this.f34734b.unbindService(this.f34736d);
            this.f34736d = null;
        }
        this.f34735c = null;
    }

    @Override // w6.a
    public final d b() throws RemoteException {
        if (this.f34733a != 2 || this.f34735c == null || this.f34736d == null) {
            throw new IllegalStateException("Service not connected. Please start a connection before using the service.");
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.f34734b.getPackageName());
        try {
            return new d(((o7.a) this.f34735c).m(bundle));
        } catch (RemoteException e10) {
            c1.l("RemoteException getting install referrer information");
            this.f34733a = 0;
            throw e10;
        }
    }

    @Override // w6.a
    public final void c(c cVar) {
        ServiceInfo serviceInfo;
        int i4 = this.f34733a;
        if (i4 == 2 && this.f34735c != null && this.f34736d != null) {
            c1.k("Service connection is valid. No need to re-initialize.");
            cVar.onInstallReferrerSetupFinished(0);
            return;
        }
        if (i4 == 1) {
            c1.l("Client is already in the process of connecting to the service.");
            cVar.onInstallReferrerSetupFinished(3);
            return;
        }
        if (i4 == 3) {
            c1.l("Client was already closed and can't be reused. Please create another instance.");
            cVar.onInstallReferrerSetupFinished(3);
            return;
        }
        c1.k("Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.f34734b;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.f34733a = 0;
            c1.k("Install Referrer service unavailable on device.");
            cVar.onInstallReferrerSetupFinished(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    oa oaVar = new oa(this, cVar);
                    this.f34736d = oaVar;
                    try {
                        if (context.bindService(intent2, oaVar, 1)) {
                            c1.k("Service was bonded successfully.");
                            return;
                        }
                        c1.l("Connection to service is blocked.");
                        this.f34733a = 0;
                        cVar.onInstallReferrerSetupFinished(1);
                        return;
                    } catch (SecurityException unused) {
                        c1.l("No permission to connect to service.");
                        this.f34733a = 0;
                        cVar.onInstallReferrerSetupFinished(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        c1.l("Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.f34733a = 0;
        cVar.onInstallReferrerSetupFinished(2);
    }
}
