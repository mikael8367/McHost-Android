package cf;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class hg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hg f3908a = new hg();

    public static String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(4), 30);
    }

    public final List a(File file, String mc2, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (!mc2.equals("26.3") || q7Var != q7.f4674c || !str.equals("0.19.5") || i4 != 25) {
            return wf.t.f35060a;
        }
        List<wf> listF = f0.f(file, th.E(new yf("reviewed-creativecore-client-render-role-21416", 1387375L, "5732177080c9cb3bf37f8a03facae1c9e263fffa80c9d5ad1e86f8efe4e22f68", th.E(new xf("creativecore.fabric.mixins.json", "39723babcc65965604cdc8661dac076c14b840923b2f158b8016426384531295", "3a46ba4cfacc54bc7f042541a6dda1a4f99642ce951d4c9929a6b50befed73f3", 607, new androidx.room.h(1, this, hg.class, "transform", "transform$app_release([B)[B", 0, 12))), 0, 224)));
        if (!listF.isEmpty()) {
            for (wf wfVar : listF) {
                if (wfVar.f5212h || wfVar.f5211g != 0 || !wfVar.f5210f) {
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
        return listF;
    }
}
