package xe;

import android.content.Context;
import cf.l3;
import cf.n5;
import com.fatfrog.mchost.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import s.f0;
import ue.u;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f35949a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f35950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final sg.i f35951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final sg.i f35952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final sg.i f35953e;

    static {
        Set setW = wf.l.W(new String[]{"download McHost on Google Play for free", "stáhni si McHost zdarma na Google Play", "lade McHost kostenlos bei Google Play", "descarga McHost gratis en Google Play", "télécharge McHost gratuitement sur Google Play", "Google Play से McHost मुफ़्त डाउनलोड करें", "töltsd le a McHostot ingyen a Google Playről", "unduh McHost gratis di Google Play", "scarica McHost gratis su Google Play", "Google PlayでMcHostを無料ダウンロード", "Google Play에서 McHost 무료 다운로드", "muat turun McHost percuma di Google Play", "download McHost gratis via Google Play", "pobierz McHost za darmo z Google Play", "baixe o McHost grátis no Google Play", "descarcă McHost gratuit din Google Play", "скачай McHost бесплатно в Google Play", "ladda ner McHost gratis på Google Play", "ดาวน์โหลด McHost ฟรีที่ Google Play", "McHost'u Google Play'den ücretsiz indir", "завантаж McHost безкоштовно в Google Play", "tải McHost miễn phí trên Google Play", "在 Google Play 免费下载 McHost", "Install McHost on Google Play", "My Phone Server", "A Minecraft Server"});
        ArrayList arrayList = new ArrayList(n.T(setW, 10));
        Iterator it = setW.iterator();
        while (it.hasNext()) {
            String lowerCase = sg.k.V0((String) it.next()).toString().toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        f35950b = wf.m.S0(arrayList);
        f35951c = new sg.i("&([0-9a-fk-orA-FK-OR])");
        f35952d = new sg.i("§.?");
        f35953e = new sg.i("\\s+");
    }

    public static String a(String text) {
        kotlin.jvm.internal.m.f(text, "text");
        if (text.length() <= 256) {
            return text;
        }
        String strSubstring = text.substring(0, Character.isHighSurrogate(text.charAt(255)) ? 255 : 256);
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String b(f fVar, String text) {
        kotlin.jvm.internal.m.f(text, "text");
        int iCharCount = 0;
        int i4 = 0;
        while (iCharCount < text.length()) {
            int iCodePointAt = text.codePointAt(iCharCount);
            i4 += iCodePointAt < 1424 ? 2 : 3;
            if (i4 > 80) {
                String strSubstring = text.substring(0, iCharCount);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                return strSubstring;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return text;
    }

    public static int d(boolean z2) {
        return z2 ? 20 : 10;
    }

    public static String e(String value) {
        Object obj;
        kotlin.jvm.internal.m.f(value, "value");
        List listX0 = sg.k.x0(value);
        ArrayList arrayList = new ArrayList(n.T(listX0, 10));
        Iterator it = listX0.iterator();
        while (it.hasNext()) {
            arrayList.add(sg.k.V0((String) it.next()).toString());
        }
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            i4++;
            String str = (String) obj;
            if (str.length() > 0 && !str.equals("§6★ McHost Premium server")) {
                break;
            }
        }
        String str2 = (String) obj;
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase = sg.k.V0(str2).toString().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        return f35950b.contains(lowerCase) ? "" : str2;
    }

    public static String f(String str) {
        String strF = f35953e.f(f35952d.f(str, ""), " ");
        StringBuilder sb2 = new StringBuilder();
        for (int i4 = 0; i4 < strF.length(); i4++) {
            char cCharAt = strF.charAt(i4);
            if (!Character.isISOControl(cCharAt) && cCharAt != 8232 && cCharAt != 8233) {
                sb2.append(cCharAt);
            }
        }
        return sg.k.V0(sb2.toString()).toString();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    public final g c(g config, boolean z2, boolean z8) {
        Object objI;
        String strG;
        Object objI2;
        kotlin.jvm.internal.m.f(config, "config");
        int iN = l3.n(config.f35961h, 2, z2 ? 10 : 5);
        int iN2 = l3.n(config.j, 1, d(z2));
        int iN3 = l3.n(config.f35962i, 2, Math.min(iN, z2 ? 8 : 4));
        boolean z10 = z2 && config.f35969q;
        String value = config.f35965m;
        try {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.c109p_motd_credit);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                objI = (String) objI2;
                if (objI == null) {
                    objI = "Hosted with McHost";
                }
            } else {
                objI = "Hosted with McHost";
            }
        } catch (Throwable th3) {
            objI = n5.i(th3);
        }
        if (objI instanceof vf.h) {
            objI = "Hosted with McHost";
        }
        String string = sg.k.V0((String) objI).toString();
        if (sg.k.s0(string)) {
            string = "Hosted with McHost";
        }
        kotlin.jvm.internal.m.f(value, "value");
        String strE = e(value);
        if (z2) {
            sg.i iVar = f35951c;
            if (sg.k.s0(strE)) {
                strE = "A Minecraft Server";
            }
            strG = iVar.g(strE, new u(6));
            if (z8) {
                strG = l.c.y(strG, "\n§6★ McHost Premium server");
            }
        } else {
            String string2 = sg.k.V0(b(this, f(strE))).toString();
            StringBuilder sbR = f0.r(sg.k.s0(string2) ? "A Minecraft Server" : string2, "\n§7");
            String strF = f(string);
            sbR.append(sg.k.s0(strF) ? "Hosted with McHost" : strF);
            strG = sbR.toString();
        }
        return g.a(config, null, 0L, 0L, null, 0, iN, iN3, iN2, null, null, strG, false, false, null, z10, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -70529, 63);
    }

    public final String g(String typed, String current, boolean z2) {
        kotlin.jvm.internal.m.f(typed, "typed");
        kotlin.jvm.internal.m.f(current, "current");
        int length = typed.length();
        char[] cArr = new char[length];
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt = typed.charAt(i4);
            cArr[i4] = (Character.isISOControl(cCharAt) || cCharAt == 8232 || cCharAt == 8233) ? ' ' : typed.charAt(i4);
        }
        String strA = a(new String(cArr));
        if (!z2) {
            String strB = b(this, strA);
            if (strB.length() != strA.length() && strA.length() > current.length()) {
                return b(this, current).length() < current.length() ? current : strB;
            }
        }
        return strA;
    }
}
