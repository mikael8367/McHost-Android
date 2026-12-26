package a4;

import af.w0;
import com.google.android.gms.internal.ads.yv0;
import hg.l;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import l0.e1;
import l0.o;
import l0.p;
import l0.r1;
import org.json.JSONException;
import org.json.JSONObject;
import q1.h0;
import s1.j;
import sg.r;
import wf.a0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static boolean A(FileOutputStream fileOutputStream, File file, String str, String str2) throws IOException {
        fileOutputStream.close();
        return m.a(cf.d.m(file, str, new w0(8)), str2);
    }

    public static byte[] B(InputStream inputStream, String str, byte[] bArr, String str2) throws IOException {
        inputStream.close();
        byte[] bArrDigest = MessageDigest.getInstance(str).digest(bArr);
        m.e(bArrDigest, str2);
        return bArrDigest;
    }

    public static byte[] C(String str, String str2, byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance(str).digest(bArr);
        m.e(bArrDigest, str2);
        return bArrDigest;
    }

    public static int a(int i4, int i10, int i11) {
        return i11 - (Integer.numberOfLeadingZeros(i4) * i10);
    }

    public static int b(int i4, int i10, int i11, int i12, int i13) {
        return i4 + i10 + i11 + i12 + i13;
    }

    public static int c(int i4, int i10, String str) {
        return str.length() + i4 + i10;
    }

    public static int d(int i4, long j, int i10) {
        return i10 - (Long.numberOfLeadingZeros(j) * i4);
    }

    public static Object e(int i4, o oVar) throws Throwable {
        oVar.s(false);
        oVar.W(i4);
        return oVar.M();
    }

    public static String f(char c10, String str, String str2) {
        return str + str2 + c10;
    }

    public static String g(long j, String str, StringBuilder sb2) {
        sb2.append(j);
        sb2.append(str);
        return sb2.toString();
    }

    public static String h(String str, String str2, int i4, String str3) {
        StringBuilder sb2 = new StringBuilder(i4);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String i(String str, String str2, JSONObject jSONObject, String str3, String str4) throws JSONException {
        m.e(str, str2);
        String string = jSONObject.getString(str3);
        m.e(string, str4);
        return string;
    }

    public static String j(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static String k(JSONObject jSONObject, String str, boolean z2, String str2, boolean z8) {
        return jSONObject.put(str, z2).put(str2, z8).toString();
    }

    public static StringBuilder l(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        sb2.append(str5);
        return sb2;
    }

    public static Map m(String str, String str2) {
        return a0.k0(new vf.g(str, str2));
    }

    public static s1.h n(o oVar, h0 h0Var, o oVar2, e1 e1Var) {
        p.V(h0Var, j.f31847f, oVar);
        p.V(e1Var, j.f31846e, oVar2);
        return j.f31848g;
    }

    public static void o(int i4, HashMap map, String str, int i10, String str2) {
        map.put(str, Integer.valueOf(i4));
        map.put(str2, Integer.valueOf(i10));
    }

    public static void p(File file, File file2, String str, LinkedHashMap linkedHashMap, Object obj) {
        m.c(file);
        linkedHashMap.put(obj, cf.d.m(file2, str, new w0(8)));
    }

    public static void q(String str, int i4, int i10, String str2) {
        StringBuilder sb2 = new StringBuilder(i4);
        sb2.append(str);
        sb2.append(i10);
        yv0.A(str2, sb2.toString());
    }

    public static void r(String str, String str2, String str3) {
        yv0.A(str3, str2.concat(String.valueOf(str)));
    }

    public static void s(StringBuilder sb2, String str, int i4, String str2) {
        sb2.append(str);
        sb2.append(i4);
        yv0.A(str2, sb2.toString());
    }

    public static void t(StringBuilder sb2, String str, int i4, String str2, int i10) {
        sb2.append(str);
        sb2.append(i4);
        sb2.append(str2);
        sb2.append(i10);
    }

    public static void u(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static void v(o oVar, t0.a aVar, o oVar2, Integer num, int i4) {
        aVar.invoke(new r1(oVar), oVar2, num);
        oVar.W(i4);
    }

    public static boolean w(File file, File file2, String str) {
        m.c(file);
        return l.v(file2).equalsIgnoreCase(str);
    }

    public static boolean x(File file, File file2, String str, String str2) {
        m.c(file);
        return m.a(cf.d.m(file2, str, new w0(8)), str2);
    }

    public static boolean y(File file, String str, String str2) {
        return m.a(cf.d.m(file, str, new w0(8)), str2);
    }

    public static boolean z(File file, String str, String str2, boolean z2) {
        String name = file.getName();
        m.e(name, str);
        return r.P(name, str2, z2);
    }
}
