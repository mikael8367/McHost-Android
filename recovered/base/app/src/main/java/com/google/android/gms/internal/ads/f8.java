package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f8 implements q7 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f7909d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f7910e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f7911a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f7912b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f7913c = new bn0();

    public static long a(Matcher matcher, int i4) {
        String strGroup = matcher.group(i4 + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i4 + 2);
        strGroup2.getClass();
        long j10 = (Long.parseLong(strGroup2) * 60000) + j;
        String strGroup3 = matcher.group(i4 + 3);
        strGroup3.getClass();
        long j11 = (Long.parseLong(strGroup3) * 1000) + j10;
        String strGroup4 = matcher.group(i4 + 4);
        if (strGroup4 != null) {
            j11 += Long.parseLong(strGroup4);
        }
        return j11 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:58:0x013c  */
    /* JADX WARN: Code duplicated, block: B:59:0x013e  */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0175  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    @Override // com.google.android.gms.internal.ads.q7
    public final void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        String str;
        int i11;
        int i12;
        float f10;
        f50 f50Var;
        f8 f8Var = this;
        bn0 bn0Var = f8Var.f7913c;
        bn0Var.z(i4 + i10, bArr);
        bn0Var.E(i4);
        Charset charsetQ = bn0Var.q();
        if (charsetQ == null) {
            charsetQ = StandardCharsets.UTF_8;
        }
        while (true) {
            String strN = bn0Var.n(charsetQ);
            if (strN == null) {
                return;
            }
            if (!strN.isEmpty()) {
                try {
                    Integer.parseInt(strN);
                    String strN2 = bn0Var.n(charsetQ);
                    if (strN2 == null) {
                        yv0.A("SubripParser", "Unexpected end");
                        return;
                    }
                    Matcher matcher = f7909d.matcher(strN2);
                    if (matcher.matches()) {
                        long jA = a(matcher, 1);
                        long jA2 = a(matcher, 6);
                        StringBuilder sb2 = f8Var.f7911a;
                        int i13 = 0;
                        sb2.setLength(0);
                        ArrayList arrayList = f8Var.f7912b;
                        arrayList.clear();
                        String strN3 = bn0Var.n(charsetQ);
                        while (!TextUtils.isEmpty(strN3)) {
                            if (sb2.length() > 0) {
                                sb2.append("<br>");
                            }
                            String strTrim = strN3.trim();
                            StringBuilder sb3 = new StringBuilder(strTrim);
                            Matcher matcher2 = f7910e.matcher(strTrim);
                            int i14 = i13;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList.add(strGroup);
                                int iStart = matcher2.start() - i14;
                                int length = strGroup.length();
                                sb3.replace(iStart, iStart + length, "");
                                i14 += length;
                            }
                            sb2.append(sb3.toString());
                            strN3 = bn0Var.n(charsetQ);
                            i13 = 0;
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                        int i15 = 0;
                        while (true) {
                            if (i15 < arrayList.size()) {
                                str = (String) arrayList.get(i15);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i15++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (str == null) {
                            f50Var = new f50(spannedFromHtml, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (!str.equals("{\\an1}")) {
                                        i11 = 1;
                                    } else {
                                        i11 = 0;
                                    }
                                    break;
                                case -685620648:
                                    if (!str.equals("{\\an3}")) {
                                        i11 = 1;
                                    } else {
                                        i11 = 2;
                                    }
                                    break;
                                case -685620617:
                                    if (!str.equals("{\\an4}")) {
                                        i11 = 1;
                                    } else {
                                        i11 = 0;
                                    }
                                    break;
                                case -685620555:
                                    if (!str.equals("{\\an6}")) {
                                        i11 = 1;
                                    } else {
                                        i11 = 2;
                                    }
                                    break;
                                case -685620524:
                                    if (!str.equals("{\\an7}")) {
                                        i11 = 1;
                                    } else {
                                        i11 = 0;
                                    }
                                    break;
                                case -685620462:
                                    if (!str.equals("{\\an9}")) {
                                        i11 = 1;
                                    } else {
                                        i11 = 2;
                                    }
                                    break;
                                default:
                                    i11 = 1;
                                    break;
                            }
                            switch (str) {
                                case "{\an1}":
                                case "{\an2}":
                                case "{\an3}":
                                    i12 = 2;
                                    break;
                                case "{\an7}":
                                case "{\an8}":
                                case "{\an9}":
                                    i12 = 0;
                                    break;
                                default:
                                    i12 = 1;
                                    break;
                            }
                            float f11 = 0.08f;
                            if (i11 == 0) {
                                f10 = 0.08f;
                            } else if (i11 == 1) {
                                f10 = 0.5f;
                            } else {
                                if (i11 != 2) {
                                    throw new IllegalArgumentException();
                                }
                                f10 = 0.92f;
                            }
                            if (i12 != 0) {
                                if (i12 == 1) {
                                    f11 = 0.5f;
                                } else {
                                    if (i12 != 2) {
                                        throw new IllegalArgumentException();
                                    }
                                    f11 = 0.92f;
                                }
                            }
                            f50Var = new f50(spannedFromHtml, null, null, null, f11, 0, i12, f10, i11, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                        }
                        cVar.mo33zza(new l7(v61.j(f50Var), jA, jA2 - jA));
                    } else {
                        yv0.A("SubripParser", "Skipping invalid timing: ".concat(strN2));
                    }
                } catch (NumberFormatException unused) {
                    yv0.A("SubripParser", "Skipping invalid index: ".concat(strN));
                }
            }
            f8Var = this;
        }
    }
}
