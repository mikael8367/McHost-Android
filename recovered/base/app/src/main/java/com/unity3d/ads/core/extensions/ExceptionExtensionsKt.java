package com.unity3d.ads.core.extensions;

import com.unity3d.services.SDKErrorHandler;
import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.jvm.internal.m;
import rg.l;
import sg.k;
import v6.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ExceptionExtensionsKt {
    public static final String getShortenedStackTrace(Throwable th2, int i4) {
        m.f(th2, "<this>");
        try {
            StringWriter stringWriter = new StringWriter();
            try {
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    th2.printStackTrace(printWriter);
                    String string = stringWriter.toString();
                    m.e(string, "toString(...)");
                    String strF = l.F(l.J(k.w0(k.V0(string).toString()), i4), "\n");
                    printWriter.close();
                    stringWriter.close();
                    return strF;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        a.e(printWriter, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    a.e(stringWriter, th5);
                    throw th6;
                }
            }
        } catch (Throwable unused) {
            return "";
        }
    }

    public static /* synthetic */ String getShortenedStackTrace$default(Throwable th2, int i4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i4 = 15;
        }
        return getShortenedStackTrace(th2, i4);
    }

    public static final String retrieveUnityCrashValue(Throwable th2) {
        StackTraceElement stackTraceElement;
        String className;
        m.f(th2, "<this>");
        StackTraceElement[] stackTrace = th2.getStackTrace();
        m.e(stackTrace, "getStackTrace(...)");
        int length = stackTrace.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                stackTraceElement = null;
                break;
            }
            stackTraceElement = stackTrace[i4];
            if ((stackTraceElement == null || (className = stackTraceElement.getClassName()) == null) ? false : k.e0(className, SDKErrorHandler.UNITY_PACKAGE, false)) {
                break;
            }
            i4++;
        }
        if (stackTraceElement != null) {
            String fileName = stackTraceElement.getFileName();
            if (fileName == null) {
                fileName = "unknown";
            }
            String str = fileName + '_' + stackTraceElement.getLineNumber();
            if (str != null) {
                return str;
            }
        }
        return "unknown";
    }
}
