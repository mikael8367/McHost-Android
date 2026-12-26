package cf;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f3814a = th.F(new fg("bclib-3013", 2330374, "02909e009bf514295868ee7ab55e527fdaf374ea3b67f2bad02b890b3d7cfc08", "org/betterx/bclib/config/Configs.class", "1c9d74f32ccf0b533a1cb5a7babff561c3d6bb2fbd23fd21ed7375a0aeee9ffc", "f1e9bea3496fd953183fb820ba926667c5b1998b8330561de5df5f19caeffe25", 1528, wf.t.f35060a), new fg("betterend-4010", 92721740, "80d574fb43473cbe84b5fd58c59efee4c7abeebfab9fcc2811ed2efc5bf52908", "org/betterx/betterend/config/Configs.class", "5098cce39dfe703b5565882fa6e3f7b2ae7bb43378ea6ea034be6194aa300073", "72a984f3ecb925f750891bbab984c01fd5eb0fca517a1b01ef60afba8599c5da", 1565, th.E(new dg(3126, "org/betterx/betterend/blocks/EndstoneDustBlock.class", "f0fe15e34de3042f2b60f6c2ff4ea5052531008912f6622e60cbdb8906f0ae6b", "8a034e47fa0584b6f6004d1280e58fec32d1c3d9df6b0125cb823a514acc3831", "betterend-4010-color.bin"))));

    public static List a(File file, String minecraft, q7 q7Var, String str, int i4) {
        kotlin.jvm.internal.m.f(minecraft, "minecraft");
        if (!minecraft.equals("1.20.1") || q7Var != q7.f4674c || !str.equals("0.15.11") || i4 != 17) {
            return wf.t.f35060a;
        }
        List list = f3814a;
        int i10 = 10;
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fg fgVar = (fg) it.next();
            String str2 = fgVar.f3712d;
            String str3 = fgVar.f3709a;
            ArrayList arrayListA0 = wf.m.A0(fgVar.f3716h, th.E(new dg(fgVar.f3715g, str2, fgVar.f3713e, fgVar.f3714f, str3.concat("-common-field.bin"))));
            String strO = s.f0.o("reviewed-", str3, "-original-common-field");
            long j = fgVar.f3710b;
            String str4 = fgVar.f3711c;
            ArrayList arrayList2 = new ArrayList(wf.n.T(arrayListA0, i10));
            int size = arrayListA0.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayListA0.get(i11);
                i11++;
                dg dgVar = (dg) obj;
                arrayList2.add(new xf(dgVar.f3543a, dgVar.f3544b, dgVar.f3545c, dgVar.f3546d, new af.i(dgVar, 10)));
                it = it;
            }
            arrayList.add(new yf(strO, j, str4, arrayList2, null, 240));
            i10 = 10;
        }
        List<wf> listF = f0.f(file, arrayList);
        ArrayList arrayList3 = new ArrayList(wf.n.T(listF, 10));
        for (wf wfVar : listF) {
            vf vfVar = (vf) wf.m.k0(wfVar.f5209e);
            String str5 = wfVar.f5205a;
            String str6 = wfVar.f5206b;
            String str7 = wfVar.f5207c;
            String str8 = wfVar.f5208d;
            String str9 = vfVar.f5102a;
            String str10 = vfVar.f5103b;
            String str11 = vfVar.f5104c;
            List<vf> list2 = wfVar.f5209e;
            ArrayList arrayList4 = new ArrayList(wf.n.T(list2, 10));
            for (vf vfVar2 : list2) {
                arrayList4.add(new cg(vfVar2.f5102a, vfVar2.f5103b, vfVar2.f5104c));
            }
            arrayList3.add(new eg(str5, str6, str7, str8, str9, str10, str11, arrayList4, wfVar.f5210f, wfVar.f5211g, wfVar.f5212h));
        }
        return arrayList3;
    }
}
