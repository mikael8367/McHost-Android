package cf;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class fh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fh f3717a = new fh();

    public static final String b(byte[] bArr) {
        return wf.l.N(a4.a.C("SHA-256", "digest(...)", bArr), "", new of(12), 30);
    }

    public final List a(File file, String mc2, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(mc2, "mc");
        if (!mc2.equals("1.21.1") || q7Var != q7.f4672a || !wf.l.W(new String[]{"21.1.219", "21.1.221"}).contains(str) || i4 != 21) {
            return wf.t.f35060a;
        }
        ArrayList arrayList = new ArrayList();
        if (hj.r("21.1.221").contains(str)) {
            arrayList.add(new yf("reviewed-neo-client-entrypoint-mace3d", 188719L, "69e1a8a7dca89c0b3d7f2abf4e922096a89bc755223541bb6ca5e5456724a9db", th.F(new xf("dev/foxgirl/mace3d/Mace3D.class", "c2be6fe7fa620ab137ac58cbc02fa83df7e412d76a7693734571ff0e6d6e39e6", "6457bcffd23f10dd8322a7b85550a01846411dd78e8d73d1ebcac701a1450ce9", 1519, new androidx.room.h(1, eh.f3636a, eh.class, "patch", "patch([B)[B", 0, 16)), new xf("mace3d.mixins.json", "37b43e0248eb498c900193b837326fb6929b6424efd48c4098e0e131d8e944a7", "f6f29bb436afc8a27ac1f4ca21ef9112262d317d951d1596f545bebe9b9626bb", 302, new androidx.room.h(1, this, fh.class, "maceMixins", "maceMixins$app_release([B)[B", 0, 17))), 1, 96));
        }
        if (hj.r("21.1.219").contains(str)) {
            arrayList.add(new yf("reviewed-neo-client-entrypoint-holdmyitems", 35771L, "06730c32c42e00d527b4b8db246f94da3ae4e2cfa949a78d3c3d461941ea73fc", th.E(new xf("com/leclowndu93150/holdmyitems/HoldMyItems.class", "d1d424b7a5f7ba6a1320a9bad42165b9137e4878afe4646c5aaf8297332b4ded", "60bb45c74b55ce9cf368f7fae85f0b9d171cd4f7c6434af6a89a6b14a69e6c53", 3126, new androidx.room.h(1, eh.f3636a, eh.class, "patch", "patch([B)[B", 0, 18))), 1, 96));
        }
        if (hj.r("21.1.219").contains(str)) {
            arrayList.add(new yf("reviewed-neo-client-entrypoint-continuity", 1172399L, "324b943f53b7843c225426ea0f4313f6bba8d4218f0dd76b872d55bcf22aa227", th.E(new xf("me/pepperbell/continuity/client/ContinuityClient.class", "1e44a580d2aced08640e58f2946eec8e474b3669deb24cee3c4cb60ed00e5590", "9c94b99a7f8042b4083b8bf274340c51ff93665f26dfd3e4920743945ed92df7", 18969, new androidx.room.h(1, eh.f3636a, eh.class, "patch", "patch([B)[B", 0, 19))), 1, 96));
        }
        return f0.f(file, arrayList);
    }
}
