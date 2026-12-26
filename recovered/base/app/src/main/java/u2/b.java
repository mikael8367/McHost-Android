package u2;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.util.Objects;
import s.f0;
import t2.c;
import t2.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f33228a = null;

    public static int a(Context context, String str) {
        if (str == null) {
            throw new NullPointerException("permission must be non-null");
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return new t(context).f32813b.areNotificationsEnabled() ? 0 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    public static void b(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i4) {
        int iNoteProxyOpNoThrow;
        int i10 = i4 & 2;
        if (i10 == 0 && (i4 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i10 != 0 && (i4 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, i4);
            return;
        }
        if ((i4 & 4) == 0) {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
            return;
        }
        String str = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        byte b10 = -1;
        if (context.checkPermission(str, iMyPid, iMyUid) != -1) {
            String strPermissionToOp = AppOpsManager.permissionToOp(str);
            if (strPermissionToOp == null) {
                b10 = 0;
            } else if (packageName != null) {
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid || !Objects.equals(packageName2, packageName) || i11 < 29) {
                    iNoteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                } else {
                    AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                    iNoteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(strPermissionToOp, Binder.getCallingUid(), packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        iNoteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(strPermissionToOp, iMyUid, c.a(context)) : 1;
                    }
                }
                if (iNoteProxyOpNoThrow == 0) {
                    b10 = 0;
                } else {
                    b10 = -2;
                }
            } else {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid != null && packagesForUid.length > 0) {
                    packageName = packagesForUid[0];
                    int iMyUid3 = Process.myUid();
                    String packageName3 = context.getPackageName();
                    iNoteProxyOpNoThrow = iMyUid3 == iMyUid ? ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName) : ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(strPermissionToOp, packageName);
                    if (iNoteProxyOpNoThrow == 0) {
                        b10 = 0;
                    } else {
                        b10 = -2;
                    }
                }
            }
        }
        if (b10 != 0) {
            throw new RuntimeException(f0.o("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        }
        context.registerReceiver(broadcastReceiver, intentFilter, str, null);
    }

    public static void c(Context context, Intent intent) {
        context.startForegroundService(intent);
    }
}
