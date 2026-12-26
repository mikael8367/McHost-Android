package cf;

import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f4745a = new sg.i("(?m)^name:\\s*([^\\r\\n#]+)");

    public static String a(String str) {
        Object objI;
        ArrayList arrayList = new ArrayList(str.length());
        int i4 = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if ((!Character.isLetterOrDigit(cCharAt) || cCharAt >= 128) && !sg.k.f0("._-+ ()[]", cCharAt)) {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        String input = wf.m.s0(arrayList, "", null, null, null, 62);
        Pattern patternCompile = Pattern.compile("\\.{2,}");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        kotlin.jvm.internal.m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll(".");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        String strT0 = sg.k.T0(120, sg.k.W0(strReplaceAll, ' ', '.', '_'));
        while (true) {
            if (i4 >= strT0.length()) {
                return null;
            }
            if (Character.isLetterOrDigit(strT0.charAt(i4))) {
                if (!Character.isLetterOrDigit(sg.k.k0(strT0))) {
                    strT0 = "plugin-".concat(strT0);
                }
                try {
                    za zaVar = za.f5422a;
                    String str2 = strT0 + ".jar";
                    za.e(str2);
                    objI = str2;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                return (String) (objI instanceof vf.h ? null : objI);
            }
            i4++;
        }
    }

    public static String b(String str) {
        String str2;
        String string;
        String strW0;
        if (str != null) {
            sg.g gVarB = f4745a.b(str);
            String string2 = (gVarB == null || (str2 = (String) ((sg.f) gVarB.a()).get(1)) == null || (string = sg.k.V0(str2).toString()) == null || (strW0 = sg.k.W0(string, '\"', '\'')) == null) ? null : sg.k.V0(strW0).toString();
            if (string2 != null && string2.length() > 0) {
                return string2;
            }
        }
        return null;
    }

    public static String c(File file) {
        int i4;
        List listS;
        kotlin.jvm.internal.m.f(file, "file");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 < 0) {
                    break;
                }
                messageDigest.update(bArr, 0, i10);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
            if (4 >= bArrDigest.length) {
                listS = wf.l.S(bArrDigest);
            } else {
                ArrayList arrayList = new ArrayList(4);
                int i11 = 0;
                for (byte b10 : bArrDigest) {
                    arrayList.add(Byte.valueOf(b10));
                    i11++;
                    if (i11 == 4) {
                        break;
                    }
                }
                listS = arrayList;
            }
            return wf.m.s0(listS, "", null, null, new c5(6), 30);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(fileInputStream, th2);
                throw th3;
            }
        }
    }
}
