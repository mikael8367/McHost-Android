package di;

import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char f20334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char f20335b;

    static {
        Character.toString('.');
        char c10 = File.separatorChar;
        f20334a = c10;
        char c11 = '\\';
        if (c10 != '/') {
            if (c10 != '\\') {
                throw new IllegalArgumentException(String.valueOf(c10));
            }
            c11 = '/';
        }
        f20335b = c11;
        Pattern.compile("^(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})\\.(\\d{1,3})$");
        Pattern.compile("^[a-zA-Z0-9][a-zA-Z0-9-]*$");
    }

    public static String a(String str) {
        int i4;
        if (str == null) {
            return null;
        }
        if (str.indexOf(0) >= 0) {
            throw new IllegalArgumentException("Null character present in file/path name. There are no known legitimate use cases for such data, but several injection attacks may use it");
        }
        char c10 = f20334a;
        if (c10 == '\\') {
            int iLastIndexOf = str.lastIndexOf(c10);
            int iLastIndexOf2 = str.lastIndexOf(f20335b);
            if (iLastIndexOf == -1) {
                i4 = iLastIndexOf2 == -1 ? 0 : iLastIndexOf2 + 1;
            } else {
                if (iLastIndexOf2 != -1) {
                    iLastIndexOf = Math.max(iLastIndexOf, iLastIndexOf2);
                }
                i4 = iLastIndexOf + 1;
            }
            if (str.indexOf(58, i4) != -1) {
                throw new IllegalArgumentException("NTFS ADS separator (':') in file name is forbidden.");
            }
        }
        int iLastIndexOf3 = str.lastIndexOf(46);
        if (Math.max(str.lastIndexOf(47), str.lastIndexOf(92)) > iLastIndexOf3) {
            iLastIndexOf3 = -1;
        }
        return iLastIndexOf3 == -1 ? str : str.substring(0, iLastIndexOf3);
    }
}
