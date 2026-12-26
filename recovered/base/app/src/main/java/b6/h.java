package b6;

import android.content.ComponentName;
import android.content.Context;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2148a = v.g("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z2) {
        String str = f2148a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z8 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z8 = true;
            }
            if (z2 == z8) {
                v.e().a(str, "Skipping component enablement for ".concat(cls.getName()));
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z2 ? 1 : 2, 1);
            v vVarE = v.e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z2 ? "enabled" : "disabled");
            vVarE.a(str, sb2.toString());
        } catch (Exception e10) {
            v vVarE2 = v.e();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z2 ? "enabled" : "disabled");
            vVarE2.b(str, sb3.toString(), e10);
        }
    }
}
