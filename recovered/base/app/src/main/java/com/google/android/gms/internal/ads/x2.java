package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f14390c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14391a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14392b = -1;

    public final void a(d8 d8Var) {
        r71 r71VarA = d8Var.a(y4.class, w2.f14037c);
        int i4 = r71VarA.f12348d;
        int i10 = 0;
        int i11 = 0;
        while (i11 < i4) {
            boolean zB = b(((y4) r71VarA.get(i11)).f14760d);
            i11++;
            if (zB) {
                return;
            }
        }
        r71 r71VarA2 = d8Var.a(c5.class, w2.f14036b);
        int i12 = r71VarA2.f12348d;
        while (i10 < i12) {
            boolean zB2 = b(((c5) r71VarA2.get(i10)).f6787d);
            i10++;
            if (zB2) {
                return;
            }
        }
    }

    public final boolean b(String str) {
        Matcher matcher = f14390c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = zr0.f15760a;
            int i4 = Integer.parseInt(strGroup, 16);
            int i10 = Integer.parseInt(matcher.group(2), 16);
            if (i4 <= 0 && i10 <= 0) {
                return false;
            }
            this.f14391a = i4;
            this.f14392b = i10;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
