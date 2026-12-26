package hb;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23345a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f23348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f23349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f23350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f23351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f23352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f23353i;

    public v(ra.e eVar) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Object obj = new Object();
        this.f23350f = obj;
        this.f23351g = new TaskCompletionSource();
        this.f23346b = false;
        this.f23347c = false;
        this.f23352h = new TaskCompletionSource();
        eVar.a();
        Context context = eVar.f31526a;
        this.f23349e = eVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.f23348d = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.f23347c = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                boolValueOf2 = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e10);
            }
            if (boolValueOf2 == null) {
                this.f23347c = false;
                boolValueOf = null;
            } else {
                this.f23347c = true;
                boolValueOf = Boolean.valueOf(Boolean.TRUE.equals(boolValueOf2));
            }
        }
        this.f23353i = boolValueOf;
        synchronized (obj) {
            try {
                if (a()) {
                    ((TaskCompletionSource) this.f23351g).trySetResult(null);
                    this.f23346b = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public synchronized boolean a() {
        boolean zJ;
        Boolean bool = (Boolean) this.f23353i;
        if (bool != null) {
            zJ = bool.booleanValue();
        } else {
            try {
                zJ = ((ra.e) this.f23349e).j();
            } catch (IllegalStateException unused) {
                zJ = false;
            }
        }
        b(zJ);
        return zJ;
    }

    public void b(boolean z2) {
        String str;
        String str2 = z2 ? "ENABLED" : "DISABLED";
        if (((Boolean) this.f23353i) == null) {
            str = "global Firebase setting";
        } else {
            str = this.f23347c ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        String strJ = l.c.j("Crashlytics automatic data collection ", str2, " by ", str, ".");
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strJ, null);
        }
    }

    public String toString() {
        switch (this.f23345a) {
            case 1:
                Map map = (Map) this.f23353i;
                Long l10 = (Long) this.f23352h;
                Long l11 = (Long) this.f23351g;
                Long l12 = (Long) this.f23350f;
                Long l13 = (Long) this.f23349e;
                ArrayList arrayList = new ArrayList();
                if (this.f23346b) {
                    arrayList.add("isRegularFile");
                }
                if (this.f23347c) {
                    arrayList.add("isDirectory");
                }
                if (l13 != null) {
                    arrayList.add("byteCount=" + l13);
                }
                if (l12 != null) {
                    arrayList.add("createdAt=" + l12);
                }
                if (l11 != null) {
                    arrayList.add("lastModifiedAt=" + l11);
                }
                if (l10 != null) {
                    arrayList.add("lastAccessedAt=" + l10);
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return wf.m.s0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public v(boolean z2, boolean z8, ph.y yVar, Long l10, Long l11, Long l12, Long l13, Map extras) {
        kotlin.jvm.internal.m.f(extras, "extras");
        this.f23346b = z2;
        this.f23347c = z8;
        this.f23348d = yVar;
        this.f23349e = l10;
        this.f23350f = l11;
        this.f23351g = l12;
        this.f23352h = l13;
        this.f23353i = wf.z.y0(extras);
    }

    public /* synthetic */ v(boolean z2, boolean z8, ph.y yVar, Long l10, Long l11, Long l12, Long l13) {
        this(z2, z8, yVar, l10, l11, l12, l13, wf.u.f35061a);
    }
}
