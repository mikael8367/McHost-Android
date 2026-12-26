package dc;

import a4.f;
import cf.n5;
import ra.e;
import ra.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f19515c = n5.w("|S||P|");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f19516d = n5.w("|S|id");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f19517e = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rb.b f19518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19519b;

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public c(e eVar) {
        eVar.a();
        this.f19518a = new rb.b(eVar.f31526a, "com.google.android.gms.appid");
        eVar.a();
        h hVar = eVar.f31528c;
        String str = hVar.f31544e;
        if (str == null) {
            eVar.a();
            str = hVar.f31541b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.f19519b = str;
    }
}
