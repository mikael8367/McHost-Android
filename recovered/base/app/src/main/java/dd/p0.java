package dd;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f19662a = new p0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final oj.a f19663b;

    static {
        wb.d dVar = new wb.d();
        dVar.a(o0.class, g.f19591a);
        dVar.a(x0.class, h.f19603a);
        dVar.a(k.class, e.f19557a);
        dVar.a(b.class, d.f19545a);
        dVar.a(a.class, c.f19533a);
        dVar.a(f0.class, f.f19572a);
        dVar.f34877d = true;
        f19663b = new oj.a(dVar, 15);
    }

    public static b a(ra.e eVar) throws PackageManager.NameNotFoundException {
        eVar.a();
        Context context = eVar.f31526a;
        kotlin.jvm.internal.m.e(context, "getApplicationContext(...)");
        String packageName = context.getPackageName();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strValueOf = Build.VERSION.SDK_INT >= 28 ? String.valueOf(packageInfo.getLongVersionCode()) : String.valueOf(packageInfo.versionCode);
        eVar.a();
        String str = eVar.f31528c.f31541b;
        kotlin.jvm.internal.m.e(str, "getApplicationId(...)");
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.m.e(MODEL, "MODEL");
        String RELEASE = Build.VERSION.RELEASE;
        kotlin.jvm.internal.m.e(RELEASE, "RELEASE");
        z zVar = z.LOG_ENVIRONMENT_PROD;
        kotlin.jvm.internal.m.c(packageName);
        String str2 = packageInfo.versionName;
        String str3 = str2 == null ? strValueOf : str2;
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.m.e(MANUFACTURER, "MANUFACTURER");
        eVar.a();
        f0 f0VarB = t.b(context);
        eVar.a();
        return new b(str, new a(packageName, str3, strValueOf, f0VarB, t.a(context)));
    }
}
