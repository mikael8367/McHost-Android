package z7;

import com.google.android.gms.internal.ads.bp1;
import com.google.android.gms.internal.ads.fb;
import com.google.android.gms.internal.ads.hb;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends hb {
    public final Object I;
    public final p J;
    public final /* synthetic */ byte[] K;
    public final /* synthetic */ Map L;
    public final /* synthetic */ a8.j M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, int i4, String str, p pVar, u0.m mVar, byte[] bArr, Map map, a8.j jVar) {
        super(i4, str, mVar);
        this.K = bArr;
        this.L = map;
        this.M = jVar;
        this.I = new Object();
        this.J = pVar;
    }

    @Override // com.google.android.gms.internal.ads.hb
    public final Map e() {
        Map map = this.L;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    @Override // com.google.android.gms.internal.ads.hb
    public final byte[] f() {
        byte[] bArr = this.K;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.hb
    public final com.google.android.gms.common.api.internal.z h(fb fbVar) {
        String str;
        String str2;
        byte[] bArr = fbVar.f7950b;
        try {
            Map map = fbVar.f7951c;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] strArrSplit = str2.split(";", 0);
                for (int i4 = 1; i4 < strArrSplit.length; i4++) {
                    String[] strArrSplit2 = strArrSplit[i4].trim().split("=", 0);
                    if (strArrSplit2.length == 2 && strArrSplit2[0].equals("charset")) {
                        str3 = strArrSplit2[1];
                        break;
                    }
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        return new com.google.android.gms.common.api.internal.z(str, bp1.i(fbVar));
    }

    @Override // com.google.android.gms.internal.ads.hb
    public final void i(Object obj) {
        p pVar;
        String str = (String) obj;
        a8.j jVar = this.M;
        if (a8.j.c() && str != null) {
            jVar.e("onNetworkResponseBody", new q5.j(str.getBytes(), 2));
        }
        synchronized (this.I) {
            pVar = this.J;
        }
        pVar.b(str);
    }
}
