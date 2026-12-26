package okhttp3.internal.platform.android;

import android.util.Log;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import kotlin.jvm.internal.m;
import sg.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidLogHandler extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AndroidLogHandler f29422a = new AndroidLogHandler();

    private AndroidLogHandler() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord record) {
        int i4;
        int iMin;
        m.f(record, "record");
        AndroidLog androidLog = AndroidLog.f29419a;
        String loggerName = record.getLoggerName();
        m.e(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i4 = 5;
        } else {
            i4 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        m.e(message, "record.message");
        Throwable thrown = record.getThrown();
        androidLog.getClass();
        String strT0 = (String) AndroidLog.f29421c.get(loggerName);
        if (strT0 == null) {
            strT0 = k.T0(23, loggerName);
        }
        if (Log.isLoggable(strT0, i4)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i10 = 0;
            while (i10 < length) {
                int iP0 = k.p0(message, '\n', i10, 4);
                if (iP0 == -1) {
                    iP0 = length;
                }
                while (true) {
                    iMin = Math.min(iP0, i10 + 4000);
                    String strSubstring = message.substring(i10, iMin);
                    m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i4, strT0, strSubstring);
                    if (iMin >= iP0) {
                        break;
                    } else {
                        i10 = iMin;
                    }
                }
                i10 = iMin + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
