package b6;

import android.app.Application;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static String a() {
        String processName = Application.getProcessName();
        kotlin.jvm.internal.m.e(processName, "getProcessName()");
        return processName;
    }
}
