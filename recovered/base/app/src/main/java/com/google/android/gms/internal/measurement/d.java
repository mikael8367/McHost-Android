package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f17102a;

    static {
        e eVar;
        try {
            eVar = j.f17344a;
        } catch (NoClassDefFoundError unused) {
            eVar = null;
        }
        if (eVar == null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i4 = 0; i4 < 3; i4++) {
                String str = e.f17135a[i4];
                try {
                    eVar = (e) Class.forName(str).getConstructor(null).newInstance(null);
                } catch (Throwable th2) {
                    th = th2;
                    sb2.append('\n');
                    sb2.append(str);
                    sb2.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb2.append(th);
                }
            }
            throw new IllegalStateException(sb2.insert(0, "No logging platforms found:").toString());
        }
        f17102a = eVar;
    }
}
