package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qh {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f17590c = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f17591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f17592b = false;

    public qh(StringBuilder sb2) {
        this.f17591a = sb2;
    }

    public static int b(int i4, String str) {
        while (i4 < str.length()) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public final void a(Object obj, String str) {
        boolean z2 = this.f17592b;
        StringBuilder sb2 = this.f17591a;
        if (z2) {
            sb2.append(' ');
        } else {
            if (sb2.length() > 0) {
                sb2.append((sb2.length() > 1000 || sb2.indexOf("\n") != -1) ? '\n' : ' ');
            }
            sb2.append("[CONTEXT ");
            this.f17592b = true;
        }
        sb2.append(str);
        sb2.append('=');
        if (obj == null) {
            sb2.append(true);
            return;
        }
        if (f17590c.contains(obj.getClass())) {
            sb2.append(obj);
            return;
        }
        sb2.append('\"');
        String string = obj.toString();
        int i4 = 0;
        while (true) {
            int iB = b(i4, string);
            if (iB == -1) {
                sb2.append((CharSequence) string, i4, string.length());
                sb2.append('\"');
                return;
            }
            sb2.append((CharSequence) string, i4, iB);
            i4 = iB + 1;
            char cCharAt = string.charAt(iB);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt == '\r') {
                cCharAt = 'r';
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                sb2.append((char) 65533);
            }
            sb2.append("\\");
            sb2.append(cCharAt);
        }
    }
}
