package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.internal.RecaptchaActivity;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class oa0 implements a6.b, a6.l, a8.e, OnCompleteListener, q7, aa, rb, w8.b, c8.e, ja1, zi1, wn {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static oa0 f11256d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11259c;

    public /* synthetic */ oa0(int i4, Object obj, Object obj2) {
        this.f11257a = i4;
        this.f11258b = obj;
        this.f11259c = obj2;
    }

    public static void i(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!sg.k.e0(message, "unique", true) && !sg.k.e0(message, "2067", false) && !sg.k.e0(message, "1555", false)) {
            throw sQLException;
        }
    }

    public static oa0 y(Context context, String str) {
        com.google.android.gms.internal.p000firebaseauthapi.i7 i7VarZ;
        oa0 oa0Var = f11256d;
        if (oa0Var == null || !Objects.equals((String) oa0Var.f11258b, str)) {
            try {
                com.google.android.gms.internal.p000firebaseauthapi.r3.a();
                i7VarZ = z(context, str);
            } catch (IOException | GeneralSecurityException e10) {
                Log.e("FirebearStorageCryptoHelper", "Exception encountered during crypto setup:\n" + e10.getMessage());
                if (e10 instanceof GeneralSecurityException) {
                    context.getSharedPreferences("com.google.firebase.auth.api.crypto." + str, 0).edit().remove("StorageCryptoKeyset").apply();
                    try {
                        i7VarZ = z(context, str);
                    } catch (IOException | GeneralSecurityException e11) {
                        Log.e("FirebearStorageCryptoHelper", "Exception encountered during second attempt to crypto setup:\n" + e11.getMessage());
                        i7VarZ = null;
                    }
                } else {
                    i7VarZ = null;
                }
            }
            f11256d = new oa0(5, str, i7VarZ);
        }
        return f11256d;
    }

    public static com.google.android.gms.internal.p000firebaseauthapi.i7 z(Context context, String str) {
        c10 c10Var = new c10();
        String strH = l.c.h("com.google.firebase.auth.api.crypto.", str);
        if (context == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        c10Var.f6746b = context;
        c10Var.E = "StorageCryptoKeyset";
        c10Var.f6747c = strH;
        c10Var.C = com.google.android.gms.internal.p000firebaseauthapi.s3.f16801b;
        String strH2 = l.c.h("android-keystore://firebear_main_key_id_for_storage_crypto.", str);
        if (!strH2.startsWith("android-keystore://")) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        c10Var.f6748d = strH2;
        return c10Var.k();
    }

    public Set A(s60 s60Var) {
        return Collections.singleton(new s90(s60Var, ky.f9970h));
    }

    public Set B(s60 s60Var) {
        return Collections.singleton(new s90(s60Var, ky.f9970h));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View$OnTouchListener, com.google.android.gms.internal.ads.uh] */
    @Override // com.google.android.gms.internal.ads.wn
    public void a(MotionEvent motionEvent) {
        ((uh) this.f11258b).onTouch(null, motionEvent);
    }

    public oa0 c(oa0 oa0Var) {
        ce.a aVar = (ce.a) this.f11258b;
        if (!aVar.equals((ce.a) oa0Var.f11258b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (r()) {
            return oa0Var;
        }
        if (oa0Var.r()) {
            return this;
        }
        int[] iArr = (int[]) this.f11259c;
        int[] iArr2 = (int[]) oa0Var.f11259c;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i4 = length; i4 < iArr.length; i4++) {
            iArr3[i4] = aVar.a(iArr2[i4 - length], iArr[i4]);
        }
        return new oa0(aVar, iArr3);
    }

    @Override // com.google.android.gms.internal.ads.aa
    public void d(bn0 bn0Var) {
        da daVar = (da) this.f11259c;
        if (bn0Var.K() == 0 && (bn0Var.K() & 128) != 0) {
            bn0Var.G(6);
            int iB = bn0Var.B() / 4;
            for (int i4 = 0; i4 < iB; i4++) {
                gl0 gl0Var = (gl0) this.f11258b;
                bn0Var.H(gl0Var.f8314a, 0, 4);
                gl0Var.d(0);
                int iH = gl0Var.h(16);
                gl0Var.f(3);
                if (iH == 0) {
                    gl0Var.f(13);
                } else {
                    int iH2 = gl0Var.h(13);
                    if (daVar.f7215f.get(iH2) == null) {
                        daVar.f7215f.put(iH2, new ba(new u(daVar, iH2)));
                    }
                }
            }
            daVar.f7215f.remove(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0233  */
    /* JADX WARN: Code duplicated, block: B:127:0x0256  */
    /* JADX WARN: Code duplicated, block: B:129:0x0261  */
    /* JADX WARN: Code duplicated, block: B:131:0x026a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0273  */
    /* JADX WARN: Code duplicated, block: B:134:0x027b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0283  */
    /* JADX WARN: Code duplicated, block: B:137:0x0286  */
    /* JADX WARN: Code duplicated, block: B:139:0x028e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0292  */
    /* JADX WARN: Code duplicated, block: B:142:0x029a  */
    /* JADX WARN: Code duplicated, block: B:146:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:149:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:156:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:159:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:161:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:166:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:167:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x0306  */
    /* JADX WARN: Code duplicated, block: B:171:0x0316  */
    /* JADX WARN: Code duplicated, block: B:172:0x0339  */
    /* JADX WARN: Code duplicated, block: B:174:0x0349  */
    /* JADX WARN: Code duplicated, block: B:176:0x034d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0360  */
    /* JADX WARN: Code duplicated, block: B:183:0x0368  */
    /* JADX WARN: Code duplicated, block: B:185:0x036e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0377  */
    /* JADX WARN: Code duplicated, block: B:211:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:233:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0389 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00be  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v31 */
    @Override // com.google.android.gms.internal.ads.q7
    public void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        int i11;
        t8 t8VarB;
        String strTrim;
        int i12;
        String string;
        int i13;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        boolean z2;
        oa0 oa0Var = this;
        bn0 bn0Var = (bn0) oa0Var.f11258b;
        bn0Var.z(i4 + i10, bArr);
        bn0Var.E(i4);
        ArrayList arrayList = new ArrayList();
        try {
            int i14 = bn0Var.f6618b;
            Charset charset = StandardCharsets.UTF_8;
            String strN = bn0Var.n(charset);
            String str = null;
            if (strN == null || !strN.startsWith("WEBVTT")) {
                bn0Var.E(i14);
                throw ra.a(null, "Expected WEBVTT. Got ".concat(String.valueOf(bn0Var.n(charset))));
            }
            while (!TextUtils.isEmpty(bn0Var.n(StandardCharsets.UTF_8))) {
                oa0Var = this;
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i15 = -1;
                boolean z8 = false;
                byte b10 = -1;
                int i16 = 0;
                while (true) {
                    i11 = 1;
                    if (b10 != -1) {
                        break;
                    }
                    i16 = bn0Var.f6618b;
                    String strN2 = bn0Var.n(StandardCharsets.UTF_8);
                    if (strN2 == null) {
                        b10 = 0;
                    } else if ("STYLE".equals(strN2)) {
                        b10 = 2;
                    } else {
                        b10 = strN2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                bn0Var.E(i16);
                if (b10 == 0) {
                    bp1.p(new zq0(arrayList2), cVar);
                    return;
                }
                if (b10 == 1) {
                    while (!TextUtils.isEmpty(bn0Var.n(StandardCharsets.UTF_8))) {
                    }
                } else {
                    if (b10 != 2) {
                        Pattern pattern = y8.f14790a;
                        Charset charset2 = StandardCharsets.UTF_8;
                        String strN3 = bn0Var.n(charset2);
                        if (strN3 == null) {
                            t8VarB = null;
                        } else {
                            Pattern pattern2 = y8.f14790a;
                            Matcher matcher2 = pattern2.matcher(strN3);
                            if (matcher2.matches()) {
                                t8VarB = y8.b(null, matcher2, bn0Var, arrayList);
                            } else {
                                String strN4 = bn0Var.n(charset2);
                                if (strN4 != null) {
                                    Matcher matcher3 = pattern2.matcher(strN4);
                                    if (matcher3.matches()) {
                                        t8VarB = y8.b(strN3.trim(), matcher3, bn0Var, arrayList);
                                    } else {
                                        t8VarB = null;
                                    }
                                } else {
                                    t8VarB = null;
                                }
                            }
                        }
                        if (t8VarB != null) {
                            arrayList2.add(t8VarB);
                        }
                    } else {
                        if (!arrayList2.isEmpty()) {
                            throw new IllegalArgumentException("A style block was found after the first cue.");
                        }
                        bn0Var.n(StandardCharsets.UTF_8);
                        r8 r8Var = (r8) oa0Var.f11259c;
                        StringBuilder sb2 = r8Var.f12352b;
                        sb2.setLength(0);
                        int i17 = bn0Var.f6618b;
                        while (!TextUtils.isEmpty(bn0Var.n(StandardCharsets.UTF_8))) {
                        }
                        bn0 bn0Var2 = r8Var.f12351a;
                        bn0Var2.z(bn0Var.f6618b, bn0Var.f6617a);
                        bn0Var2.E(i17);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            r8.a(bn0Var2);
                            if (bn0Var2.B() >= 5 && "::cue".equals(bn0Var2.k(5, StandardCharsets.UTF_8))) {
                                int i18 = bn0Var2.f6618b;
                                String strB = r8.b(bn0Var2, sb2);
                                if (strB == null) {
                                    strTrim = str;
                                } else if ("{".equals(strB)) {
                                    bn0Var2.E(i18);
                                    strTrim = "";
                                } else {
                                    if ("(".equals(strB)) {
                                        int i19 = bn0Var2.f6618b;
                                        int i20 = bn0Var2.f6619c;
                                        int i21 = z8 ? 1 : 0;
                                        while (i19 < i20 && i21 == 0) {
                                            int i22 = i19 + 1;
                                            i21 = ((char) bn0Var2.f6617a[i19]) == ')' ? i11 : z8 ? 1 : 0;
                                            i19 = i22;
                                        }
                                        strTrim = bn0Var2.k((i19 - 1) - bn0Var2.f6618b, StandardCharsets.UTF_8).trim();
                                    } else {
                                        strTrim = str;
                                    }
                                    if (!")".equals(r8.b(bn0Var2, sb2))) {
                                        strTrim = str;
                                    }
                                }
                            } else {
                                strTrim = str;
                            }
                            if (strTrim == null || !"{".equals(r8.b(bn0Var2, sb2))) {
                                break;
                            }
                            s8 s8Var = new s8();
                            s8Var.f12704a = "";
                            s8Var.f12705b = "";
                            s8Var.f12706c = Collections.EMPTY_SET;
                            s8Var.f12707d = "";
                            s8Var.f12708e = str;
                            s8Var.f12710g = z8;
                            s8Var.f12712i = z8;
                            s8Var.j = i15;
                            s8Var.f12713k = i15;
                            s8Var.f12714l = i15;
                            s8Var.f12715m = i15;
                            s8Var.f12717o = i15;
                            s8Var.f12718p = z8;
                            if (!strTrim.isEmpty()) {
                                int iIndexOf = strTrim.indexOf(91);
                                if (iIndexOf != i15) {
                                    Matcher matcher4 = r8.f12349c.matcher(strTrim.substring(iIndexOf));
                                    if (matcher4.matches()) {
                                        String strGroup2 = matcher4.group(i11);
                                        strGroup2.getClass();
                                        s8Var.f12707d = strGroup2;
                                    }
                                    strTrim = strTrim.substring(z8 ? 1 : 0, iIndexOf);
                                }
                                String str2 = zr0.f15760a;
                                String[] strArrSplit = strTrim.split("\\.", i15);
                                String str3 = strArrSplit[z8 ? 1 : 0];
                                int iIndexOf2 = str3.indexOf(35);
                                if (iIndexOf2 != i15) {
                                    s8Var.f12705b = str3.substring(z8 ? 1 : 0, iIndexOf2);
                                    s8Var.f12704a = str3.substring(iIndexOf2 + 1);
                                } else {
                                    s8Var.f12705b = str3;
                                }
                                int length = strArrSplit.length;
                                if (length > i11) {
                                    s8Var.f12706c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i11, length)));
                                }
                            }
                            ?? r10 = z8 ? 1 : 0;
                            String strB2 = str;
                            while (r10 == 0) {
                                int i23 = bn0Var2.f6618b;
                                strB2 = r8.b(bn0Var2, sb2);
                                ?? r15 = (strB2 == null || "}".equals(strB2)) ? i11 : z8;
                                if (r15 == 0) {
                                    bn0Var2.E(i23);
                                    r8.a(bn0Var2);
                                    String strC = r8.c(bn0Var2, sb2);
                                    if (!strC.isEmpty() && ":".equals(r8.b(bn0Var2, sb2))) {
                                        r8.a(bn0Var2);
                                        StringBuilder sb3 = new StringBuilder();
                                        boolean z10 = false;
                                        while (true) {
                                            if (z10) {
                                                string = sb3.toString();
                                                break;
                                            }
                                            int i24 = bn0Var2.f6618b;
                                            String strB3 = r8.b(bn0Var2, sb2);
                                            if (strB3 == null) {
                                                string = null;
                                                break;
                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                bn0Var2.E(i24);
                                                z10 = true;
                                            } else {
                                                sb3.append(strB3);
                                            }
                                        }
                                        if (string == null || string.isEmpty()) {
                                            i12 = 1;
                                        } else {
                                            int i25 = bn0Var2.f6618b;
                                            String strB4 = r8.b(bn0Var2, sb2);
                                            if (";".equals(strB4)) {
                                                if ("color".equals(strC)) {
                                                    i13 = 1;
                                                    s8Var.f12709f = qb0.a(string, true);
                                                    s8Var.f12710g = true;
                                                } else {
                                                    i13 = 1;
                                                    if ("background-color".equals(strC)) {
                                                        s8Var.f12711h = qb0.a(string, true);
                                                        s8Var.f12712i = true;
                                                    } else if (!"ruby-position".equals(strC)) {
                                                        if ("text-combine-upright".equals(strC)) {
                                                            if ("all".equals(string)) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = true;
                                                            }
                                                            s8Var.f12718p = z2;
                                                        } else if ("text-decoration".equals(strC)) {
                                                            if ("underline".equals(string)) {
                                                                i13 = 1;
                                                                s8Var.j = 1;
                                                            }
                                                        } else if ("font-family".equals(strC)) {
                                                            s8Var.f12708e = r41.i(string);
                                                        } else if ("font-weight".equals(strC)) {
                                                            i13 = 1;
                                                            if ("font-style".equals(strC)) {
                                                                if ("italic".equals(string)) {
                                                                    s8Var.f12714l = 1;
                                                                }
                                                            } else if ("font-size".equals(strC)) {
                                                                matcher = r8.f12350d.matcher(r41.i(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    iHashCode = strGroup.hashCode();
                                                                    if (iHashCode != 37) {
                                                                        if (iHashCode != 3240) {
                                                                            if (iHashCode != 3592) {
                                                                            }
                                                                        } else if (strGroup.equals("em")) {
                                                                            s8Var.f12715m = 2;
                                                                            i12 = 1;
                                                                        }
                                                                        throw new IllegalStateException();
                                                                    }
                                                                    if (strGroup.equals("%")) {
                                                                        throw new IllegalStateException();
                                                                    }
                                                                    s8Var.f12715m = 3;
                                                                    i12 = 1;
                                                                    String strGroup3 = matcher.group(i12);
                                                                    strGroup3.getClass();
                                                                    s8Var.f12716n = Float.parseFloat(strGroup3);
                                                                } else {
                                                                    StringBuilder sb4 = new StringBuilder(string.length() + 22);
                                                                    sb4.append("Invalid font-size: '");
                                                                    sb4.append(string);
                                                                    sb4.append("'.");
                                                                    yv0.A("WebvttCssParser", sb4.toString());
                                                                }
                                                            }
                                                        } else if ("bold".equals(string)) {
                                                            i13 = 1;
                                                            s8Var.f12713k = 1;
                                                        }
                                                        i12 = 1;
                                                    } else if ("over".equals(string)) {
                                                        s8Var.f12717o = 1;
                                                    } else {
                                                        if ("under".equals(string)) {
                                                            s8Var.f12717o = 2;
                                                        }
                                                        i12 = 1;
                                                    }
                                                }
                                                i12 = i13;
                                            } else {
                                                if ("}".equals(strB4)) {
                                                    bn0Var2.E(i25);
                                                    if ("color".equals(strC)) {
                                                        i13 = 1;
                                                        s8Var.f12709f = qb0.a(string, true);
                                                        s8Var.f12710g = true;
                                                    } else {
                                                        i13 = 1;
                                                        if ("background-color".equals(strC)) {
                                                            s8Var.f12711h = qb0.a(string, true);
                                                            s8Var.f12712i = true;
                                                        } else if (!"ruby-position".equals(strC)) {
                                                            if ("over".equals(string)) {
                                                                s8Var.f12717o = 1;
                                                            } else if ("under".equals(string)) {
                                                                s8Var.f12717o = 2;
                                                            }
                                                        } else if ("text-combine-upright".equals(strC)) {
                                                            if ("all".equals(string) || string.startsWith("digits")) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            s8Var.f12718p = z2;
                                                        } else if ("text-decoration".equals(strC)) {
                                                            if ("underline".equals(string)) {
                                                                i13 = 1;
                                                                s8Var.j = 1;
                                                            }
                                                        } else if ("font-family".equals(strC)) {
                                                            s8Var.f12708e = r41.i(string);
                                                        } else if ("font-weight".equals(strC)) {
                                                            i13 = 1;
                                                            if ("font-style".equals(strC)) {
                                                                if ("italic".equals(string)) {
                                                                    s8Var.f12714l = 1;
                                                                }
                                                            } else if ("font-size".equals(strC)) {
                                                                matcher = r8.f12350d.matcher(r41.i(string));
                                                                if (matcher.matches()) {
                                                                    StringBuilder sb5 = new StringBuilder(string.length() + 22);
                                                                    sb5.append("Invalid font-size: '");
                                                                    sb5.append(string);
                                                                    sb5.append("'.");
                                                                    yv0.A("WebvttCssParser", sb5.toString());
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    iHashCode = strGroup.hashCode();
                                                                    if (iHashCode != 37) {
                                                                        if (iHashCode != 3240) {
                                                                            if (iHashCode != 3592 && strGroup.equals("px")) {
                                                                                s8Var.f12715m = 1;
                                                                                i12 = 1;
                                                                            }
                                                                        } else if (strGroup.equals("em")) {
                                                                            s8Var.f12715m = 2;
                                                                            i12 = 1;
                                                                        }
                                                                        throw new IllegalStateException();
                                                                    }
                                                                    if (strGroup.equals("%")) {
                                                                        throw new IllegalStateException();
                                                                    }
                                                                    s8Var.f12715m = 3;
                                                                    i12 = 1;
                                                                    String strGroup4 = matcher.group(i12);
                                                                    strGroup4.getClass();
                                                                    s8Var.f12716n = Float.parseFloat(strGroup4);
                                                                }
                                                            }
                                                        } else if ("bold".equals(string)) {
                                                            i13 = 1;
                                                            s8Var.f12713k = 1;
                                                        }
                                                    }
                                                    i12 = i13;
                                                }
                                                i12 = 1;
                                            }
                                        }
                                    } else {
                                        i12 = i11;
                                    }
                                } else {
                                    i12 = i11;
                                }
                                i11 = i12;
                                r10 = r15;
                                z8 = false;
                            }
                            int i26 = i11;
                            if ("}".equals(strB2)) {
                                arrayList3.add(s8Var);
                            }
                            i11 = i26;
                            i15 = -1;
                            z8 = false;
                            str = null;
                        }
                        arrayList.addAll(arrayList3);
                    }
                    oa0Var = this;
                    str = null;
                }
            }
        } catch (ra e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x011a  */
    /* JADX WARN: Code duplicated, block: B:40:0x013c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0153  */
    /* JADX WARN: Code duplicated, block: B:45:0x015f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x0170  */
    /* JADX WARN: Code duplicated, block: B:52:0x0187  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d2 A[Catch: all -> 0x021e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x021e, blocks: (B:57:0x01c5, B:53:0x0191, B:61:0x01d2, B:64:0x01f8), top: B:107:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f8 A[Catch: all -> 0x021e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x021e, blocks: (B:57:0x01c5, B:53:0x0191, B:61:0x01d2, B:64:0x01f8), top: B:107:0x01c5 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0170 -> B:51:0x0185). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01bb -> B:107:0x01c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object f(java.io.File r30, cf.i8 r31, cf.j8 r32, bf.x0 r33, cg.c r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.oa0.f(java.io.File, cf.i8, cf.j8, bf.x0, cg.c):java.lang.Object");
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f11257a) {
            case 24:
                ((ny) this.f11259c).zza();
                break;
            default:
                ((n8) this.f11258b).g(th2);
                x50 x50Var = (x50) this.f11259c;
                x50Var.getClass();
                ky.f9968f.execute(new g40(x50Var, 3));
                break;
        }
    }

    @Override // c8.e
    public void h(u8.m mVar) {
        switch (this.f11257a) {
            case 21:
                int i4 = mVar.f33374b;
                try {
                    String canonicalName = ((c8.a) this.f11259c).getClass().getCanonicalName();
                    String str = (String) mVar.f33375c;
                    String str2 = (String) mVar.f33376d;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(canonicalName).length() + 41 + String.valueOf(i4).length() + 17 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
                    sb2.append(canonicalName);
                    sb2.append("failed to load mediation ad: ErrorCode = ");
                    sb2.append(i4);
                    sb2.append(". ErrorMessage = ");
                    sb2.append(str);
                    sb2.append(". ErrorDomain = ");
                    sb2.append(str2);
                    a8.m.a(sb2.toString());
                    ps psVar = (ps) this.f11258b;
                    psVar.r2(mVar.p());
                    psVar.c4(i4, str);
                    psVar.zzg(i4);
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                }
                break;
            default:
                try {
                    ((mt) this.f11258b).b(mVar.p());
                } catch (RemoteException e11) {
                    a8.m.d("", e11);
                    return;
                }
                break;
        }
    }

    public int j(int i4) {
        ce.a aVar = (ce.a) this.f11258b;
        int[] iArr = (int[]) this.f11259c;
        if (i4 == 0) {
            return n(0);
        }
        if (i4 == 1) {
            int iA = 0;
            for (int i10 : iArr) {
                iA = aVar.a(iA, i10);
            }
            return iA;
        }
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i11 = 1; i11 < length; i11++) {
            iA2 = aVar.a(aVar.c(i4, iA2), iArr[i11]);
        }
        return iA2;
    }

    public cd.d k(zc.c cVar) throws yc.c {
        String string;
        JSONArray jSONArray = cVar.f37168g;
        long j = cVar.f37167f;
        HashSet hashSet = new HashSet();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i4);
                String string2 = jSONObject.getString("rolloutId");
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray2.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string2, jSONArray2));
                }
                String strOptString = jSONArray2.optString(0, "");
                zc.c cVarC = ((zc.b) this.f11258b).c();
                String string3 = null;
                if (cVarC == null) {
                    string = null;
                } else {
                    try {
                        string = cVarC.f37163b.getString(strOptString);
                    } catch (JSONException unused) {
                        string = null;
                    }
                }
                if (string == null) {
                    zc.c cVarC2 = ((zc.b) this.f11259c).c();
                    if (cVarC2 != null) {
                        try {
                            string3 = cVarC2.f37163b.getString(strOptString);
                        } catch (JSONException unused2) {
                        }
                    }
                    string = string3 != null ? string3 : "";
                }
                int i10 = cd.e.f3169a;
                cd.b bVar = new cd.b();
                if (string2 == null) {
                    throw new NullPointerException("Null rolloutId");
                }
                bVar.f3157a = string2;
                String string4 = jSONObject.getString("variantId");
                if (string4 == null) {
                    throw new NullPointerException("Null variantId");
                }
                bVar.f3158b = string4;
                if (strOptString == null) {
                    throw new NullPointerException("Null parameterKey");
                }
                bVar.f3159c = strOptString;
                bVar.f3160d = string;
                bVar.f3161e = j;
                bVar.f3162f = (byte) (bVar.f3162f | 1);
                hashSet.add(bVar.a());
            } catch (JSONException e10) {
                throw new yc.c(10, "Exception parsing rollouts metadata to create RolloutsState.", e10);
            }
        }
        return new cd.d(hashSet);
    }

    public be.a l(int i4) {
        be.a aVar;
        be.a aVar2;
        be.a[] aVarArr = (be.a[]) this.f11259c;
        be.a aVar3 = aVarArr[q(i4)];
        if (aVar3 != null) {
            return aVar3;
        }
        for (int i10 = 1; i10 < 5; i10++) {
            int iQ = q(i4) - i10;
            if (iQ >= 0 && (aVar2 = aVarArr[iQ]) != null) {
                return aVar2;
            }
            int iQ2 = q(i4) + i10;
            if (iQ2 < aVarArr.length && (aVar = aVarArr[iQ2]) != null) {
                return aVar;
            }
        }
        return null;
    }

    @Override // w8.b
    public void m(int i4) {
        ((my) this.f11258b).c(new RuntimeException(s.f0.m(i4, "onConnectionSuspended: ", new StringBuilder(String.valueOf(i4).length() + 23))));
    }

    public int n(int i4) {
        int[] iArr = (int[]) this.f11259c;
        return iArr[(iArr.length - 1) - i4];
    }

    public int o() {
        return ((int[]) this.f11259c).length - 1;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f11257a) {
            case 4:
                RecaptchaActivity recaptchaActivity = (RecaptchaActivity) this.f11258b;
                String str = (String) this.f11259c;
                ab.s sVar = RecaptchaActivity.D;
                if (recaptchaActivity.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW"), 0) == null) {
                    Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                    recaptchaActivity.k();
                } else {
                    List<ResolveInfo> listQueryIntentServices = recaptchaActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        Intent intent = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                        intent.putExtra("com.android.browser.application_id", str);
                        intent.addFlags(1073741824);
                        intent.addFlags(268435456);
                        recaptchaActivity.startActivity(intent);
                    } else {
                        com.google.android.gms.internal.p000firebaseauthapi.f fVarA = new com.google.android.gms.common.api.internal.z(11).a();
                        Intent intent2 = (Intent) fVarA.f16406b;
                        intent2.addFlags(1073741824);
                        intent2.addFlags(268435456);
                        intent2.setData((Uri) task.getResult());
                        recaptchaActivity.startActivity(intent2, (Bundle) fVarA.f16407c);
                    }
                }
                break;
            default:
                ((com.google.android.gms.common.api.internal.n) this.f11259c).f6023b.remove((TaskCompletionSource) this.f11258b);
                break;
        }
    }

    @Override // w8.b
    public void onConnected() {
        try {
            ((my) this.f11258b).b((kq) ((ij) ((v8.j) this.f11259c).f34218b).m());
        } catch (DeadObjectException e10) {
            ((my) this.f11258b).c(e10);
        }
    }

    @Override // c8.e
    public /* synthetic */ Object onSuccess(Object obj) {
        switch (this.f11257a) {
            case 21:
                throw new ClassCastException();
            default:
                try {
                    ((mt) this.f11258b).l3(new dt((com.google.ads.mediation.a) obj));
                    break;
                } catch (RemoteException e10) {
                    a8.m.d("", e10);
                }
                return new vt((ps) this.f11259c);
        }
    }

    public ArrayList p(String str) {
        androidx.room.v0 v0VarQ = androidx.room.v0.Q(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        v0VarQ.o(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f11258b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorK = cf.th.K(workDatabase_Impl, v0VarQ, false);
        try {
            ArrayList arrayList = new ArrayList(cursorK.getCount());
            while (cursorK.moveToNext()) {
                arrayList.add(cursorK.getString(0));
            }
            cursorK.close();
            v0VarQ.X();
            return arrayList;
        } catch (Throwable th2) {
            cursorK.close();
            v0VarQ.X();
            throw th2;
        }
    }

    public int q(int i4) {
        return i4 - ((be.c) this.f11258b).f2293h;
    }

    public boolean r() {
        return ((int[]) this.f11259c)[0] == 0;
    }

    public oa0 s(int i4) {
        int[] iArr = (int[]) this.f11259c;
        ce.a aVar = (ce.a) this.f11258b;
        if (i4 == 0) {
            return aVar.f3173c;
        }
        if (i4 == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = aVar.c(iArr[i10], i4);
        }
        return new oa0(aVar, iArr2);
    }

    public oa0 t(oa0 oa0Var) {
        ce.a aVar = (ce.a) this.f11258b;
        if (!aVar.equals((ce.a) oa0Var.f11258b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (r() || oa0Var.r()) {
            return aVar.f3173c;
        }
        int[] iArr = (int[]) this.f11259c;
        int length = iArr.length;
        int[] iArr2 = (int[]) oa0Var.f11259c;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = iArr[i4];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i4 + i11;
                iArr3[i12] = aVar.a(iArr3[i12], aVar.c(i10, iArr2[i11]));
            }
        }
        return new oa0(aVar, iArr3);
    }

    public String toString() {
        switch (this.f11257a) {
            case 9:
                Formatter formatter = new Formatter();
                try {
                    int i4 = 0;
                    for (be.a aVar : (be.a[]) this.f11259c) {
                        if (aVar == null) {
                            formatter.format("%3d:    |   %n", Integer.valueOf(i4));
                            i4++;
                        } else {
                            formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i4), Integer.valueOf(aVar.f2284f), Integer.valueOf(aVar.f2283e));
                            i4++;
                        }
                    }
                    String string = formatter.toString();
                    formatter.close();
                    return string;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        try {
                            formatter.close();
                            break;
                        } catch (Throwable th4) {
                            th2.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
            case 10:
                StringBuilder sb2 = new StringBuilder(o() * 8);
                for (int iO = o(); iO >= 0; iO--) {
                    int iN = n(iO);
                    if (iN != 0) {
                        if (iN < 0) {
                            sb2.append(" - ");
                            iN = -iN;
                        } else if (sb2.length() > 0) {
                            sb2.append(" + ");
                        }
                        if (iO == 0 || iN != 1) {
                            sb2.append(iN);
                        }
                        if (iO != 0) {
                            if (iO == 1) {
                                sb2.append('x');
                            } else {
                                sb2.append("x^");
                                sb2.append(iO);
                            }
                        }
                    }
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(b3.g gVar) {
        b3.l lVar = (b3.l) this.f11259c;
        n6.a aVar = (n6.a) this.f11258b;
        int i4 = gVar.f1932b;
        if (i4 != 0) {
            lVar.execute(new b3.a(aVar, i4, 0));
        } else {
            lVar.execute(new pa.k0(1, aVar, gVar.f1931a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:395:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:402:0x09f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:403:0x09f2  */
    /* JADX WARN: Code duplicated, block: B:420:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:435:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:437:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:439:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:440:0x0ab2  */
    /* JADX WARN: Code duplicated, block: B:443:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:445:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:446:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:451:0x0ad6  */
    /* JADX WARN: Code duplicated, block: B:454:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:456:0x0aec  */
    /* JADX WARN: Code duplicated, block: B:458:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:459:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:461:0x0afb  */
    /* JADX WARN: Code duplicated, block: B:462:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:464:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:466:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:467:0x0b1e  */
    /* JADX WARN: Code duplicated, block: B:469:0x0b22  */
    /* JADX WARN: Code duplicated, block: B:470:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:475:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:476:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:478:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:490:0x0a91 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:0x0ad3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x0b38 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v78, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:403:0x09f2 -> B:485:0x09f9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object v(java.io.File r33, cf.pi r34, java.lang.String r35, java.lang.String r36, cg.c r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.oa0.v(java.io.File, cf.pi, java.lang.String, java.lang.String, cg.c):java.lang.Object");
    }

    public oa0 w(oa0 oa0Var) {
        if (!((ce.a) this.f11258b).equals((ce.a) oa0Var.f11258b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (oa0Var.r()) {
            return this;
        }
        ce.a aVar = (ce.a) oa0Var.f11258b;
        int[] iArr = (int[]) oa0Var.f11259c;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = iArr[i4];
            aVar.getClass();
            iArr2[i4] = (929 - i10) % 929;
        }
        return c(new oa0(aVar, iArr2));
    }

    public p2 x(Object... objArr) {
        Constructor constructorZza;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f11259c;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                try {
                    constructorZza = ((l2) this.f11258b).zza();
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.f11259c).set(true);
                    constructorZza = null;
                } catch (Exception e10) {
                    throw new RuntimeException("Error instantiating extension", e10);
                }
            }
            constructorZza = null;
        }
        if (constructorZza == null) {
            return null;
        }
        try {
            return (p2) constructorZza.newInstance(objArr);
        } catch (Exception e11) {
            throw new IllegalStateException("Unexpected error creating extractor", e11);
        }
    }

    @Override // a8.e
    public /* synthetic */ a8.o zza(String str) {
        new a8.d((a8.f) this.f11258b, (Context) this.f11259c, str).start();
        return a8.o.f311a;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        switch (this.f11257a) {
            case 24:
                ((oy) this.f11258b).mo38zza(obj);
                break;
            default:
                List list = ((t50) obj).f13115a;
                n8 n8Var = (n8) this.f11258b;
                x50 x50Var = (x50) this.f11259c;
                Executor executor = x50Var.f14443a;
                if (list == null || list.isEmpty()) {
                    executor.execute(new w50(n8Var, 0));
                } else {
                    ListenableFuture listenableFutureT = na1.f10830b;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        listenableFutureT = r41.T(r41.Q(listenableFutureT, Throwable.class, new mq(n8Var, 3), executor), new v50(0, x50Var, n8Var, (ListenableFuture) it.next()), executor);
                    }
                    listenableFutureT.a(new ka1(0, listenableFutureT, new u50(x50Var, n8Var)), executor);
                }
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // com.google.android.gms.internal.ads.wn
    public JSONObject zzc() {
        return ((uh) this.f11258b).zzn();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // com.google.android.gms.internal.ads.wn
    /* JADX INFO: renamed from: zzd */
    public JSONObject mo46zzd() {
        return ((uh) this.f11258b).zzo();
    }

    public /* synthetic */ oa0(int i4, Object obj, Object obj2, Object obj3) {
        this.f11257a = i4;
        this.f11258b = obj2;
        this.f11259c = obj3;
    }

    public /* synthetic */ oa0(int i4, Object obj, Object obj2, boolean z2) {
        this.f11257a = i4;
        this.f11258b = obj2;
        this.f11259c = obj;
    }

    @Override // com.google.android.gms.internal.ads.zi1
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ yj1 mo47zza() {
        AtomicInteger atomicInteger = k00.Q;
        yj1 yj1VarMo47zza = ((zi1) this.f11258b).mo47zza();
        byte[] bArr = (byte[]) this.f11259c;
        return new h00(new jg1(bArr), bArr.length, yj1VarMo47zza);
    }

    public /* synthetic */ oa0(int i4, boolean z2) {
        this.f11257a = i4;
    }

    public oa0(Context context) {
        this.f11257a = 18;
        this.f11259c = context;
        this.f11258b = null;
    }

    @Override // com.google.android.gms.internal.ads.rb
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public File mo42zza() {
        if (((File) this.f11258b) == null) {
            this.f11258b = new File(((Context) this.f11259c).getCacheDir(), "volley");
        }
        return (File) this.f11258b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oa0(ec0 ec0Var, ViewGroup viewGroup) {
        this.f11257a = 29;
        this.f11258b = (uh) ec0Var;
        this.f11259c = viewGroup;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View$OnClickListener, com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // com.google.android.gms.internal.ads.wn
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public void mo43zza() {
        r71 r71Var = pb0.L;
        ?? r7 = (uh) this.f11258b;
        Map mapZzi = r7.zzi();
        if (mapZzi == null) {
            return;
        }
        int i4 = r71Var.f12348d;
        int i10 = 0;
        while (i10 < i4) {
            Object obj = mapZzi.get((String) r71Var.get(i10));
            i10++;
            if (obj != null) {
                r7.onClick((ViewGroup) this.f11259c);
                return;
            }
        }
    }

    public oa0(int i4) {
        this.f11257a = i4;
        switch (i4) {
            case 16:
                this.f11258b = new bn0();
                this.f11259c = new r8();
                break;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f11258b = byteArrayOutputStream;
                this.f11259c = new DataOutputStream(byteArrayOutputStream);
                break;
        }
    }

    public oa0(com.google.android.gms.common.api.internal.n nVar, TaskCompletionSource taskCompletionSource) {
        this.f11257a = 12;
        this.f11258b = taskCompletionSource;
        Objects.requireNonNull(nVar);
        this.f11259c = nVar;
    }

    public /* synthetic */ oa0(r0 r0Var) {
        this.f11257a = 13;
        this.f11259c = r0Var;
    }

    public oa0(l2 l2Var) {
        this.f11257a = 14;
        this.f11258b = l2Var;
        this.f11259c = new AtomicBoolean(false);
    }

    public oa0(da daVar) {
        this.f11257a = 17;
        this.f11259c = daVar;
        this.f11258b = new gl0(new byte[4], 4);
    }

    public oa0(dm dmVar) {
        this.f11257a = 19;
        this.f11259c = dmVar;
        this.f11258b = new HashMap();
    }

    public oa0(cf.r8 r8Var) {
        this.f11257a = 11;
        this.f11258b = r8Var;
        this.f11259c = new ArrayList();
    }

    public oa0(WorkDatabase_Impl workDatabase_Impl, int i4) {
        this.f11257a = i4;
        switch (i4) {
            case 2:
                this.f11258b = workDatabase_Impl;
                this.f11259c = new a6.c(workDatabase_Impl, 3);
                break;
            default:
                this.f11258b = workDatabase_Impl;
                this.f11259c = new a6.c(workDatabase_Impl, 0);
                break;
        }
    }

    public oa0(ce.a aVar, int[] iArr) {
        this.f11257a = 10;
        if (iArr.length != 0) {
            this.f11258b = aVar;
            int length = iArr.length;
            int i4 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i4 < length && iArr[i4] == 0) {
                    i4++;
                }
                if (i4 == length) {
                    this.f11259c = new int[]{0};
                    return;
                }
                int i10 = length - i4;
                int[] iArr2 = new int[i10];
                this.f11259c = iArr2;
                System.arraycopy(iArr, i4, iArr2, 0, i10);
                return;
            }
            this.f11259c = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public oa0(be.c cVar) {
        this.f11257a = 9;
        this.f11258b = new be.c(cVar);
        this.f11259c = new be.a[(cVar.f2294i - cVar.f2293h) + 1];
    }

    @Override // com.google.android.gms.internal.ads.aa
    public void b(xq0 xq0Var, r2 r2Var, ga gaVar) {
    }
}
