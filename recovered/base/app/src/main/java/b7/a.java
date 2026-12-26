package b7;

import cf.nh;
import d7.l;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f2173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f2174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f2176f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2178b;

    static {
        String strL = nh.l("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f2173c = strL;
        String strL2 = nh.l("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String strL3 = nh.l("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f2174d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new a7.c("proto"), new a7.c("json"))));
        f2175e = new a(strL, null);
        f2176f = new a(strL2, strL3);
    }

    public a(String str, String str2) {
        this.f2177a = str;
        this.f2178b = str2;
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
