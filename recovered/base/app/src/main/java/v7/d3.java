package v7;

import android.content.Context;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d3 f34049a = new d3();

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    public static b3 a(Context context, e2 e2Var) {
        String str;
        String className;
        String str2 = e2Var.f34052a;
        Set set = e2Var.f34054c;
        List listUnmodifiableList = !set.isEmpty() ? Collections.unmodifiableList(new ArrayList(set)) : null;
        p7.p pVar = k2.d().f34134k;
        a8.f fVar = p.f34156g.f34157a;
        Set set2 = e2Var.f34059h;
        String strC = a8.f.c(context);
        boolean z2 = false;
        int i4 = 0;
        if (set2.contains(strC)) {
            z2 = true;
        } else {
            pVar.getClass();
            if (new ArrayList(pVar.f29757c).contains(strC)) {
                z2 = true;
            }
        }
        Bundle bundle = e2Var.f34055d.getBundle(AdMobAdapter.class.getName());
        String str3 = e2Var.f34056e;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            String packageName = applicationContext.getPackageName();
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            while (true) {
                int i10 = i4 + 1;
                if (i10 >= stackTrace.length) {
                    className = null;
                    break;
                }
                StackTraceElement stackTraceElement = stackTrace[i4];
                String className2 = stackTraceElement.getClassName();
                if ("loadAd".equalsIgnoreCase(stackTraceElement.getMethodName()) && (a8.f.f288c.equalsIgnoreCase(className2) || a8.f.f289d.equalsIgnoreCase(className2) || a8.f.f290e.equalsIgnoreCase(className2) || a8.f.f291f.equalsIgnoreCase(className2) || a8.f.f292g.equalsIgnoreCase(className2))) {
                    className = stackTrace[i10].getClassName();
                    break;
                }
                i4 = i10;
            }
            if (packageName != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(packageName, ".");
                StringBuilder sb2 = new StringBuilder();
                if (stringTokenizer.hasMoreElements()) {
                    sb2.append(stringTokenizer.nextToken());
                    for (int i11 = 2; i11 > 0 && stringTokenizer.hasMoreElements(); i11--) {
                        sb2.append(".");
                        sb2.append(stringTokenizer.nextToken());
                    }
                    packageName = sb2.toString();
                }
                if (className == null || className.contains(packageName)) {
                    className = null;
                }
            } else {
                className = null;
            }
            str = className;
        } else {
            str = null;
        }
        boolean z8 = e2Var.f34061k;
        p7.p pVar2 = k2.d().f34134k;
        int iMax = Math.max(e2Var.f34058g, pVar2.f29755a);
        String str4 = pVar2.f29756b;
        if (str4 == null) {
            str4 = "";
        }
        return new b3(8, -1L, bundle, -1, listUnmodifiableList, z2, iMax, false, str3, null, null, str2, e2Var.f34055d, e2Var.f34060i, Collections.unmodifiableList(new ArrayList(e2Var.j)), e2Var.f34057f, str, z8, null, -1, (String) Collections.max(Arrays.asList(null, str4), c3.f34033a), new ArrayList(e2Var.f34053b), e2Var.f34063m, e2Var.f34062l, t.f.d(1), e2Var.f34064n, 0L, -1);
    }
}
