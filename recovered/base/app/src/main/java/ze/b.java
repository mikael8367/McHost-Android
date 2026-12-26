package ze;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import cf.th;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f37246a = wf.z.p0(new vf.g(0, "UNKNOWN"), new vf.g(1, "EXIT_SELF"), new vf.g(2, "SIGNALED"), new vf.g(3, "LOW_MEMORY"), new vf.g(4, "CRASH"), new vf.g(5, "CRASH_NATIVE"), new vf.g(6, "ANR"), new vf.g(7, "INITIALIZATION_FAILURE"), new vf.g(8, "PERMISSION_CHANGE"), new vf.g(9, "EXCESSIVE_RESOURCE_USAGE"), new vf.g(10, "USER_REQUESTED"), new vf.g(11, "USER_STOPPED"), new vf.g(12, "DEPENDENCY_DIED"), new vf.g(13, "OTHER"), new vf.g(14, "FREEZER"), new vf.g(15, "PACKAGE_STATE_CHANGE"), new vf.g(16, "PACKAGE_UPDATED"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f37247b = wf.z.p0(new vf.g(100, "FOREGROUND"), new vf.g(125, "FOREGROUND_SERVICE"), new vf.g(200, "VISIBLE"), new vf.g(230, "PERCEPTIBLE"), new vf.g(300, "SERVICE"), new vf.g(325, "TOP_SLEEPING"), new vf.g(350, "CANT_SAVE_STATE"), new vf.g(Integer.valueOf(CommonGatewayClient.CODE_400), "CACHED"), new vf.g(1000, "GONE"));

    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, java.util.Map] */
    public static String a(a aVar, long j, int i4, boolean z2) {
        xf.b bVarR = th.r();
        if (aVar != null) {
            long j10 = aVar.f37241g;
            long j11 = aVar.f37240f;
            long j12 = aVar.f37239e;
            int i10 = aVar.f37236b;
            int i11 = aVar.f37235a;
            StringBuilder sb2 = new StringBuilder("Android exit reason: ");
            String strE = (String) f37246a.get(Integer.valueOf(i11));
            if (strE == null) {
                strE = l.c.e(i11, "REASON_");
            }
            sb2.append(strE);
            sb2.append(" (importance ");
            String strValueOf = (String) f37247b.get(Integer.valueOf(i10));
            if (strValueOf == null) {
                strValueOf = String.valueOf(i10);
            }
            sb2.append(strValueOf);
            sb2.append(", status ");
            sb2.append(aVar.f37237c);
            sb2.append(')');
            bVarR.add(sb2.toString());
            if (!z2) {
                bVarR.add("This phone does not report low-memory kills");
            }
            if (j12 > 0 || j11 > 0) {
                StringBuilder sb3 = new StringBuilder("App memory at exit: pss ");
                long j13 = 1024;
                sb3.append(j12 / j13);
                sb3.append(" MB, rss ");
                sb3.append(j11 / j13);
                sb3.append(" MB");
                bVarR.add(sb3.toString());
            }
            if (1 <= j && j <= j10) {
                bVarR.add("Server session before the exit: " + ((j10 - j) / ((long) 60000)) + " min");
            }
            String str = aVar.f37238d;
            String str2 = null;
            if (str != null) {
                Pattern patternCompile = Pattern.compile("[^A-Za-z0-9 _]");
                kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(str).replaceAll(" ");
                kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
                Pattern patternCompile2 = Pattern.compile("\\s+");
                kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
                String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
                kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
                String string = sg.k.V0(strReplaceAll2).toString();
                if (string != null) {
                    String strT0 = sg.k.T0(80, string);
                    if (strT0.length() > 0) {
                        str2 = strT0;
                    }
                }
            }
            if (str2 != null) {
                bVarR.add("Android note: ".concat(str2));
            }
        }
        if (i4 > 0) {
            bVarR.add(i4 == 113 ? "McHost version unchanged (113)" : s.f0.n("McHost was updated: ", i4, " to 113"));
        }
        return wf.m.s0(th.g(bVarR), "\n", null, null, null, 62);
    }

    public static a b(Context context, long j) {
        Object next;
        kotlin.jvm.internal.m.f(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, 8);
                kotlin.jvm.internal.m.e(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
                Iterator it = historicalProcessExitReasons.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    ApplicationExitInfo applicationExitInfoE = b2.u.e(next);
                    if (kotlin.jvm.internal.m.a(applicationExitInfoE.getProcessName(), context.getPackageName()) && applicationExitInfoE.getTimestamp() >= j) {
                        break;
                    }
                }
                ApplicationExitInfo applicationExitInfoE2 = b2.u.e(next);
                if (applicationExitInfoE2 != null) {
                    return new a(applicationExitInfoE2.getReason(), applicationExitInfoE2.getImportance(), applicationExitInfoE2.getStatus(), applicationExitInfoE2.getDescription(), applicationExitInfoE2.getPss(), applicationExitInfoE2.getRss(), applicationExitInfoE2.getTimestamp());
                }
            }
        }
        return null;
    }
}
