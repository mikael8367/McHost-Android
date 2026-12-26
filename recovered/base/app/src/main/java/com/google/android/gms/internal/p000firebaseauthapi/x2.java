package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f16943a;

    static {
        n2 n2VarW = o2.w();
        n2VarW.h(-62135596800L);
        n2VarW.i(0);
        n2 n2VarW2 = o2.w();
        n2VarW2.h(253402300799L);
        n2VarW2.i(999999999);
        n2 n2VarW3 = o2.w();
        n2VarW3.h(0L);
        n2VarW3.i(0);
        f16943a = new f0(8);
        try {
            Class.forName("java.time.Instant").getMethod("now", null);
        } catch (Exception unused) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getEpochSecond", null);
        } catch (Exception unused2) {
        }
        try {
            Class.forName("java.time.Instant").getMethod("getNano", null);
        } catch (Exception unused3) {
        }
    }

    public static o2 a(String str) throws ParseException {
        String strSubstring;
        int iCharAt;
        int iIndexOf = str.indexOf(84);
        if (iIndexOf == -1) {
            throw new ParseException(s.f0.o("Failed to parse timestamp: invalid timestamp \"", str, "\""), 0);
        }
        int iIndexOf2 = str.indexOf(90, iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.indexOf(43, iIndexOf);
        }
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.indexOf(45, iIndexOf);
        }
        if (iIndexOf2 == -1) {
            throw new ParseException("Failed to parse timestamp: missing valid timezone offset.", 0);
        }
        String strSubstring2 = str.substring(0, iIndexOf2);
        int iIndexOf3 = strSubstring2.indexOf(46);
        boolean z2 = true;
        if (iIndexOf3 != -1) {
            String strSubstring3 = strSubstring2.substring(0, iIndexOf3);
            strSubstring = strSubstring2.substring(iIndexOf3 + 1);
            strSubstring2 = strSubstring3;
        } else {
            strSubstring = "";
        }
        long time = ((SimpleDateFormat) f16943a.get()).parse(strSubstring2).getTime() / 1000;
        if (strSubstring.isEmpty()) {
            iCharAt = 0;
        } else {
            iCharAt = 0;
            for (int i4 = 0; i4 < 9; i4++) {
                iCharAt *= 10;
                if (i4 < strSubstring.length()) {
                    if (strSubstring.charAt(i4) < '0' || strSubstring.charAt(i4) > '9') {
                        throw new ParseException("Invalid nanoseconds.", 0);
                    }
                    iCharAt = (strSubstring.charAt(i4) - '0') + iCharAt;
                }
            }
        }
        if (str.charAt(iIndexOf2) != 'Z') {
            String strSubstring4 = str.substring(iIndexOf2 + 1);
            int iIndexOf4 = strSubstring4.indexOf(58);
            if (iIndexOf4 == -1) {
                throw new ParseException("Invalid offset value: ".concat(strSubstring4), 0);
            }
            try {
                long j = ((Long.parseLong(strSubstring4.substring(0, iIndexOf4)) * 60) + Long.parseLong(strSubstring4.substring(iIndexOf4 + 1))) * 60;
                time = str.charAt(iIndexOf2) == '+' ? time - j : time + j;
            } catch (NumberFormatException e10) {
                ParseException parseException = new ParseException("Invalid offset value: ".concat(strSubstring4), 0);
                parseException.initCause(e10);
                throw parseException;
            }
        } else if (str.length() != iIndexOf2 + 1) {
            throw new ParseException(s.f0.o("Failed to parse timestamp: invalid trailing data \"", str.substring(iIndexOf2), "\""), 0);
        }
        try {
            if (!(time >= -62135596800L && time <= 253402300799L)) {
                throw new IllegalArgumentException("Timestamp is not valid. Input seconds is too large. Seconds (" + time + ") must be in range [-62,135,596,800, +253,402,300,799]. ");
            }
            if (iCharAt <= -1000000000 || iCharAt >= 1000000000) {
                long j10 = iCharAt / 1000000000;
                long j11 = time + j10;
                if (!((j10 ^ time) < 0) && !((time ^ j11) >= 0)) {
                    throw new ArithmeticException();
                }
                iCharAt %= 1000000000;
                time = j11;
            }
            if (iCharAt < 0) {
                iCharAt += 1000000000;
                long j12 = time - 1;
                boolean z8 = (1 ^ time) >= 0;
                if ((time ^ j12) < 0) {
                    z2 = false;
                }
                if (!z8 && !z2) {
                    throw new ArithmeticException();
                }
                time = j12;
            }
            n2 n2VarW = o2.w();
            n2VarW.h(time);
            n2VarW.i(iCharAt);
            o2 o2Var = (o2) n2VarW.d();
            b(o2Var);
            return o2Var;
        } catch (IllegalArgumentException e11) {
            ParseException parseException2 = new ParseException(s.f0.o("Failed to parse timestamp ", str, " Timestamp is out of range."), 0);
            parseException2.initCause(e11);
            throw parseException2;
        }
    }

    public static void b(o2 o2Var) {
        long jV = o2Var.v();
        int iS = o2Var.s();
        if (jV < -62135596800L || jV > 253402300799L || iS < 0 || iS >= 1000000000) {
            throw new IllegalArgumentException("Timestamp is not valid. See proto definition for valid values. Seconds (" + jV + ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (" + iS + ") must be in range [0, +999,999,999].");
        }
    }
}
