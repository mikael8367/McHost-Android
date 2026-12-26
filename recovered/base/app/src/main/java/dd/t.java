package dd;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f19680a = new u(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f19681b = new u(1);

    public static ArrayList a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        kotlin.jvm.internal.m.f(context, "context");
        int i4 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = wf.t.f35060a;
        }
        ArrayList arrayListI0 = wf.m.i0(runningAppProcesses);
        ArrayList arrayList = new ArrayList();
        int size = arrayListI0.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayListI0.get(i11);
            i11++;
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i4) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            String processName = runningAppProcessInfo.processName;
            kotlin.jvm.internal.m.e(processName, "processName");
            arrayList2.add(new f0(runningAppProcessInfo.pid, runningAppProcessInfo.importance, processName, kotlin.jvm.internal.m.a(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    public static f0 b(Context context) {
        Object obj;
        String strG;
        kotlin.jvm.internal.m.f(context, "context");
        int iMyPid = Process.myPid();
        ArrayList arrayListA = a(context);
        int size = arrayListA.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayListA.get(i4);
            i4++;
        } while (((f0) obj).f19578b != iMyPid);
        f0 f0Var = (f0) obj;
        if (f0Var != null) {
            return f0Var;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 33) {
            strG = Process.myProcessName();
            kotlin.jvm.internal.m.e(strG, "myProcessName(...)");
        } else if ((i10 < 28 || (strG = Application.getProcessName()) == null) && (strG = b9.b.g()) == null) {
            strG = "";
        }
        return new f0(iMyPid, 0, strG, false);
    }
}
