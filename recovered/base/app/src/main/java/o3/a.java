package o3;

import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import j3.e;
import j3.f;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static e a(String str, String str2) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1567968963) {
                if (iHashCode != -154594663) {
                    if (iHashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        return new f(str2);
                    }
                } else if (str.equals("GET_INTERRUPTED")) {
                    return new j3.c(str2, 1);
                }
            } else if (str.equals("GET_CANCELED_TAG")) {
                return new j3.c(str2, 0);
            }
        }
        return new j3.c(str2, 3);
    }

    public static void b(ResultReceiver resultReceiver, String str, String errMsg) {
        m.f(resultReceiver, "<this>");
        m.f(errMsg, "errMsg");
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", true);
        bundle.putString("EXCEPTION_TYPE", str);
        bundle.putString("EXCEPTION_MESSAGE", errMsg);
        resultReceiver.send(Integer.MAX_VALUE, bundle);
    }

    public static void c(ResultReceiver resultReceiver, int i4, int i10, Intent intent) {
        m.f(resultReceiver, "<this>");
        Bundle bundle = new Bundle();
        bundle.putBoolean("FAILURE_RESPONSE", false);
        bundle.putInt("ACTIVITY_REQUEST_CODE", i4);
        bundle.putParcelable("RESULT_DATA", intent);
        resultReceiver.send(i10, bundle);
    }
}
