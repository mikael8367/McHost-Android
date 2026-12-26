package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.SortedSet;
import java.util.TimeZone;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class bp1 implements s2 {
    public static final p6 F;
    public static final /* synthetic */ int L = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final mr f6648c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6652a = 24;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6647b = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final hi f6649d = new hi(15);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ha0 f6650e = new ha0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ha0 f6651f = new ha0(12);
    public static final ha0 C = new ha0(19);
    public static final ha0 D = new ha0(26);
    public static final sn0 E = new sn0(7);
    public static final sn0 G = new sn0(20);
    public static final int[] H = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    public static final int[] I = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    public static final int[] J = {67108863, 33554431};
    public static final int[] K = {26, 25};

    static {
        int i4 = 3;
        f6648c = new mr(i4);
        F = new p6(i4);
    }

    public static void A(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i4 = 0; i4 < 10; i4++) {
            jArr[i4] = jArr2[i4] - jArr3[i4];
        }
    }

    public static boolean B(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                b9.b.d(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                b9.b.d(fileOutputStream);
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                b9.b.d(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static boolean C(JSONArray jSONArray, String str) {
        if (jSONArray != null && str != null) {
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                String strOptString = jSONArray.optString(i4);
                try {
                    if ((((Boolean) v7.r.f34166e.f34169c.a(yl.Jc)).booleanValue() ? Pattern.compile(strOptString, 2) : Pattern.compile(strOptString)).matcher(str).lookingAt()) {
                        return true;
                    }
                } catch (PatternSyntaxException e10) {
                    u7.k.C.f33314h.d("RtbAdapterMap.hasAtleastOneRegexMatch", e10);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:69:0x0100 A[DONT_INVERT] */
    public static String[] D(String str, boolean z2) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        char[] charArray = str.toCharArray();
        int i4 = 0;
        boolean z8 = false;
        int i10 = 0;
        while (i4 < str.length()) {
            int iCodePointAt = Character.codePointAt(charArray, i4);
            int iCharCount = Character.charCount(iCodePointAt);
            if (Character.isLetter(iCodePointAt)) {
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(iCodePointAt);
                if (unicodeBlockOf.equals(Character.UnicodeBlock.BOPOMOFO) || unicodeBlockOf.equals(Character.UnicodeBlock.BOPOMOFO_EXTENDED) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A) || unicodeBlockOf.equals(Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B) || unicodeBlockOf.equals(Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS) || unicodeBlockOf.equals(Character.UnicodeBlock.HANGUL_JAMO) || unicodeBlockOf.equals(Character.UnicodeBlock.HANGUL_SYLLABLES) || unicodeBlockOf.equals(Character.UnicodeBlock.HIRAGANA) || unicodeBlockOf.equals(Character.UnicodeBlock.KATAKANA) || unicodeBlockOf.equals(Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS) || ((iCodePointAt >= 65382 && iCodePointAt <= 65437) || (iCodePointAt >= 65441 && iCodePointAt <= 65500))) {
                    if (z8) {
                        arrayList.add(new String(charArray, i10, i4 - i10));
                    }
                    arrayList.add(new String(charArray, i4, iCharCount));
                } else {
                    if (!Character.isLetterOrDigit(iCodePointAt) || Character.getType(iCodePointAt) == 6 || Character.getType(iCodePointAt) == 8) {
                        if (true != z8) {
                            i10 = i4;
                        }
                    } else if (z2 && Character.charCount(iCodePointAt) == 1 && Character.toChars(iCodePointAt)[0] == '\'') {
                        if (true != z8) {
                            i10 = i4;
                        }
                    } else if (z8) {
                        arrayList.add(new String(charArray, i10, i4 - i10));
                    }
                    z8 = true;
                }
                z8 = false;
            } else {
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    if (true != z8) {
                        i10 = i4;
                    }
                } else if (true != z8) {
                    i10 = i4;
                }
                z8 = true;
            }
            i4 += iCharCount;
        }
        if (z8) {
            arrayList.add(new String(charArray, i10, i4 - i10));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static int E(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }

    /* JADX WARN: Failed to calculate best type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: com.google.android.gms.internal.ads.q2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v1 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r7v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: com.google.android.gms.internal.ads.q2
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: char
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static com.google.android.gms.internal.ads.g3 F(com.google.android.gms.internal.ads.q2 r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.bp1.F(com.google.android.gms.internal.ads.q2, boolean):com.google.android.gms.internal.ads.g3");
    }

    public static File G(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static final void H(StringBuilder sb2, Iterator it, String str) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb2.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb2.append((CharSequence) str);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb2.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    public static void I(long[] jArr, long[] jArr2) {
        int length = jArr.length;
        if (length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, length);
            jArr = jArr3;
        }
        long j = jArr[8];
        long j10 = jArr[18];
        long j11 = j + (j10 << 4);
        jArr[8] = j11;
        long j12 = j10 + j10 + j11;
        jArr[8] = j12;
        jArr[8] = j12 + j10;
        long j13 = jArr[7];
        long j14 = jArr[17];
        long j15 = j13 + (j14 << 4);
        jArr[7] = j15;
        long j16 = j14 + j14 + j15;
        jArr[7] = j16;
        jArr[7] = j16 + j14;
        long j17 = jArr[6];
        long j18 = jArr[16];
        long j19 = j17 + (j18 << 4);
        jArr[6] = j19;
        long j20 = j18 + j18 + j19;
        jArr[6] = j20;
        jArr[6] = j20 + j18;
        long j21 = jArr[5];
        long j22 = jArr[15];
        long j23 = j21 + (j22 << 4);
        jArr[5] = j23;
        long j24 = j22 + j22 + j23;
        jArr[5] = j24;
        jArr[5] = j24 + j22;
        long j25 = jArr[4];
        long j26 = jArr[14];
        long j27 = j25 + (j26 << 4);
        jArr[4] = j27;
        long j28 = j26 + j26 + j27;
        jArr[4] = j28;
        jArr[4] = j28 + j26;
        long j29 = jArr[3];
        long j30 = jArr[13];
        long j31 = j29 + (j30 << 4);
        jArr[3] = j31;
        long j32 = j30 + j30 + j31;
        jArr[3] = j32;
        jArr[3] = j32 + j30;
        long j33 = jArr[2];
        long j34 = jArr[12];
        long j35 = j33 + (j34 << 4);
        jArr[2] = j35;
        long j36 = j34 + j34 + j35;
        jArr[2] = j36;
        jArr[2] = j36 + j34;
        long j37 = jArr[1];
        long j38 = jArr[11];
        long j39 = j37 + (j38 << 4);
        jArr[1] = j39;
        long j40 = j38 + j38 + j39;
        jArr[1] = j40;
        jArr[1] = j40 + j38;
        long j41 = jArr[0];
        long j42 = jArr[10];
        long j43 = j41 + (j42 << 4);
        jArr[0] = j43;
        long j44 = j42 + j42 + j43;
        jArr[0] = j44;
        jArr[0] = j44 + j42;
        M(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x003e, B:23:0x0049, B:25:0x006b, B:29:0x0071, B:41:0x008d, B:42:0x008f, B:45:0x0095, B:48:0x009f, B:31:0x007b, B:35:0x0082, B:10:0x0023), top: B:54:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007b A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x003e, B:23:0x0049, B:25:0x006b, B:29:0x0071, B:41:0x008d, B:42:0x008f, B:45:0x0095, B:48:0x009f, B:31:0x007b, B:35:0x0082, B:10:0x0023), top: B:54:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:3:0x0006, B:7:0x0013, B:20:0x003e, B:23:0x0049, B:25:0x006b, B:29:0x0071, B:41:0x008d, B:42:0x008f, B:45:0x0095, B:48:0x009f, B:31:0x007b, B:35:0x0082, B:10:0x0023), top: B:54:0x0006 }] */
    public static boolean J(bn0 bn0Var, int i4, int i10, boolean z2) {
        boolean z8;
        int iO;
        long jO;
        int iL;
        int i11;
        int i12 = bn0Var.f6618b;
        while (true) {
            try {
                z8 = true;
                z8 = true;
                int i13 = 1;
                int i14 = 1;
                if (bn0Var.B() >= i10) {
                    if (i4 >= 3) {
                        iO = bn0Var.b();
                        jO = bn0Var.P();
                        iL = bn0Var.L();
                    } else {
                        iO = bn0Var.O();
                        jO = bn0Var.O();
                        iL = 0;
                    }
                    if (iO != 0 || jO != 0 || iL != 0) {
                        if (i4 != 4 || z2) {
                            if (i4 == 4) {
                                if ((iL & 64) != 0) {
                                    i13 = 0;
                                }
                                int i15 = i13;
                                i14 = iL & 1;
                                i11 = i15;
                            } else if (i4 == 3) {
                                if ((iL & 32) != 0) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                if ((iL & 128) != 0) {
                                    i14 = 0;
                                }
                            } else {
                                i11 = 0;
                                i14 = 0;
                            }
                            if (i14 != 0) {
                                i11 += 4;
                            }
                            if (jO >= i11 && bn0Var.B() >= jO) {
                                bn0Var.G((int) jO);
                            }
                        } else if ((8421504 & jO) == 0) {
                            long j = ((jO >> 16) & 255) << 14;
                            jO = ((jO >> 24) << 21) | j | (jO & 255) | (((jO >> 8) & 255) << 7);
                            if (i4 == 4) {
                                if ((iL & 64) != 0) {
                                    i13 = 0;
                                }
                                int i16 = i13;
                                i14 = iL & 1;
                                i11 = i16;
                            } else if (i4 == 3) {
                                if ((iL & 32) != 0) {
                                    i11 = 1;
                                } else {
                                    i11 = 0;
                                }
                                if ((iL & 128) != 0) {
                                    i14 = 0;
                                }
                            } else {
                                i11 = 0;
                                i14 = 0;
                            }
                            if (i14 != 0) {
                                i11 += 4;
                            }
                            if (jO >= i11) {
                                bn0Var.G((int) jO);
                            }
                        }
                        z8 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th2) {
                bn0Var.E(i12);
                throw th2;
            }
        }
        bn0Var.E(i12);
        return z8;
    }

    public static int K(byte[] bArr) {
        int length = bArr.length;
        if (length >= 4) {
            return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        }
        throw new IllegalArgumentException(s80.L("array too small: %s < %s", Integer.valueOf(length), 4));
    }

    /* JADX WARN: Code duplicated, block: B:153:0x026b  */
    /* JADX WARN: Code duplicated, block: B:154:0x026d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0274  */
    /* JADX WARN: Code duplicated, block: B:159:0x027a  */
    /* JADX WARN: Code duplicated, block: B:161:0x027e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x0297 A[Catch: all -> 0x0130, Exception -> 0x0255, OutOfMemoryError -> 0x025a, TRY_LEAVE, TryCatch #0 {all -> 0x0130, blocks: (B:83:0x0105, B:92:0x013e, B:95:0x0145, B:106:0x016f, B:109:0x01a1, B:117:0x01cc, B:119:0x01e0, B:121:0x01e7, B:120:0x01e3, B:135:0x0206, B:137:0x021d, B:139:0x0244, B:141:0x024b, B:140:0x0247, B:164:0x0284, B:166:0x0297, B:168:0x02a0, B:180:0x02e4, B:182:0x0300, B:184:0x0307, B:183:0x0303, B:176:0x02c2, B:178:0x02de, B:196:0x0325, B:202:0x0366, B:205:0x038f, B:209:0x03a3, B:213:0x03b0, B:214:0x03b6, B:216:0x03bc, B:218:0x03c3, B:219:0x03c7, B:227:0x03ec, B:231:0x0417, B:233:0x0422, B:234:0x0454, B:235:0x045f, B:237:0x0465, B:239:0x046c, B:240:0x0470, B:245:0x0489, B:252:0x049a, B:254:0x04c4, B:255:0x04d3, B:256:0x04de), top: B:268:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:176:0x02c2 A[Catch: all -> 0x0130, Exception -> 0x02bc, OutOfMemoryError -> 0x02bf, TryCatch #0 {all -> 0x0130, blocks: (B:83:0x0105, B:92:0x013e, B:95:0x0145, B:106:0x016f, B:109:0x01a1, B:117:0x01cc, B:119:0x01e0, B:121:0x01e7, B:120:0x01e3, B:135:0x0206, B:137:0x021d, B:139:0x0244, B:141:0x024b, B:140:0x0247, B:164:0x0284, B:166:0x0297, B:168:0x02a0, B:180:0x02e4, B:182:0x0300, B:184:0x0307, B:183:0x0303, B:176:0x02c2, B:178:0x02de, B:196:0x0325, B:202:0x0366, B:205:0x038f, B:209:0x03a3, B:213:0x03b0, B:214:0x03b6, B:216:0x03bc, B:218:0x03c3, B:219:0x03c7, B:227:0x03ec, B:231:0x0417, B:233:0x0422, B:234:0x0454, B:235:0x045f, B:237:0x0465, B:239:0x046c, B:240:0x0470, B:245:0x0489, B:252:0x049a, B:254:0x04c4, B:255:0x04d3, B:256:0x04de), top: B:268:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x02de A[Catch: all -> 0x0130, Exception -> 0x02bc, OutOfMemoryError -> 0x02bf, TryCatch #0 {all -> 0x0130, blocks: (B:83:0x0105, B:92:0x013e, B:95:0x0145, B:106:0x016f, B:109:0x01a1, B:117:0x01cc, B:119:0x01e0, B:121:0x01e7, B:120:0x01e3, B:135:0x0206, B:137:0x021d, B:139:0x0244, B:141:0x024b, B:140:0x0247, B:164:0x0284, B:166:0x0297, B:168:0x02a0, B:180:0x02e4, B:182:0x0300, B:184:0x0307, B:183:0x0303, B:176:0x02c2, B:178:0x02de, B:196:0x0325, B:202:0x0366, B:205:0x038f, B:209:0x03a3, B:213:0x03b0, B:214:0x03b6, B:216:0x03bc, B:218:0x03c3, B:219:0x03c7, B:227:0x03ec, B:231:0x0417, B:233:0x0422, B:234:0x0454, B:235:0x045f, B:237:0x0465, B:239:0x046c, B:240:0x0470, B:245:0x0489, B:252:0x049a, B:254:0x04c4, B:255:0x04d3, B:256:0x04de), top: B:268:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:182:0x0300 A[Catch: all -> 0x0130, Exception -> 0x02bc, OutOfMemoryError -> 0x02bf, TryCatch #0 {all -> 0x0130, blocks: (B:83:0x0105, B:92:0x013e, B:95:0x0145, B:106:0x016f, B:109:0x01a1, B:117:0x01cc, B:119:0x01e0, B:121:0x01e7, B:120:0x01e3, B:135:0x0206, B:137:0x021d, B:139:0x0244, B:141:0x024b, B:140:0x0247, B:164:0x0284, B:166:0x0297, B:168:0x02a0, B:180:0x02e4, B:182:0x0300, B:184:0x0307, B:183:0x0303, B:176:0x02c2, B:178:0x02de, B:196:0x0325, B:202:0x0366, B:205:0x038f, B:209:0x03a3, B:213:0x03b0, B:214:0x03b6, B:216:0x03bc, B:218:0x03c3, B:219:0x03c7, B:227:0x03ec, B:231:0x0417, B:233:0x0422, B:234:0x0454, B:235:0x045f, B:237:0x0465, B:239:0x046c, B:240:0x0470, B:245:0x0489, B:252:0x049a, B:254:0x04c4, B:255:0x04d3, B:256:0x04de), top: B:268:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x0303 A[Catch: all -> 0x0130, Exception -> 0x02bc, OutOfMemoryError -> 0x02bf, TryCatch #0 {all -> 0x0130, blocks: (B:83:0x0105, B:92:0x013e, B:95:0x0145, B:106:0x016f, B:109:0x01a1, B:117:0x01cc, B:119:0x01e0, B:121:0x01e7, B:120:0x01e3, B:135:0x0206, B:137:0x021d, B:139:0x0244, B:141:0x024b, B:140:0x0247, B:164:0x0284, B:166:0x0297, B:168:0x02a0, B:180:0x02e4, B:182:0x0300, B:184:0x0307, B:183:0x0303, B:176:0x02c2, B:178:0x02de, B:196:0x0325, B:202:0x0366, B:205:0x038f, B:209:0x03a3, B:213:0x03b0, B:214:0x03b6, B:216:0x03bc, B:218:0x03c3, B:219:0x03c7, B:227:0x03ec, B:231:0x0417, B:233:0x0422, B:234:0x0454, B:235:0x045f, B:237:0x0465, B:239:0x046c, B:240:0x0470, B:245:0x0489, B:252:0x049a, B:254:0x04c4, B:255:0x04d3, B:256:0x04de), top: B:268:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x0313  */
    /* JADX WARN: Code duplicated, block: B:197:0x035c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x035e  */
    /* JADX WARN: Code duplicated, block: B:221:0x03e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:246:0x048e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x0490  */
    /* JADX WARN: Code duplicated, block: B:262:0x04fd  */
    public static a5 L(int i4, bn0 bn0Var, boolean z2, bc1 bc1Var) {
        int iH;
        int i10;
        int i11;
        boolean z8;
        boolean z10;
        boolean z11;
        a5 a5Var;
        int i12;
        a5 u4Var;
        a5 d5Var;
        int i13;
        byte[] bArr;
        int iC0;
        String strI;
        String strConcat;
        int iD0;
        byte[] bArrCopyOfRange;
        int iK = bn0Var.K();
        int iK2 = bn0Var.K();
        int iK3 = bn0Var.K();
        int iK4 = i4 >= 3 ? bn0Var.K() : 0;
        if (i4 == 4) {
            iH = bn0Var.h();
            if (!z2) {
                iH = ((iH >> 24) << 21) | (iH & 255) | (((iH >> 8) & 255) << 7) | (((iH >> 16) & 255) << 14);
            }
        } else {
            iH = i4 == 3 ? bn0Var.h() : bn0Var.O();
        }
        int iL = i4 >= 3 ? bn0Var.L() : 0;
        if (iK == 0 && iK2 == 0 && iK3 == 0 && iK4 == 0 && iH == 0 && iL == 0) {
            bn0Var.E(bn0Var.f6619c);
            return null;
        }
        int iD = bn0Var.D() + iH;
        String str = "Id3Decoder";
        if (iD > bn0Var.f6619c) {
            yv0.A("Id3Decoder", "Frame size exceeds remaining tag data");
            bn0Var.E(bn0Var.f6619c);
            return null;
        }
        if (bc1Var != null) {
            bn0Var.E(iD);
            return null;
        }
        if (i4 == 3) {
            int i14 = iL & 64;
            i10 = (iL & 128) != 0 ? 1 : 0;
            z11 = false;
            z10 = i14 != 0;
            z8 = (iL & 32) != 0;
            i11 = i10;
        } else if (i4 == 4) {
            boolean z12 = (iL & 64) != 0;
            int i15 = (iL & 8) != 0 ? 1 : 0;
            z10 = (iL & 4) != 0;
            z11 = (iL & 2) != 0;
            i11 = iL & 1;
            int i16 = i15;
            z8 = z12;
            i10 = i16;
        } else {
            i10 = 0;
            i11 = 0;
            z8 = false;
            z10 = false;
            z11 = false;
        }
        if (i10 != 0 || z10) {
            yv0.A("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            bn0Var.E(iD);
            return null;
        }
        if (z8) {
            bn0Var.G(1);
            iH--;
        }
        if (i11 != 0) {
            bn0Var.G(4);
            iH -= 4;
        }
        if (z11) {
            iH = S(iH, bn0Var);
        }
        try {
            try {
                if (iK == 84 && iK2 == 88 && iK3 == 88 && (i4 == 2 || iK4 == 88)) {
                    if (iH <= 0) {
                        u4Var = null;
                    } else {
                        int iK5 = bn0Var.K();
                        int i17 = iH - 1;
                        byte[] bArr2 = new byte[i17];
                        bn0Var.H(bArr2, 0, i17);
                        int iB0 = b0(bArr2, 0, iK5);
                        u4Var = new f5("TXXX", new String(bArr2, 0, iB0, X(iK5)), O(bArr2, iK5, iB0 + d0(iK5)));
                    }
                    str = "Id3Decoder";
                } else {
                    if (iK == 84) {
                        String strZ = Z(i4, 84, iK2, iK3, iK4);
                        if (iH > 0) {
                            int iK6 = bn0Var.K();
                            int i18 = iH - 1;
                            byte[] bArr3 = new byte[i18];
                            bn0Var.H(bArr3, 0, i18);
                            u4Var = new f5(strZ, null, O(bArr3, iK6, 0));
                        }
                        str = "Id3Decoder";
                    } else {
                        if (iK == 87) {
                            if (iK2 != 88 || iK3 != 88 || (i4 != 2 && iK4 != 88)) {
                                i12 = 87;
                            } else if (iH > 0) {
                                int iK7 = bn0Var.K();
                                int i19 = iH - 1;
                                byte[] bArr4 = new byte[i19];
                                bn0Var.H(bArr4, 0, i19);
                                int iB1 = b0(bArr4, 0, iK7);
                                String str2 = new String(bArr4, 0, iB1, X(iK7));
                                int iD1 = iB1 + d0(iK7);
                                u4Var = new g5("WXXX", str2, e0(bArr4, iD1, c0(iD1, bArr4), StandardCharsets.ISO_8859_1));
                            }
                            str = "Id3Decoder";
                        } else {
                            i12 = iK;
                        }
                        if (i12 == 87) {
                            String strZ2 = Z(i4, 87, iK2, iK3, iK4);
                            byte[] bArr5 = new byte[iH];
                            bn0Var.H(bArr5, 0, iH);
                            u4Var = new g5(strZ2, null, new String(bArr5, 0, c0(0, bArr5), StandardCharsets.ISO_8859_1));
                        } else {
                            if (i12 == 80) {
                                if (iK2 == 82 && iK3 == 73 && iK4 == 86) {
                                    byte[] bArr6 = new byte[iH];
                                    bn0Var.H(bArr6, 0, iH);
                                    int iC1 = c0(0, bArr6);
                                    String str3 = new String(bArr6, 0, iC1, StandardCharsets.ISO_8859_1);
                                    int i20 = iC1 + 1;
                                    u4Var = new e5(str3, iH <= i20 ? zr0.f15761b : Arrays.copyOfRange(bArr6, i20, iH));
                                } else {
                                    i12 = 80;
                                }
                            }
                            try {
                                if (i12 != 71) {
                                    try {
                                        if (i4 == 2) {
                                            if (i12 != 80 && iK2 == 73 && iK3 == 67) {
                                                int iK8 = bn0Var.K();
                                                Charset charsetX = X(iK8);
                                                i13 = iH - 1;
                                                bArr = new byte[i13];
                                                bn0Var.H(bArr, 0, i13);
                                                if (i4 == 2) {
                                                    iK = iK;
                                                    strConcat = "image/".concat(String.valueOf(r41.i(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                    if ("image/jpg".equals(strConcat)) {
                                                        strConcat = "image/jpeg";
                                                    }
                                                    iC0 = 2;
                                                } else {
                                                    iK = iK;
                                                    iC0 = c0(0, bArr);
                                                    strI = r41.i(new String(bArr, 0, iC0, StandardCharsets.ISO_8859_1));
                                                    if (strI.indexOf(47) == -1) {
                                                        strConcat = "image/".concat(strI);
                                                    } else {
                                                        strConcat = strI;
                                                    }
                                                }
                                                int i21 = bArr[iC0 + 1] & 255;
                                                int i22 = iC0 + 2;
                                                int iB2 = b0(bArr, i22, iK8);
                                                String str4 = new String(bArr, i22, iB2 - i22, charsetX);
                                                iD0 = iB2 + d0(iK8);
                                                if (i13 <= iD0) {
                                                    bArrCopyOfRange = zr0.f15761b;
                                                } else {
                                                    bArrCopyOfRange = Arrays.copyOfRange(bArr, iD0, i13);
                                                }
                                                u4Var = new t4(strConcat, str4, i21, bArrCopyOfRange);
                                            } else {
                                                iK = iK;
                                                if (i12 == 67 || iK2 != 79 || iK3 != 77 || (iK4 != 77 && i4 != 2)) {
                                                    if (i12 != 67 && iK2 == 72 && iK3 == 65 && iK4 == 80) {
                                                        int iD2 = bn0Var.D();
                                                        int iC2 = c0(iD2, bn0Var.F());
                                                        String str5 = new String(bn0Var.F(), iD2, iC2 - iD2, StandardCharsets.ISO_8859_1);
                                                        bn0Var.E(iC2 + 1);
                                                        int iB = bn0Var.b();
                                                        int iB3 = bn0Var.b();
                                                        if (iB > iB3) {
                                                            u4Var = null;
                                                        } else {
                                                            long jP = bn0Var.P();
                                                            long j = jP == 4294967295L ? -1L : jP;
                                                            long jP2 = bn0Var.P();
                                                            long j10 = jP2 == 4294967295L ? -1L : jP2;
                                                            ArrayList arrayList = new ArrayList();
                                                            int i23 = iD2 + iH;
                                                            while (bn0Var.D() < i23) {
                                                                a5 a5VarL = L(i4, bn0Var, z2, null);
                                                                if (a5VarL != null) {
                                                                    arrayList.add(a5VarL);
                                                                }
                                                            }
                                                            d5Var = new v4(str5, iB, iB3, j, j10, (a5[]) arrayList.toArray(new a5[0]));
                                                        }
                                                    } else if (i12 != 67 && iK2 == 84 && iK3 == 79 && iK4 == 67) {
                                                        int iD3 = bn0Var.D();
                                                        int iC3 = c0(iD3, bn0Var.F());
                                                        String str6 = new String(bn0Var.F(), iD3, iC3 - iD3, StandardCharsets.ISO_8859_1);
                                                        bn0Var.E(iC3 + 1);
                                                        int iK9 = bn0Var.K();
                                                        boolean z13 = (iK9 & 2) != 0;
                                                        int i24 = iK9 & 1;
                                                        int iK10 = bn0Var.K();
                                                        String[] strArr = new String[iK10];
                                                        int i25 = 0;
                                                        while (i25 < iK10) {
                                                            int iD4 = bn0Var.D();
                                                            int iC4 = c0(iD4, bn0Var.F());
                                                            strArr[i25] = new String(bn0Var.F(), iD4, iC4 - iD4, StandardCharsets.ISO_8859_1);
                                                            bn0Var.E(iC4 + 1);
                                                            i25++;
                                                            iD3 = iD3;
                                                            iK10 = iK10;
                                                            str6 = str6;
                                                        }
                                                        int i26 = iD3;
                                                        String str7 = str6;
                                                        ArrayList arrayList2 = new ArrayList();
                                                        int i27 = i26 + iH;
                                                        while (bn0Var.D() < i27) {
                                                            a5 a5VarL2 = L(i4, bn0Var, z2, null);
                                                            if (a5VarL2 != null) {
                                                                arrayList2.add(a5VarL2);
                                                            }
                                                        }
                                                        d5Var = new w4(str7, z13, 1 == i24, strArr, (a5[]) arrayList2.toArray(new a5[0]));
                                                    } else if (i12 != 77 && iK2 == 76 && iK3 == 76 && iK4 == 84) {
                                                        int iL2 = bn0Var.L();
                                                        int iO = bn0Var.O();
                                                        int iO2 = bn0Var.O();
                                                        int iK11 = bn0Var.K();
                                                        int iK12 = bn0Var.K();
                                                        gl0 gl0Var = new gl0();
                                                        gl0Var.a(bn0Var);
                                                        int i28 = ((iH - 10) * 8) / (iK11 + iK12);
                                                        int[] iArr = new int[i28];
                                                        int[] iArr2 = new int[i28];
                                                        for (int i29 = 0; i29 < i28; i29++) {
                                                            int iH2 = gl0Var.h(iK11);
                                                            int iH3 = gl0Var.h(iK12);
                                                            iArr[i29] = iH2;
                                                            iArr2[i29] = iH3;
                                                        }
                                                        d5Var = new d5(iL2, iO, iO2, iArr, iArr2);
                                                    } else {
                                                        String strZ3 = Z(i4, i12, iK2, iK3, iK4);
                                                        byte[] bArr7 = new byte[iH];
                                                        bn0Var.H(bArr7, 0, iH);
                                                        u4Var = new u4(strZ3, bArr7);
                                                    }
                                                    u4Var = d5Var;
                                                } else if (iH < 4) {
                                                    u4Var = null;
                                                } else {
                                                    int iK13 = bn0Var.K();
                                                    Charset charsetX2 = X(iK13);
                                                    byte[] bArr8 = new byte[3];
                                                    bn0Var.H(bArr8, 0, 3);
                                                    String str8 = new String(bArr8, 0, 3);
                                                    int i30 = iH - 4;
                                                    byte[] bArr9 = new byte[i30];
                                                    bn0Var.H(bArr9, 0, i30);
                                                    int iB4 = b0(bArr9, 0, iK13);
                                                    String str9 = new String(bArr9, 0, iB4, charsetX2);
                                                    int iD5 = iB4 + d0(iK13);
                                                    u4Var = new y4(str8, str9, e0(bArr9, iD5, b0(bArr9, iD5, iK13), charsetX2));
                                                }
                                            }
                                        } else if (i12 != 65 && iK2 == 80 && iK3 == 73 && iK4 == 67) {
                                            int iK14 = bn0Var.K();
                                            Charset charsetX3 = X(iK14);
                                            i13 = iH - 1;
                                            bArr = new byte[i13];
                                            bn0Var.H(bArr, 0, i13);
                                            if (i4 == 2) {
                                                iK = iK;
                                                strConcat = "image/".concat(String.valueOf(r41.i(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                if ("image/jpg".equals(strConcat)) {
                                                    strConcat = "image/jpeg";
                                                }
                                                iC0 = 2;
                                            } else {
                                                iK = iK;
                                                iC0 = c0(0, bArr);
                                                strI = r41.i(new String(bArr, 0, iC0, StandardCharsets.ISO_8859_1));
                                                if (strI.indexOf(47) == -1) {
                                                    strConcat = "image/".concat(strI);
                                                } else {
                                                    strConcat = strI;
                                                }
                                            }
                                            int i210 = bArr[iC0 + 1] & 255;
                                            int i211 = iC0 + 2;
                                            int iB5 = b0(bArr, i211, iK14);
                                            String str10 = new String(bArr, i211, iB5 - i211, charsetX3);
                                            iD0 = iB5 + d0(iK14);
                                            if (i13 <= iD0) {
                                                bArrCopyOfRange = zr0.f15761b;
                                            } else {
                                                bArrCopyOfRange = Arrays.copyOfRange(bArr, iD0, i13);
                                            }
                                            u4Var = new t4(strConcat, str10, i210, bArrCopyOfRange);
                                        } else {
                                            iK = iK;
                                            if (i12 == 67) {
                                                if (i12 != 67) {
                                                    if (i12 != 67) {
                                                        if (i12 != 77) {
                                                        }
                                                        String strZ4 = Z(i4, i12, iK2, iK3, iK4);
                                                        byte[] bArr10 = new byte[iH];
                                                        bn0Var.H(bArr10, 0, iH);
                                                        u4Var = new u4(strZ4, bArr10);
                                                    } else {
                                                        if (i12 != 77) {
                                                        }
                                                        String strZ5 = Z(i4, i12, iK2, iK3, iK4);
                                                        byte[] bArr11 = new byte[iH];
                                                        bn0Var.H(bArr11, 0, iH);
                                                        u4Var = new u4(strZ5, bArr11);
                                                    }
                                                } else if (i12 != 67) {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ6 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr12 = new byte[iH];
                                                    bn0Var.H(bArr12, 0, iH);
                                                    u4Var = new u4(strZ6, bArr12);
                                                } else {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ7 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr13 = new byte[iH];
                                                    bn0Var.H(bArr13, 0, iH);
                                                    u4Var = new u4(strZ7, bArr13);
                                                }
                                            } else if (i12 != 67) {
                                                if (i12 != 67) {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ8 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr14 = new byte[iH];
                                                    bn0Var.H(bArr14, 0, iH);
                                                    u4Var = new u4(strZ8, bArr14);
                                                } else {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ9 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr15 = new byte[iH];
                                                    bn0Var.H(bArr15, 0, iH);
                                                    u4Var = new u4(strZ9, bArr15);
                                                }
                                            } else if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ10 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr16 = new byte[iH];
                                                bn0Var.H(bArr16, 0, iH);
                                                u4Var = new u4(strZ10, bArr16);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ11 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr17 = new byte[iH];
                                                bn0Var.H(bArr17, 0, iH);
                                                u4Var = new u4(strZ11, bArr17);
                                            }
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        bn0Var.E(iD);
                                        a5Var = null;
                                    } catch (OutOfMemoryError e11) {
                                        e = e11;
                                        bn0Var.E(iD);
                                        a5Var = null;
                                    }
                                } else if (iK2 != 69 || iK3 != 79) {
                                    i12 = 71;
                                    if (i4 == 2) {
                                        if (i12 != 80) {
                                        }
                                        iK = iK;
                                        if (i12 == 67) {
                                            if (i12 != 67) {
                                                if (i12 != 67) {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ12 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr18 = new byte[iH];
                                                    bn0Var.H(bArr18, 0, iH);
                                                    u4Var = new u4(strZ12, bArr18);
                                                } else {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ13 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr19 = new byte[iH];
                                                    bn0Var.H(bArr19, 0, iH);
                                                    u4Var = new u4(strZ13, bArr19);
                                                }
                                            } else if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ14 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr110 = new byte[iH];
                                                bn0Var.H(bArr110, 0, iH);
                                                u4Var = new u4(strZ14, bArr110);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ15 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr111 = new byte[iH];
                                                bn0Var.H(bArr111, 0, iH);
                                                u4Var = new u4(strZ15, bArr111);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ16 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr112 = new byte[iH];
                                                bn0Var.H(bArr112, 0, iH);
                                                u4Var = new u4(strZ16, bArr112);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ17 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr113 = new byte[iH];
                                                bn0Var.H(bArr113, 0, iH);
                                                u4Var = new u4(strZ17, bArr113);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 77) {
                                            }
                                            String strZ18 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr114 = new byte[iH];
                                            bn0Var.H(bArr114, 0, iH);
                                            u4Var = new u4(strZ18, bArr114);
                                        } else {
                                            if (i12 != 77) {
                                            }
                                            String strZ19 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr115 = new byte[iH];
                                            bn0Var.H(bArr115, 0, iH);
                                            u4Var = new u4(strZ19, bArr115);
                                        }
                                    } else {
                                        if (i12 != 65) {
                                        }
                                        iK = iK;
                                        if (i12 == 67) {
                                            if (i12 != 67) {
                                                if (i12 != 67) {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ110 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr116 = new byte[iH];
                                                    bn0Var.H(bArr116, 0, iH);
                                                    u4Var = new u4(strZ110, bArr116);
                                                } else {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ111 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr117 = new byte[iH];
                                                    bn0Var.H(bArr117, 0, iH);
                                                    u4Var = new u4(strZ111, bArr117);
                                                }
                                            } else if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ112 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr118 = new byte[iH];
                                                bn0Var.H(bArr118, 0, iH);
                                                u4Var = new u4(strZ112, bArr118);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ113 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr119 = new byte[iH];
                                                bn0Var.H(bArr119, 0, iH);
                                                u4Var = new u4(strZ113, bArr119);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ114 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr1110 = new byte[iH];
                                                bn0Var.H(bArr1110, 0, iH);
                                                u4Var = new u4(strZ114, bArr1110);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ115 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr1111 = new byte[iH];
                                                bn0Var.H(bArr1111, 0, iH);
                                                u4Var = new u4(strZ115, bArr1111);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 77) {
                                            }
                                            String strZ116 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr1112 = new byte[iH];
                                            bn0Var.H(bArr1112, 0, iH);
                                            u4Var = new u4(strZ116, bArr1112);
                                        } else {
                                            if (i12 != 77) {
                                            }
                                            String strZ117 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr1113 = new byte[iH];
                                            bn0Var.H(bArr1113, 0, iH);
                                            u4Var = new u4(strZ117, bArr1113);
                                        }
                                    }
                                } else if (iK4 == 66 || i4 == 2) {
                                    try {
                                        int iK15 = bn0Var.K();
                                        Charset charsetX4 = X(iK15);
                                        int i31 = iH - 1;
                                        byte[] bArr20 = new byte[i31];
                                        bn0Var.H(bArr20, 0, i31);
                                        int iC5 = c0(0, bArr20);
                                        str = "Id3Decoder";
                                        String strH = ea.h(new String(bArr20, 0, iC5, StandardCharsets.ISO_8859_1));
                                        int i32 = iC5 + 1;
                                        int iB6 = b0(bArr20, i32, iK15);
                                        String strE0 = e0(bArr20, i32, iB6, charsetX4);
                                        int iD6 = iB6 + d0(iK15);
                                        int iB7 = b0(bArr20, iD6, iK15);
                                        String strE1 = e0(bArr20, iD6, iB7, charsetX4);
                                        int iD7 = iB7 + d0(iK15);
                                        iK = iK;
                                        u4Var = new z4(strH, strE0, strE1, i31 <= iD7 ? zr0.f15761b : Arrays.copyOfRange(bArr20, iD7, i31));
                                    } catch (Exception e12) {
                                        e = e12;
                                        str = "Id3Decoder";
                                        bn0Var.E(iD);
                                        a5Var = null;
                                    } catch (OutOfMemoryError e13) {
                                        e = e13;
                                        str = "Id3Decoder";
                                        bn0Var.E(iD);
                                        a5Var = null;
                                    }
                                } else {
                                    i12 = 71;
                                    if (i4 == 2) {
                                        if (i12 != 80) {
                                        }
                                        iK = iK;
                                        if (i12 == 67) {
                                            if (i12 != 67) {
                                                if (i12 != 67) {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ118 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr1114 = new byte[iH];
                                                    bn0Var.H(bArr1114, 0, iH);
                                                    u4Var = new u4(strZ118, bArr1114);
                                                } else {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ119 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr1115 = new byte[iH];
                                                    bn0Var.H(bArr1115, 0, iH);
                                                    u4Var = new u4(strZ119, bArr1115);
                                                }
                                            } else if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ1110 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr1116 = new byte[iH];
                                                bn0Var.H(bArr1116, 0, iH);
                                                u4Var = new u4(strZ1110, bArr1116);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ1111 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr1117 = new byte[iH];
                                                bn0Var.H(bArr1117, 0, iH);
                                                u4Var = new u4(strZ1111, bArr1117);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ1112 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr1118 = new byte[iH];
                                                bn0Var.H(bArr1118, 0, iH);
                                                u4Var = new u4(strZ1112, bArr1118);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ1113 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr1119 = new byte[iH];
                                                bn0Var.H(bArr1119, 0, iH);
                                                u4Var = new u4(strZ1113, bArr1119);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 77) {
                                            }
                                            String strZ1114 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr11110 = new byte[iH];
                                            bn0Var.H(bArr11110, 0, iH);
                                            u4Var = new u4(strZ1114, bArr11110);
                                        } else {
                                            if (i12 != 77) {
                                            }
                                            String strZ1115 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr11111 = new byte[iH];
                                            bn0Var.H(bArr11111, 0, iH);
                                            u4Var = new u4(strZ1115, bArr11111);
                                        }
                                    } else {
                                        if (i12 != 65) {
                                        }
                                        iK = iK;
                                        if (i12 == 67) {
                                            if (i12 != 67) {
                                                if (i12 != 67) {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ1116 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr11112 = new byte[iH];
                                                    bn0Var.H(bArr11112, 0, iH);
                                                    u4Var = new u4(strZ1116, bArr11112);
                                                } else {
                                                    if (i12 != 77) {
                                                    }
                                                    String strZ1117 = Z(i4, i12, iK2, iK3, iK4);
                                                    byte[] bArr11113 = new byte[iH];
                                                    bn0Var.H(bArr11113, 0, iH);
                                                    u4Var = new u4(strZ1117, bArr11113);
                                                }
                                            } else if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ1118 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr11114 = new byte[iH];
                                                bn0Var.H(bArr11114, 0, iH);
                                                u4Var = new u4(strZ1118, bArr11114);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ1119 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr11115 = new byte[iH];
                                                bn0Var.H(bArr11115, 0, iH);
                                                u4Var = new u4(strZ1119, bArr11115);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 67) {
                                                if (i12 != 77) {
                                                }
                                                String strZ11110 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr11116 = new byte[iH];
                                                bn0Var.H(bArr11116, 0, iH);
                                                u4Var = new u4(strZ11110, bArr11116);
                                            } else {
                                                if (i12 != 77) {
                                                }
                                                String strZ11111 = Z(i4, i12, iK2, iK3, iK4);
                                                byte[] bArr11117 = new byte[iH];
                                                bn0Var.H(bArr11117, 0, iH);
                                                u4Var = new u4(strZ11111, bArr11117);
                                            }
                                        } else if (i12 != 67) {
                                            if (i12 != 77) {
                                            }
                                            String strZ11112 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr11118 = new byte[iH];
                                            bn0Var.H(bArr11118, 0, iH);
                                            u4Var = new u4(strZ11112, bArr11118);
                                        } else {
                                            if (i12 != 77) {
                                            }
                                            String strZ11113 = Z(i4, i12, iK2, iK3, iK4);
                                            byte[] bArr11119 = new byte[iH];
                                            bn0Var.H(bArr11119, 0, iH);
                                            u4Var = new u4(strZ11113, bArr11119);
                                        }
                                    }
                                }
                            } catch (Exception e14) {
                                e = e14;
                            } catch (OutOfMemoryError e15) {
                                e = e15;
                            }
                        }
                        str = "Id3Decoder";
                    }
                    u4Var = null;
                    str = "Id3Decoder";
                }
                bn0Var.E(iD);
                a5Var = u4Var;
                e = null;
            } catch (Throwable th2) {
                bn0Var.E(iD);
                throw th2;
            }
        } catch (Exception e16) {
            e = e16;
            str = "Id3Decoder";
            bn0Var.E(iD);
            a5Var = null;
            if (a5Var == null) {
                String strZ20 = Z(i4, iK, iK2, iK3, iK4);
                StringBuilder sb2 = new StringBuilder(strZ20.length() + 39 + String.valueOf(iH).length());
                sb2.append("Failed to decode frame: id=");
                sb2.append(strZ20);
                sb2.append(", frameSize=");
                sb2.append(iH);
                yv0.E(str, sb2.toString(), e);
            }
            return a5Var;
        } catch (OutOfMemoryError e17) {
            e = e17;
            str = "Id3Decoder";
            bn0Var.E(iD);
            a5Var = null;
            if (a5Var == null) {
                String strZ21 = Z(i4, iK, iK2, iK3, iK4);
                StringBuilder sb3 = new StringBuilder(strZ21.length() + 39 + String.valueOf(iH).length());
                sb3.append("Failed to decode frame: id=");
                sb3.append(strZ21);
                sb3.append(", frameSize=");
                sb3.append(iH);
                yv0.E(str, sb3.toString(), e);
            }
            return a5Var;
        }
        if (a5Var == null) {
            String strZ22 = Z(i4, iK, iK2, iK3, iK4);
            StringBuilder sb4 = new StringBuilder(strZ22.length() + 39 + String.valueOf(iH).length());
            sb4.append("Failed to decode frame: id=");
            sb4.append(strZ22);
            sb4.append(", frameSize=");
            sb4.append(iH);
            yv0.E(str, sb4.toString(), e);
        }
        return a5Var;
    }

    public static void M(long[] jArr) {
        jArr[10] = 0;
        int i4 = 0;
        while (i4 < 10) {
            long j = jArr[i4];
            long j10 = j / 67108864;
            jArr[i4] = j - (j10 << 26);
            int i10 = i4 + 1;
            long j11 = jArr[i10] + j10;
            jArr[i10] = j11;
            long j12 = j11 / 33554432;
            jArr[i10] = j11 - (j12 << 25);
            i4 += 2;
            jArr[i4] = jArr[i4] + j12;
        }
        long j13 = jArr[0];
        long j14 = jArr[10];
        long j15 = j13 + (j14 << 4);
        jArr[0] = j15;
        long j16 = j14 + j14 + j15;
        jArr[0] = j16;
        long j17 = j16 + j14;
        jArr[0] = j17;
        jArr[10] = 0;
        long j18 = j17 / 67108864;
        jArr[0] = j17 - (j18 << 26);
        jArr[1] = jArr[1] + j18;
    }

    public static boolean N(Set set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static r71 O(byte[] bArr, int i4, int i10) {
        if (i10 >= bArr.length) {
            return v61.j("");
        }
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int iB0 = b0(bArr, i10, i4);
        int i11 = 0;
        while (i10 < iB0) {
            String str = new String(bArr, i10, iB0 - i10, X(i4));
            int length = objArrCopyOf.length;
            int i12 = i11 + 1;
            int iD = p61.d(length, i12);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i11] = str;
            i10 = d0(i4) + iB0;
            iB0 = b0(bArr, i10, i4);
            i11 = i12;
        }
        r71 r71VarP = v61.p(objArrCopyOf, i11);
        return r71VarP.isEmpty() ? v61.j("") : r71VarP;
    }

    public static void P(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr2[0];
        long j10 = jArr3[0];
        long j11 = j * j10;
        long j12 = jArr3[1];
        long j13 = jArr2[1];
        long j14 = (j13 * j10) + (j * j12);
        long j15 = jArr3[2];
        long j16 = jArr2[2];
        long j17 = ((j13 + j13) * j12) + (j * j15) + (j16 * j10);
        long j18 = jArr3[3];
        long j19 = jArr2[3];
        long j20 = (j13 * j15) + (j16 * j12) + (j * j18) + (j19 * j10);
        long j21 = jArr3[4];
        long j22 = jArr2[4];
        long j23 = (j13 * j18) + (j19 * j12);
        long j24 = j23 + j23 + (j16 * j15) + (j * j21) + (j22 * j10);
        long j25 = jArr3[5];
        long j26 = jArr2[5];
        long j27 = (j16 * j18) + (j19 * j15) + (j13 * j21) + (j22 * j12) + (j * j25) + (j26 * j10);
        long j28 = jArr3[6];
        long j29 = jArr2[6];
        long j30 = (j19 * j18) + (j13 * j25) + (j26 * j12);
        long j31 = j30 + j30 + (j16 * j21) + (j22 * j15) + (j * j28) + (j29 * j10);
        long j32 = jArr3[7];
        long j33 = jArr2[7];
        long j34 = (j19 * j21) + (j22 * j18) + (j16 * j25) + (j26 * j15) + (j13 * j28) + (j29 * j12) + (j * j32) + (j33 * j10);
        long j35 = jArr3[8];
        long j36 = jArr2[8];
        long j37 = (j19 * j25) + (j26 * j18) + (j13 * j32) + (j33 * j12);
        long j38 = j37 + j37 + (j22 * j21) + (j16 * j28) + (j29 * j15) + (j * j35) + (j36 * j10);
        long j39 = jArr3[9];
        long j40 = jArr2[9];
        long j41 = (j22 * j25) + (j26 * j21) + (j19 * j28) + (j29 * j18) + (j16 * j32) + (j33 * j15) + (j13 * j35) + (j36 * j12) + (j * j39) + (j10 * j40);
        long j42 = (j26 * j25) + (j19 * j32) + (j33 * j18) + (j13 * j39) + (j12 * j40);
        long j43 = (j26 * j32) + (j33 * j25) + (j19 * j39) + (j18 * j40);
        long j44 = (j33 * j32) + (j26 * j39) + (j25 * j40);
        long j45 = (j33 * j35) + (j36 * j32) + (j29 * j39) + (j28 * j40);
        long j46 = (j32 * j40) + (j33 * j39);
        I(new long[]{j11, j14, j17, j20, j24, j27, j31, j34, j38, j41, j42 + j42 + (j22 * j28) + (j29 * j21) + (j16 * j35) + (j36 * j15), (j26 * j28) + (j29 * j25) + (j22 * j32) + (j33 * j21) + (j19 * j35) + (j36 * j18) + (j16 * j39) + (j15 * j40), j43 + j43 + (j29 * j28) + (j22 * j35) + (j36 * j21), (j29 * j32) + (j33 * j28) + (j26 * j35) + (j36 * j25) + (j22 * j39) + (j21 * j40), j44 + j44 + (j29 * j35) + (j36 * j28), j45, j46 + j46 + (j36 * j35), (j35 * j40) + (j36 * j39), (j40 + j40) * j39}, jArr);
    }

    public static boolean Q(File file) {
        boolean z2;
        if (!file.exists()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            z2 = true;
            for (int i4 = 0; i4 < fileArrListFiles.length; i4++) {
                File file2 = fileArrListFiles[i4];
                z2 = file2 != null && Q(file2) && z2;
            }
        } else {
            z2 = true;
        }
        return file.delete() && z2;
    }

    public static int[] R(AbstractCollection abstractCollection) {
        if (abstractCollection instanceof u81) {
            u81 u81Var = (u81) abstractCollection;
            return Arrays.copyOfRange(u81Var.f13507a, u81Var.f13508b, u81Var.f13509c);
        }
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            Object obj = array[i4];
            obj.getClass();
            iArr[i4] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static int S(int i4, bn0 bn0Var) {
        byte[] bArr = bn0Var.f6617a;
        int i10 = bn0Var.f6618b;
        int i11 = i10;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= i10 + i4) {
                return i4;
            }
            if ((bArr[i11] & 255) == 255 && bArr[i12] == 0) {
                System.arraycopy(bArr, i11 + 2, bArr, i12, (i4 - (i11 - i10)) - 2);
                i4--;
            }
            i11 = i12;
        }
    }

    public static List T(int... iArr) {
        int length = iArr.length;
        return length == 0 ? Collections.EMPTY_LIST : new u81(0, length, iArr);
    }

    public static void U(long[] jArr, long[] jArr2) {
        long j = jArr2[0];
        long j10 = j * j;
        long j11 = jArr2[1];
        long j12 = (j + j) * j11;
        long j13 = jArr2[2];
        long j14 = (j * j13) + (j11 * j11);
        long j15 = jArr2[3];
        long j16 = (j * j15) + (j11 * j13);
        long j17 = jArr2[4];
        long j18 = (j13 * j13) + (j11 * 4 * j15) + ((j + j) * j17);
        long j19 = jArr2[5];
        long j20 = (j13 * j15) + (j11 * j17) + (j * j19);
        long j21 = jArr2[6];
        long j22 = (j15 * j15) + (j13 * j17) + (j * j21) + ((j11 + j11) * j19);
        long j23 = jArr2[7];
        long j24 = (j15 * j17) + (j13 * j19) + (j11 * j21) + (j * j23);
        long j25 = jArr2[8];
        long j26 = (j15 * j19) + (j11 * j23);
        long j27 = j26 + j26 + (j13 * j21) + (j * j25);
        long j28 = j27 + j27 + (j17 * j17);
        long j29 = jArr2[9];
        long j30 = (j17 * j19) + (j15 * j21) + (j13 * j23) + (j11 * j25) + (j * j29);
        long j31 = (j11 * j29) + (j15 * j23);
        long j32 = j31 + j31 + (j19 * j19) + (j17 * j21) + (j13 * j25);
        long j33 = (j19 * j21) + (j17 * j23) + (j15 * j25) + (j13 * j29);
        long j34 = (j15 * j29) + (j19 * j23);
        long j35 = j34 + j34 + (j17 * j25);
        long j36 = j35 + j35 + (j21 * j21);
        long j37 = (j21 * j23) + (j19 * j25) + (j17 * j29);
        long j38 = (j23 * j23) + (j21 * j25) + ((j19 + j19) * j29);
        long j39 = (j21 * j29) + (j23 * j25);
        I(new long[]{j10, j12, j14 + j14, j16 + j16, j18, j20 + j20, j22 + j22, j24 + j24, j28, j30 + j30, j32 + j32, j33 + j33, j36, j37 + j37, j38 + j38, j39 + j39, (j23 * 4 * j29) + (j25 * j25), (j25 + j25) * j29, (j29 + j29) * j29}, jArr);
    }

    public static boolean V(c81 c81Var, Collection collection) {
        collection.getClass();
        if (collection instanceof o71) {
            collection = ((o71) collection).zza();
        }
        boolean zRemove = false;
        if (!(collection instanceof Set) || collection.size() <= c81Var.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                zRemove |= c81Var.remove(it.next());
            }
            return zRemove;
        }
        Iterator<E> it2 = c81Var.iterator();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                zRemove = true;
            }
        }
        return zRemove;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    public static Integer W(String str) {
        byte b10;
        Long lValueOf;
        byte b11;
        str.getClass();
        if (!str.isEmpty()) {
            char cCharAt = str.charAt(0);
            int i4 = cCharAt == '-' ? 1 : 0;
            if (i4 != str.length()) {
                int i10 = i4 + 1;
                char cCharAt2 = str.charAt(i4);
                if (cCharAt2 < 128) {
                    b10 = v81.f13827a[cCharAt2];
                } else {
                    byte[] bArr = v81.f13827a;
                    b10 = -1;
                }
                if (b10 >= 0 && b10 < 10) {
                    long j = -b10;
                    while (true) {
                        if (i10 >= str.length()) {
                            if (cCharAt != '-') {
                                if (j != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j);
                            break;
                        }
                        int i11 = i10 + 1;
                        char cCharAt3 = str.charAt(i10);
                        if (cCharAt3 < 128) {
                            b11 = v81.f13827a[cCharAt3];
                        } else {
                            byte[] bArr2 = v81.f13827a;
                            b11 = -1;
                        }
                        if (b11 >= 0 && b11 < 10 && j >= -922337203685477580L) {
                            long j10 = j * 10;
                            long j11 = b11;
                            if (j10 >= Long.MIN_VALUE + j11) {
                                j = j10 - j11;
                                i10 = i11;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static Charset X(int i4) {
        if (i4 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i4 != 2) {
            return i4 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static long[] Y(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i4 = 0; i4 < 10; i4++) {
            int i10 = H[i4];
            int i11 = bArr[i10] & 255;
            int i12 = bArr[i10 + 1] & 255;
            long j = ((long) i11) | (((long) i12) << 8);
            jArr[i4] = (((j | (((long) (bArr[i10 + 2] & 255)) << 16)) | (((long) (bArr[i10 + 3] & 255)) << 24)) >> I[i4]) & ((long) J[i4 & 1]);
        }
        return jArr;
    }

    public static String Z(int i4, int i10, int i11, int i12, int i13) {
        return i4 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
    }

    public static byte[] a0(long[] jArr) {
        long j;
        int[] iArr;
        int i4;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            j = 19;
            iArr = K;
            if (i11 >= 2) {
                break;
            }
            int i12 = 0;
            while (i12 < 9) {
                long j10 = jArrCopyOf[i12];
                int i13 = iArr[i12 & 1];
                int i14 = -((int) (((j10 >> 31) & j10) >> i13));
                jArrCopyOf[i12] = j10 + ((long) (i14 << i13));
                i12++;
                jArrCopyOf[i12] = jArrCopyOf[i12] - ((long) i14);
            }
            long j11 = jArrCopyOf[9];
            int i15 = -((int) (((j11 >> 31) & j11) >> 25));
            jArrCopyOf[9] = j11 + ((long) (i15 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i15) * 19);
            i11++;
        }
        long j12 = jArrCopyOf[0];
        int i16 = -((int) (((j12 >> 31) & j12) >> 26));
        jArrCopyOf[0] = j12 + ((long) (i16 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i16);
        int i17 = 0;
        while (true) {
            iArr2 = J;
            if (i17 >= 2) {
                break;
            }
            int i18 = i10;
            while (i18 < 9) {
                long j13 = jArrCopyOf[i18];
                int i19 = i18 & 1;
                int i20 = i10;
                long j14 = j13 >> iArr[i19];
                jArrCopyOf[i18] = ((long) iArr2[i19]) & j13;
                i18++;
                jArrCopyOf[i18] = jArrCopyOf[i18] + ((long) ((int) j14));
                i10 = i20;
                i17 = i17;
                j = j;
            }
            i17++;
        }
        int i21 = i10;
        long j15 = jArrCopyOf[9];
        jArrCopyOf[9] = j15 & 33554431;
        long j16 = (((long) ((int) (j15 >> 25))) * j) + jArrCopyOf[i21];
        jArrCopyOf[i21] = j16;
        int i22 = ~((((int) j16) - 67108845) >> 31);
        for (int i23 = 1; i23 < 10; i23++) {
            int i24 = ~(((int) jArrCopyOf[i23]) ^ iArr2[i23 & 1]);
            int i25 = i24 & (i24 << 16);
            int i26 = i25 & (i25 << 8);
            int i27 = i26 & (i26 << 4);
            int i28 = i27 & (i27 << 2);
            i22 &= (i28 & (i28 + i28)) >> 31;
        }
        jArrCopyOf[i21] = jArrCopyOf[i21] - ((long) (67108845 & i22));
        long j17 = 33554431 & i22;
        jArrCopyOf[1] = jArrCopyOf[1] - j17;
        for (i4 = 2; i4 < 10; i4 += 2) {
            jArrCopyOf[i4] = jArrCopyOf[i4] - ((long) (67108863 & i22));
            int i29 = i4 + 1;
            jArrCopyOf[i29] = jArrCopyOf[i29] - j17;
        }
        for (int i30 = i21; i30 < 10; i30++) {
            jArrCopyOf[i30] = jArrCopyOf[i30] << I[i30];
        }
        byte[] bArr = new byte[32];
        for (int i31 = i21; i31 < 10; i31++) {
            int i32 = H[i31];
            long j18 = bArr[i32];
            long j19 = jArrCopyOf[i31];
            bArr[i32] = (byte) (j18 | (j19 & 255));
            int i33 = i32 + 1;
            bArr[i33] = (byte) (((long) bArr[i33]) | ((j19 >> 8) & 255));
            int i34 = i32 + 2;
            bArr[i34] = (byte) (((long) bArr[i34]) | ((j19 >> 16) & 255));
            int i35 = i32 + 3;
            bArr[i35] = (byte) (((long) bArr[i35]) | ((j19 >> 24) & 255));
        }
        return bArr;
    }

    public static int b0(byte[] bArr, int i4, int i10) {
        int iC0 = c0(i4, bArr);
        if (i10 == 0 || i10 == 3) {
            return iC0;
        }
        while (true) {
            int length = bArr.length;
            if (iC0 >= length - 1) {
                return length;
            }
            int i11 = iC0 + 1;
            if ((iC0 - i4) % 2 == 0 && bArr[i11] == 0) {
                return iC0;
            }
            iC0 = c0(i11, bArr);
        }
    }

    public static int c0(int i4, byte[] bArr) {
        while (true) {
            int length = bArr.length;
            if (i4 >= length) {
                return length;
            }
            if (bArr[i4] == 0) {
                return i4;
            }
            i4++;
        }
    }

    public static int d0(int i4) {
        return (i4 == 0 || i4 == 3) ? 1 : 2;
    }

    public static String e0(byte[] bArr, int i4, int i10, Charset charset) {
        return (i10 <= i4 || i10 > bArr.length) ? "" : new String(bArr, i4, i10 - i4, charset);
    }

    public static int f(int i4) {
        if (i4 == 0) {
            return 2;
        }
        if (i4 == 1) {
            return 3;
        }
        if (i4 == 2) {
            return 4;
        }
        if (i4 == 3) {
            return 5;
        }
        if (i4 != 4) {
            return i4 != 5 ? 0 : 7;
        }
        return 6;
    }

    public static int g(long j) {
        int i4 = (int) j;
        iz.G(j, "Out of range: %s", ((long) i4) == j);
        return i4;
    }

    public static int h(String str) {
        int i4;
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i4 = length & (-4);
            if (i11 >= i4) {
                break;
            }
            int i13 = ((bytes[i11] & 255) | ((bytes[i11 + 1] & 255) << 8) | ((bytes[i11 + 2] & 255) << 16) | (bytes[i11 + 3] << 24)) * (-862048943);
            int i14 = i12 ^ (((i13 >>> 17) | (i13 << 15)) * 461845907);
            i12 = (((i14 >>> 19) | (i14 << 13)) * 5) - 430675100;
            i11 += 4;
        }
        int i15 = length & 3;
        if (i15 == 1) {
            int i16 = ((bytes[i4] & 255) | i10) * (-862048943);
            i12 ^= ((i16 >>> 17) | (i16 << 15)) * 461845907;
        } else {
            if (i15 != 2) {
                i10 = i15 == 3 ? (bytes[i4 + 2] & 255) << 16 : 0;
            }
            i10 |= (bytes[i4 + 1] & 255) << 8;
            int i17 = ((bytes[i4] & 255) | i10) * (-862048943);
            i12 ^= ((i17 >>> 17) | (i17 << 15)) * 461845907;
        }
        int i18 = i12 ^ length;
        int i19 = (i18 ^ (i18 >>> 16)) * (-2048144789);
        int i20 = (i19 ^ (i19 >>> 13)) * (-1028477387);
        return i20 ^ (i20 >>> 16);
    }

    public static ya i(fb fbVar) {
        long j;
        boolean z2;
        long j10;
        long j11;
        long j12;
        long j13;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = fbVar.f7951c;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jV = str != null ? v(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i4 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(",", 0);
            z2 = false;
            j10 = 0;
            j11 = 0;
            while (i4 < strArrSplit.length) {
                String strTrim = strArrSplit[i4].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j11 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j10 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z2 = true;
                }
                i4++;
            }
            j = 0;
            i4 = 1;
        } else {
            j = 0;
            z2 = false;
            j10 = 0;
            j11 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jV2 = str3 != null ? v(str3) : j;
        String str4 = (String) map.get("Last-Modified");
        long jV3 = str4 != null ? v(str4) : j;
        String str5 = (String) map.get("ETag");
        if (i4 != 0) {
            long j14 = (j11 * 1000) + jCurrentTimeMillis;
            j13 = z2 ? j14 : (j10 * 1000) + j14;
            j12 = j14;
        } else {
            j12 = (jV <= j || jV2 < jV) ? j : (jV2 - jV) + jCurrentTimeMillis;
            j13 = j12;
        }
        ya yaVar = new ya();
        yaVar.f14804a = fbVar.f7950b;
        yaVar.f14805b = str5;
        yaVar.f14809f = j12;
        yaVar.f14808e = j13;
        yaVar.f14806c = jV;
        yaVar.f14807d = jV3;
        yaVar.f14810g = map;
        yaVar.f14811h = fbVar.f7952d;
        return yaVar;
    }

    public static z71 j(Set set, b71 b71Var) {
        iz.Q(set, "set1");
        iz.Q(b71Var, "set2");
        return new z71(set, b71Var);
    }

    public static File k(File file, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new File(G(file, str), str2);
    }

    public static Object l(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th2) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static String m(JSONObject jSONObject, String str, String str2) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(str2)) != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject != null) {
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("including");
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("excluding");
                    if (C(jSONArrayOptJSONArray2, str) && !C(jSONArrayOptJSONArray3, str)) {
                        return jSONObjectOptJSONObject.optString("effective_ad_unit_id", "");
                    }
                }
            }
        }
        return "";
    }

    public static v7.e3 n(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            iq0 iq0Var = (iq0) it.next();
            if (iq0Var.f9132c) {
                arrayList.add(p7.g.f29740l);
            } else {
                arrayList.add(new p7.g(iq0Var.f9130a, iq0Var.f9131b));
            }
        }
        return new v7.e3(context, (p7.g[]) arrayList.toArray(new p7.g[arrayList.size()]));
    }

    public static void o(long j, bn0 bn0Var, l3[] l3VarArr) {
        int i4;
        int iB;
        int iK;
        while (true) {
            if (bn0Var.B() <= 1) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (bn0Var.B() == 0) {
                    i4 = -1;
                    break;
                }
                int iK2 = bn0Var.K();
                i10 += iK2;
                if (iK2 != 255) {
                    i4 = i10;
                    break;
                }
            }
            int i11 = 0;
            do {
                if (bn0Var.B() == 0) {
                    i11 = -1;
                    break;
                } else {
                    iK = bn0Var.K();
                    i11 += iK;
                }
            } while (iK == 255);
            int i12 = bn0Var.f6618b + i11;
            if (i11 == -1 || i11 > bn0Var.B()) {
                yv0.A("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i12 = bn0Var.f6619c;
            } else if (i4 == 4 && i11 >= 8) {
                int iK3 = bn0Var.K();
                int iL = bn0Var.L();
                if (iL == 49) {
                    iB = bn0Var.b();
                    iL = 49;
                } else {
                    iB = 0;
                }
                int iK4 = bn0Var.K();
                if (iL == 47) {
                    bn0Var.G(1);
                    iL = 47;
                }
                boolean z2 = iK3 == 181 && (iL == 49 || iL == 47) && iK4 == 3;
                if (iL == 49) {
                    z2 &= iB == 1195456820;
                }
                if (z2) {
                    z(j, bn0Var, l3VarArr);
                }
            }
            bn0Var.E(i12);
        }
    }

    public static void p(n7 n7Var, b7.c cVar) {
        for (int i4 = 0; i4 < n7Var.zza(); i4++) {
            long jF = n7Var.f(i4);
            ArrayList arrayListA = n7Var.a(jF);
            if (!arrayListA.isEmpty()) {
                if (i4 == n7Var.zza() - 1) {
                    throw new IllegalStateException();
                }
                long jF2 = n7Var.f(i4 + 1) - n7Var.f(i4);
                if (jF2 > 0) {
                    cVar.mo33zza(new l7(arrayListA, jF, jF2));
                }
            }
        }
    }

    public static void q(e9.a aVar, Throwable th2, String str) {
        dv.a((Context) e9.b.G1(aVar)).c(th2, str, ((Double) mn.f10655f.o()).floatValue());
    }

    public static void r(String str, Exception exc) {
        Log.e("OMIDLIB", str, exc);
    }

    public static void s(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i4 = 0; i4 < 10; i4++) {
            jArr[i4] = jArr2[i4] + jArr3[i4];
        }
    }

    public static boolean t(int i4) {
        if (i4 - 1 != 0) {
            return !ne1.a() || ne1.b().booleanValue();
        }
        return !ne1.a();
    }

    public static int u(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static long v(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e10) {
            if ("0".equals(str) || "-1".equals(str)) {
                nb.a("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            Log.e("Volley", nb.d("Unable to parse dateStr: %s, falling back to 0", str), e10);
            return 0L;
        }
    }

    public static a81 w(Set set, b51 b51Var) {
        if (set instanceof SortedSet) {
            Set set2 = (SortedSet) set;
            if (!(set2 instanceof a81)) {
                return new b81(set2, b51Var);
            }
            a81 a81Var = (a81) set2;
            b51 b51Var2 = a81Var.f6173b;
            b51Var2.getClass();
            return new b81((SortedSet) a81Var.f6172a, new c51(Arrays.asList(b51Var2, b51Var)));
        }
        if (!(set instanceof a81)) {
            set.getClass();
            return new a81(set, b51Var);
        }
        a81 a81Var2 = (a81) set;
        b51 b51Var3 = a81Var2.f6173b;
        b51Var3.getClass();
        return new a81(a81Var2.f6172a, new c51(Arrays.asList(b51Var3, b51Var)));
    }

    public static yo1 x() {
        ClassLoader classLoader = bp1.class.getClassLoader();
        if (yo1.class.equals(yo1.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e10) {
                    throw new IllegalStateException(e10);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new bp1[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e11) {
                    Logger.getLogger(xo1.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(yo1.class.getSimpleName()), (Throwable) e11);
                }
            }
            if (arrayList.size() == 1) {
                return (yo1) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (yo1) yo1.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e12) {
                throw new IllegalStateException(e12);
            }
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    public static void z(long j, bn0 bn0Var, l3[] l3VarArr) {
        int iK = bn0Var.K();
        if ((iK & 64) != 0) {
            int i4 = iK & 31;
            bn0Var.G(1);
            int i10 = bn0Var.f6618b;
            for (l3 l3Var : l3VarArr) {
                int i11 = i4 * 3;
                bn0Var.E(i10);
                l3Var.a(i11, bn0Var);
                iz.N(j != -9223372036854775807L);
                l3Var.e(j, 1, i11, 0, null);
            }
        }
    }

    public String toString() {
        switch (this.f6652a) {
            case 24:
                return y().toString();
            default:
                return super.toString();
        }
    }

    public abstract Object y();
}
