package com.google.android.gms.internal.p000firebaseauthapi;

import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f16340a;

    static {
        Pattern.compile("(?<!\\d)\\d{6}(?!\\d)");
        String[] strArr = {"SmsRetrieverHelper"};
        if (strArr.length != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str);
            }
            sb2.append("] ");
        }
        for (int i4 = 2; i4 <= 7 && !Log.isLoggable("FirebaseAuth", i4); i4++) {
        }
    }

    public e0(ScheduledExecutorService scheduledExecutorService) {
        new HashMap();
        this.f16340a = scheduledExecutorService;
    }
}
