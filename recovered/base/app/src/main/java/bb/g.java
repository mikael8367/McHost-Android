package bb;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements bc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2245c;

    public /* synthetic */ g(int i4, Object obj, Object obj2) {
        this.f2243a = i4;
        this.f2244b = obj;
        this.f2245c = obj2;
    }

    @Override // bc.b
    public final Object get() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        switch (this.f2243a) {
            case 0:
                h hVar = (h) this.f2244b;
                b bVar = (b) this.f2245c;
                e eVar = bVar.f2238f;
                v7.n nVar = new v7.n();
                HashSet hashSet = new HashSet();
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                HashSet hashSet4 = new HashSet();
                HashSet hashSet5 = new HashSet();
                Set<k> set = bVar.f2235c;
                Set set2 = bVar.f2239g;
                for (k kVar : set) {
                    int i4 = kVar.f2259c;
                    int i10 = kVar.f2258b;
                    boolean z2 = i4 == 0;
                    u uVar = kVar.f2257a;
                    if (z2) {
                        if (i10 == 2) {
                            hashSet4.add(uVar);
                        } else {
                            hashSet.add(uVar);
                        }
                    } else if (i4 == 2) {
                        hashSet3.add(uVar);
                    } else if (i10 == 2) {
                        hashSet5.add(uVar);
                    } else {
                        hashSet2.add(uVar);
                    }
                }
                if (!set2.isEmpty()) {
                    hashSet.add(u.a(yb.b.class));
                }
                nVar.f34143a = Collections.unmodifiableSet(hashSet);
                nVar.f34144b = Collections.unmodifiableSet(hashSet2);
                nVar.f34145c = Collections.unmodifiableSet(hashSet3);
                nVar.f34146d = Collections.unmodifiableSet(hashSet4);
                nVar.f34147e = Collections.unmodifiableSet(hashSet5);
                nVar.f34148f = hVar;
                return eVar.h(nVar);
            case 1:
                ra.e eVar2 = (ra.e) this.f2244b;
                Context context = (Context) this.f2245c;
                String strF = eVar2.f();
                gc.a aVar = new gc.a();
                Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences("com.google.firebase.common.prefs:" + strF, 0);
                boolean z8 = true;
                if (sharedPreferences.contains("firebase_data_collection_default_enabled")) {
                    z8 = sharedPreferences.getBoolean("firebase_data_collection_default_enabled", true);
                } else {
                    try {
                        PackageManager packageManager = contextCreateDeviceProtectedStorageContext.getPackageManager();
                        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(contextCreateDeviceProtectedStorageContext.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_data_collection_default_enabled")) {
                            z8 = applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
                        }
                        break;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                aVar.f22230a = z8;
                return aVar;
            default:
                return new zb.h((Context) this.f2244b, (String) this.f2245c);
        }
    }
}
