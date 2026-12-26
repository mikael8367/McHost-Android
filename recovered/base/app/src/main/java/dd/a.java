package dd;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0 f19523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f19524e;

    public a(String str, String versionName, String appBuildVersion, f0 f0Var, ArrayList arrayList) {
        String deviceManufacturer = Build.MANUFACTURER;
        kotlin.jvm.internal.m.f(versionName, "versionName");
        kotlin.jvm.internal.m.f(appBuildVersion, "appBuildVersion");
        kotlin.jvm.internal.m.f(deviceManufacturer, "deviceManufacturer");
        this.f19520a = str;
        this.f19521b = versionName;
        this.f19522c = appBuildVersion;
        this.f19523d = f0Var;
        this.f19524e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f19520a.equals(aVar.f19520a) || !kotlin.jvm.internal.m.a(this.f19521b, aVar.f19521b) || !kotlin.jvm.internal.m.a(this.f19522c, aVar.f19522c)) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return kotlin.jvm.internal.m.a(str, str) && this.f19523d.equals(aVar.f19523d) && this.f19524e.equals(aVar.f19524e);
    }

    public final int hashCode() {
        return this.f19524e.hashCode() + ((this.f19523d.hashCode() + com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f19520a.hashCode() * 31, 31, this.f19521b), 31, this.f19522c), 31, Build.MANUFACTURER)) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f19520a + ", versionName=" + this.f19521b + ", appBuildVersion=" + this.f19522c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.f19523d + ", appProcessDetails=" + this.f19524e + ')';
    }
}
