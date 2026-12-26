package wd;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import id.l;
import id.m;
import id.n;
import id.o;
import id.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34963d = {1, 1, 1};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f34964e = {1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[][] f34965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f34966g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f34967a = new StringBuilder(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f34968b = new j(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f34969c = new j(1);

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f34965f = iArr;
        int[][] iArr2 = new int[20][];
        f34966g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i4 = 10; i4 < 20; i4++) {
            int[] iArr3 = f34965f[i4 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i10 = 0; i10 < iArr3.length; i10++) {
                iArr4[i10] = iArr3[(iArr3.length - i10) - 1];
            }
            f34966g[i4] = iArr4;
        }
    }

    public static boolean h(String str) throws id.e {
        int length = str.length();
        if (length != 0) {
            int i4 = length - 1;
            int iDigit = Character.digit(str.charAt(i4), 10);
            CharSequence charSequenceSubSequence = str.subSequence(0, i4);
            int length2 = charSequenceSubSequence.length();
            int i10 = 0;
            for (int i11 = length2 - 1; i11 >= 0; i11 -= 2) {
                int iCharAt = charSequenceSubSequence.charAt(i11) - '0';
                if (iCharAt < 0 || iCharAt > 9) {
                    throw id.e.a();
                }
                i10 += iCharAt;
            }
            int i12 = i10 * 3;
            for (int i13 = length2 - 2; i13 >= 0; i13 -= 2) {
                int iCharAt2 = charSequenceSubSequence.charAt(i13) - '0';
                if (iCharAt2 < 0 || iCharAt2 > 9) {
                    throw id.e.a();
                }
                i12 += iCharAt2;
            }
            if ((1000 - i12) % 10 == iDigit) {
                return true;
            }
        }
        return false;
    }

    public static int i(od.a aVar, int[] iArr, int i4, int[][] iArr2) {
        h.e(i4, aVar, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            float fD = h.d(iArr, iArr2[i11], 0.7f);
            if (fD < f10) {
                i10 = i11;
                f10 = fD;
            }
        }
        if (i10 >= 0) {
            return i10;
        }
        throw id.i.f23856c;
    }

    public static int[] m(od.a aVar, int i4, boolean z2, int[] iArr, int[] iArr2) {
        int i10 = aVar.f28605b;
        int iG = z2 ? aVar.g(i4) : aVar.f(i4);
        int length = iArr.length;
        boolean z8 = z2;
        int i11 = 0;
        int i12 = iG;
        while (iG < i10) {
            if (aVar.e(iG) != z8) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (h.d(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, iG};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z8 = !z8;
            }
            iG++;
        }
        throw id.i.f23856c;
    }

    public static int[] n(od.a aVar) {
        int[] iArr = new int[3];
        int[] iArrM = null;
        boolean zI = false;
        int i4 = 0;
        while (!zI) {
            Arrays.fill(iArr, 0, 3, 0);
            iArrM = m(aVar, i4, false, f34963d, iArr);
            int i10 = iArrM[0];
            int i11 = iArrM[1];
            int i12 = i10 - (i11 - i10);
            if (i12 >= 0) {
                zI = aVar.i(i12, i10);
            }
            i4 = i11;
        }
        return iArrM;
    }

    @Override // wd.h
    public m b(int i4, od.a aVar, Map map) {
        return l(i4, aVar, n(aVar), map);
    }

    public boolean g(String str) {
        return h(str);
    }

    public int[] j(od.a aVar, int i4) {
        return m(aVar, i4, false, f34963d, new int[3]);
    }

    public abstract int k(od.a aVar, int[] iArr, StringBuilder sb2);

    public m l(int i4, od.a aVar, int[] iArr, Map map) throws id.c, id.e, id.i {
        int length;
        String str = null;
        p pVar = map == null ? null : (p) map.get(id.d.F);
        if (pVar != null) {
            pVar.a(new o((iArr[0] + iArr[1]) / 2.0f, i4));
        }
        StringBuilder sb2 = this.f34967a;
        sb2.setLength(0);
        int iK = k(aVar, iArr, sb2);
        if (pVar != null) {
            pVar.a(new o(iK, i4));
        }
        int[] iArrJ = j(aVar, iK);
        if (pVar != null) {
            pVar.a(new o((iArrJ[0] + iArrJ[1]) / 2.0f, i4));
        }
        int i10 = iArrJ[1];
        int i11 = (i10 - iArrJ[0]) + i10;
        if (i11 >= aVar.f28605b || !aVar.i(i10, i11)) {
            throw id.i.f23856c;
        }
        String string = sb2.toString();
        if (string.length() < 8) {
            throw id.e.a();
        }
        if (!g(string)) {
            throw id.c.a();
        }
        float f10 = (iArr[1] + iArr[0]) / 2.0f;
        float f11 = (iArrJ[1] + iArrJ[0]) / 2.0f;
        id.a aVarO = o();
        float f12 = i4;
        m mVar = new m(string, null, new o[]{new o(f10, f12), new o(f11, f12)}, aVarO);
        try {
            m mVarB = this.f34968b.b(i4, iArrJ[1], aVar);
            mVar.b(n.C, mVarB.f23862a);
            mVar.a(mVarB.f23866e);
            o[] oVarArr = mVarB.f23864c;
            o[] oVarArr2 = mVar.f23864c;
            if (oVarArr2 == null) {
                mVar.f23864c = oVarArr;
            } else if (oVarArr != null && oVarArr.length > 0) {
                o[] oVarArr3 = new o[oVarArr2.length + oVarArr.length];
                System.arraycopy(oVarArr2, 0, oVarArr3, 0, oVarArr2.length);
                System.arraycopy(oVarArr, 0, oVarArr3, oVarArr2.length, oVarArr.length);
                mVar.f23864c = oVarArr3;
            }
            length = mVarB.f23862a.length();
        } catch (l unused) {
            length = 0;
        }
        int[] iArr2 = map == null ? null : (int[]) map.get(id.d.G);
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length2) {
                    throw id.i.f23856c;
                }
                if (length == iArr2[i12]) {
                    break;
                }
                i12++;
            }
        }
        if (aVarO == id.a.D || aVarO == id.a.K) {
            j jVar = this.f34969c;
            synchronized (jVar) {
                if (((ArrayList) jVar.f34961a).isEmpty()) {
                    jVar.a(new int[]{0, 19}, "US/CA");
                    jVar.a(new int[]{30, 39}, "US");
                    jVar.a(new int[]{60, 139}, "US/CA");
                    jVar.a(new int[]{300, 379}, "FR");
                    jVar.a(new int[]{380}, "BG");
                    jVar.a(new int[]{383}, "SI");
                    jVar.a(new int[]{385}, "HR");
                    jVar.a(new int[]{387}, "BA");
                    jVar.a(new int[]{CommonGatewayClient.CODE_400, 440}, "DE");
                    jVar.a(new int[]{450, 459}, "JP");
                    jVar.a(new int[]{460, 469}, "RU");
                    jVar.a(new int[]{471}, "TW");
                    jVar.a(new int[]{474}, "EE");
                    jVar.a(new int[]{475}, "LV");
                    jVar.a(new int[]{476}, "AZ");
                    jVar.a(new int[]{477}, "LT");
                    jVar.a(new int[]{478}, "UZ");
                    jVar.a(new int[]{479}, "LK");
                    jVar.a(new int[]{480}, "PH");
                    jVar.a(new int[]{481}, "BY");
                    jVar.a(new int[]{482}, "UA");
                    jVar.a(new int[]{484}, "MD");
                    jVar.a(new int[]{485}, "AM");
                    jVar.a(new int[]{486}, "GE");
                    jVar.a(new int[]{487}, "KZ");
                    jVar.a(new int[]{489}, "HK");
                    jVar.a(new int[]{490, 499}, "JP");
                    jVar.a(new int[]{UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, 509}, "GB");
                    jVar.a(new int[]{520}, "GR");
                    jVar.a(new int[]{528}, "LB");
                    jVar.a(new int[]{529}, "CY");
                    jVar.a(new int[]{531}, "MK");
                    jVar.a(new int[]{535}, "MT");
                    jVar.a(new int[]{539}, "IE");
                    jVar.a(new int[]{540, 549}, "BE/LU");
                    jVar.a(new int[]{560}, "PT");
                    jVar.a(new int[]{569}, "IS");
                    jVar.a(new int[]{570, 579}, "DK");
                    jVar.a(new int[]{590}, "PL");
                    jVar.a(new int[]{594}, "RO");
                    jVar.a(new int[]{CommonGatewayClient.CODE_599}, "HU");
                    jVar.a(new int[]{600, 601}, "ZA");
                    jVar.a(new int[]{603}, "GH");
                    jVar.a(new int[]{608}, "BH");
                    jVar.a(new int[]{609}, "MU");
                    jVar.a(new int[]{611}, "MA");
                    jVar.a(new int[]{613}, "DZ");
                    jVar.a(new int[]{616}, "KE");
                    jVar.a(new int[]{618}, "CI");
                    jVar.a(new int[]{619}, "TN");
                    jVar.a(new int[]{621}, "SY");
                    jVar.a(new int[]{622}, "EG");
                    jVar.a(new int[]{624}, "LY");
                    jVar.a(new int[]{625}, "JO");
                    jVar.a(new int[]{626}, "IR");
                    jVar.a(new int[]{627}, "KW");
                    jVar.a(new int[]{628}, "SA");
                    jVar.a(new int[]{629}, "AE");
                    jVar.a(new int[]{640, 649}, "FI");
                    jVar.a(new int[]{690, 695}, "CN");
                    jVar.a(new int[]{700, 709}, "NO");
                    jVar.a(new int[]{729}, "IL");
                    jVar.a(new int[]{730, 739}, "SE");
                    jVar.a(new int[]{740}, "GT");
                    jVar.a(new int[]{741}, "SV");
                    jVar.a(new int[]{742}, "HN");
                    jVar.a(new int[]{743}, "NI");
                    jVar.a(new int[]{744}, "CR");
                    jVar.a(new int[]{745}, "PA");
                    jVar.a(new int[]{746}, "DO");
                    jVar.a(new int[]{UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS}, "MX");
                    jVar.a(new int[]{754, 755}, "CA");
                    jVar.a(new int[]{759}, "VE");
                    jVar.a(new int[]{760, 769}, "CH");
                    jVar.a(new int[]{770}, "CO");
                    jVar.a(new int[]{773}, "UY");
                    jVar.a(new int[]{775}, "PE");
                    jVar.a(new int[]{777}, "BO");
                    jVar.a(new int[]{779}, "AR");
                    jVar.a(new int[]{780}, "CL");
                    jVar.a(new int[]{784}, "PY");
                    jVar.a(new int[]{785}, "PE");
                    jVar.a(new int[]{786}, "EC");
                    jVar.a(new int[]{789, 790}, "BR");
                    jVar.a(new int[]{800, 839}, "IT");
                    jVar.a(new int[]{840, 849}, "ES");
                    jVar.a(new int[]{850}, "CU");
                    jVar.a(new int[]{858}, "SK");
                    jVar.a(new int[]{859}, "CZ");
                    jVar.a(new int[]{860}, "YU");
                    jVar.a(new int[]{865}, "MN");
                    jVar.a(new int[]{867}, "KP");
                    jVar.a(new int[]{868, 869}, "TR");
                    jVar.a(new int[]{870, 879}, "NL");
                    jVar.a(new int[]{880}, "KR");
                    jVar.a(new int[]{885}, "TH");
                    jVar.a(new int[]{888}, "SG");
                    jVar.a(new int[]{890}, "IN");
                    jVar.a(new int[]{893}, "VN");
                    jVar.a(new int[]{896}, "PK");
                    jVar.a(new int[]{899}, "ID");
                    jVar.a(new int[]{900, 919}, "AT");
                    jVar.a(new int[]{930, 939}, "AU");
                    jVar.a(new int[]{940, 949}, "AZ");
                    jVar.a(new int[]{955}, "MY");
                    jVar.a(new int[]{958}, "MO");
                }
            }
            int i13 = Integer.parseInt(string.substring(0, 3));
            int size = ((ArrayList) jVar.f34961a).size();
            for (int i14 = 0; i14 < size; i14++) {
                int[] iArr3 = (int[]) ((ArrayList) jVar.f34961a).get(i14);
                int i15 = iArr3[0];
                if (i13 < i15) {
                    break;
                }
                if (iArr3.length != 1) {
                    i15 = iArr3[1];
                }
                if (i13 <= i15) {
                    str = (String) ((ArrayList) jVar.f34962b).get(i14);
                    break;
                }
            }
            if (str != null) {
                mVar.b(n.f23872f, str);
            }
        }
        return mVar;
    }

    public abstract id.a o();
}
