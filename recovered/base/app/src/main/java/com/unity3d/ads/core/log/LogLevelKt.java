package com.unity3d.ads.core.log;

import com.unity3d.ads.LogLevel;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LogLevelKt {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.TRACE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final LogLevelInternal toLogLevelInternal(LogLevel logLevel) {
        m.f(logLevel, "<this>");
        int i4 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i4 == 1) {
            return LogLevelInternal.DISABLED;
        }
        if (i4 == 2) {
            return LogLevelInternal.ERROR;
        }
        if (i4 == 3) {
            return LogLevelInternal.INFO;
        }
        if (i4 == 4) {
            return LogLevelInternal.DEBUG;
        }
        if (i4 == 5) {
            return LogLevelInternal.TRACE;
        }
        throw new bb.m(false);
    }
}
