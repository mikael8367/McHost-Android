package eb;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kb.d1;
import kb.e1;
import kb.j2;
import kotlin.jvm.internal.m;
import wf.n;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f20844a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f20845b = new d();

    public static ArrayList c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        m.f(context, "context");
        int i4 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = t.f35060a;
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
        ArrayList arrayList2 = new ArrayList(n.T(arrayList, 10));
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj2;
            d1 d1Var = new d1();
            String str2 = runningAppProcessInfo.processName;
            if (str2 == null) {
                throw new NullPointerException("Null processName");
            }
            d1Var.f25607a = str2;
            d1Var.f25608b = runningAppProcessInfo.pid;
            byte b10 = (byte) (d1Var.f25611e | 1);
            d1Var.f25609c = runningAppProcessInfo.importance;
            d1Var.f25611e = (byte) (b10 | 2);
            d1Var.f25610d = m.a(str2, str);
            d1Var.f25611e = (byte) (d1Var.f25611e | 4);
            arrayList2.add(d1Var.a());
        }
        return arrayList2;
    }

    public boolean a(int i4) {
        return 4 <= i4 || Log.isLoggable("FirebaseCrashlytics", i4);
    }

    public void b(String str) {
        if (a(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public j2 d(Context context) {
        Object obj;
        String processName;
        m.f(context, "context");
        int iMyPid = Process.myPid();
        ArrayList arrayListC = c(context);
        int size = arrayListC.size();
        int i4 = 0;
        do {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayListC.get(i4);
            i4++;
        } while (((e1) ((j2) obj)).f25625b != iMyPid);
        j2 j2Var = (j2) obj;
        if (j2Var != null) {
            return j2Var;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 33) {
            processName = Process.myProcessName();
            m.c(processName);
        } else if (i10 < 28 || (processName = Application.getProcessName()) == null) {
            processName = "";
        }
        m.f(processName, "processName");
        d1 d1Var = new d1();
        d1Var.f25607a = processName;
        d1Var.f25608b = iMyPid;
        byte b10 = (byte) (d1Var.f25611e | 1);
        d1Var.f25609c = 0;
        d1Var.f25610d = false;
        d1Var.f25611e = (byte) (((byte) (b10 | 2)) | 4);
        return d1Var.a();
    }

    public void e(String str) {
        if (a(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public void f(String str, Exception exc) {
        if (a(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }
}
